# IFIT-ExamClient - Decompiled Pseudo-C Project

This project was generated from the `latest.7z` distribution by **decryption +
native Ghidra decompilation**. It exists for static analysis of the IFIT
listening-and-speaking exam system, both its desktop client and its server.

> This is **decompiler output**. It is meant for reading and analysis only.
> It is not compilable source code and contains no build system.

## 1. At a glance

| Item | Value |
|---|---|
| Original archive | `latest.7z` (366 MiB) |
| Installers | `USTP4.0_UTBase_Setup_4.2.0.1227.exe` (NSIS), `ExamClient_Setup_4.2.0.1227.exe` |
| Native decompiler | Ghidra 12.2 Decompiler (headless, SLEIGH) |
| Binaries decompiled | 37 |
| Functions decompiled | 173753 |
| Pseudo-C size | 163.7 MB |
| Java decompilation | `com/iflytek/utp` - **260 classes** (CFR 0.152), Unicode escapes restored |
| Decrypted containers | **all 5 `.upk`/`.oee` containers** + `1000.zip` (7z password `dssxbwjls6b6s6h`) |

## 2. Layout

```
IFIT-ExamClient/
|-- src/                        source tree
|   |-- ExamClient/             desktop client product line (Delphi/PE -> pseudo-C)
|   |-- UTSP/                   server / set-top box product line (Delphi/PE -> pseudo-C)
|   `-- java/                   com/iflytek/utp decompiled Java (CFR)
|-- assets/                     decrypted exam / web / script resources
|   |-- MockReport/               <- MockReport.upk
|   |-- MockExam/                 <- MockExam.upk
|   |-- MockExamQTI/              <- MockExamQTI.upk
|   |-- MockExamQTI2/             <- MockExamQTI2.upk
|   |-- oee/<uuid>/               <- *.oee (QTI exam content)
|   `-- ExamData1000/             <- raw 1000.zip contents (db3 / images)
|-- docs/                       algorithm notes, type conventions, per-module indexes
|-- tools/                      decryptor / decompilation pipeline scripts
`-- PROJECT.json                machine-readable manifest
```

Every binary module has the same layout:

```
src/<product-line>/<module>/
|-- <module>.c               all functions of the module as pseudo-C (single file)
|-- functions.txt            function index: address / bytes / name / prototype
|-- strings.txt              string constant table
|-- imports.txt              imported symbols
|-- exports.txt              exported symbols
`-- metadata.txt             architecture, memory layout, statistics
```

Each function in the pseudo-C is preceded by a comment block, so a function can
be located directly by its address:

```c
/* FUN_10003020 @ 10003020 (573 bytes) */
void __fastcall FUN_10003020(char *param_1)
...
```

## 3. Module inventory

### IFIT-ExamClient (desktop client)

| Module | Architecture | Functions | Pseudo-C size | Notes |
|---|---|---|---|---|
| `AQC.dll` | x86 | 2113 | 8.1 MB | |
| `ExamClient.exe` | x86 | 7237 | 6.5 MB | |
| `ExamClientAgentMK.exe` | x86 | 8962 | 3.7 MB | |
| `ExamClient_60.exe` | x86 | 7004 | 6.3 MB | |
| `ExamClient_GD.exe` | x86 | 7240 | 6.5 MB | |
| `ExamClient_SZ.exe` | x86 | 7179 | 6.5 MB | |
| `FileEncrypt.dll` | x86 | 913 | 1.0 MB | |
| `HidDll.dll` | x86 | 564 | 0.5 MB | |
| `OpenSslCryptoAlgorithm.dll` | x86 | 236 | 0.3 MB | |
| `PCInfo.dll` | x86 | 2143 | 1.8 MB | |
| `UTKernel.dll` | x86 | 6636 | 5.4 MB | |
| `dummy_cmd.exe` | x86 | 18 | 0.0 MB | |
| `libubr.dll` | x86 | 2772 | 2.1 MB | |
| `sndUtil.dll` | x86 | 4505 | 5.0 MB | |
| `wow_helper.exe` | x86 | 216 | 0.2 MB | |

### IFIT-ExamClient (server / set-top box)

| Module | Architecture | Functions | Pseudo-C size | Notes |
|---|---|---|---|---|
| `AUC.exe` | x86 | 17971 | 17.6 MB | |
| `SysInfo.dll` | x86 | 1129 | 1.0 MB | |
| `USTP_LAUNCH.exe` | x86 | 52 | 0.0 MB | |
| `UTKernel.dll` | x86 | 6680 | 5.4 MB | |
| `UTKernel.exe` | x86 | 5757 | 4.3 MB | |
| `UpdateProduct.exe` | x86 | 13141 | 13.3 MB | |
| `act_auth_java.dll` | x86 | 5158 | 5.9 MB | |
| `bugreport.exe` | x86 | 13775 | 12.5 MB | |
| `dummy_cmd.exe` | x86 | 18 | 0.0 MB | |
| `ftpSvr.exe` | x86 | 3291 | 2.8 MB | |
| `plugin-bugreport.pln` | x86 | 1572 | 1.3 MB | |
| `plugin-filehelper.pln` | x86 | 3364 | 3.1 MB | |
| `plugin-httphelper.pln` | x86 | 5309 | 5.9 MB | |
| `plugin-keyboardHook.pln` | x86 | 1470 | 1.3 MB | |
| `plugin-sevenzip.pln` | x86 | 3221 | 2.2 MB | |
| `plugin-shellhelper.pln` | x86 | 12627 | 10.8 MB | |
| `plugin-soundhelper.pln` | x86 | 6981 | 7.7 MB | |
| `plugin-window_control.pln` | x86 | 2237 | 2.3 MB | |
| `shell.exe` | x86 | 6874 | 5.8 MB | |
| `sndconverter.dll` | x86 | 1418 | 1.7 MB | |
| `ut-cache.exe` | x86 | 3754 | 4.6 MB | |
| `wow_helper.exe` | x86 | 216 | 0.2 MB | |

