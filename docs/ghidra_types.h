/*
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
