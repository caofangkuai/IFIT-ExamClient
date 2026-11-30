#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Assemble the decompiled output into a complete, browsable pseudo-C project.

Input:
    build/decompiled/<product>/<binary>/{src/*.c, src_all.c, functions.txt, ...}
    build/javasrc/                       (CFR-decompiled Java sources)
    decrypted/                           (decrypted container payloads)
Output:
    IFIT-ExamClient/
      src/<product>/<binary>/...         pseudo-C sources, one .c per binary
      src/java/com/iflytek/utp/...       decompiled Java sources
      assets/                            decrypted resources
      docs/                              per-module function indexes, algorithm notes
      PROJECT.json                       machine-readable manifest
"""
import json
import os
import re
import shutil
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
DEC = ROOT / "build" / "decompiled"
DECRYPTED = ROOT / "decrypted"
JAVASRC = ROOT / "build" / "javasrc"
OUT = ROOT / "IFIT-ExamClient"

PRODUCT_LABEL = {
    "ExamClient": "IFIT-ExamClient (desktop client)",
    "UTSP": "IFIT-ExamClient (server / set-top box)",
}

PROJECT_NAME = "IFIT-ExamClient"

GHIDRA_TYPES_H = """/*
 * ghidra_types.h -- Generic pseudo-type definitions used by the Ghidra decompiler.
 *
 * These are the customary type names emitted by the Ghidra Decompiler (SLEIGH)
 * and are used pervasively throughout the pseudo-C code in this project.
 */
#ifndef GHIDRA_TYPES_H
#define GHIDIDRA_TYPES_H

#include <stdint.h>
#include <stddef.h>

typedef uint8_t  undefined;
typedef uint8_t  undefined1;
typedef uint16_t undefined2;
typedef uint32_t undefined3;   /* legacy alias */
typedef uint32_t undefined4;
typedef uint64_t undefined8;

typedef int8_t   byte;
typedef int16_t  word;
typedef int32_t  dword;
typedef int64_t  qword;

typedef uint8_t  uint8_t_;
typedef uint16_t uint16_t_;
typedef uint32_t uint32_t_;
typedef uint64_t uint64_t_;

typedef uint8_t  uchar;
typedef uint16_t ushort;
typedef uint32_t uint;
typedef uint64_t ulong;

typedef int32_t  int;
typedef uint32_t uint32;
typedef int64_t  int64;
typedef uint64_t uint64;

/* Ghidra uses 'code' for raw bytes inside an executable section */
typedef uint8_t  code;

/* Ghidra uses 'undefined *' for an unresolved pointer */
typedef void    undefined_ptr;

#define UNDEF(x)  ((undefined)(x))

#endif /* GHIDRA_TYPES_H */
"""


def parse_functions(path):
    """Parse functions.txt -> list of dicts."""
    out = []
    if not path.exists():
        return out
    for line in path.read_text(encoding="utf-8", errors="replace").splitlines():
        if not line or line.startswith("#"):
            continue
        parts = line.split("\t")
        if len(parts) < 4:
            continue
        out.append({
            "addr": parts[0].strip(),
            "size": parts[1].strip(),
            "name": parts[2].strip(),
            "proto": parts[3].strip(),
            "file": parts[4].strip() if len(parts) > 4 else "",
        })
    return out


def read_meta(path):
    meta = {}
    if not path.exists():
        return meta
    for line in path.read_text(encoding="utf-8", errors="replace").splitlines():
        if ":" in line:
            k, v = line.split(":", 1)
            meta[k.strip()] = v.strip()
    return meta


def collect():
    modules = []
    if not DEC.exists():
        return modules
    for prod in sorted(p for p in DEC.iterdir() if p.is_dir()):
        for mod in sorted(p for p in prod.iterdir() if p.is_dir()):
            if not (mod / "src_all.c").exists():
                continue
            meta = read_meta(mod / "metadata.txt")
            funcs = parse_functions(mod / "functions.txt")
            srcs = sorted((mod / "src").glob("*.c")) if (mod / "src").exists() else []
            modules.append({
                "product": prod.name,
                "product_label": PRODUCT_LABEL.get(prod.name, prod.name),
                "name": mod.name,
                "dir": mod,
                "meta": meta,
                "functions": funcs,
                "src_count": len(srcs),
                "size": (mod / "src_all.c").stat().st_size,
            })
    return modules


def apply_delphi_names(modules):
    """Replace FUN_xxxxxxxx placeholders with names recovered from Delphi RTTI."""
    sys.path.insert(0, str(ROOT / "tools"))
    try:
        from delphi_rtti import DelphiRtti
    except Exception as e:
        print("  ! skipping Delphi name application:", e)
        return {}
    applied = {}
    src_map = {
        "ExamClient.exe": "ex3/bin/ExamClient.exe",
        "ExamClient_60.exe": "ex3/bin/ExamClient_60.exe",
        "ExamClient_GD.exe": "ex3/bin/ExamClient_GD.exe",
        "ExamClient_SZ.exe": "ex3/bin/ExamClient_SZ.exe",
    }
    for mod in modules:
        rel = src_map.get(mod["name"])
        if not rel:
            continue
        pe = ROOT / rel
        if not pe.exists():
            continue
        try:
            a2n, classes = DelphiRtti(str(pe)).resolve()
        except Exception as e:
            print("  ! RTTI parsing failed", mod["name"], e)
            continue
        if not a2n:
            continue
        by_low = {}
        for addr, nm in a2n.items():
            by_low["FUN_%08x" % addr] = nm
        renamed = 0
        for f in (mod["dir"] / "src").glob("*.c"):
            txt = f.read_text(encoding="utf-8", errors="replace")
            new = re.sub(r'\bFUN_([0-9a-fA-F]{8})\b',
                         lambda m: by_low.get("FUN_%s" % m.group(1).lower(), m.group(0)), txt)
            if new != txt:
                renamed += 1
                f.write_text(new, encoding="utf-8")
        merged = mod["dir"] / "src_all.c"
        if merged.exists():
            txt = merged.read_text(encoding="utf-8", errors="replace")
            new = re.sub(r'\bFUN_([0-9a-fA-F]{8})\b',
                         lambda m: by_low.get("FUN_%s" % m.group(1).lower(), m.group(0)), txt)
            merged.write_text(new, encoding="utf-8")
        ft = mod["dir"] / "functions.txt"
        if ft.exists():
            lines = []
            for line in ft.read_text(encoding="utf-8", errors="replace").splitlines():
                parts = line.split("\t")
                for i, p in enumerate(parts):
                    if "FUN_" not in p:
                        continue
                    p = re.sub(r'FUN_([0-9a-fA-F]{8})',
                               lambda m: by_low.get("FUN_" + m.group(1).lower(), m.group(0)), p)
                    parts[i] = p
                lines.append("\t".join(parts))
            ft.write_text("\n".join(lines) + "\n", encoding="utf-8")
        applied[mod["name"]] = {"names": len(a2n), "classes": len(classes),
                                "files_renamed": renamed}
        print("  + Delphi names: %-22s %d methods / %d classes"
              % (mod["name"], len(a2n), len(classes)))
    return applied


def write_module_docs(modules, docs_dir):
    docs_dir.mkdir(parents=True, exist_ok=True)
    for mod in modules:
        name = mod["name"].replace(".exe", "").replace(".dll", "").replace(".pln", "")
        md = []
        md.append("# %s\n" % mod["name"])
        md.append("- Product line: %s" % mod["product_label"])
        md.append("- Architecture: %s" % mod["meta"].get("language", "?"))
        md.append("- Total functions: %d (successfully decompiled: %s)" % (
            len(mod["functions"]), mod["meta"].get("functions_decompiled", "?")))
        md.append("- Pseudo-C function files: %d" % mod["src_count"])
        md.append("\n## Function index\n")
        md.append("| Address | Bytes | Name | Prototype |")
        md.append("|---|---|---|---|")
        for f in mod["functions"]:
            md.append("| `%s` | %s | `%s` | `%s` |" % (
                f["addr"], f["size"], f["name"], f["proto"]))
        (docs_dir / ("%s.md" % name)).write_text("\n".join(md), encoding="utf-8")


def write_readme(modules, applied, out, n_java=0):
    total_fn = sum(len(m["functions"]) for m in modules)
    total_bytes = sum(m["size"] for m in modules)
    by_prod = {}
    for m in modules:
        by_prod.setdefault(m["product"], []).append(m)

    L = []
    A = L.append
    A("# %s - Decompiled Pseudo-C Project" % PROJECT_NAME)
    A("")
    A("This project was generated from the `latest.7z` distribution by **decryption +")
    A("native Ghidra decompilation**. It exists for static analysis of the IFIT")
    A("listening-and-speaking exam system, both its desktop client and its server.")
    A("")
    A("> This is **decompiler output**. It is meant for reading and analysis only.")
    A("> It is not compilable source code and contains no build system.")
    A("")
    A("## 1. At a glance")
    A("")
    A("| Item | Value |")
    A("|---|---|")
    A("| Original archive | `latest.7z` (366 MiB) |")
    A("| Installers | `USTP4.0_UTBase_Setup_4.2.0.1227.exe` (NSIS), `ExamClient_Setup_4.2.0.1227.exe` |")
    A("| Native decompiler | Ghidra 12.2 Decompiler (headless, SLEIGH) |")
    A("| Binaries decompiled | %d |" % len(modules))
    A("| Functions decompiled | %d |" % total_fn)
    A("| Pseudo-C size | %.1f MB |" % (total_bytes / 1048576.0))
    A("| Java decompilation | `com/iflytek/utp` - **%d classes** (CFR 0.152), Unicode escapes restored |" % n_java)
    A("| Decrypted containers | **all 5 `.upk`/`.oee` containers** + `1000.zip` (7z password `dssxbwjls6b6s6h`) |")
    A("")
    A("## 2. Layout")
    A("")
    A("```")
    A("%s/" % PROJECT_NAME)
    A("|-- src/                        source tree")
    A("|   |-- ExamClient/             desktop client product line (Delphi/PE -> pseudo-C)")
    A("|   |-- UTSP/                   server / set-top box product line (Delphi/PE -> pseudo-C)")
    A("|   `-- java/                   com/iflytek/utp decompiled Java (CFR)")
    A("|-- assets/                     decrypted exam / web / script resources")
    A("|   |-- MockReport/               <- MockReport.upk")
    A("|   |-- MockExam/                 <- MockExam.upk")
    A("|   |-- MockExamQTI/              <- MockExamQTI.upk")
    A("|   |-- MockExamQTI2/             <- MockExamQTI2.upk")
    A("|   |-- oee/<uuid>/               <- *.oee (QTI exam content)")
    A("|   `-- ExamData1000/             <- raw 1000.zip contents (db3 / images)")
    A("|-- docs/                       algorithm notes, type conventions, per-module indexes")
    A("|-- tools/                      decryptor / decompilation pipeline scripts")
    A("`-- PROJECT.json                machine-readable manifest")
    A("```")
    A("")
    A("Every binary module has the same layout:")
    A("")
    A("```")
    A("src/<product-line>/<module>/")
    A("|-- <module>.c               all functions of the module as pseudo-C (single file)")
    A("|-- functions.txt            function index: address / bytes / name / prototype")
    A("|-- strings.txt              string constant table")
    A("|-- imports.txt              imported symbols")
    A("|-- exports.txt              exported symbols")
    A("`-- metadata.txt             architecture, memory layout, statistics")
    A("```")
    A("")
    A("Each function in the pseudo-C is preceded by a comment block, so a function can")
    A("be located directly by its address:")
    A("")
    A("```c")
    A("/* FUN_10003020 @ 10003020 (573 bytes) */")
    A("void __fastcall FUN_10003020(char *param_1)")
    A("...")
    A("```")
    A("")
    A("## 3. Module inventory")
    A("")
    for prod, ms in sorted(by_prod.items()):
        A("### %s" % PRODUCT_LABEL.get(prod, prod))
        A("")
        A("| Module | Architecture | Functions | Pseudo-C size | Notes |")
        A("|---|---|---|---|---|")
        for m in ms:
            A("| `%s` | %s | %d | %.1f MB | |" % (
                m["name"], m["meta"].get("language", "?").split(":")[0],
                len(m["functions"]), m["size"] / 1048576.0))
        A("")
    A("## 4. Encrypted containers and how they were broken")
    A("")
    A("`*.upk` / `*.oee` are container-level encrypted archives. The format, the key")
    A("derivation and the complete container inventory are documented in")
    A("`docs/ALGORITHM.md`; the decryptor is `tools/decrypt_all.py`.")
    A("")
    A("`ExamData/1000.zip` is a **header-encrypted 7z archive** (`-mhe=on`, so even the")
    A("file names are encrypted) with the password **`dssxbwjls6b6s6h`**. The password")
    A("is hardcoded in the Delphi client (`ExamClient.exe!FUN_00601654`) and is also the")
    A("factory default for the Java configuration keys `${examInfo.password}` and")
    A("`${oec.password}`.")
    A("")
    A("Once the 7z layer is removed, every container that the server generates at")
    A("composition time becomes available:")
    A("")
    A("| # | Container | Entries | State |")
    A("|---|---|---|---|")
    A("| 1 | `ExamData/Template/Papers/Modules/MockReport.upk` | 15 | **decrypted** -> `assets/MockReport/` |")
    A("| 2 | `1000.zip` -> `Papers/Modules/MockExam.upk` | 168 | **decrypted** -> `assets/MockExam/` |")
    A("| 3 | `1000.zip` -> `Papers/Modules/MockExamQTI2.upk` | 79 | **decrypted** -> `assets/MockExamQTI2/` |")
    A("| 4 | `1000.zip` -> `Papers/Modules/MockExamQTI.upk` | 79 | **decrypted** -> `assets/MockExamQTI/` |")
    A("| 5 | `1000.zip` -> `Papers/tmp_oee/<uuid>.oee` | 22 | **decrypted** -> `assets/oee/<uuid>/` |")
    A("")
    A("The `.oee` payload holds complete exam content: a QTI 2.1 `assessmentTest.xml`,")
    A("three response sets (`LSRA` / `RTSA` / `RVRA`), item images and audio prompts")
    A("(`*.wov`).")
    A("")
    A("### 4.1 Container format summary")
    A("")
    A("```")
    A("container header, 0x68 bytes")
    A("  0x00  magic          C4 D3 E2 F1")
    A("  0x04  version        01 00 01 00")
    A("  0x08  timestamp      8 bytes")
    A("  0x10  64 ASCII hex chars = 8 groups g[0..7]")
    A("  0x50  fixed padding  \"1234567890ABCDEF\"")
    A("")
    A("entry table:  name\\0 | 0x40c byte index (tail: size u32, payload offset u32) | payload")
    A("")
    A("key derivation (FileEncrypt.dll)")
    A("  F(x)    = x ^ 0xAA67B mod 0x11229D      (x == 0 -> 0)")
    A("  pair_i  = F(g[2i]) * 1000000 + F(g[2i+1])   (32-bit wraparound)")
    A("  key     = \"%08X%08X%08X%08X\" % pair_0..3      (32 ASCII bytes)")
    A("")
    A("payload encryption = plain RC4; every entry of a container shares one key")
    A("```")
    A("")
    A("> In `tools/decrypt_all.py`, `F(x)` is implemented as the modular power")
    A("> `pow(x, 0xAA67B, 0x11229D)`, matching the `^` (power) notation used by the")
    A("> original code. The output has been verified to reproduce valid HTML / CSS / JS")
    A("> (see `assets/MockReport/`) and matches the decompiled `FileEncrypt.dll` code")
    A("> instruction by instruction.")
    A("")
    if applied:
        A("## 5. Delphi symbol recovery")
        A("")
        A("`ExamClient*.exe` are Embarcadero Delphi programs (Ghidra reports the")
        A("`borlanddelphi` language). Delphi binaries do not keep a full symbol table,")
        A("but the RTTI still holds **class names** and **published method names**.")
        A("`tools/delphi_rtti.py` parses the VMT, the published method table and the")
        A("dynamic method table to recover them:")
        A("")
        A("| Module | Methods recovered | Classes recovered |")
        A("|---|---|---|")
        for k, v in applied.items():
            A("| `%s` | %d | %d |" % (k, v.get("names", 0), v.get("classes", 0)))
        A("")
    A("## 6. Java decompilation (`com/iflytek/utp`)")
    A("")
    A("The server jar `utp_server-6.0.0.jar` contains **333 classes** under")
    A("`com/iflytek/utp/**`. They were decompiled with **CFR 0.152** into **%d**" % n_java)
    A("**`.java` files** (anonymous inner classes are folded into their outer class by")
    A("CFR), keeping the original package layout:")
    A("")
    A("```")
    A("src/java/com/iflytek/utp/")
    A("|-- commons/          annotation aop common config enums exception handler util")
    A("|   `-- util/kernel/  UTKernelLibrary (JNA binding) / KernelUtil / dongle API")
    A("|-- config/           Spring configuration")
    A("|-- controller/       REST endpoints (manager / simulation)")
    A("|-- dao/              SQLite persistence layer (dto / impl / pojo / vo)")
    A("|-- listener/  runner/  task/")
    A("`-- service/          business logic (base / impl / socketIo)")
    A("```")
    A("")
    A("Key classes:")
    A("")
    A("| Class | Purpose |")
    A("|---|---|")
    A("| `commons/util/kernel/KernelUtil` | JNA binding to `UTKernel.dll`: `decryptBlob` / `encryptFiles` / `compress` / `unCompress` / dongle password |")
    A("| `commons/util/kernel/UTKernelLibrary` | JNA interface definition (`F1`..`F13`) |")
    A("| `service/ResourcesImporter` | imports exam/task packages, entry point for `.upk` / `.oee` generation |")
    A("| `controller/manager/ExamClientController` | endpoint serving the desktop client |")
    A("| `dao/impl/ExamInfoDaoImpl` | SQLite access for exam metadata |")
    A("")
    A("> `KernelUtil.compress` exposes the 7z command line directly:")
    A("> `a -t7z -mx=0 -mmt=4 -mhe=on -r \"<dest>\" -p<password> \"<src>\" -y`")
    A("")
    A("### 6.1 Restored Unicode characters")
    A("")
    A("CFR emits every non-ASCII character as a Java escape (`\\u4e2d\\u6587`), which")
    A("makes the sources unreadable. `tools/restore_unicode.py` rewrites those escapes")
    A("back into the characters they stand for, so the string literals read as the")
    A("original text:")
    A("")
    A("```java")
    A("// before")
    A("LOGGER.info(\"\\u68c0\\u6d4b\\u5230\\u5f53\\u524d\\u63d2\\u5165\\u52a0\\u5bc6\\u9501\");")
    A("")
    A("// after")
    A("LOGGER.info(\"检测到当前插入加密锁\");")
    A("```")
    A("")
    A("The rewriting is escape aware: an escaped backslash is never mistaken for the")
    A("start of an escape, so `C:\\\\Users\\\\...` keeps its backslashes while the")
    A("Chinese characters next to it are restored. Control characters and lone")
    A("surrogates are left as escapes because materialising them would corrupt the")
    A("file. The same treatment is applied to the Ghidra output, where it only")
    A("touches genuine escape sequences and leaves literal data such as")
    A("`\"\\\\u003C\"` untouched.")
    A("")
    A("## 7. Excluded binaries (third-party / vendor libraries)")
    A("")
    A("As requested, the following general-purpose and vendor function libraries were")
    A("**not** decompiled:")
    A("")
    A("| File | Reason |")
    A("|---|---|")
    try:
        sys.path.insert(0, str(ROOT / "tools"))
        from decompile_all import EXCLUDED
        for path, why in EXCLUDED:
            A("| `%s` | %s |" % (path, why))
    except Exception:
        pass
    A("")
    A("## 8. How to use")
    A("")
    A("```bash")
    A("# browse src/**/<module>.c and src/java/** in any editor or IDE")
    A("")
    A("# re-run the full pipeline")
    A("python3 tools/decrypt_all.py -o decrypted <container.upk|.oee>   # 1. decrypt containers")
    A("python3 tools/decompile_all.py --workers 2                     # 2. decompile binaries")
    A("python3 tools/build_project.py                                 # 3. assemble the project")
    A("")
    A("# restore \\uXXXX escapes on their own (build_project.py already does this)")
    A("python3 tools/restore_unicode.py -r src/java")
    A("```")
    A("")
    A("Locate a function by address:")
    A("")
    A("```bash")
    A("grep -n 'FUN_10003020' src/ExamClient/FileEncrypt.dll/FileEncrypt.dll.c")
    A("```")
    A("")
    A("## 9. Disclaimer")
    A("")
    A("This project is **decompiled pseudo-code**, produced for security research and")
    A("technical analysis:")
    A("")
    A("- the PE part preserves original addresses, register semantics and Ghidra type")
    A("  names (`undefined4` / `code` / `FUN_xxxxxxxx`);")
    A("- the Java part is generated by CFR and preserves the original package names")
    A("  and member signatures;")
    A("- no type inference was performed, so the result is **not equivalent to")
    A("  compilable source code**;")
    A("- all third-party general-purpose dependencies (CEF / OpenCV / FFmpeg / SQLite /")
    A("  OpenSSL / VC Runtime / JRE, ...) are excluded from the decompiled scope.")
    A("")
    (out / "README.md").write_text("\n".join(L), encoding="utf-8")


def main():
    print("== collecting decompiler output ==")
    modules = collect()
    if not modules:
        print("  (no decompiler output found)")
        return 1
    print("  found %d modules" % len(modules))

    print("== applying Delphi RTTI names ==")
    applied = apply_delphi_names(modules)

    print("== copying source tree ==")
    if OUT.exists():
        # preserve the git repository across rebuilds
        keep = ROOT / ".git_keep"
        if (OUT / ".git").exists():
            if keep.exists():
                shutil.rmtree(keep)
            shutil.move(str(OUT / ".git"), str(keep))
        shutil.rmtree(OUT)
        if keep.exists():
            shutil.move(str(keep), str(OUT / ".git"))
    for prod, ms in sorted({m["product"]: [x for x in modules if x["product"] == m["product"]]
                            for m in modules}.items()):
        for mod in ms:
            dst = OUT / "src" / prod / mod["name"]
            dst.mkdir(parents=True, exist_ok=True)
            merged = mod["dir"] / "src_all.c"
            if merged.exists():
                shutil.copy2(merged, dst / ("%s.c" % mod["name"]))
            for extra in ("strings.txt", "imports.txt", "exports.txt", "metadata.txt"):
                p = mod["dir"] / extra
                if p.exists():
                    shutil.copy2(p, dst / extra)
            idx = dst / "functions.txt"
            lines = ["# address\tbytes\tname\tprototype"]
            for f in mod["functions"]:
                lines.append("\t".join([f["addr"], f["size"], f["name"], f["proto"]]))
            idx.write_text("\n".join(lines) + "\n", encoding="utf-8")
    print("  src/ done (%d modules)" % len(modules))

    (OUT / "docs").mkdir(parents=True, exist_ok=True)
    (OUT / "docs" / "ghidra_types.h").write_text(GHIDRA_TYPES_H, encoding="utf-8")

    n_java = 0
    if JAVASRC.exists():
        dst = OUT / "src" / "java"
        shutil.copytree(JAVASRC, dst, dirs_exist_ok=True)
        # CFR escapes every non-ASCII character as \uXXXX; restore the real ones
        sys.path.insert(0, str(ROOT / "tools"))
        from restore_unicode import walk as _restore_unicode
        n_esc = _restore_unicode([str(dst)])
        n_java = len(list(dst.rglob("*.java")))
        print("  src/java/ done (%d .java files, %d unicode escapes restored)"
              % (n_java, n_esc))

    if DECRYPTED.exists():
        shutil.copytree(DECRYPTED, OUT / "assets", dirs_exist_ok=True)
        print("  assets/ done")

    print("== writing documentation ==")
    write_module_docs(modules, OUT / "docs")
    src_docs = ROOT / "docs_src"
    if src_docs.exists():
        for d in src_docs.glob("*.md"):
            shutil.copy2(d, OUT / "docs" / d.name)
    write_readme(modules, applied, OUT, n_java=n_java)

    shutil.copytree(ROOT / "tools", OUT / "tools", dirs_exist_ok=True,
                    ignore=shutil.ignore_patterns("__pycache__"))

    manifest = {
        "name": PROJECT_NAME,
        "generator": "Ghidra 12.2 Decompiler (headless) + CFR 0.152 (Java)",
        "source_archive": "latest.7z (4.2.0.1227 installers of %s)" % PROJECT_NAME,
        "products": sorted(set(m["product_label"] for m in modules)),
        "java": {
            "tool": "CFR 0.152",
            "source": "utp_server-6.0.0.jar :: BOOT-INF/classes/com/iflytek/utp",
            "classes": 333,
            "files": n_java,
            "output": "src/java/com/iflytek/utp",
        },
        "containers": [
            {"file": "ExamData/Template/Papers/Modules/MockReport.upk", "entries": 15,
             "output": "assets/MockReport"},
            {"file": "ExamData/1000.zip :: Papers/Modules/MockExam.upk", "entries": 168,
             "output": "assets/MockExam"},
            {"file": "ExamData/1000.zip :: Papers/Modules/MockExamQTI2.upk", "entries": 79,
             "output": "assets/MockExamQTI2"},
            {"file": "ExamData/1000.zip :: Papers/Modules/MockExamQTI.upk", "entries": 79,
             "output": "assets/MockExamQTI"},
            {"file": "ExamData/1000.zip :: Papers/tmp_oee/<uuid>.oee", "entries": 22,
             "output": "assets/oee/<uuid>"},
        ],
        "archives": [
            {"file": "ExamData/1000.zip", "format": "7z (LZMA2 + 7zAES, -mhe=on)",
             "password": "dssxbwjls6b6s6h",
             "password_sources": [
                 "ExamClient.exe!FUN_00601654 (hardcoded in the Delphi client)",
                 "utp_server jar: default of ${examInfo.password} / ${oec.password}",
             ]},
        ],
        "modules": [{
            "product": m["product"],
            "name": m["name"],
            "architecture": m["meta"].get("language", ""),
            "functions": len(m["functions"]),
            "pseudo_c_bytes": m["size"],
            "delphi_symbols": applied.get(m["name"], {}).get("names", 0),
        } for m in modules],
    }
    (OUT / "PROJECT.json").write_text(json.dumps(manifest, indent=2, ensure_ascii=False),
                                       encoding="utf-8")
    print("== done ->", OUT)
    return 0


if __name__ == "__main__":
    sys.exit(main())
