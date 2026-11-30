# UPK/OEE Container Format and Decryption Algorithm (cross-verified against the binaries)

This document describes the format, the key derivation and the decryption
algorithm of the `*.upk` / `*.oee` containers. Every step was checked against the
decompiled output of `ExamClient/bin/FileEncrypt.dll`, which confirms that
`tools/decrypt_all.py` matches the behaviour of the shipped software.

---

## 0. Container inventory (all of them decrypted)

### 0.1 `.upk` / `.oee` encrypted containers

Searching every file extracted from both installers byte by byte for the magic
`C4 D3 E2 F1` (covering PE images, SQLite databases, plugins, jars and zips)
yields **1** `.upk`. Three more `.upk` files and one `.oee` file live inside
`ExamData/1000.zip` and become visible once that archive is decrypted.

| # | Container | Origin | Entries | State |
|---|---|---|---|---|
| 1 | `ExamData/Template/Papers/Modules/MockReport.upk` | shipped in the installer | 15 | **decrypted** -> `assets/MockReport/` |
| 2 | `ExamData/1000.zip` -> `Papers/Modules/MockExam.upk` | inside the paper package | 168 | **decrypted** -> `assets/MockExam/` |
| 3 | `ExamData/1000.zip` -> `Papers/Modules/MockExamQTI2.upk` | inside the paper package | 79 | **decrypted** -> `assets/MockExamQTI2/` |
| 4 | `ExamData/1000.zip` -> `Papers/Modules/MockExamQTI.upk` | inside the paper package | 79 | **decrypted** -> `assets/MockExamQTI/` |
| 5 | `ExamData/1000.zip` -> `Papers/tmp_oee/<uuid>.oee` | inside the paper package | 22 | **decrypted** -> `assets/oee/<uuid>/` |

> The "generated at runtime" containers **are** present in the installer: the
> server packs them into `ExamData/1000.zip`, a header-encrypted 7z archive
> (`-mhe=on`, so even the file names are encrypted). Removing the 7z layer
> exposes every `.upk` / `.oee`, which `tools/decrypt_all.py` then decrypts.

The `.oee` payload holds complete exam content: a QTI 2.1 `assessmentTest.xml`,
three response sets (`LSRA` / `RTSA` / `RVRA`), item images and audio prompts
(`*.wov`).

### 0.2 `ExamData/1000.zip` - header-encrypted 7z archive

| Item | Value |
|---|---|
| Format | 7z, `LZMA2:23` + `7zAES`, `Solid`, **header encrypted** (`-mhe=on`) |
| Password | **`dssxbwjls6b6s6h`** |
| Contents | `Papers/Modules/*.upk`, `Papers/tmp_oee/*.oee`, `Papers/Resource.db3`, `Task.db3`, `Photos/default.jpg` |

**Where the password comes from** (three independent evidence chains):

1. **Hardcoded in the Delphi client** - `ExamClient.exe!FUN_00601654`:

   ```c
   FUN_00407b8c(&local_18, &DAT_0060175c);            /* 7z path */
   if (param_5 == '\0') {
     FUN_00407b8c(&local_1c, L" -t7z -mx5 -ms=off -mhe=on");
   } else {
     if (param_4 == 0) {
       FUN_00407b8c(&local_20, L"dssxbwjls6b6s6h");    /* <- default password */
     } else {
       FUN_00407b8c(&local_20, param_4);                /* dongle password overrides */
     }
     FUN_00408100(&local_1c, 3);
   }
   ```

   The same constant also appears in `FUN_00600448` / `FUN_00600794` /
   `FUN_00602df0`, and `ExamClient_60.exe` / `ExamClient_GD.exe` /
   `ExamClient_SZ.exe` embed it as well.

2. **Factory default in the Java server** - `utp_server-6.0.0.jar`:

   ```java
   @Value(value="${examInfo.password:dssxbwjls6b6s6h}")   // ExamInfoDaoImpl
   @Value(value="${oec.password:dssxbwjls6b6s6h}")       // ExamClientController / ResourcesImporter
   return "dssxbwjls6b6s6h";                              // ExamineeInfoImpl:391
   ```

   In other words this is the **shipped default** of the Spring configuration
   keys `examInfo.password` / `oec.password`, and it can be overridden through
   `application.yml`.

3. **Verified in practice** - `7z l -pdssxbwjls6b6s6h ExamData/1000.zip` lists
   the 7 files directly.

There is also a `task.password` default of `9290c9fe-3059-4651-a831-ae031801d523`
(`ResourcesImporter.java:37`).

The command line the server uses to build the 7z archive (`KernelUtil.compress`,
the JNA binding to `UTKernel.dll`):

```java
String cmd = "a -t" + type + " -mx=0 -mmt=4 -mhe=on -r \"" + destFile + "\" -p" + password + " \"" + sourcePath + "\" -y";
String cmd = "x -p" + password + " \"" + sourceFile + "\" -o\"" + destPath + "\" -y";
```

---

## 1. Physical layout of a container

```
+--------------------------------------------------+
| 0x00  magic        C4 D3 E2 F1                   |  container header, 0x68 bytes
| 0x04  version      01 00 01 00                   |
| 0x08  timestamp    8 bytes (time_t)              |
| 0x10  hex[64]     64 ASCII hex characters        |  -> key material g[0..7]
| 0x50  padding      "1234567890ABCDEF" and friends |
+--------------------------------------------------+
| entry 1 index (0x40c bytes)                       |
| entry 1 payload                                   |
| entry 2 index (0x40c bytes)                       |
| entry 2 payload                                   |
| ...                                               |
+--------------------------------------------------+
```

### Entry index (0x40c bytes)

