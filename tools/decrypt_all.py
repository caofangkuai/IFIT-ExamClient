#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Static decryptor for *.upk / *.oee containers (final version).

Container header, 0x68 bytes:
  0x00  magic C4D3E2F1
  0x04  version 01 00 01 00
  0x08  time    8B
  0x10  64 ASCII hex chars = 8 groups of 8 hex digits (g[0..7])
  0x50  fixed padding such as "1234567890ABCDEF"
Entry: name\\0 | 0x40c byte index (tail: size u32, payload offset u32) | payload
Payload encryption = plain RC4; every entry of a container shares one key.

Key derivation (FileEncrypt.dll!0x10003020 + !0x10002eb0):
  F(x) = x ^ 0xAA67B mod 0x11229D        (x == 0 -> 0)
  pair_i = F(g[2i]) * 1000000 + F(g[2i+1])   (32-bit wraparound)
  key    = "%08X%08X%08X%08X" % pair_0..3    (32 ASCII bytes, used as the RC4 key)

Usage:
    decrypt_all.py [-o OUTDIR] [FILE_OR_DIR ...]
    decrypt_all.py -o out --scan ROOT_DIR     # recursively hunt containers by magic
"""
import os
import sys
import struct
import zlib
import glob

MAGIC = b'\xc4\xd3\xe2\xf1'
HDR = 0x68
DEFAULT_ROOTS = ['/workspace/ex1', '/workspace/ex2', '/workspace/ex3', '/workspace/extract']


# ---------------- key derivation ----------------
def _F(x):
    return pow(x, 0xAA67B, 0x11229D) if x > 0 else 0


def key_of(container):
    hx = container[0x10:0x50].decode('latin1')
    g = [int(hx[8 * i:8 * i + 8], 16) for i in range(8)]
    out = [((_F(g[2 * i]) * 1000000 + _F(g[2 * i + 1])) & 0xffffffff)
           for i in range(4)]
    return ''.join('%08X' % v for v in out).encode('latin1')


# ---------------- RC4 ----------------
def rc4(key, n):
    S = list(range(256))
    j = 0
    kl = len(key)
    for i in range(256):
        j = (j + S[i] + key[i % kl]) & 0xff
        S[i], S[j] = S[j], S[i]
    out = bytearray(n)
    i = j = 0
    for t in range(n):
        i = (i + 1) & 0xff
        j = (j + S[i]) & 0xff
        S[i], S[j] = S[j], S[i]
        out[t] = S[(S[i] + S[j]) & 0xff]
    return bytes(out)


# ---------------- container parsing ----------------
def parse(path):
    d = open(path, 'rb').read()
    n = len(d)
    if d[:4] != MAGIC:
        raise ValueError('bad magic')
    pos = HDR
    entries = []
    while pos < n - 8:
        z = d.find(b'\x00', pos, pos + 512)
        if z < 0:
            break
        name = d[pos:z]
        if not name or any(c < 32 or c > 126 for c in name):
            break
        ne = z + 1
        p = ne
        ok = False
        sz = 0
        while p < n - 8 and p < ne + 0x2000:
            if struct.unpack_from('<I', d, p - 4)[0] == p:
                sz = struct.unpack_from('<I', d, p - 8)[0]
                if 0 <= sz <= n and p + sz <= n:
                    ok = True
                    break
            p += 1
        if not ok:
            break
        entries.append((name.decode('latin1'), p, sz))
        pos = p + sz
    return d, entries


def decrypt(path, outdir):
    data, entries = parse(path)
    key = key_of(data[:HDR])
    ks = rc4(key, max([s for _, _, s in entries], default=0)) if entries else b''
    stem = os.path.splitext(os.path.basename(path))[0]
    dest = os.path.join(outdir, stem)
    os.makedirs(dest, exist_ok=True)
    n_ok = 0
    for name, off, sz in entries:
        pt = bytes(data[off + i] ^ ks[i] for i in range(sz))
        out = os.path.join(dest, name.replace('\\', '/'))
        os.makedirs(os.path.dirname(out) or dest, exist_ok=True)
        with open(out, 'wb') as f:
            f.write(pt)
        n_ok += 1
    return len(entries), key.decode('latin1')


# ---------------- PNG validation ----------------
def png_ok(b):
    if not b.startswith(b'\x89PNG\r\n\x1a\n'):
        return False
    off = 8
    try:
        while off + 12 <= len(b):
            ln = struct.unpack('>I', b[off:off + 4])[0]
            typ = b[off + 4:off + 8]
            data = b[off + 8:off + 8 + ln]
            crc = struct.unpack('>I', b[off + 8 + ln:off + 12 + ln])[0]
            if crc != (zlib.crc32(typ + data) & 0xffffffff):
                return False
            off += 12 + ln
            if typ == b'IEND':
                return True
    except Exception:
        return False
    return False


# ---------------- magic scan ----------------
def scan(root):
    """Recursively walk a directory and return every file starting with the magic"""
    hits = []
    for dp, dn, fn in os.walk(root):
        for f in fn:
            p = os.path.join(dp, f)
            try:
                with open(p, 'rb') as fh:
                    if fh.read(4) == MAGIC:
                        hits.append(p)
            except Exception:
                pass
    return hits


def collect(inputs, do_scan):
    files = []
    for a in inputs:
        if os.path.isdir(a):
            files += scan(a)
        elif os.path.isfile(a):
            files.append(a)
        else:
            files += glob.glob(a)
    if not files:
        for r in DEFAULT_ROOTS:
            if os.path.isdir(r):
                files += scan(r)
        files += glob.glob('/workspace/extract/**/*.upk', recursive=True)
        files += glob.glob('/workspace/extract/**/*.oee', recursive=True)
    seen, out = set(), []
    for f in files:
        if f not in seen:
            seen.add(f)
            out.append(f)
    return out


def main(argv):
    outdir = '/workspace/decrypted'
    inputs = []
    do_scan = False
    i = 0
    while i < len(argv):
        a = argv[i]
        if a == '-o':
            i += 1
            outdir = argv[i]
        elif a in ('-r', '--scan'):
            do_scan = True
        elif a in ('-h', '--help'):
            print(__doc__)
            return 0
        else:
            inputs.append(a)
        i += 1

    os.makedirs(outdir, exist_ok=True)
    files = collect(inputs, do_scan)
    if not files:
        print('[!] no container found (magic %s)' % MAGIC.hex())
        return 1

    total = 0
    for f in files:
        try:
            cnt, key = decrypt(f, outdir)
            total += cnt
            print('[+] %s  key=%s  entries=%d' % (f, key, cnt))
        except Exception as e:
            print('[!] %s: %s' % (f, e))
    print('[=] %d container(s), %d file(s) decrypted -> %s' % (len(files), total, outdir))
    return 0


if __name__ == '__main__':
    sys.exit(main(sys.argv[1:]))
