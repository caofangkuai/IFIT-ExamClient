#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Restore Unicode-escaped characters in decompiler output.

Decompilers frequently emit non-ASCII characters as Java/C style escapes
(`\\u4e2d\\u6587`) instead of the real characters, which makes the output
hard to read. This tool rewrites those escapes back into the characters they
represent.

The rewriting is escape-aware: an escaped backslash (`\\\\`) is never treated as
the start of an escape, so a literal backslash followed by `u` and four hex
digits survives untouched. Everything else in the file is left byte for byte
identical.

Only the escape sequences are rewritten. Text that is *already* Unicode stays
as it is, and files that use escapes in a meaningful way (for example the
minified jQuery file, whose `\\uFEFF` / `\\u0300` sequences are part of a
regular expression) are left alone by default because they are not decompiler
artifacts.

Usage:
    restore_unicode.py [-r] [-i PATTERN ...] PATH [PATH ...]
    restore_unicode.py -r src/java
"""
import argparse
import os
import re
import sys

# Matches either an escaped backslash (consumed as a unit) or a \\uXXXX escape.
ESCAPE = re.compile(r'\\\\|\\u([0-9a-fA-F]{4})')

# Characters that must never be materialised: they would corrupt the file.
UNSAFE = {0x00, 0x0a, 0x0d}


def decode_text(text):
    """Replace \\uXXXX escapes with the characters they represent."""
    def repl(m):
        if m.group(1) is None:
            return m.group(0)          # escaped backslash: keep as is
        cp = int(m.group(1), 16)
        if cp in UNSAFE:
            return m.group(0)          # control character: keep the escape
        if 0xd800 <= cp <= 0xdfff:
            return m.group(0)          # lone surrogate: not encodable as UTF-8
        try:
            return chr(cp)
        except ValueError:
            return m.group(0)
    return ESCAPE.sub(repl, text)


def count_escapes(text):
    return len(ESCAPE.findall(text))


def process_file(path, write=True):
    try:
        raw = open(path, "rb").read()
    except OSError:
        return 0
    try:
        text = raw.decode("utf-8")
    except UnicodeDecodeError:
        return 0
    n = sum(1 for m in ESCAPE.finditer(text) if m.group(1) is not None)
    if not n:
        return 0
    new = decode_text(text)
    if write and new != text:
        with open(path, "w", encoding="utf-8", newline="") as f:
            f.write(new)
    return n


def walk(paths, write=True):
    total = 0
    for p in paths:
        if os.path.isfile(p):
            total += process_file(p, write)
        elif os.path.isdir(p):
            for dp, dn, fn in os.walk(p):
                for f in fn:
                    total += process_file(os.path.join(dp, f), write)
    return total


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("paths", nargs="+")
    ap.add_argument("-r", "--report", action="store_true",
                    help="only report how many escapes would be restored")
    ap.add_argument("-i", "--include", action="append", default=None,
                    help="file suffix to process (repeatable, default: .java .c .txt)")
    a = ap.parse_args()
    if a.include is None:
        a.include = [".java", ".c", ".txt"]
    paths = []
    for p in a.paths:
        if os.path.isdir(p):
            for dp, dn, fn in os.walk(p):
                for f in fn:
                    if f.endswith(tuple(a.include)):
                        paths.append(os.path.join(dp, f))
        elif p.endswith(tuple(a.include)):
            paths.append(p)
    n = walk(paths, write=not a.report)
    print("restored %d escape(s) in %d file(s)%s"
          % (n, len(paths), " (report only)" if a.report else ""))
    return 0


if __name__ == "__main__":
    sys.exit(main())