## 4. Encrypted containers and how they were broken

`*.upk` / `*.oee` are container-level encrypted archives. The format, the key
derivation and the complete container inventory are documented in
`docs/ALGORITHM.md`; the decryptor is `tools/decrypt_all.py`.

`ExamData/1000.zip` is a **header-encrypted 7z archive** (`-mhe=on`, so even the
file names are encrypted) with the password **`dssxbwjls6b6s6h`**. The password
is hardcoded in the Delphi client (`ExamClient.exe!FUN_00601654`) and is also the
factory default for the Java configuration keys `${examInfo.password}` and
`${oec.password}`.

Once the 7z layer is removed, every container that the server generates at
composition time becomes available:

| # | Container | Entries | State |
|---|---|---|---|
| 1 | `ExamData/Template/Papers/Modules/MockReport.upk` | 15 | **decrypted** -> `assets/MockReport/` |
| 2 | `1000.zip` -> `Papers/Modules/MockExam.upk` | 168 | **decrypted** -> `assets/MockExam/` |
| 3 | `1000.zip` -> `Papers/Modules/MockExamQTI2.upk` | 79 | **decrypted** -> `assets/MockExamQTI2/` |
| 4 | `1000.zip` -> `Papers/Modules/MockExamQTI.upk` | 79 | **decrypted** -> `assets/MockExamQTI/` |
| 5 | `1000.zip` -> `Papers/tmp_oee/<uuid>.oee` | 22 | **decrypted** -> `assets/oee/<uuid>/` |

The `.oee` payload holds complete exam content: a QTI 2.1 `assessmentTest.xml`,
three response sets (`LSRA` / `RTSA` / `RVRA`), item images and audio prompts
(`*.wov`).

### 4.1 Container format summary

```
container header, 0x68 bytes
  0x00  magic          C4 D3 E2 F1
  0x04  version        01 00 01 00
  0x08  timestamp      8 bytes
  0x10  64 ASCII hex chars = 8 groups g[0..7]
  0x50  fixed padding  "1234567890ABCDEF"

entry table:  name\0 | 0x40c byte index (tail: size u32, payload offset u32) | payload

key derivation (FileEncrypt.dll)
  F(x)    = x ^ 0xAA67B mod 0x11229D      (x == 0 -> 0)
  pair_i  = F(g[2i]) * 1000000 + F(g[2i+1])   (32-bit wraparound)
  key     = "%08X%08X%08X%08X" % pair_0..3      (32 ASCII bytes)

payload encryption = plain RC4; every entry of a container shares one key
```

> In `tools/decrypt_all.py`, `F(x)` is implemented as the modular power
> `pow(x, 0xAA67B, 0x11229D)`, matching the `^` (power) notation used by the
> original code. The output has been verified to reproduce valid HTML / CSS / JS
> (see `assets/MockReport/`) and matches the decompiled `FileEncrypt.dll` code
> instruction by instruction.

## 5. Delphi symbol recovery

`ExamClient*.exe` are Embarcadero Delphi programs (Ghidra reports the
`borlanddelphi` language). Delphi binaries do not keep a full symbol table,
but the RTTI still holds **class names** and **published method names**.
`tools/delphi_rtti.py` parses the VMT, the published method table and the
dynamic method table to recover them:

| Module | Methods recovered | Classes recovered |
|---|---|---|
| `ExamClient.exe` | 93 | 13 |
| `ExamClient_60.exe` | 88 | 13 |
| `ExamClient_GD.exe` | 91 | 13 |
| `ExamClient_SZ.exe` | 90 | 13 |

## 6. Java decompilation (`com/iflytek/utp`)

The server jar `utp_server-6.0.0.jar` contains **333 classes** under
`com/iflytek/utp/**`. They were decompiled with **CFR 0.152** into **260**
**`.java` files** (anonymous inner classes are folded into their outer class by
CFR), keeping the original package layout:

```
src/java/com/iflytek/utp/
|-- commons/          annotation aop common config enums exception handler util
|   `-- util/kernel/  UTKernelLibrary (JNA binding) / KernelUtil / dongle API
|-- config/           Spring configuration
|-- controller/       REST endpoints (manager / simulation)
|-- dao/              SQLite persistence layer (dto / impl / pojo / vo)
|-- listener/  runner/  task/
`-- service/          business logic (base / impl / socketIo)
```

