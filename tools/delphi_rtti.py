#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Recover Delphi class and method names from the RTTI of a Delphi PE binary.

How it works
------------
Every Delphi class owns a VMT (virtual method table). A few adjacent VMT slots
hold the metadata we need. Their relative offsets are stable across Delphi 7
through Delphi 12; only the absolute base differs.

    vmtMethodTable   pointer to the published method table
    vmtDynamicTable  pointer to the dynamic method table
    vmtClassName     pointer to the class name ShortString
    vmtInstanceSize  instance size
    vmtParent        pointer to the parent class VMT

Relative to the vmtMethodTable slot:
    className = +8, instanceSize = +12, parent = +16
    dynamicTable = +4

Published method table:
    count : Word
    entry*: size : Word       ( == name length + 7)
            addr : Pointer    ( code address )
            name : ShortString

Dynamic method table:
    addr1, addr2, ... , 0x00000000
    name1, name2, ...          (ShortStrings, packed)

Usage:
    python3 tools/delphi_rtti.py <pe file> [--json out.json]
"""
import argparse
import json
import re
import struct

import pefile

CLASS_NAME_RE = re.compile(rb'^T[A-Z][A-Za-z0-9_]*$')
METHOD_NAME_RE = re.compile(rb'^[A-Za-z_][A-Za-z0-9_]*$')


class DelphiRtti:
    def __init__(self, path):
        self.pe = pefile.PE(path)
        self.data = bytearray(self.pe.__data__)
        self.image_base = self.pe.OPTIONAL_HEADER.ImageBase
        self.va2off = {}
        self.off2va = {}
        for sec in self.pe.sections:
            va = sec.VirtualAddress + self.image_base
            data = sec.get_data()
            for i in range(len(data)):
                self.va2off[va + i] = sec.PointerToRawData + i
                self.off2va[sec.PointerToRawData + i] = va + i
        text = [s for s in self.pe.sections if s.Name.rstrip(b'\x00') == b'.text']
        self.text_va = (text[0].VirtualAddress + self.image_base) if text else 0
        self.text_end = self.text_va + (text[0].Misc_VirtualSize if text else 0)

    # ---------- primitive reads ----------
    def off(self, va):
        return self.va2off.get(va)

    def dword_at_va(self, va):
        o = self.off(va)
        if o is None or o + 4 > len(self.data):
            return None
        return struct.unpack_from('<I', self.data, o)[0]

    def word_at_off(self, off):
        if off is None or off + 2 > len(self.data):
            return None
        return struct.unpack_from('<H', self.data, off)[0]

    def shortstring_at_va(self, va):
        o = self.off(va)
        if o is None:
            return None
        n = self.data[o]
        if n == 0 or n > 120 or o + 1 + n > len(self.data):
            return None
        raw = bytes(self.data[o + 1:o + 1 + n])
        if any(c < 32 or c > 126 for c in raw):
            return None
        return raw

    # ---------- main routine ----------
    def resolve(self):
        classes = []
        addr2name = {}
        seen_classes = set()

        # 1) Locate every VMT className slot: scan all data sections for dwords
        #    that point at a "Txxx" ShortString.
        for sec in self.pe.sections:
            raw = sec.PointerToRawData
            size = sec.SizeOfRawData
            for i in range(0, size - 4, 4):
                ptr = struct.unpack_from('<I', self.data, raw + i)[0]
                if not (0x400000 < ptr < 0x80000000):
                    continue
                nm = self.shortstring_at_va(ptr)
                if not nm or not CLASS_NAME_RE.match(nm):
                    continue
                loc_va = self.off2va.get(raw + i)
                if loc_va is None:
                    continue
                cls = self._build_class(loc_va, nm)
                if cls is None or cls["class"] in seen_classes:
                    continue
                seen_classes.add(cls["class"])
                classes.append(cls)
                for m in cls["methods"]:
                    addr2name[m["addr"]] = "%s.%s" % (cls["class"], m["name"])

        # 2) Fallback: scan published method table entries on their own, so that
        #    names are recovered even when the owning class cannot be resolved.
        for a, n in self._scan_raw_entries():
            addr2name.setdefault(a, n)

        return addr2name, classes

    def _build_class(self, classname_slot_va, cname):
        """classname_slot_va = address of the dword holding the class name pointer"""
        mt_ptr = self.dword_at_va(classname_slot_va - 8)
        dt_ptr = self.dword_at_va(classname_slot_va - 4)
        size = self.dword_at_va(classname_slot_va + 4)
        parent_ptr = self.dword_at_va(classname_slot_va + 8)

        methods = []
        if mt_ptr:
            methods += self._parse_published(mt_ptr)
        if dt_ptr:
            methods += self._parse_dynamic(dt_ptr)

        parent, k = (None, None)
        if parent_ptr:
            parent, k = self._class_name_of_vmt(parent_ptr)
        if not methods and not parent:
            return None
        return {
            "class": cname.decode('latin1'),
            "parent": parent,
            "instance_size": size,
            "vmt": classname_slot_va + (k or 44),
            "methods": [{"addr": a, "name": n} for a, n in methods],
        }

    def _class_name_of_vmt(self, vmt_va):
        """Resolve the class name owned by a VMT pointer, trying the known offsets."""
        for k in (44, 56, 52, 60, 48, 64, 68, 40):
            ptr = self.dword_at_va(vmt_va - k)
            if not ptr:
                continue
            nm = self.shortstring_at_va(ptr)
            if nm and CLASS_NAME_RE.match(nm):
                return nm.decode('latin1'), k
        return None, None

    # ---------- published method table ----------
    def _parse_published(self, mt_va):
        o = self.off(mt_va)
        if o is None:
            return []
        count = self.word_at_off(o)
        if not count or count > 400:
            return []
        out = []
        p = o + 2
        for _ in range(count):
            if p + 7 > len(self.data):
                break
            size = self.word_at_off(p)
            if size is None or size < 7 or size > 140:
                break
            addr = struct.unpack_from('<I', self.data, p + 2)[0]
            nlen = self.data[p + 6]
            if size != nlen + 7:
                break
            if nlen == 0 or nlen > 128 or p + 7 + nlen > len(self.data):
                break
            name = bytes(self.data[p + 7:p + 7 + nlen])
            if not METHOD_NAME_RE.match(name):
                break
            if not (self.text_va <= addr < self.text_end):
                break
            out.append((addr, name.decode('latin1')))
            p += size
        return out

    # ---------- dynamic method table ----------
    def _parse_dynamic(self, dt_va):
        o = self.off(dt_va)
        if o is None:
            return []
        addrs = []
        p = o
        while p + 4 <= len(self.data):
            v = struct.unpack_from('<I', self.data, p)[0]
            if v == 0:
                p += 4
                break
            if not (self.text_va <= v < self.text_end):
                return []
            addrs.append(v)
            p += 4
            if len(addrs) > 256:
                return []
        if not addrs:
            return []
        out = []
        for a in addrs:
            n = self.data[p]
            if n == 0 or n > 128 or p + 1 + n > len(self.data):
                break
            name = bytes(self.data[p + 1:p + 1 + n])
            if not METHOD_NAME_RE.match(name):
                break
            out.append((a, name.decode('latin1')))
            p += 1 + n
        return out

    # ---------- fallback scan ----------
    def _scan_raw_entries(self):
        out = []
        n = len(self.data)
        i = 0
        while i < n - 8:
            size = self.data[i] | (self.data[i + 1] << 8)
            if 8 <= size <= 130 and size == (self.data[i + 6] + 7):
                addr = struct.unpack_from('<I', self.data, i + 2)[0]
                nlen = self.data[i + 6]
                name = bytes(self.data[i + 7:i + 7 + nlen])
                if (METHOD_NAME_RE.match(name)
                        and self.text_va <= addr < self.text_end):
                    out.append((addr, name.decode('latin1')))
                i += 2
                continue
            i += 1
        return out


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("pe")
    ap.add_argument("--json")
    a = ap.parse_args()
    r = DelphiRtti(a.pe)
    addr2name, classes = r.resolve()
    if a.json:
        json.dump({"addr2name": {"0x%08x" % k: v for k, v in addr2name.items()},
                   "classes": classes}, open(a.json, "w"), indent=1)
        print("wrote %s : %d names, %d classes" % (a.json, len(addr2name), len(classes)))
    else:
        for a_, n in sorted(addr2name.items()):
            print("0x%08x %s" % (a_, n))
        print("--- classes: %d" % len(classes))
        for c in sorted(classes, key=lambda x: -len(x["methods"]))[:100]:
            print("  %-36s parent=%-28s methods=%d" % (c["class"], c["parent"], len(c["methods"])))


if __name__ == "__main__":
    main()
