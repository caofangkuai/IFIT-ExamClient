#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Batch-decompile the core binaries into pseudo-C.

Drives the native Ghidra decompiler (SLEIGH / Decompiler) in headless mode over
the core dll/exe files and exports the pseudo-C code of every function.

Usage:
    python3 tools/decompile_all.py [--workers N] [--only SUBSTR] [--list]
"""
import argparse
import os
import shutil
import subprocess
import sys
import threading
import time
from pathlib import Path

GHIDRA = Path(os.environ.get("GHIDRA_HOME", "/opt/ghidra_12.2_PUBLIC"))
HEADLESS = GHIDRA / "support" / "analyzeHeadless"
SCRIPTS = Path(__file__).resolve().parent / "ghidra_scripts"
ROOT = Path(__file__).resolve().parent.parent

# (id, source file, product line, description)
TARGETS = [
    # ---------- A. ExamClient (desktop exam client) ----------
    ("examclient/ExamClient.exe",            "ex3/bin/ExamClient.exe",          "ExamClient", "Main exam client program (Delphi)"),
    ("examclient/ExamClient_60.exe",         "ex3/bin/ExamClient_60.exe",       "ExamClient", "Exam client, 60-question edition (Delphi)"),
    ("examclient/ExamClient_GD.exe",         "ex3/bin/ExamClient_GD.exe",       "ExamClient", "Exam client, Guangdong edition (Delphi)"),
    ("examclient/ExamClient_SZ.exe",         "ex3/bin/ExamClient_SZ.exe",       "ExamClient", "Exam client, Shenzhen edition (Delphi)"),
    ("examclient/ExamClientAgentMK.exe",     "ex3/bin/ExamClientAgentMK.exe",   "ExamClient", "Exam client monitoring agent"),
    ("examclient/UTKernel.dll",              "ex3/kernel/UTKernel.dll",         "ExamClient", "UT kernel / dongle licensing library"),
    ("examclient/FileEncrypt.dll",           "ex3/bin/FileEncrypt.dll",         "ExamClient", "File encryption library (UPK/OEE container RC4 crypto)"),
    ("examclient/OpenSslCryptoAlgorithm.dll","ex3/bin/OpenSslCryptoAlgorithm.dll","ExamClient","OpenSSL crypto algorithm wrapper"),
    ("examclient/sndUtil.dll",               "ex3/bin/sndUtil.dll",             "ExamClient", "Recording / audio processing library"),
    ("examclient/AQC.dll",                   "ex3/bin/AQC.dll",                 "ExamClient", "Audio quality capture library"),
    ("examclient/PCInfo.dll",                "ex3/bin/PCInfo.dll",              "ExamClient", "Machine information collection library"),
    ("examclient/HidDll.dll",                "ex3/bin/HidDll.dll",              "ExamClient", "Hardware crypto card / CID reader"),
    ("examclient/libubr.dll",                "ex3/bin/libubr.dll",              "ExamClient", "CEF browser wrapper library"),
    ("examclient/wow_helper.exe",            "ex3/bin/wow_helper.exe",          "ExamClient", "Privilege escalation helper (x64)"),
    ("examclient/dummy_cmd.exe",             "ex3/bin/dummy_cmd.exe",           "ExamClient", "Placeholder command line program"),

    # ---------- B. UTSP4.0 (exam server / set-top box) ----------
    ("utsp/USTP_LAUNCH.exe",                 "ex2/Bin/USTP_LAUNCH.exe",         "UTSP", "Server launcher"),
    ("utsp/AUC.exe",                         "ex2/Bin/Upgrade/AUC.exe",         "UTSP", "Automatic update client"),
    ("utsp/UpdateProduct.exe",               "ex2/Bin/Upgrade/UpdateProduct.exe","UTSP","Product update program"),
    ("utsp/shell.exe",                       "ex2/Shell/shell.exe",             "UTSP", "CEF shell main program"),
    ("utsp/bugreport.exe",                   "ex2/Shell/bugreport/bugreport.exe","UTSP", "Issue feedback reporting program"),
    ("utsp/SysInfo.dll",                     "ex2/Shell/SysInfo.dll",           "UTSP", "System information library"),
    ("utsp/dummy_cmd.exe",                   "ex2/Shell/dummy_cmd.exe",         "UTSP", "Placeholder command line program"),
    ("utsp/wow_helper.exe",                  "ex2/Shell/wow_helper.exe",        "UTSP", "Privilege escalation helper (x64)"),
    ("utsp/plugin-bugreport.pln",            "ex2/Shell/plugins/bugreport/bugreport.pln","UTSP","Shell plugin - issue reporting"),
    ("utsp/plugin-filehelper.pln",           "ex2/Shell/plugins/filehelper/filehelper.pln","UTSP","Shell plugin - file helper"),
    ("utsp/plugin-httphelper.pln",           "ex2/Shell/plugins/httphelper/httphelper.pln","UTSP","Shell plugin - HTTP helper"),
    ("utsp/plugin-keyboardHook.pln",         "ex2/Shell/plugins/keyboardHook/keyboardHook.pln","UTSP","Shell plugin - keyboard hook"),
    ("utsp/plugin-sevenzip.pln",             "ex2/Shell/plugins/sevenzip/sevenzip.pln","UTSP","Shell plugin - archive extraction"),
    ("utsp/plugin-shellhelper.pln",          "ex2/Shell/plugins/shellhelper/shellhelper.pln","UTSP","Shell plugin - shell helper"),
    ("utsp/plugin-soundhelper.pln",          "ex2/Shell/plugins/soundhelper/soundhelper.pln","UTSP","Shell plugin - sound helper"),
    ("utsp/plugin-window_control.pln",       "ex2/Shell/plugins/window_control/window_control.pln","UTSP","Shell plugin - window control"),
    ("utsp/UTKernel.dll",                    "ex2/Tools/Kernel/UTKernel.dll",   "UTSP", "UT kernel / dongle licensing library"),
    ("utsp/UTKernel.exe",                    "ex2/Tools/Kernel/UTKernel.exe",   "UTSP", "UT kernel tool"),
    ("utsp/act_auth_java.dll",               "ex2/Tools/Kernel/act_auth_java.dll","UTSP","Activation/licensing library (Java interop)"),
    ("utsp/sndconverter.dll",                "ex2/Tools/Kernel/sndconverter.dll","UTSP", "Audio format conversion library"),
    ("utsp/ut-cache.exe",                    "ex2/Tools/Redis/ut-cache.exe",    "UTSP", "Cache service (Redis wrapper)"),
    ("utsp/ftpSvr.exe",                      "ex2/Tools/Deploy/ftpSvr.exe",     "UTSP", "FTP file distribution service"),
]

# General-purpose dependencies and vendor function libraries, excluded on request
EXCLUDED = [
    ("ex3/bin/pdf.dll",                 "third-party PDF renderer (bundled PDFium)"),
    ("ex3/bin/ifly_face.dll",           "iFlytek face recognition SDK"),
    ("ex3/bin/IFRFace.dll",             "face recognition wrapper (vendor library)"),
    ("ex3/bin/w_lstm_32.dll",           "iFlytek LSTM acoustic model library"),
    ("ex3/bin/w_mvad_32.dll",           "iFlytek VAD silence detection library"),
    ("ex3/bin/EhDriverApi.dll",         "Sentinel dongle driver API"),
    ("ex2/Shell/Termb.dll",             "ID card reader SDK (vendor)"),
    ("ex2/Shell/WltRS.dll",             "ID card reader image capture library (vendor)"),
    ("ex2/Shell/libcef.dll",            "Chromium Embedded Framework"),
    ("ex3/bin/libcef.dll",              "Chromium Embedded Framework"),
    ("ex3/bin/opencv_*.dll",            "OpenCV"),
    ("ex3/bin/avcodec/avformat/avutil", "FFmpeg"),
    ("ex3/bin/ffmpegsumo.dll",          "FFmpeg"),
    ("ex3/bin/icudt.dll",               "ICU character set"),
    ("ex3/bin/libeay32.dll",            "OpenSSL"),
    ("ex3/bin/libcurl.dll",             "libcurl"),
    ("ex3/bin/sqlite3.dll",             "SQLite"),
    ("ex3/bin/msvcr100/msvcp100.dll",   "VC++ runtime"),
    ("ex3/bin/7z.dll, 7za.exe",         "7-Zip"),
    ("ex3/bin/AutoHotkey32.exe",        "AutoHotkey"),
    ("ex3/bin/d3dcompiler*/d3dx9*.dll", "DirectX"),
    ("ex3/bin/libEGL/libGLESv2.dll",    "ANGLE"),
    ("ex2/Tools/Jre/**",                "Java runtime"),
    ("ex2/Tools/Redis/redis-*",         "upstream Redis tooling"),
]

_lock = threading.RLock()
_done = [0]


def log(msg):
    with _lock:
        print(msg, flush=True)


def decompile(entry, outroot, maxmem, slot=0):
    tid, rel, product, desc = entry
    src = ROOT / "extract_src" / rel
    if not src.exists():
        src = ROOT / rel
    if not src.exists():
        return tid, "MISSING", 0.0
    out = outroot / product / Path(tid).name
    if (out / "src_all.c").exists():
        return tid, "SKIP", 0.0
    out.mkdir(parents=True, exist_ok=True)
    proj = Path("/workspace/ghidra_proj/work%d" % slot)
    if proj.exists():
        shutil.rmtree(proj, ignore_errors=True)
    proj.mkdir(parents=True, exist_ok=True)
    env = dict(os.environ)
    env["GHIDRA_HEADLESS_MAXMEM"] = maxmem
    cmd = [str(HEADLESS), str(proj), "P", "-import", str(src), "-overwrite",
           "-scriptPath", str(SCRIPTS), "-postScript", "DecompileAll.java",
           str(out), "0", "split", "-deleteProject"]
    t0 = time.time()
    try:
        p = subprocess.run(cmd, env=env, capture_output=True, text=True, timeout=7200)
        ok = "DECOMPILE_DONE" in p.stdout
        if not ok:
            tail = "\n".join([l for l in p.stdout.splitlines() if "ERROR" in l or "error:" in l][:6])
            return tid, "FAIL: " + tail.replace("\n", " | ")[:400], time.time() - t0
        return tid, "OK", time.time() - t0
    except subprocess.TimeoutExpired:
        return tid, "TIMEOUT", time.time() - t0
    finally:
        shutil.rmtree(proj, ignore_errors=True)


def worker(tasks, outroot, maxmem, results, slot=0):
    for e in tasks:
        r = decompile(e, outroot, maxmem, slot)
        results.append(r)
        with _lock:
            _done[0] += 1
            n = _done[0]
        log("[%2d/%2d] %-42s %-10s %6.1fs" % (n, len(TARGETS), r[0], r[1].split(":")[0], r[2]))


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--workers", type=int, default=2)
    ap.add_argument("--only", default=None)
    ap.add_argument("--list", action="store_true")
    ap.add_argument("--out", default=str(ROOT / "build" / "decompiled"))
    ap.add_argument("--maxmem", default="1200M")
    a = ap.parse_args()

    targets = TARGETS
    if a.only:
        targets = [t for t in targets if a.only.lower() in t[0].lower() or a.only.lower() in t[1].lower()]
    if a.list:
        for t in targets:
            print("%-44s %-52s %s" % (t[0], t[1], t[3]))
        return 0

    outroot = Path(a.out)
    outroot.mkdir(parents=True, exist_ok=True)
    shards = [targets[i::a.workers] for i in range(a.workers)]
    results = []
    threads = [threading.Thread(target=worker, args=(s, outroot, a.maxmem, results, i)) for i, s in enumerate(shards)]
    t0 = time.time()
    for t in threads:
        t.start()
    for t in threads:
        t.join()
    log("=== done in %.1fs ===" % (time.time() - t0))
    for r in sorted(results):
        log("  %-44s %s" % (r[0], r[1]))
    return 0


if __name__ == "__main__":
    sys.exit(main())