Key classes:

| Class | Purpose |
|---|---|
| `commons/util/kernel/KernelUtil` | JNA binding to `UTKernel.dll`: `decryptBlob` / `encryptFiles` / `compress` / `unCompress` / dongle password |
| `commons/util/kernel/UTKernelLibrary` | JNA interface definition (`F1`..`F13`) |
| `service/ResourcesImporter` | imports exam/task packages, entry point for `.upk` / `.oee` generation |
| `controller/manager/ExamClientController` | endpoint serving the desktop client |
| `dao/impl/ExamInfoDaoImpl` | SQLite access for exam metadata |

> `KernelUtil.compress` exposes the 7z command line directly:
> `a -t7z -mx=0 -mmt=4 -mhe=on -r "<dest>" -p<password> "<src>" -y`

### 6.1 Restored Unicode characters

CFR emits every non-ASCII character as a Java escape (`\u4e2d\u6587`), which
makes the sources unreadable. `tools/restore_unicode.py` rewrites those escapes
back into the characters they stand for, so the string literals read as the
original text:

```java
// before
LOGGER.info("\u68c0\u6d4b\u5230\u5f53\u524d\u63d2\u5165\u52a0\u5bc6\u9501");

// after
LOGGER.info("检测到当前插入加密锁");
```

The rewriting is escape aware: an escaped backslash is never mistaken for the
start of an escape, so `C:\\Users\\...` keeps its backslashes while the
Chinese characters next to it are restored. Control characters and lone
surrogates are left as escapes because materialising them would corrupt the
file. The same treatment is applied to the Ghidra output, where it only
touches genuine escape sequences and leaves literal data such as
`"\\u003C"` untouched.

## 7. Excluded binaries (third-party / vendor libraries)

As requested, the following general-purpose and vendor function libraries were
**not** decompiled:

| File | Reason |
|---|---|
| `ex3/bin/pdf.dll` | third-party PDF renderer (bundled PDFium) |
| `ex3/bin/ifly_face.dll` | iFlytek face recognition SDK |
| `ex3/bin/IFRFace.dll` | face recognition wrapper (vendor library) |
| `ex3/bin/w_lstm_32.dll` | iFlytek LSTM acoustic model library |
| `ex3/bin/w_mvad_32.dll` | iFlytek VAD silence detection library |
| `ex3/bin/EhDriverApi.dll` | Sentinel dongle driver API |
| `ex2/Shell/Termb.dll` | ID card reader SDK (vendor) |
| `ex2/Shell/WltRS.dll` | ID card reader image capture library (vendor) |
| `ex2/Shell/libcef.dll` | Chromium Embedded Framework |
| `ex3/bin/libcef.dll` | Chromium Embedded Framework |
| `ex3/bin/opencv_*.dll` | OpenCV |
| `ex3/bin/avcodec/avformat/avutil` | FFmpeg |
| `ex3/bin/ffmpegsumo.dll` | FFmpeg |
| `ex3/bin/icudt.dll` | ICU character set |
| `ex3/bin/libeay32.dll` | OpenSSL |
| `ex3/bin/libcurl.dll` | libcurl |
| `ex3/bin/sqlite3.dll` | SQLite |
| `ex3/bin/msvcr100/msvcp100.dll` | VC++ runtime |
| `ex3/bin/7z.dll, 7za.exe` | 7-Zip |
| `ex3/bin/AutoHotkey32.exe` | AutoHotkey |
| `ex3/bin/d3dcompiler*/d3dx9*.dll` | DirectX |
| `ex3/bin/libEGL/libGLESv2.dll` | ANGLE |
| `ex2/Tools/Jre/**` | Java runtime |
| `ex2/Tools/Redis/redis-*` | upstream Redis tooling |

## 8. How to use

```bash
# browse src/**/<module>.c and src/java/** in any editor or IDE

# re-run the full pipeline
python3 tools/decrypt_all.py -o decrypted <container.upk|.oee>   # 1. decrypt containers
python3 tools/decompile_all.py --workers 2                     # 2. decompile binaries
python3 tools/build_project.py                                 # 3. assemble the project

# restore \uXXXX escapes on their own (build_project.py already does this)
python3 tools/restore_unicode.py -r src/java
```

Locate a function by address:

```bash
grep -n 'FUN_10003020' src/ExamClient/FileEncrypt.dll/FileEncrypt.dll.c
```

## 9. Disclaimer

This project is **decompiled pseudo-code**, produced for security research and
technical analysis:

- the PE part preserves original addresses, register semantics and Ghidra type
  names (`undefined4` / `code` / `FUN_xxxxxxxx`);
- the Java part is generated by CFR and preserves the original package names
  and member signatures;
- no type inference was performed, so the result is **not equivalent to
  compilable source code**;
- all third-party general-purpose dependencies (CEF / OpenCV / FFmpeg / SQLite /
  OpenSSL / VC Runtime / JRE, ...) are excluded from the decompiled scope.