```
offset 0x000  name       NUL terminated ASCII file name (max 0x100)
offset 0x404  size       u32   payload length
offset 0x408  offset     u32   absolute offset of the payload inside the file
```

---

## 2. Key derivation

The 64 hex characters at header offset `0x10..0x50` are parsed into eight 32-bit
groups `g[0..7]`, which are paired up into four pairs:

```
F(x)   = x ^ 0xAA67B mod 0x11229D      (the result is 0 when x == 0)
pair_i = F(g[2i]) * 1000000 + F(g[2i+1])   (32-bit wraparound)
key    = "%08X%08X%08X%08X" % pair_0..3   -> 32 ASCII bytes
```

> The `^` in the comments denotes a **modular power** (x raised to the power
> 0xAA67B, modulo 0x11229D). The script implements it as
> `pow(x, 0xAA67B, 0x11229D)`.

### Cross-reference with the binary (`src/ExamClient/FileEncrypt.dll/`)

| Algorithm step | Decompiled function | Location |
|---|---|---|
| Read the 8 hex groups | `FUN_10003020` | `src/FUN_10003020.c` |
| `F(x)` = modular power | `FUN_10002eb0` | `src/FUN_10002eb0.c` |
| Assemble the 32 byte key | `__snprintf(buf, 0x21, "%08X%08X%08X%08X", ...)` | `src/FUN_10003020.c:54` |

Decompiled excerpt of `FUN_10003020`:

```c
_strncpy_s(buf+0xec, 9, param_1 + 0x00, 8);  FID_conflict__sscanf(buf+0xec, "%x", &g0);
_strncpy_s(buf+0xec, 9, param_1 + 0x08, 0);   FID_conflict__sscanf(buf+0xec, "%x", &g1);
...
FUN_10002eb0(&pair0, g0, g1);
FUN_10002eb0(&pair1, g2, g3);
FUN_10002eb0(&pair2, g4, g5);
FUN_10002eb0(&pair3, g6, g7);
__snprintf(unaff_EDI, 0x21, "%08X%08X%08X%08X", pair0, pair1, pair2, pair3);
```

Decompiled excerpt of `FUN_10002eb0` (modular power plus combination):

```c
if (param_2 != 0) {                       /* only computed when x != 0, else 0 */
  FUN_10001f90(&base,  param_2);
  FUN_10001f90(&modulus, 0x11229d);
  FUN_10001f90(&exponent, 0xaa67b);
  FUN_10002840(&exponent, &modulus);      /* pow */
  iVar1 = FUN_10002d20(...);              /* result */
}
...
*param_1 = iVar1 * 1000000 + iVar2;
```

---

## 3. Payload encryption = plain RC4

Every entry of a container **shares the same 32 byte key**, and each payload is
run through RC4 independently.

### Cross-reference with the binary

| Algorithm step | Decompiled function | Location |
|---|---|---|
| RC4 KSA (S-box setup) | `FUN_1000d4b0` | `src/FUN_1000d4b0.c` |
| RC4 PRGA (xor stream) | `FUN_1000d5b0` | `src/FUN_1000d5b0.c` |
| Container traversal | `FUN_10003350` | `src/FUN_10003350.c` |
| Single entry decryption | `FUN_10003880` | `src/FUN_10003880.c` |

Decompiled KSA excerpt (four times unrolled, equivalent to the standard 256
iteration loop):

```c
do { param_1[uVar4 + 2] = uVar4; uVar4++; } while (uVar4 < 0x100);   /* S[i] = i */
...
uVar4 = key[i % keylen] + S[i] + j & 0xff;                            /* j = j + S[i] + key[i%len] */
swap(S[i], S[j]);
```

Decompiled PRGA excerpt:

```c
uVar5 = (i + 1) & 0xff;
uVar7 = S[uVar5];
uVar3 = (j + uVar7) & 0xff;
uVar4 = S[uVar3];
S[uVar5] = uVar4;  S[uVar3] = uVar7;
*out = (byte)S[(uVar4 + uVar7 & 0xff) + 2] ^ *in;
```

Decompiled container traversal `FUN_10003350`:

```c
_fseek(f, 0, SEEK_SET);
_fread_s(hdr, 0x68, 0x68, 1, f);            /* read the 0x68 byte header */
FUN_10003020((char *)(state + 6));          /* derive the 32 byte key from the header hex */
do {
  _fread_s(index, 0x40c, 0x40c, 1, f);     /* read a 0x40c byte entry index */
  _fseek(f, index[0x101], SEEK_SET);        /* jump to the absolute payload offset */
  ...
} while (!feof(f));
```

---

## 4. Practical run

```
$ python3 tools/decrypt_all.py -o decrypted \
      ex2/ExamData/Template/Papers/Modules/MockReport.upk
[+] MockReport.upk  key=822594E4710E4AEF91815E58CFE5D522  entries=15
```

The decrypted payloads are valid web resources:

- `examineelogin.html` - a valid XHTML document
- `style/comm.css`, `style/style_exam.css` - valid CSS
- `scripts/common/jquery-1.9.1.min.js` - starts with `/*! jQuery v1.9.1 ... */`
- `scripts/common/comm.js` - full business logic, with Chinese comments in the
  original product

---

## 5. Full container scan

Across the 252 PE files and all resources extracted from the installers, only
**one** file uses this container format directly:

```
ex2/ExamData/Template/Papers/Modules/MockReport.upk
```

The scan works by searching every extracted file for the magic `C4 D3 E2 F1` (see
the scan logic in `tools/`). The remaining containers are reachable through the
encrypted 7z layer described in section 0.2, so the decryptor covers every
encrypted container that ships with the product.
