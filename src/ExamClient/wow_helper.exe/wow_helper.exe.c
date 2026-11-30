/* FUN_140001000 @ 140001000 (180 bytes) */

ulonglong FUN_140001000(longlong *param_1,longlong param_2,undefined8 param_3,longlong param_4,
                       undefined8 param_5,longlong param_6,longlong param_7,ulonglong param_8)

{
  ulonglong uVar1;
  
  if ((((param_7 == 0) || (param_8 == 0)) || (param_2 == 0)) || (param_4 == 0)) {
    uVar1 = 0xc000000d;
  }
  else {
    uVar1 = (**(code **)(*param_1 + 0x20))();
    if (param_8 < uVar1) {
      uVar1 = 0xc0000023;
    }
    else {
      if ((param_6 == 0) &&
         (uVar1 = (**(code **)(*param_1 + 0x10))(param_1,param_3,param_5,&param_6), (int)uVar1 < 0))
      {
        return uVar1;
      }
      uVar1 = (**(code **)(*param_1 + 0x18))(param_1,param_2,param_4,param_1 + 1);
      if (-1 < (int)uVar1) {
        param_1[2] = param_6;
        uVar1 = uVar1 & 0xffffffff;
      }
    }
  }
  return uVar1;
}



/* FUN_1400010d0 @ 1400010d0 (216 bytes) */

ulonglong FUN_1400010d0(longlong *param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4,
                       undefined8 param_5,undefined8 param_6,undefined8 param_7,undefined8 param_8,
                       __uint64 *param_9)

{
  char cVar1;
  uint uVar2;
  ulonglong uVar3;
  __uint64 _Var4;
  void *pvVar5;
  
  uVar3 = (**(code **)(*param_1 + 0x28))();
  if (-1 < (int)uVar3) {
    _Var4 = (**(code **)(*param_1 + 0x20))(param_1);
    pvVar5 = operator_new(_Var4);
    cVar1 = (**(code **)(*param_1 + 0x30))(param_1,(longlong)pvVar5 + 0x30);
    if (cVar1 == '\0') {
      thunk_FUN_140002d30(pvVar5);
      uVar3 = 0xc0000001;
    }
    else {
      uVar2 = (**(code **)(*param_1 + 0x38))(param_1,pvVar5,param_7);
      uVar3 = (ulonglong)uVar2;
      if (param_9 != (__uint64 *)0x0) {
        *param_9 = _Var4;
      }
      thunk_FUN_140002d30(pvVar5);
    }
  }
  return uVar3;
}



/* Unwind@1400011b0 @ 1400011b0 (24 bytes) */

void Unwind_1400011b0(undefined8 param_1,longlong param_2)

{
  FUN_1400014c0((undefined8 *)(param_2 + 0x60));
  return;
}



/* FUN_1400011e0 @ 1400011e0 (64 bytes) */

undefined4 FUN_1400011e0(undefined8 param_1,HMODULE param_2,LPCSTR param_3,undefined8 *param_4)

{
  FARPROC pFVar1;
  undefined4 uVar2;
  
  if (param_2 == (HMODULE)0x0) {
    return 0xc0000001;
  }
  pFVar1 = GetProcAddress(param_2,param_3);
  *param_4 = pFVar1;
  uVar2 = 0;
  if (pFVar1 == (FARPROC)0x0) {
    uVar2 = 0xc0000001;
  }
  return uVar2;
}



/* FUN_140001220 @ 140001220 (11 bytes) */

undefined8 FUN_140001220(void)

{
  return 0x54;
}



/* FUN_140001230 @ 140001230 (117 bytes) */

ulonglong FUN_140001230(longlong param_1,undefined8 *param_2)

{
  BOOL BVar1;
  undefined4 extraout_var;
  SIZE_T local_res8 [4];
  int local_18;
  undefined4 uStack_14;
  short local_10;
  char cStack_e;
  undefined5 uStack_d;
  
  BVar1 = ReadProcessMemory(*(HANDLE *)(param_1 + 0x20),*(LPCVOID *)(param_1 + 8),&local_18,0x10,
                            local_res8);
  if ((((BVar1 == 0) || (local_res8[0] != 0x10)) || (local_18 != -0x472e74b4)) ||
     ((local_10 != 0x50f || (cStack_e != -0x3d)))) {
    return CONCAT44(extraout_var,BVar1) & 0xffffffffffffff00;
  }
  *param_2 = CONCAT44(uStack_14,0xb8d18b4c);
  param_2[1] = CONCAT53(uStack_d,0xc3050f);
  return CONCAT71((int7)(CONCAT53(uStack_d,0xc3050f) >> 8),1);
}



/* FUN_1400012b0 @ 1400012b0 (517 bytes) */

undefined8 FUN_1400012b0(longlong param_1,LPVOID param_2,LPCVOID param_3)

{
  LPVOID lpAddress;
  HANDLE hProcess;
  bool bVar1;
  BOOL BVar2;
  HMODULE hModule;
  FARPROC pFVar3;
  int iVar4;
  DWORD local_res10 [2];
  undefined1 local_res18;
  int local_res19;
  undefined1 local_res1d;
  undefined2 local_res1e;
  SIZE_T local_res20;
  SIZE_T local_38;
  undefined4 local_30;
  int iStack_2c;
  undefined4 local_28;
  undefined4 uStack_24;
  int local_20;
  
  if (((LPCVOID)0xffffffff < param_3) || (0xffffffff < *(ulonglong *)(param_1 + 8))) {
    return 0xc0000018;
  }
  iVar4 = (int)param_3;
  local_res19 = (iVar4 - (int)*(ulonglong *)(param_1 + 8)) + 0x3b;
  local_res18 = 0xe9;
  local_res1d = 0x66;
  local_res1e = 0x9066;
  BVar2 = ReadProcessMemory(*(HANDLE *)(param_1 + 0x20),param_3,param_2,0x30,&local_res20);
  if ((BVar2 == 0) || (local_res20 != 0x30)) {
    return 0xc0000001;
  }
  *(longlong *)((longlong)param_2 + 0x18) = (longlong)param_3 + 0x30;
  *(undefined8 *)((longlong)param_2 + 0x28) = *(undefined8 *)(param_1 + 8);
  hModule = GetModuleHandleW(L"ntdll.dll");
  if ((hModule == (HMODULE)0x0) ||
     (pFVar3 = GetProcAddress(hModule,"NtSignalAndWaitForSingleObject"), pFVar3 == (FARPROC)0x0)) {
    return 0xc000007a;
  }
  *(FARPROC *)((longlong)param_2 + 0x20) = pFVar3;
  local_30 = 0xb8c03148;
  local_28 = 0x10488948;
  local_20 = (*(int *)(param_1 + 0x10) - iVar4) + -0x54;
  uStack_24 = 0xe9c88b48;
  *(ulonglong *)((longlong)param_2 + 0x40) = CONCAT44(iVar4,0xb8c03148);
  *(undefined8 *)((longlong)param_2 + 0x48) = 0xe9c88b4810488948;
  *(int *)((longlong)param_2 + 0x50) = local_20;
  iStack_2c = iVar4;
  BVar2 = WriteProcessMemory(*(HANDLE *)(param_1 + 0x20),param_3,param_2,0x54,&local_res20);
  if (BVar2 == 0) {
    return 0xc0000001;
  }
  if (local_res20 != 0x54) {
    return 0xc0000001;
  }
  lpAddress = *(LPVOID *)(param_1 + 8);
  hProcess = *(HANDLE *)(param_1 + 0x20);
  BVar2 = VirtualProtectEx(hProcess,lpAddress,8,8,local_res10);
  if (BVar2 == 0) {
    return 0xc0000001;
  }
  BVar2 = WriteProcessMemory(hProcess,lpAddress,&local_res18,8,&local_38);
  if ((BVar2 == 0) || (local_38 != 8)) {
    bVar1 = false;
  }
  else {
    bVar1 = true;
  }
  BVar2 = VirtualProtectEx(hProcess,lpAddress,8,local_res10[0],local_res10);
  if (BVar2 == 0) {
    return 0xc0000001;
  }
  if (bVar1) {
    return 0;
  }
  return 0xc0000001;
}



/* FUN_1400014c0 @ 1400014c0 (8 bytes) */

void FUN_1400014c0(undefined8 *param_1)

{
  thunk_FUN_140002d30((LPVOID)*param_1);
  return;
}



/* FUN_1400014d0 @ 1400014d0 (134 bytes) */

undefined4 FUN_1400014d0(undefined8 *param_1)

{
  undefined4 uVar1;
  undefined8 local_res8;
  
  uVar1 = (*(code *)param_1[3])(param_1[2]);
  local_res8 = 0xfffffffffd050f80;
  (*(code *)param_1[4])(*param_1,param_1[1],1,&local_res8);
  return uVar1;
}



/* FUN_140001580 @ 140001580 (57 bytes) */

undefined8 * FUN_140001580(undefined8 *param_1,uint param_2)

{
  *param_1 = std::bad_alloc::vftable;
  FUN_140001d00(param_1);
  if ((param_2 & 1) != 0) {
    thunk_FUN_140002d30(param_1);
  }
  return param_1;
}



/* FUN_1400015c0 @ 1400015c0 (11 bytes) */

void FUN_1400015c0(undefined8 *param_1)

{
  *param_1 = &PTR_FUN_14000ded0;
  return;
}



/* FUN_1400015d0 @ 1400015d0 (38 bytes) */

undefined8 * FUN_1400015d0(undefined8 *param_1,byte param_2)

{
  *param_1 = &PTR_FUN_14000ded0;
  if ((param_2 & 1) != 0) {
    thunk_FUN_140002d30(param_1);
  }
  return param_1;
}



/* FUN_140001600 @ 140001600 (365 bytes) */

/* WARNING: Removing unreachable block (ram,0x000140001714) */

undefined8 FUN_140001600(HANDLE param_1,longlong param_2)

{
  char cVar1;
  int iVar2;
  BOOL BVar3;
  HMODULE pHVar4;
  ulonglong uVar5;
  __uint64 _Var6;
  void *pvVar7;
  SIZE_T local_res20;
  undefined **local_48 [3];
  undefined8 local_30;
  HANDLE local_28;
  
  pHVar4 = GetModuleHandleW(L"ntdll.dll");
  if (pHVar4 == (HMODULE)0x0) {
    return 100;
  }
  local_48[0] = &PTR_FUN_14000df00;
  local_30 = 0;
  local_28 = param_1;
  uVar5 = FUN_140001000((longlong *)local_48,(longlong)pHVar4,0,0x14000deb8,0,param_2 + 0x54,param_2
                        ,0x1000);
  iVar2 = (int)uVar5;
  if (-1 < (int)uVar5) {
    _Var6 = (*(code *)local_48[0][4])(local_48);
    pvVar7 = operator_new(_Var6);
    cVar1 = (*(code *)local_48[0][6])(local_48,(longlong)pvVar7 + 0x30);
    if (cVar1 == '\0') {
      thunk_FUN_140002d30(pvVar7);
      return 0x65;
    }
    iVar2 = (*(code *)local_48[0][7])(local_48,pvVar7,param_2);
    thunk_FUN_140002d30(pvVar7);
  }
  if (iVar2 < 0) {
    return 0x65;
  }
  BVar3 = WriteProcessMemory(param_1,(LPVOID)(param_2 + 0x54),FUN_1400014d0,0x90,&local_res20);
  if (BVar3 == 0) {
    return 0x67;
  }
  if (local_res20 == 0x90) {
    return 0;
  }
  return 0x68;
}



/* Unwind@140001770 @ 140001770 (24 bytes) */

void Unwind_140001770(undefined8 param_1,longlong param_2)

{
  FUN_1400015c0((undefined8 *)(param_2 + 0x50));
  return;
}



/* Unwind@140001790 @ 140001790 (24 bytes) */

void Unwind_140001790(undefined8 param_1,longlong param_2)

{
  FUN_1400014c0((undefined8 *)(param_2 + 0x48));
  return;
}



/* FUN_1400017b0 @ 1400017b0 (151 bytes) */

undefined8 FUN_1400017b0(undefined8 param_1,undefined8 param_2,wint_t *param_3)

{
  DWORD dwProcessId;
  uint uVar1;
  HANDLE pvVar2;
  undefined8 uVar3;
  wint_t *local_res18 [2];
  
  if (param_3 == (wint_t *)0x0) {
    return 1;
  }
  dwProcessId = FUN_140002110(param_3,local_res18,0);
  if (dwProcessId == 0) {
    return 2;
  }
  pvVar2 = OpenProcess(0x38,0,dwProcessId);
  if (pvVar2 == (HANDLE)0x0) {
    return 3;
  }
  uVar1 = FUN_140002110(local_res18[0],(undefined8 *)0x0,0);
  if (uVar1 == 0) {
    return 4;
  }
  uVar3 = FUN_140001600(pvVar2,(ulonglong)uVar1);
  return uVar3;
}



/* FUN_140001850 @ 140001850 (33 bytes) */

undefined8 * FUN_140001850(undefined8 *param_1,longlong param_2)

{
  FUN_140001c50(param_1,param_2);
  *param_1 = std::bad_alloc::vftable;
  return param_1;
}



/* operator_new @ 140001890 (159 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */
/* Library Function - Single Match
    void * __ptr64 __cdecl operator new(unsigned __int64)
   
   Library: Visual Studio 2005 Release */

void * __cdecl operator_new(__uint64 param_1)

{
  int iVar1;
  LPVOID pvVar2;
  undefined **local_28 [4];
  
  pvVar2 = FUN_140002f70(param_1);
  while( true ) {
    if (pvVar2 != (LPVOID)0x0) {
      return pvVar2;
    }
    iVar1 = _callnewh(param_1);
    if (iVar1 == 0) break;
    pvVar2 = FUN_140002f70(param_1);
  }
  if ((DAT_1400111b8 & 1) == 0) {
    DAT_1400111b8 = DAT_1400111b8 | 1;
    std::exception::exception((exception *)&DAT_1400111a0,&PTR_s_bad_allocation_140010008,1);
    _DAT_1400111a0 = std::bad_alloc::vftable;
    FUN_140002f00(0x14000b700);
  }
  FUN_140001c50(local_28,0x1400111a0);
  local_28[0] = std::bad_alloc::vftable;
                    /* WARNING: Subroutine does not return */
  _CxxThrowException(local_28,(ThrowInfo *)&DAT_14000f0f0);
}



/* FUN_140001930 @ 140001930 (8 bytes) */

void FUN_140001930(undefined8 param_1)

{
  DAT_1400111c0 = param_1;
  return;
}



/* FID_conflict:_invoke_watson @ 140001940 (157 bytes) */

/* Library Function - Multiple Matches With Different Base Names
    void __cdecl _invoke_watson(unsigned short const * __ptr64,unsigned short const *
   __ptr64,unsigned short const * __ptr64,unsigned int,unsigned __int64)
    _invoke_watson
   
   Library: Visual Studio 2005 Release */

void __cdecl
FID_conflict__invoke_watson
          (wchar_t *param_1,wchar_t *param_2,wchar_t *param_3,uint param_4,uintptr_t param_5)

{
  BOOL BVar1;
  LONG LVar2;
  HANDLE hProcess;
  _EXCEPTION_POINTERS local_588;
  EXCEPTION_RECORD local_578;
  _CONTEXT local_4d8;
  
  RtlCaptureContext(&local_4d8);
  FUN_140003060((ulonglong *)&local_578,0,0x98);
  local_578.ExceptionCode = 0xc000000d;
  local_588.ExceptionRecord = &local_578;
  local_588.ContextRecord = &local_4d8;
  BVar1 = IsDebuggerPresent();
  SetUnhandledExceptionFilter((LPTOP_LEVEL_EXCEPTION_FILTER)0x0);
  LVar2 = UnhandledExceptionFilter(&local_588);
  if ((LVar2 == 0) && (BVar1 == 0)) {
    FUN_140003040();
  }
  hProcess = GetCurrentProcess();
  TerminateProcess(hProcess,0xc000000d);
  return;
}



/* FUN_1400019e0 @ 1400019e0 (258 bytes) */

void FUN_1400019e0(undefined8 param_1,undefined8 param_2,undefined8 param_3,undefined4 param_4,
                  undefined8 param_5)

{
  BOOL BVar1;
  LONG LVar2;
  code *pcVar3;
  HANDLE hProcess;
  _EXCEPTION_POINTERS local_588;
  EXCEPTION_RECORD local_578;
  _CONTEXT local_4d8;
  
  pcVar3 = (code *)FUN_140003310(DAT_1400111c0);
  if (pcVar3 == (code *)0x0) {
    FUN_140003040();
    RtlCaptureContext(&local_4d8);
    FUN_140003060((ulonglong *)&local_578,0,0x98);
    local_578.ExceptionCode = 0xc000000d;
    local_588.ExceptionRecord = &local_578;
    local_588.ContextRecord = &local_4d8;
    BVar1 = IsDebuggerPresent();
    SetUnhandledExceptionFilter((LPTOP_LEVEL_EXCEPTION_FILTER)0x0);
    LVar2 = UnhandledExceptionFilter(&local_588);
    if ((LVar2 == 0) && (BVar1 == 0)) {
      FUN_140003040();
    }
    hProcess = GetCurrentProcess();
    TerminateProcess(hProcess,0xc000000d);
  }
  else {
    (*pcVar3)(param_1,param_2,param_3,param_4,param_5);
  }
  return;
}



/* FUN_140001af0 @ 140001af0 (57 bytes) */

type_info * FUN_140001af0(type_info *param_1,uint param_2)

{
  *(undefined ***)param_1 = type_info::vftable;
  FID_conflict__Type_info_dtor(param_1);
  if ((param_2 & 1) != 0) {
    thunk_FUN_140002d30(param_1);
  }
  return param_1;
}



/* operator== @ 140001b30 (42 bytes) */

/* Library Function - Single Match
    public: bool __cdecl type_info::operator==(class type_info const & __ptr64)const __ptr64
   
   Library: Visual Studio 2005 Release */

bool __thiscall type_info::operator==(type_info *this,type_info *param_1)

{
  type_info tVar1;
  type_info tVar2;
  longlong lVar3;
  type_info *ptVar4;
  
  ptVar4 = param_1 + 0x11;
  lVar3 = 0x11 - (longlong)ptVar4;
  do {
    tVar1 = *ptVar4;
    tVar2 = ptVar4[(longlong)(this + lVar3)];
    if (tVar1 != tVar2) break;
    ptVar4 = ptVar4 + 1;
  } while (tVar2 != (type_info)0x0);
  return tVar1 == tVar2;
}



/* _purecall @ 140001b60 (54 bytes) */

/* Library Function - Single Match
    _purecall
   
   Libraries: Visual Studio 2005 Release, Visual Studio 2008 Release */

void _purecall(void)

{
  code *pcVar1;
  
  pcVar1 = (code *)FUN_140003310(DAT_140011520);
  if (pcVar1 != (code *)0x0) {
    (*pcVar1)();
  }
  FUN_140003aa0(0x19);
  _set_abort_behavior(0,1);
                    /* WARNING: Subroutine does not return */
  abort();
}



/* FUN_140001ba0 @ 140001ba0 (143 bytes) */

undefined8 * FUN_140001ba0(undefined8 *param_1,undefined8 *param_2)

{
  char cVar1;
  char *pcVar2;
  ulonglong uVar3;
  
  *param_1 = std::exception::vftable;
  if ((char *)*param_2 == (char *)0x0) {
    param_1[1] = 0;
    *(undefined4 *)(param_1 + 2) = 1;
    return param_1;
  }
  uVar3 = 0xffffffffffffffff;
  pcVar2 = (char *)*param_2;
  do {
    if (uVar3 == 0) break;
    uVar3 = uVar3 - 1;
    cVar1 = *pcVar2;
    pcVar2 = pcVar2 + 1;
  } while (cVar1 != '\0');
  pcVar2 = FUN_140002f70(~uVar3);
  param_1[1] = pcVar2;
  if (pcVar2 != (char *)0x0) {
    strcpy_s(pcVar2,~uVar3,(char *)*param_2);
  }
  *(undefined4 *)(param_1 + 2) = 1;
  return param_1;
}



/* exception @ 140001c30 (28 bytes) */

/* Library Function - Single Match
    public: __cdecl std::exception::exception(char const * __ptr64 const & __ptr64,int) __ptr64
   
   Library: Visual Studio 2005 Release */

exception * __thiscall std::exception::exception(exception *this,char **param_1,int param_2)

{
  char *pcVar1;
  
  *(undefined ***)this = vftable;
  pcVar1 = *param_1;
  *(undefined4 *)(this + 0x10) = 0;
  *(char **)(this + 8) = pcVar1;
  return this;
}



/* FUN_140001c50 @ 140001c50 (163 bytes) */

undefined8 * FUN_140001c50(undefined8 *param_1,longlong param_2)

{
  char cVar1;
  int iVar2;
  char *pcVar3;
  ulonglong uVar4;
  
  *param_1 = std::exception::vftable;
  iVar2 = *(int *)(param_2 + 0x10);
  *(int *)(param_1 + 2) = iVar2;
  if (iVar2 == 0) {
    param_1[1] = *(undefined8 *)(param_2 + 8);
    return param_1;
  }
  if (*(char **)(param_2 + 8) == (char *)0x0) {
    param_1[1] = 0;
    return param_1;
  }
  uVar4 = 0xffffffffffffffff;
  pcVar3 = *(char **)(param_2 + 8);
  do {
    if (uVar4 == 0) break;
    uVar4 = uVar4 - 1;
    cVar1 = *pcVar3;
    pcVar3 = pcVar3 + 1;
  } while (cVar1 != '\0');
  pcVar3 = FUN_140002f70(~uVar4);
  param_1[1] = pcVar3;
  if (pcVar3 != (char *)0x0) {
    strcpy_s(pcVar3,~uVar4,*(char **)(param_2 + 8));
  }
  return param_1;
}



/* FUN_140001d00 @ 140001d00 (34 bytes) */

void FUN_140001d00(undefined8 *param_1)

{
  *param_1 = std::exception::vftable;
  if (*(int *)(param_1 + 2) != 0) {
    FUN_140002d30((LPVOID)param_1[1]);
  }
  return;
}



/* FUN_140001d30 @ 140001d30 (19 bytes) */

char * FUN_140001d30(longlong param_1)

{
  char *pcVar1;
  
  pcVar1 = *(char **)(param_1 + 8);
  if (pcVar1 == (char *)0x0) {
    pcVar1 = "Unknown exception";
  }
  return pcVar1;
}



/* FUN_140001d50 @ 140001d50 (68 bytes) */

undefined8 * FUN_140001d50(undefined8 *param_1,uint param_2)

{
  *param_1 = std::exception::vftable;
  if (*(int *)(param_1 + 2) != 0) {
    FUN_140002d30((LPVOID)param_1[1]);
  }
  if ((param_2 & 1) != 0) {
    thunk_FUN_140002d30(param_1);
  }
  return param_1;
}



/* FUN_140001da0 @ 140001da0 (874 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

uint FUN_140001da0(longlong *param_1,wint_t *param_2,undefined8 *param_3,uint param_4,uint param_5)

{
  wint_t *pwVar1;
  int iVar2;
  uint uVar3;
  undefined4 *puVar4;
  wint_t _C;
  uint uVar5;
  wint_t *pwVar6;
  uint uVar7;
  localeinfo_struct local_48;
  DWORD *local_38;
  char local_30;
  
  local_30 = '\0';
  if (param_1 == (longlong *)0x0) {
    local_38 = FUN_140003600();
    local_48.locinfo = *(pthreadlocinfo *)(local_38 + 0x30);
    local_48.mbcinfo = *(pthreadmbcinfo *)(local_38 + 0x2e);
    if ((local_48.locinfo != (pthreadlocinfo)PTR_DAT_140010890) &&
       ((_DAT_140010718 & local_38[0x32]) == 0)) {
      local_48.locinfo = __updatetlocinfo();
    }
    if ((local_48.mbcinfo != (pthreadmbcinfo)PTR_DAT_140010610) &&
       ((_DAT_140010718 & local_38[0x32]) == 0)) {
      local_48.mbcinfo = __updatetmbcinfo();
    }
    if ((local_38[0x32] & 2) == 0) {
      local_38[0x32] = local_38[0x32] | 2;
      local_30 = '\x01';
    }
  }
  else {
    local_48.locinfo = (pthreadlocinfo)*param_1;
    local_48.mbcinfo = (pthreadmbcinfo)param_1[1];
  }
  if (param_3 != (undefined8 *)0x0) {
    *param_3 = param_2;
  }
  if ((param_2 == (wint_t *)0x0) ||
     ((param_4 != 0 && (((int)param_4 < 2 || (0x24 < (int)param_4)))))) {
    puVar4 = (undefined4 *)FUN_1400050f0();
    *puVar4 = 0x16;
    FUN_1400019e0(0,0,0,0,0);
    if (local_30 != '\0') {
      local_38[0x32] = local_38[0x32] & 0xfffffffd;
    }
    return 0;
  }
  _C = *param_2;
  uVar5 = 0;
  iVar2 = _iswctype_l(_C,8,&local_48);
  pwVar1 = param_2;
  while (pwVar6 = pwVar1 + 1, iVar2 != 0) {
    _C = *pwVar6;
    iVar2 = _iswctype_l(_C,8,&local_48);
    pwVar1 = pwVar6;
  }
  if (_C == 0x2d) {
    _C = *pwVar6;
    param_5 = param_5 | 2;
    pwVar6 = pwVar1 + 2;
  }
  else if (_C == 0x2b) {
    _C = *pwVar6;
    pwVar6 = pwVar1 + 2;
  }
  if (param_4 == 0) {
    iVar2 = FUN_140004d50(_C);
    if (iVar2 != 0) {
      param_4 = 10;
      goto LAB_140001fd3;
    }
    if ((*pwVar6 != 0x78) && (*pwVar6 != 0x58)) {
      param_4 = 8;
      goto LAB_140001fd3;
    }
    param_4 = 0x10;
  }
  else if (param_4 != 0x10) goto LAB_140001fd3;
  iVar2 = FUN_140004d50(_C);
  if ((iVar2 == 0) && ((*pwVar6 == 0x78 || (*pwVar6 == 0x58)))) {
    _C = pwVar6[1];
    pwVar6 = pwVar6 + 2;
  }
LAB_140001fd3:
  do {
    uVar3 = FUN_140004d50(_C);
    if (uVar3 == 0xffffffff) {
      if (((_C < 0x41) || (0x5a < _C)) && (0x19 < (ushort)(_C - 0x61))) {
LAB_140002039:
        pwVar6 = pwVar6 + -1;
        if ((param_5 & 8) == 0) {
          if (param_3 != (undefined8 *)0x0) {
            pwVar6 = param_2;
          }
          uVar5 = 0;
        }
        else if (((param_5 & 4) != 0) ||
                (((param_5 & 1) == 0 &&
                 ((((param_5 & 2) != 0 && (0x80000000 < uVar5)) ||
                  (((param_5 & 2) == 0 && (0x7fffffff < uVar5)))))))) {
          puVar4 = (undefined4 *)FUN_1400050f0();
          *puVar4 = 0x22;
          if ((param_5 & 1) == 0) {
            uVar5 = ((param_5 & 2) != 0) + 0x7fffffff;
          }
          else {
            uVar5 = 0xffffffff;
          }
        }
        if (param_3 != (undefined8 *)0x0) {
          *param_3 = pwVar6;
        }
        if ((param_5 & 2) != 0) {
          uVar5 = -uVar5;
        }
        if (local_30 != '\0') {
          local_38[0x32] = local_38[0x32] & 0xfffffffd;
        }
        return uVar5;
      }
      if ((ushort)(_C - 0x61) < 0x1a) {
        uVar3 = _C - 0x20;
      }
      else {
        uVar3 = (uint)_C;
      }
      uVar3 = uVar3 - 0x37;
    }
    if (param_4 <= uVar3) goto LAB_140002039;
    uVar7 = (uint)(0xffffffff / (ulonglong)param_4);
    if ((uVar5 < uVar7) || ((uVar5 == uVar7 && (uVar3 <= (uint)(0xffffffff % (ulonglong)param_4)))))
    {
      uVar5 = uVar5 * param_4 + uVar3;
      param_5 = param_5 | 8;
    }
    else {
      param_5 = param_5 | 0xc;
      if (param_3 == (undefined8 *)0x0) goto LAB_140002039;
    }
    _C = *pwVar6;
    pwVar6 = pwVar6 + 1;
  } while( true );
}



/* FUN_140002110 @ 140002110 (59 bytes) */

void FUN_140002110(wint_t *param_1,undefined8 *param_2,uint param_3)

{
  if (DAT_140011548 == 0) {
    FUN_140001da0((longlong *)&PTR_DAT_1400108a0,param_1,param_2,param_3,1);
    return;
  }
  FUN_140001da0((longlong *)0x0,param_1,param_2,param_3,1);
  return;
}



/* FUN_140002150 @ 140002150 (661 bytes) */

/* WARNING: Removing unreachable block (ram,0x0001400022b2) */
/* WARNING: Removing unreachable block (ram,0x000140002293) */
/* WARNING: Removing unreachable block (ram,0x00014000227f) */
/* WARNING: Removing unreachable block (ram,0x00014000226c) */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulonglong FUN_140002150(void)

{
  DWORD DVar1;
  DWORD DVar2;
  DWORD DVar3;
  BOOL BVar4;
  int iVar5;
  HANDLE pvVar6;
  LPOSVERSIONINFOA lpVersionInformation;
  ulonglong uVar7;
  undefined8 uVar8;
  ushort *puVar9;
  ulonglong uVar10;
  uint uVar11;
  _STARTUPINFOW local_88;
  
  GetStartupInfoW(&local_88);
  pvVar6 = GetProcessHeap();
  lpVersionInformation = HeapAlloc(pvVar6,0,0x94);
  if (lpVersionInformation == (LPOSVERSIONINFOA)0x0) {
    if (DAT_1400111d8 == 1) {
      FUN_140003ce0();
    }
    FUN_140003aa0(0x12);
    FUN_140005510(0xff);
    uVar7 = 0xff;
  }
  else {
    lpVersionInformation->dwOSVersionInfoSize = 0x94;
    BVar4 = GetVersionExA(lpVersionInformation);
    if (BVar4 == 0) {
      pvVar6 = GetProcessHeap();
      HeapFree(pvVar6,0,lpVersionInformation);
      uVar7 = 0xff;
    }
    else {
      DVar1 = lpVersionInformation->dwPlatformId;
      DVar2 = lpVersionInformation->dwMajorVersion;
      DVar3 = lpVersionInformation->dwMinorVersion;
      uVar11 = lpVersionInformation->dwBuildNumber & 0x7fff;
      pvVar6 = GetProcessHeap();
      HeapFree(pvVar6,0,lpVersionInformation);
      if (DVar1 != 2) {
        uVar11 = uVar11 | 0x8000;
      }
      _DAT_14001157c = DVar2 * 0x100 + DVar3;
      DAT_140011574 = DVar1;
      _DAT_140011578 = uVar11;
      DAT_140011580 = DVar2;
      _DAT_140011584 = DVar3;
      iVar5 = _heap_init();
      if (iVar5 == 0) {
        if (DAT_1400111d8 == 1) {
          FUN_140003ce0();
        }
        FUN_140003aa0(0x1c);
        FUN_140005510(0xff);
      }
      uVar8 = FUN_140003810();
      if ((int)uVar8 == 0) {
        if (DAT_1400111d8 == 1) {
          FUN_140003ce0();
        }
        FUN_140003aa0(0x10);
        FUN_140005510(0xff);
      }
      FUN_140006940();
      uVar8 = FUN_140006610();
      if ((int)uVar8 < 0) {
        _amsg_exit(0x1b);
      }
      DAT_140012398 = FUN_1400064f0();
      DAT_1400111d0 = FUN_1400062f0();
      uVar8 = FUN_140006080();
      if ((int)uVar8 < 0) {
        _amsg_exit(8);
      }
      uVar8 = FUN_140005d50();
      if ((int)uVar8 < 0) {
        _amsg_exit(9);
      }
      uVar8 = FUN_140005650(1);
      if ((int)uVar8 != 0) {
        _amsg_exit((int)uVar8);
      }
      puVar9 = _wwincmdln();
      uVar10 = FUN_1400017b0(&IMAGE_DOS_HEADER_140000000,0,puVar9);
      uVar7 = uVar10 & 0xffffffff;
      FUN_140005860((uint)uVar10);
      FUN_140005880();
    }
  }
  return uVar7;
}



/* FUN_140002410 @ 140002410 (28 bytes) */

void FUN_140002410(undefined8 *param_1)

{
  FUN_140005ae0(*(int *)*param_1,param_1);
  return;
}



/* entry @ 140002430 (18 bytes) */

void entry(void)

{
  FUN_140006a20();
  FUN_140002150();
  return;
}



/* _CxxThrowException @ 140002450 (202 bytes) */

/* Library Function - Single Match
    _CxxThrowException
   
   Library: Visual Studio 2005 Release */

void __stdcall _CxxThrowException(void *pExceptionObject,ThrowInfo *pThrowInfo)

{
  PVOID local_res8 [4];
  ULONG_PTR local_28;
  void *local_20;
  ThrowInfo *local_18;
  PVOID local_10;
  
  local_28 = 0x19930520;
  local_10 = (PVOID)0x0;
  local_20 = pExceptionObject;
  local_18 = pThrowInfo;
  local_res8[0] = RtlPcToFileHeader(pThrowInfo,local_res8);
  if (pThrowInfo != (ThrowInfo *)0x0) {
    if ((pThrowInfo->attributes & 8) == 0) {
      if (local_res8[0] == (PVOID)0x0) {
        local_28._0_4_ = 0x1994000;
      }
    }
    else {
      local_28 = CONCAT44(local_28._4_4_,0x1994000);
    }
  }
  local_10 = local_res8[0];
  RaiseException(0xe06d7363,1,4,&local_28);
  return;
}



/* FUN_140002520 @ 140002520 (271 bytes) */

longlong * FUN_140002520(longlong *param_1,DWORD64 *param_2,longlong param_3,longlong *param_4)

{
  int iVar1;
  int iVar2;
  PRUNTIME_FUNCTION p_Var3;
  int *piVar4;
  uint uVar5;
  ulonglong uVar6;
  longlong lVar7;
  longlong lVar8;
  uint uVar9;
  ulonglong uVar10;
  ulonglong local_res8;
  
  iVar1 = *(int *)(param_3 + 0xc);
  uVar10 = (ulonglong)iVar1;
  iVar2 = FUN_140006b70(param_3,(longlong *)param_2);
  *param_4 = *param_1;
  if (iVar1 == 0) {
    return param_4;
  }
  lVar8 = uVar10 * 0x14;
  do {
    lVar8 = lVar8 + -0x14;
    lVar7 = (longlong)*(int *)(param_3 + 0x10) + param_2[1] + lVar8;
    if ((*(int *)(lVar7 + 4) < iVar2) && (iVar2 <= *(int *)(lVar7 + 8))) {
      p_Var3 = RtlLookupFunctionEntry(*param_2,&local_res8,(PUNWIND_HISTORY_TABLE)0x0);
      uVar9 = *(uint *)(lVar7 + 0xc);
      lVar7 = (longlong)*(int *)(lVar7 + 0x10) + local_res8;
      uVar6 = 0;
      if (uVar9 != 0) {
        piVar4 = (int *)(lVar7 + 0xc);
        do {
          if ((longlong)*piVar4 == (ulonglong)p_Var3->BeginAddress) break;
          uVar5 = (int)uVar6 + 1;
          uVar6 = (ulonglong)uVar5;
          piVar4 = piVar4 + 5;
        } while (uVar5 < uVar9);
      }
      if ((uint)uVar6 < uVar9) {
        *param_4 = *(longlong *)((longlong)*(int *)(lVar7 + 0x10 + uVar6 * 0x14) + *param_1);
        return param_4;
      }
    }
    uVar9 = (int)uVar10 - 1;
    uVar10 = (ulonglong)uVar9;
    if (uVar9 == 0) {
      return param_4;
    }
  } while( true );
}



/* FUN_140002630 @ 140002630 (21 bytes) */

undefined8 FUN_140002630(void)

{
  DWORD *pDVar1;
  
  pDVar1 = FUN_140003600();
  return *(undefined8 *)(pDVar1 + 0x4a);
}



/* FUN_140002650 @ 140002650 (21 bytes) */

undefined8 FUN_140002650(void)

{
  DWORD *pDVar1;
  
  pDVar1 = FUN_140003600();
  return *(undefined8 *)(pDVar1 + 0x4c);
}



/* FUN_140002670 @ 140002670 (27 bytes) */

void FUN_140002670(undefined8 param_1)

{
  DWORD *pDVar1;
  
  pDVar1 = FUN_140003600();
  *(undefined8 *)(pDVar1 + 0x4a) = param_1;
  return;
}



/* FUN_140002690 @ 140002690 (27 bytes) */

void FUN_140002690(undefined8 param_1)

{
  DWORD *pDVar1;
  
  pDVar1 = FUN_140003600();
  *(undefined8 *)(pDVar1 + 0x4c) = param_1;
  return;
}



/* FUN_1400026b0 @ 1400026b0 (330 bytes) */

void FUN_1400026b0(longlong *param_1,DWORD64 *param_2,longlong param_3)

{
  int iVar1;
  int iVar2;
  PRUNTIME_FUNCTION p_Var3;
  DWORD *pDVar4;
  int *piVar5;
  uint uVar6;
  ulonglong uVar7;
  longlong lVar8;
  longlong lVar9;
  uint uVar10;
  ulonglong uVar11;
  longlong local_res8;
  ulonglong local_res18;
  
  iVar2 = *(int *)(param_3 + 0xc);
  uVar11 = (ulonglong)iVar2;
  iVar1 = FUN_140006b70(param_3,(longlong *)param_2);
  local_res8 = *param_1;
  if (iVar2 != 0) {
    lVar9 = uVar11 * 0x14;
    do {
      lVar9 = lVar9 + -0x14;
      lVar8 = (longlong)*(int *)(param_3 + 0x10) + param_2[1] + lVar9;
      if ((*(int *)(lVar8 + 4) < iVar1) && (iVar1 <= *(int *)(lVar8 + 8))) {
        p_Var3 = RtlLookupFunctionEntry(*param_2,&local_res18,(PUNWIND_HISTORY_TABLE)0x0);
        uVar10 = *(uint *)(lVar8 + 0xc);
        lVar8 = (longlong)*(int *)(lVar8 + 0x10) + local_res18;
        uVar7 = 0;
        if (uVar10 != 0) {
          piVar5 = (int *)(lVar8 + 0xc);
          do {
            if ((longlong)*piVar5 == (ulonglong)p_Var3->BeginAddress) break;
            uVar6 = (int)uVar7 + 1;
            uVar7 = (ulonglong)uVar6;
            piVar5 = piVar5 + 5;
          } while (uVar6 < uVar10);
        }
        if ((uint)uVar7 < uVar10) {
          local_res8 = *(longlong *)((longlong)*(int *)(lVar8 + 0x10 + uVar7 * 0x14) + *param_1);
          break;
        }
      }
      uVar10 = (int)uVar11 - 1;
      uVar11 = (ulonglong)uVar10;
    } while (uVar10 != 0);
  }
  iVar2 = FUN_140006b70(param_3,(longlong *)param_2);
  uVar11 = (ulonglong)*(int *)(param_3 + 0xc);
  if (*(int *)(param_3 + 0xc) != 0) {
    lVar9 = uVar11 * 0x14;
    do {
      lVar9 = lVar9 + -0x14;
      pDVar4 = FUN_140003600();
      lVar8 = *(longlong *)(pDVar4 + 0x4a) + (longlong)*(int *)(param_3 + 0x10);
      if ((*(int *)(lVar8 + 4 + lVar9) < iVar2) && (iVar2 <= *(int *)(lVar8 + 8 + lVar9))) {
        iVar2 = *(int *)(lVar8 + 4 + lVar9);
        goto LAB_1400027cc;
      }
      uVar10 = (int)uVar11 - 1;
      uVar11 = (ulonglong)uVar10;
    } while (uVar10 != 0);
  }
  iVar2 = -1;
LAB_1400027cc:
  FUN_140006dc0(&local_res8,(longlong *)param_2,param_3,iVar2);
  return;
}



/* FID_conflict:__CxxFrameHandler @ 140002800 (135 bytes) */

/* Library Function - Multiple Matches With Different Base Names
    __CxxFrameHandler
    __CxxFrameHandler3
   
   Libraries: Visual Studio 2008 Release, Visual Studio 2010 Release, Visual Studio 2012 Release */

void FID_conflict___CxxFrameHandler
               (int *param_1,__uint64 param_2,ULONG_PTR param_3,_xDISPATCHER_CONTEXT *param_4)

{
  DWORD *pDVar1;
  __uint64 local_res8;
  
  local_res8 = param_2;
  pDVar1 = FUN_140003600();
  *(undefined8 *)(pDVar1 + 0x4a) = *(undefined8 *)(param_4 + 8);
  pDVar1 = FUN_140003600();
  *(undefined8 *)(pDVar1 + 0x4c) = *(undefined8 *)(param_1 + 0xe);
  pDVar1 = FUN_140003600();
  FUN_1400082c0(param_1,&local_res8,param_3,param_4,
                (_s_FuncInfo *)
                ((ulonglong)**(uint **)(param_4 + 0x38) + *(longlong *)(pDVar1 + 0x4a)),0,0,0);
  return;
}



/* __SehTransFilter @ 140002890 (161 bytes) */

/* Library Function - Single Match
    int __cdecl __SehTransFilter(struct _EXCEPTION_POINTERS * __ptr64,struct EHExceptionRecord *
   __ptr64,unsigned __int64 * __ptr64,struct _CONTEXT * __ptr64,struct _xDISPATCHER_CONTEXT *
   __ptr64,struct _s_FuncInfo const * __ptr64,int * __ptr64)
   
   Libraries: Visual Studio 2008 Release, Visual Studio 2010 Release, Visual Studio 2012 Release */

int __cdecl
__SehTransFilter(_EXCEPTION_POINTERS *param_1,EHExceptionRecord *param_2,__uint64 *param_3,
                _CONTEXT *param_4,_xDISPATCHER_CONTEXT *param_5,_s_FuncInfo *param_6,int *param_7)

{
  PEXCEPTION_RECORD pEVar1;
  DWORD *pDVar2;
  
  pDVar2 = FUN_140003600();
  *(EHExceptionRecord **)(pDVar2 + 0x4e) = param_2;
  pEVar1 = param_1->ExceptionRecord;
  pDVar2 = FUN_140003600();
  *(ULONG_PTR *)(pDVar2 + 0x4c) = pEVar1->ExceptionInformation[3];
  FUN_1400082c0((int *)param_1->ExceptionRecord,param_3,(ULONG_PTR)param_4,param_5,param_6,0,0,1);
  pDVar2 = FUN_140003600();
  pDVar2[0x4e] = 0;
  pDVar2[0x4f] = 0;
  *param_7 = 1;
  return 1;
}



/* FUN_140002940 @ 140002940 (84 bytes) */

undefined8 FUN_140002940(undefined4 *param_1,undefined8 param_2,undefined8 param_3)

{
  DWORD *pDVar1;
  undefined4 *local_20;
  undefined8 local_18;
  
  local_20 = param_1;
  local_18 = param_3;
  pDVar1 = FUN_140003600();
  (**(code **)(pDVar1 + 0x38))(*param_1,&local_20);
  return 0;
}



/* _CallSETranslator$filt$0 @ 1400029a0 (68 bytes) */

/* Library Function - Single Match
    _CallSETranslator$filt$0
   
   Library: Visual Studio 2005 Release */

void _CallSETranslator_filt_0(_EXCEPTION_POINTERS *param_1,longlong param_2)

{
  __SehTransFilter(param_1,*(EHExceptionRecord **)(param_2 + 0x70),*(__uint64 **)(param_2 + 0x78),
                   *(_CONTEXT **)(param_2 + 0x80),*(_xDISPATCHER_CONTEXT **)(param_2 + 0x88),
                   *(_s_FuncInfo **)(param_2 + 0x90),(int *)(param_2 + 0x40));
  return;
}



/* FUN_1400029f0 @ 1400029f0 (311 bytes) */

longlong FUN_1400029f0(undefined8 param_1,longlong param_2,undefined8 param_3,int param_4,
                      uint *param_5,int *param_6,longlong *param_7)

{
  uint uVar1;
  int iVar2;
  int *piVar3;
  longlong lVar4;
  uint uVar5;
  longlong lVar6;
  
  uVar1 = *(uint *)(param_2 + 0xc);
  lVar4 = 0;
  iVar2 = FUN_140006b70(param_2,param_7);
  if (uVar1 == 0) {
    FUN_140008510();
  }
  *param_6 = -1;
  *param_5 = 0xffffffff;
  uVar5 = uVar1;
  if (uVar1 != 0) {
    piVar3 = (int *)((longlong)*(int *)(param_2 + 0x10) + (longlong)(int)uVar1 * 0x14 + -0xc +
                    param_7[1]);
    do {
      if ((piVar3[-1] < iVar2) && (iVar2 <= *piVar3)) break;
      piVar3 = piVar3 + -5;
      uVar5 = uVar5 - 1;
    } while (uVar5 != 0);
  }
  if (uVar5 != 0) {
    lVar4 = (longlong)*(int *)(param_2 + 0x10) + (ulonglong)(uVar5 - 1) * 0x14 + param_7[1];
  }
  uVar5 = 0;
  if (uVar1 != 0) {
    lVar6 = 0;
    do {
      piVar3 = (int *)((longlong)*(int *)(param_2 + 0x10) + param_7[1] + lVar6);
      if ((((lVar4 == 0) || ((*(int *)(lVar4 + 4) < *piVar3 && (piVar3[1] <= *(int *)(lVar4 + 8)))))
          && (*piVar3 <= param_4)) && (param_4 <= piVar3[1])) {
        if (*param_5 == 0xffffffff) {
          *param_5 = uVar5;
        }
        *param_6 = uVar5 + 1;
      }
      uVar5 = uVar5 + 1;
      lVar6 = lVar6 + 0x14;
    } while (uVar5 < uVar1);
    if (*param_5 != 0xffffffff) {
      return (longlong)*(int *)(param_2 + 0x10) + (ulonglong)*param_5 * 0x14 + param_7[1];
    }
  }
  *param_5 = 0;
  *param_6 = 0;
  return 0;
}



/* _CreateFrameInfo @ 140002b30 (67 bytes) */

/* Library Function - Single Match
    _CreateFrameInfo
   
   Libraries: Visual Studio 2005 Release, Visual Studio 2008 Release, Visual Studio 2010 Release,
   Visual Studio 2012 Release */

undefined8 * _CreateFrameInfo(undefined8 *param_1,undefined8 param_2)

{
  DWORD *pDVar1;
  undefined8 uVar2;
  
  *param_1 = param_2;
  pDVar1 = FUN_140003600();
  if (param_1 < *(undefined8 **)(pDVar1 + 0x48)) {
    pDVar1 = FUN_140003600();
    uVar2 = *(undefined8 *)(pDVar1 + 0x48);
  }
  else {
    uVar2 = 0;
  }
  param_1[1] = uVar2;
  pDVar1 = FUN_140003600();
  *(undefined8 **)(pDVar1 + 0x48) = param_1;
  return param_1;
}



/* _IsExceptionObjectToBeDestroyed @ 140002b80 (65 bytes) */

/* Library Function - Single Match
    _IsExceptionObjectToBeDestroyed
   
   Library: Visual Studio 2005 Release */

undefined8 _IsExceptionObjectToBeDestroyed(longlong param_1)

{
  longlong *plVar1;
  DWORD *pDVar2;
  
  pDVar2 = FUN_140003600();
  plVar1 = *(longlong **)(pDVar2 + 0x48);
  while( true ) {
    if (plVar1 == (longlong *)0x0) {
      return 1;
    }
    if (*plVar1 == param_1) break;
    plVar1 = (longlong *)plVar1[1];
  }
  return 0;
}



/* FUN_140002bd0 @ 140002bd0 (105 bytes) */

void FUN_140002bd0(longlong param_1)

{
  longlong lVar1;
  DWORD *pDVar2;
  
  pDVar2 = FUN_140003600();
  if (param_1 != *(longlong *)(pDVar2 + 0x48)) {
    FUN_140008510();
  }
  pDVar2 = FUN_140003600();
  lVar1 = *(longlong *)(pDVar2 + 0x48);
  while( true ) {
    if (lVar1 == 0) {
      FUN_140008510();
      return;
    }
    if (param_1 == lVar1) break;
    lVar1 = *(longlong *)(lVar1 + 8);
  }
  pDVar2 = FUN_140003600();
  *(undefined8 *)(pDVar2 + 0x48) = *(undefined8 *)(lVar1 + 8);
  return;
}



/* _UnwindNestedFrames @ 140002c40 (230 bytes) */

/* Library Function - Single Match
    _UnwindNestedFrames
   
   Library: Visual Studio 2008 Release */

void _UnwindNestedFrames(undefined8 *param_1,ULONG_PTR param_2,ULONG_PTR param_3,ULONG_PTR param_4,
                        ULONG_PTR param_5,int param_6,ULONG_PTR param_7,undefined8 *param_8,
                        byte param_9)

{
  EXCEPTION_RECORD local_578;
  _CONTEXT local_4d8;
  
  memcpy(&local_578,&DAT_14000c350,0x98);
  local_578.ExceptionInformation[2] = param_5;
  local_578.ExceptionInformation[3] = (ULONG_PTR)param_6;
  local_578.ExceptionInformation[5] = param_7;
  local_578.ExceptionInformation[7] = (ULONG_PTR)param_9;
  local_578.ExceptionInformation[0] = (ULONG_PTR)FUN_1400073e0;
  local_578.ExceptionInformation[8] = 0x19930520;
  local_578.ExceptionInformation[1] = param_4;
  local_578.ExceptionInformation[4] = param_3;
  local_578.ExceptionInformation[6] = param_2;
  RtlUnwindEx((PVOID)*param_1,(PVOID)*param_8,&local_578,(PVOID)0x0,&local_4d8,
              (PUNWIND_HISTORY_TABLE)param_8[8]);
  return;
}



/* FUN_140002d30 @ 140002d30 (69 bytes) */

void FUN_140002d30(LPVOID param_1)

{
  BOOL BVar1;
  DWORD DVar2;
  undefined4 uVar3;
  undefined4 *puVar4;
  
  if (param_1 != (LPVOID)0x0) {
    BVar1 = HeapFree(DAT_1400117f8,0,param_1);
    if (BVar1 == 0) {
      puVar4 = (undefined4 *)FUN_1400050f0();
      DVar2 = GetLastError();
      uVar3 = FUN_1400050a0(DVar2);
      *puVar4 = uVar3;
    }
  }
  return;
}



/* __onexitinit @ 140002d80 (73 bytes) */

/* Library Function - Single Match
    __onexitinit
   
   Library: Visual Studio 2005 Release */

undefined4 __onexitinit(void)

{
  undefined8 *puVar1;
  
  puVar1 = FUN_1400085d0(0x20,8);
  DAT_140012368 = FUN_140003150((INT_PTR)puVar1);
  DAT_140012370 = DAT_140012368;
  if (puVar1 == (undefined8 *)0x0) {
    return 0x18;
  }
  *puVar1 = 0;
  return 0;
}



/* FUN_140002dd0 @ 140002dd0 (259 bytes) */

INT_PTR FUN_140002dd0(INT_PTR param_1)

{
  INT_PTR *pIVar1;
  INT_PTR *pIVar2;
  ulonglong uVar3;
  LPVOID pvVar4;
  INT_PTR IVar5;
  ulonglong uVar6;
  
  FUN_140005550();
  pIVar1 = (INT_PTR *)FUN_140003310(DAT_140012370);
  pIVar2 = (INT_PTR *)FUN_140003310(DAT_140012368);
  if (pIVar1 <= pIVar2) {
    uVar6 = ((longlong)pIVar2 - (longlong)pIVar1) + 8;
    if (7 < uVar6) {
      uVar3 = FUN_1400086f0((longlong)pIVar1);
      if (uVar3 < uVar6) {
        uVar6 = 0x1000;
        if (uVar3 < 0x1000) {
          uVar6 = uVar3;
        }
        if (uVar6 + uVar3 < uVar3) {
LAB_140002e5e:
          if (uVar3 <= uVar3 + 0x20) {
            pvVar4 = FUN_140008660(pIVar1,uVar3 + 0x20);
            if (pvVar4 != (LPVOID)0x0) goto LAB_140002e75;
          }
          param_1 = 0;
          goto LAB_140002eb1;
        }
        pvVar4 = FUN_140008660(pIVar1,uVar6 + uVar3);
        if (pvVar4 == (LPVOID)0x0) goto LAB_140002e5e;
LAB_140002e75:
        pIVar2 = (INT_PTR *)((longlong)pvVar4 + ((longlong)pIVar2 - (longlong)pIVar1 >> 3) * 8);
        DAT_140012370 = FUN_140003150((INT_PTR)pvVar4);
      }
      IVar5 = FUN_140003150(param_1);
      *pIVar2 = IVar5;
      DAT_140012368 = FUN_140003150((INT_PTR)(pIVar2 + 1));
      goto LAB_140002eb1;
    }
  }
  param_1 = 0;
LAB_140002eb1:
  FUN_140005560();
  return param_1;
}



/* FUN_140002ee0 @ 140002ee0 (20 bytes) */

void FUN_140002ee0(void)

{
  FUN_140005560();
  return;
}



/* FUN_140002f00 @ 140002f00 (24 bytes) */

int FUN_140002f00(INT_PTR param_1)

{
  INT_PTR IVar1;
  
  IVar1 = FUN_140002dd0(param_1);
  return (IVar1 != 0) - 1;
}



/* FUN_140002f20 @ 140002f20 (8 bytes) */

void FUN_140002f20(undefined8 param_1)

{
  DAT_1400111e0 = param_1;
  return;
}



/* _callnewh @ 140002f30 (54 bytes) */

/* Library Function - Single Match
    _callnewh
   
   Library: Visual Studio 2005 Release */

int __cdecl _callnewh(size_t _Size)

{
  int iVar1;
  code *pcVar2;
  
  pcVar2 = (code *)FUN_140003310(DAT_1400111e0);
  if (pcVar2 != (code *)0x0) {
    iVar1 = (*pcVar2)(_Size);
    if (iVar1 != 0) {
      return 1;
    }
  }
  return 0;
}



/* FUN_140002f70 @ 140002f70 (198 bytes) */

LPVOID FUN_140002f70(size_t param_1)

{
  int iVar1;
  LPVOID pvVar2;
  undefined4 *puVar3;
  SIZE_T dwBytes;
  
  if (0xffffffffffffffe0 < param_1) {
    _callnewh(param_1);
    puVar3 = (undefined4 *)FUN_1400050f0();
    *puVar3 = 0xc;
    return (LPVOID)0x0;
  }
  dwBytes = 1;
  if (param_1 != 0) {
    dwBytes = param_1;
  }
  while( true ) {
    if (DAT_1400117f8 == (HANDLE)0x0) {
      FUN_140003ce0();
      FUN_140003aa0(0x1e);
      FUN_140005510(0xff);
    }
    pvVar2 = HeapAlloc(DAT_1400117f8,0,dwBytes);
    if (pvVar2 != (LPVOID)0x0) {
      return pvVar2;
    }
    if (DAT_140011a40 == 0) break;
    iVar1 = _callnewh(param_1);
    if (iVar1 == 0) {
LAB_140003000:
      puVar3 = (undefined4 *)FUN_1400050f0();
      *puVar3 = 0xc;
      return (LPVOID)0x0;
    }
  }
  puVar3 = (undefined4 *)FUN_1400050f0();
  *puVar3 = 0xc;
  goto LAB_140003000;
}



/* FUN_140003040 @ 140003040 (11 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_140003040(void)

{
  _DAT_140012390 = 0;
  return;
}



/* FUN_140003060 @ 140003060 (217 bytes) */

void FUN_140003060(ulonglong *param_1,ulonglong param_2,ulonglong param_3)

{
  uint uVar1;
  ulonglong *puVar2;
  ulonglong uVar3;
  ulonglong uVar4;
  
  uVar3 = param_3;
  if (7 < param_3) {
    param_2 = (param_2 & 0xff) * 0x101010101010101;
    if (0x3f < param_3) {
      uVar1 = -(int)param_1 & 7;
      if (uVar1 != 0) {
        uVar3 = param_3 - uVar1;
        *param_1 = param_2;
      }
      param_1 = (ulonglong *)((ulonglong)uVar1 + (longlong)param_1);
      param_3 = uVar3 & 0x3f;
      uVar3 = uVar3 >> 6;
      if (uVar3 != 0) {
        puVar2 = param_1;
        if (uVar3 < 0x1c00) {
          do {
            *puVar2 = param_2;
            puVar2[1] = param_2;
            puVar2[2] = param_2;
            param_1 = puVar2 + 8;
            puVar2[3] = param_2;
            puVar2[4] = param_2;
            uVar3 = uVar3 - 1;
            puVar2[5] = param_2;
            puVar2[6] = param_2;
            puVar2[7] = param_2;
            puVar2 = param_1;
          } while (uVar3 != 0);
        }
        else {
          do {
            *puVar2 = param_2;
            puVar2[1] = param_2;
            puVar2[2] = param_2;
            param_1 = puVar2 + 8;
            puVar2[3] = param_2;
            puVar2[4] = param_2;
            uVar3 = uVar3 - 1;
            puVar2[5] = param_2;
            puVar2[6] = param_2;
            puVar2[7] = param_2;
            puVar2 = param_1;
          } while (uVar3 != 0);
          LOCK();
          UNLOCK();
        }
      }
    }
    uVar3 = param_3 & 7;
    for (uVar4 = param_3 >> 3; uVar4 != 0; uVar4 = uVar4 - 1) {
      *param_1 = param_2;
      param_1 = param_1 + 1;
    }
  }
  for (; uVar3 != 0; uVar3 = uVar3 - 1) {
    *(char *)param_1 = (char)param_2;
    param_1 = (ulonglong *)((longlong)param_1 + 1);
  }
  return;
}



/* FUN_140003150 @ 140003150 (208 bytes) */

INT_PTR FUN_140003150(INT_PTR param_1)

{
  ushort uVar1;
  int iVar2;
  PVOID pvVar3;
  HMODULE hModule;
  HMODULE pHVar4;
  FARPROC pFVar5;
  INT_PTR IVar6;
  longlong lVar7;
  char *pcVar8;
  uint uVar9;
  char *pcVar10;
  char *pcVar11;
  bool bVar12;
  int local_res8 [2];
  
  if ((DAT_140010050 == 0xffffffff) || (pvVar3 = FlsGetValue(DAT_140010050), pvVar3 == (PVOID)0x0))
  {
    hModule = GetModuleHandleA("KERNEL32.DLL");
    if (hModule == (HMODULE)0x0) {
      return param_1;
    }
    uVar9 = 0;
    local_res8[0] = 0;
    FUN_140005600(local_res8);
    if (local_res8[0] < 6) {
      pHVar4 = GetModuleHandleA((LPCSTR)0x0);
      iVar2 = pHVar4[0xf].unused;
      pcVar8 = (char *)((longlong)&pHVar4[6].unused +
                       (longlong)iVar2 +
                       (ulonglong)*(ushort *)((longlong)&pHVar4[5].unused + (longlong)iVar2));
      uVar1 = *(ushort *)((longlong)&pHVar4[1].unused + (longlong)iVar2 + 2);
      bVar12 = uVar1 == 0;
      if (!bVar12) {
        do {
          lVar7 = 8;
          pcVar10 = ".mixcrt";
          pcVar11 = pcVar8;
          do {
            if (lVar7 == 0) break;
            lVar7 = lVar7 + -1;
            bVar12 = *pcVar10 == *pcVar11;
            pcVar10 = pcVar10 + 1;
            pcVar11 = pcVar11 + 1;
          } while (bVar12);
          if (bVar12) {
            return param_1;
          }
          uVar9 = uVar9 + 1;
          pcVar8 = pcVar8 + 0x28;
          bVar12 = uVar9 == uVar1;
        } while (uVar9 < uVar1);
      }
    }
    pFVar5 = GetProcAddress(hModule,"EncodePointer");
  }
  else {
    pFVar5 = *(FARPROC *)((longlong)pvVar3 + 0x2a8);
  }
  if (pFVar5 == (FARPROC)0x0) {
    return param_1;
  }
  IVar6 = (*pFVar5)(param_1);
  return IVar6;
}



/* FUN_140003220 @ 140003220 (233 bytes) */

INT_PTR FUN_140003220(void)

{
  ushort uVar1;
  int iVar2;
  PVOID pvVar3;
  HMODULE hModule;
  HMODULE pHVar4;
  FARPROC pFVar5;
  INT_PTR IVar6;
  longlong lVar7;
  uint uVar8;
  char *pcVar9;
  char *pcVar10;
  char *pcVar11;
  bool bVar12;
  int local_res8 [2];
  
  if ((DAT_140010050 == 0xffffffff) || (pvVar3 = FlsGetValue(DAT_140010050), pvVar3 == (PVOID)0x0))
  {
    hModule = GetModuleHandleA("KERNEL32.DLL");
    if (hModule == (HMODULE)0x0) {
      return 0;
    }
    local_res8[0] = 0;
    FUN_140005600(local_res8);
    if (local_res8[0] < 6) {
      pHVar4 = GetModuleHandleA((LPCSTR)0x0);
      uVar8 = 0;
      iVar2 = pHVar4[0xf].unused;
      pcVar11 = (char *)((longlong)&pHVar4[6].unused +
                        (longlong)iVar2 +
                        (ulonglong)*(ushort *)((longlong)&pHVar4[5].unused + (longlong)iVar2));
      uVar1 = *(ushort *)((longlong)&pHVar4[1].unused + (longlong)iVar2 + 2);
      bVar12 = uVar1 == 0;
      if (!bVar12) {
        do {
          lVar7 = 8;
          pcVar9 = ".mixcrt";
          pcVar10 = pcVar11;
          do {
            if (lVar7 == 0) break;
            lVar7 = lVar7 + -1;
            bVar12 = *pcVar9 == *pcVar10;
            pcVar9 = pcVar9 + 1;
            pcVar10 = pcVar10 + 1;
          } while (bVar12);
          if (bVar12) {
            return 0;
          }
          uVar8 = uVar8 + 1;
          pcVar11 = pcVar11 + 0x28;
          bVar12 = uVar8 == uVar1;
        } while (uVar8 < uVar1);
      }
    }
    pFVar5 = GetProcAddress(hModule,"EncodePointer");
  }
  else {
    pFVar5 = *(FARPROC *)((longlong)pvVar3 + 0x2a8);
  }
  if (pFVar5 == (FARPROC)0x0) {
    return 0;
  }
  IVar6 = (*pFVar5)(0);
  return IVar6;
}



/* FUN_140003310 @ 140003310 (208 bytes) */

INT_PTR FUN_140003310(INT_PTR param_1)

{
  ushort uVar1;
  int iVar2;
  PVOID pvVar3;
  HMODULE hModule;
  HMODULE pHVar4;
  FARPROC pFVar5;
  INT_PTR IVar6;
  longlong lVar7;
  char *pcVar8;
  uint uVar9;
  char *pcVar10;
  char *pcVar11;
  bool bVar12;
  int local_res8 [2];
  
  if ((DAT_140010050 == 0xffffffff) || (pvVar3 = FlsGetValue(DAT_140010050), pvVar3 == (PVOID)0x0))
  {
    hModule = GetModuleHandleA("KERNEL32.DLL");
    if (hModule == (HMODULE)0x0) {
      return param_1;
    }
    uVar9 = 0;
    local_res8[0] = 0;
    FUN_140005600(local_res8);
    if (local_res8[0] < 6) {
      pHVar4 = GetModuleHandleA((LPCSTR)0x0);
      iVar2 = pHVar4[0xf].unused;
      pcVar8 = (char *)((longlong)&pHVar4[6].unused +
                       (longlong)iVar2 +
                       (ulonglong)*(ushort *)((longlong)&pHVar4[5].unused + (longlong)iVar2));
      uVar1 = *(ushort *)((longlong)&pHVar4[1].unused + (longlong)iVar2 + 2);
      bVar12 = uVar1 == 0;
      if (!bVar12) {
        do {
          lVar7 = 8;
          pcVar10 = ".mixcrt";
          pcVar11 = pcVar8;
          do {
            if (lVar7 == 0) break;
            lVar7 = lVar7 + -1;
            bVar12 = *pcVar10 == *pcVar11;
            pcVar10 = pcVar10 + 1;
            pcVar11 = pcVar11 + 1;
          } while (bVar12);
          if (bVar12) {
            return param_1;
          }
          uVar9 = uVar9 + 1;
          pcVar8 = pcVar8 + 0x28;
          bVar12 = uVar9 == uVar1;
        } while (uVar9 < uVar1);
      }
    }
    pFVar5 = GetProcAddress(hModule,"DecodePointer");
  }
  else {
    pFVar5 = *(FARPROC *)((longlong)pvVar3 + 0x2b0);
  }
  if (pFVar5 == (FARPROC)0x0) {
    return param_1;
  }
  IVar6 = (*pFVar5)(param_1);
  return IVar6;
}



/* FUN_1400033e0 @ 1400033e0 (364 bytes) */

void FUN_1400033e0(longlong param_1,longlong param_2)

{
  ushort uVar1;
  int iVar2;
  HMODULE hModule;
  HMODULE pHVar3;
  FARPROC pFVar4;
  longlong lVar5;
  char *pcVar6;
  uint uVar7;
  char *pcVar8;
  char *pcVar9;
  bool bVar10;
  int local_res8 [2];
  
  hModule = GetModuleHandleA("KERNEL32.DLL");
  *(undefined **)(param_1 + 0xa0) = &DAT_140010a30;
  *(undefined4 *)(param_1 + 0x1c) = 1;
  if (hModule != (HMODULE)0x0) {
    uVar7 = 0;
    local_res8[0] = 0;
    FUN_140005600(local_res8);
    if (local_res8[0] < 6) {
      pHVar3 = GetModuleHandleA((LPCSTR)0x0);
      iVar2 = pHVar3[0xf].unused;
      pcVar6 = (char *)((longlong)&pHVar3[6].unused +
                       (longlong)iVar2 +
                       (ulonglong)*(ushort *)((longlong)&pHVar3[5].unused + (longlong)iVar2));
      uVar1 = *(ushort *)((longlong)&pHVar3[1].unused + (longlong)iVar2 + 2);
      bVar10 = uVar1 == 0;
      if (!bVar10) {
        do {
          lVar5 = 8;
          pcVar8 = ".mixcrt";
          pcVar9 = pcVar6;
          do {
            if (lVar5 == 0) break;
            lVar5 = lVar5 + -1;
            bVar10 = *pcVar8 == *pcVar9;
            pcVar8 = pcVar8 + 1;
            pcVar9 = pcVar9 + 1;
          } while (bVar10);
          if (bVar10) goto LAB_1400034be;
          uVar7 = uVar7 + 1;
          pcVar6 = pcVar6 + 0x28;
          bVar10 = uVar7 == uVar1;
        } while (uVar7 < uVar1);
      }
    }
    pFVar4 = GetProcAddress(hModule,"EncodePointer");
    *(FARPROC *)(param_1 + 0x2a8) = pFVar4;
    pFVar4 = GetProcAddress(hModule,"DecodePointer");
    *(FARPROC *)(param_1 + 0x2b0) = pFVar4;
  }
LAB_1400034be:
  *(undefined4 *)(param_1 + 200) = 1;
  *(undefined1 *)(param_1 + 0x174) = 0x43;
  *(undefined1 *)(param_1 + 0x1f7) = 0x43;
  *(int **)(param_1 + 0xb8) = &DAT_1400101e0;
  LOCK();
  DAT_1400101e0 = DAT_1400101e0 + 1;
  UNLOCK();
  _lock(0xc);
  *(longlong *)(param_1 + 0xc0) = param_2;
  if (param_2 == 0) {
    *(undefined **)(param_1 + 0xc0) = PTR_DAT_140010890;
  }
  __addlocaleref(*(int **)(param_1 + 0xc0));
  FUN_140008880(0xc);
  return;
}



/* FUN_140003550 @ 140003550 (25 bytes) */

void FUN_140003550(void)

{
  FUN_140008880(0xc);
  return;
}



/* FUN_140003570 @ 140003570 (135 bytes) */

DWORD * FUN_140003570(void)

{
  DWORD dwErrCode;
  BOOL BVar1;
  DWORD DVar2;
  DWORD *lpFlsData;
  
  dwErrCode = GetLastError();
  lpFlsData = FlsGetValue(DAT_140010050);
  if (lpFlsData == (DWORD *)0x0) {
    lpFlsData = FUN_1400085d0(1,0x2d8);
    if (lpFlsData != (DWORD *)0x0) {
      BVar1 = FlsSetValue(DAT_140010050,lpFlsData);
      if (BVar1 == 0) {
        FUN_140002d30(lpFlsData);
        lpFlsData = (DWORD *)0x0;
      }
      else {
        FUN_1400033e0((longlong)lpFlsData,0);
        DVar2 = GetCurrentThreadId();
        lpFlsData[2] = 0xffffffff;
        lpFlsData[3] = 0xffffffff;
        *lpFlsData = DVar2;
      }
    }
  }
  SetLastError(dwErrCode);
  return lpFlsData;
}



/* FUN_140003600 @ 140003600 (148 bytes) */

DWORD * FUN_140003600(void)

{
  DWORD dwErrCode;
  BOOL BVar1;
  DWORD DVar2;
  DWORD *lpFlsData;
  
  dwErrCode = GetLastError();
  lpFlsData = FlsGetValue(DAT_140010050);
  if (lpFlsData == (DWORD *)0x0) {
    lpFlsData = FUN_1400085d0(1,0x2d8);
    if (lpFlsData != (DWORD *)0x0) {
      BVar1 = FlsSetValue(DAT_140010050,lpFlsData);
      if (BVar1 == 0) {
        FUN_140002d30(lpFlsData);
        lpFlsData = (DWORD *)0x0;
      }
      else {
        FUN_1400033e0((longlong)lpFlsData,0);
        DVar2 = GetCurrentThreadId();
        lpFlsData[2] = 0xffffffff;
        lpFlsData[3] = 0xffffffff;
        *lpFlsData = DVar2;
      }
    }
  }
  SetLastError(dwErrCode);
  if (lpFlsData == (DWORD *)0x0) {
    _amsg_exit(0x10);
  }
  return lpFlsData;
}



/* FUN_1400036a0 @ 1400036a0 (297 bytes) */

void FUN_1400036a0(LPVOID param_1)

{
  int *piVar1;
  
  if (param_1 != (LPVOID)0x0) {
    if (*(LPVOID *)((longlong)param_1 + 0x38) != (LPVOID)0x0) {
      FUN_140002d30(*(LPVOID *)((longlong)param_1 + 0x38));
    }
    if (*(LPVOID *)((longlong)param_1 + 0x48) != (LPVOID)0x0) {
      FUN_140002d30(*(LPVOID *)((longlong)param_1 + 0x48));
    }
    if (*(LPVOID *)((longlong)param_1 + 0x58) != (LPVOID)0x0) {
      FUN_140002d30(*(LPVOID *)((longlong)param_1 + 0x58));
    }
    if (*(LPVOID *)((longlong)param_1 + 0x68) != (LPVOID)0x0) {
      FUN_140002d30(*(LPVOID *)((longlong)param_1 + 0x68));
    }
    if (*(LPVOID *)((longlong)param_1 + 0x78) != (LPVOID)0x0) {
      FUN_140002d30(*(LPVOID *)((longlong)param_1 + 0x78));
    }
    if (*(LPVOID *)((longlong)param_1 + 0x80) != (LPVOID)0x0) {
      FUN_140002d30(*(LPVOID *)((longlong)param_1 + 0x80));
    }
    if (*(undefined **)((longlong)param_1 + 0xa0) != &DAT_140010a30) {
      FUN_140002d30(*(undefined **)((longlong)param_1 + 0xa0));
    }
    _lock(0xd);
    piVar1 = *(int **)((longlong)param_1 + 0xb8);
    if (piVar1 != (int *)0x0) {
      LOCK();
      *piVar1 = *piVar1 + -1;
      UNLOCK();
      if ((*piVar1 == 0) && (piVar1 != &DAT_1400101e0)) {
        FUN_140002d30(piVar1);
      }
    }
    FUN_140008880(0xd);
    _lock(0xc);
    piVar1 = *(int **)((longlong)param_1 + 0xc0);
    if (piVar1 != (int *)0x0) {
      __removelocaleref(piVar1);
      if (((piVar1 != (int *)PTR_DAT_140010890) && (piVar1 != (int *)&DAT_140010730)) &&
         (*piVar1 == 0)) {
        FUN_140004970(piVar1);
      }
    }
    FUN_140008880(0xc);
    FUN_140002d30(param_1);
  }
  return;
}



/* FUN_1400037d0 @ 1400037d0 (25 bytes) */

void FUN_1400037d0(void)

{
  FUN_140008880(0xd);
  return;
}



/* FUN_1400037f0 @ 1400037f0 (25 bytes) */

void FUN_1400037f0(void)

{
  FUN_140008880(0xc);
  return;
}



/* FUN_140003810 @ 140003810 (279 bytes) */

undefined8 FUN_140003810(void)

{
  BOOL BVar1;
  DWORD DVar2;
  undefined8 uVar3;
  DWORD *lpFlsData;
  
  _init_pointers();
  uVar3 = FUN_140008740();
  if ((int)uVar3 == 0) {
    if (DAT_140010050 != 0xffffffff) {
      FlsFree(DAT_140010050);
      DAT_140010050 = 0xffffffff;
    }
  }
  else {
    DAT_140010050 = FlsAlloc(FUN_1400036a0);
    if (DAT_140010050 != 0xffffffff) {
      lpFlsData = FUN_1400085d0(1,0x2d8);
      if ((lpFlsData != (DWORD *)0x0) && (BVar1 = FlsSetValue(DAT_140010050,lpFlsData), BVar1 != 0))
      {
        FUN_1400033e0((longlong)lpFlsData,0);
        DVar2 = GetCurrentThreadId();
        lpFlsData[2] = 0xffffffff;
        lpFlsData[3] = 0xffffffff;
        *lpFlsData = DVar2;
        return 1;
      }
      if (DAT_140010050 != 0xffffffff) {
        FlsFree(DAT_140010050);
        DAT_140010050 = 0xffffffff;
      }
      if (DAT_140010054 != 0xffffffff) {
        TlsFree(DAT_140010054);
        DAT_140010054 = 0xffffffff;
      }
      FUN_1400087e0();
      return 0;
    }
    DAT_140010050 = 0xffffffff;
  }
  if (DAT_140010054 != 0xffffffff) {
    TlsFree(DAT_140010054);
    DAT_140010054 = 0xffffffff;
  }
  FUN_1400087e0();
  return 0;
}



/* FID_conflict:_Type_info_dtor @ 140003930 (116 bytes) */

/* Library Function - Multiple Matches With Different Base Names
    private: static void __cdecl type_info::_Type_info_dtor(class type_info * __ptr64)
    private: static void __cdecl type_info::_Type_info_dtor_internal(class type_info * __ptr64)
   
   Library: Visual Studio 2005 Release */

void __cdecl FID_conflict__Type_info_dtor(type_info *param_1)

{
  longlong *plVar1;
  longlong *plVar2;
  
  _lock(0xe);
  plVar1 = DAT_1400111f0;
  if (*(longlong *)(param_1 + 8) != 0) {
    plVar2 = (longlong *)&DAT_1400111e8;
    while (DAT_1400111f0 != (longlong *)0x0) {
      if (*DAT_1400111f0 == *(longlong *)(param_1 + 8)) {
        plVar2[1] = DAT_1400111f0[1];
        FUN_140002d30(plVar1);
        break;
      }
      plVar2 = DAT_1400111f0;
    }
    FUN_140002d30(*(LPVOID *)(param_1 + 8));
    *(undefined8 *)(param_1 + 8) = 0;
  }
  FUN_140008880(0xe);
  return;
}



/* FUN_1400039b0 @ 1400039b0 (25 bytes) */

void FUN_1400039b0(void)

{
  FUN_140008880(0xe);
  return;
}



/* abort @ 1400039d0 (161 bytes) */

/* Library Function - Single Match
    abort
   
   Libraries: Visual Studio 2005 Release, Visual Studio 2008 Release */

void __cdecl abort(void)

{
  code *pcVar1;
  longlong lVar2;
  _EXCEPTION_POINTERS local_588;
  EXCEPTION_RECORD local_578;
  _CONTEXT local_4d8;
  
  if (((byte)DAT_140010060 & 1) != 0) {
    FUN_140003aa0(10);
  }
  lVar2 = FUN_140008a20();
  if (lVar2 != 0) {
    FUN_140008a30(0x16);
  }
  if (((byte)DAT_140010060 & 2) != 0) {
    RtlCaptureContext(&local_4d8);
    FUN_140003060((ulonglong *)&local_578,0,0x98);
    local_588.ExceptionRecord = &local_578;
    local_578.ExceptionCode = 0x40000015;
    local_588.ContextRecord = &local_4d8;
    SetUnhandledExceptionFilter((LPTOP_LEVEL_EXCEPTION_FILTER)0x0);
    UnhandledExceptionFilter(&local_588);
  }
  FUN_140005870(3);
  pcVar1 = (code *)swi(3);
  (*pcVar1)();
  return;
}



/* _set_abort_behavior @ 140003a80 (28 bytes) */

/* Library Function - Single Match
    _set_abort_behavior
   
   Libraries: Visual Studio 2005 Release, Visual Studio 2008 Release */

uint __cdecl _set_abort_behavior(uint _Flags,uint _Mask)

{
  uint uVar1;
  
  uVar1 = DAT_140010060;
  DAT_140010060 = ~_Mask & DAT_140010060 | _Flags & _Mask;
  return uVar1;
}



/* FUN_140003aa0 @ 140003aa0 (563 bytes) */

void FUN_140003aa0(int param_1)

{
  char cVar1;
  int iVar2;
  errno_t eVar3;
  DWORD DVar4;
  int *piVar5;
  HANDLE hFile;
  ulonglong uVar6;
  longlong lVar7;
  uint uVar8;
  char *pcVar9;
  DWORD local_res10 [2];
  
  piVar5 = &DAT_140010070;
  uVar8 = 0;
  while (param_1 != *piVar5) {
    uVar8 = uVar8 + 1;
    piVar5 = piVar5 + 4;
    if (0x16 < uVar8) {
      return;
    }
  }
  if (uVar8 < 0x17) {
    iVar2 = FUN_140009120(3);
    if ((iVar2 != 1) && ((iVar2 = FUN_140009120(3), iVar2 != 0 || (DAT_140010040 != 1)))) {
      if (param_1 == 0xfc) {
        return;
      }
      eVar3 = strcpy_s(&DAT_140011200,0x314,"Runtime Error!\n\nProgram: ");
      if (eVar3 != 0) {
                    /* WARNING: Subroutine does not return */
        FID_conflict__invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
      }
      DAT_14001131d = 0;
      DVar4 = GetModuleFileNameA((HMODULE)0x0,&DAT_140011219,0x104);
      if ((DVar4 == 0) &&
         (eVar3 = strcpy_s(&DAT_140011219,0x2fb,"<program name unknown>"), eVar3 != 0)) {
                    /* WARNING: Subroutine does not return */
        FID_conflict__invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
      }
      uVar6 = 0xffffffffffffffff;
      pcVar9 = &DAT_140011219;
      do {
        if (uVar6 == 0) break;
        uVar6 = uVar6 - 1;
        cVar1 = *pcVar9;
        pcVar9 = pcVar9 + 1;
      } while (cVar1 != '\0');
      if ((0x3c < ~uVar6) &&
         (pcVar9 = (char *)(~uVar6 + 0x1400111dd),
         eVar3 = strncpy_s(pcVar9,(longlong)&DAT_140011514 - (longlong)pcVar9,"...",3), eVar3 != 0))
      {
                    /* WARNING: Subroutine does not return */
        FID_conflict__invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
      }
      eVar3 = strcat_s(&DAT_140011200,0x314,"\n\n");
      if (eVar3 != 0) {
                    /* WARNING: Subroutine does not return */
        FID_conflict__invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
      }
      eVar3 = strcat_s(&DAT_140011200,0x314,
                       (&PTR_s_R6002___floating_point_support_n_140010078)[(longlong)(int)uVar8 * 2]
                      );
      if (eVar3 != 0) {
                    /* WARNING: Subroutine does not return */
        FID_conflict__invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
      }
      FUN_140008ce0(&DAT_140011200,"Microsoft Visual C++ Runtime Library",0x12010);
      return;
    }
    hFile = GetStdHandle(0xfffffff4);
    if ((hFile != (HANDLE)0x0) && (hFile != (HANDLE)0xffffffffffffffff)) {
      lVar7 = -1;
      pcVar9 = (&PTR_s_R6002___floating_point_support_n_140010078)[(longlong)(int)uVar8 * 2];
      do {
        if (lVar7 == 0) break;
        lVar7 = lVar7 + -1;
        cVar1 = *pcVar9;
        pcVar9 = pcVar9 + 1;
      } while (cVar1 != '\0');
      WriteFile(hFile,(&PTR_s_R6002___floating_point_support_n_140010078)[(longlong)(int)uVar8 * 2],
                ~(uint)lVar7 - 1,local_res10,(LPOVERLAPPED)0x0);
    }
  }
  return;
}



/* FUN_140003ce0 @ 140003ce0 (235 bytes) */

void FUN_140003ce0(void)

{
  char cVar1;
  int iVar2;
  int *piVar3;
  HANDLE hFile;
  longlong lVar4;
  uint uVar5;
  char *pcVar6;
  DWORD local_res8 [2];
  
  iVar2 = FUN_140009120(3);
  if (iVar2 != 1) {
    iVar2 = FUN_140009120(3);
    if (iVar2 != 0) {
      return;
    }
    if (DAT_140010040 != 1) {
      return;
    }
  }
  piVar3 = &DAT_140010070;
  uVar5 = 0;
  do {
    if (*piVar3 == 0xfc) {
      if (((uVar5 < 0x17) &&
          (((iVar2 = FUN_140009120(3), iVar2 == 1 ||
            ((iVar2 = FUN_140009120(3), iVar2 == 0 && (DAT_140010040 == 1)))) &&
           (hFile = GetStdHandle(0xfffffff4), hFile != (HANDLE)0x0)))) &&
         (hFile != (HANDLE)0xffffffffffffffff)) {
        lVar4 = -1;
        pcVar6 = (&PTR_s_R6002___floating_point_support_n_140010078)[(longlong)(int)uVar5 * 2];
        goto code_r0x000140003da0;
      }
      break;
    }
    uVar5 = uVar5 + 1;
    piVar3 = piVar3 + 4;
  } while (uVar5 < 0x17);
  goto LAB_140003db2;
  while( true ) {
    lVar4 = lVar4 + -1;
    cVar1 = *pcVar6;
    pcVar6 = pcVar6 + 1;
    if (cVar1 == '\0') break;
code_r0x000140003da0:
    if (lVar4 == 0) break;
  }
  WriteFile(hFile,(&PTR_s_R6002___floating_point_support_n_140010078)[(longlong)(int)uVar5 * 2],
            ~(uint)lVar4 - 1,local_res8,(LPOVERLAPPED)0x0);
LAB_140003db2:
  FUN_140003aa0(0xff);
  return;
}



/* FUN_140003dd0 @ 140003dd0 (8 bytes) */

void FUN_140003dd0(undefined8 param_1)

{
  DAT_140011520 = param_1;
  return;
}



/* strcpy_s @ 140003de0 (155 bytes) */

/* Library Function - Single Match
    strcpy_s
   
   Library: Visual Studio 2005 Release */

errno_t __cdecl strcpy_s(char *_Dst,rsize_t _SizeInBytes,char *_Src)

{
  char cVar1;
  undefined4 *puVar2;
  char *pcVar3;
  
  if ((_Dst != (char *)0x0) && (_SizeInBytes != 0)) {
    pcVar3 = _Dst;
    if (_Src != (char *)0x0) {
      do {
        cVar1 = *_Src;
        _Src = _Src + 1;
        *pcVar3 = cVar1;
        if (cVar1 == '\0') break;
        _SizeInBytes = _SizeInBytes - 1;
        pcVar3 = pcVar3 + 1;
      } while (_SizeInBytes != 0);
      if (_SizeInBytes == 0) {
        *_Dst = '\0';
        puVar2 = (undefined4 *)FUN_1400050f0();
        *puVar2 = 0x22;
        FUN_1400019e0(0,0,0,0,0);
        return 0x22;
      }
      return 0;
    }
    *_Dst = '\0';
  }
  puVar2 = (undefined4 *)FUN_1400050f0();
  *puVar2 = 0x16;
  FUN_1400019e0(0,0,0,0,0);
  return 0x16;
}



/* FUN_140003e90 @ 140003e90 (171 bytes) */

void FUN_140003e90(longlong param_1)

{
  undefined1 *puVar1;
  ulonglong *puVar2;
  longlong lVar3;
  
  lVar3 = 0x101;
  FUN_140003060((ulonglong *)(param_1 + 0x1c),0,0x101);
  *(undefined4 *)(param_1 + 4) = 0;
  *(undefined4 *)(param_1 + 8) = 0;
  *(undefined4 *)(param_1 + 0xc) = 0;
  *(undefined8 *)(param_1 + 0x10) = 0;
  *(undefined4 *)(param_1 + 0x18) = 0;
  puVar2 = (ulonglong *)(param_1 + 0x1c);
  do {
    lVar3 = lVar3 + -1;
    *(undefined1 *)puVar2 = *(undefined1 *)(((longlong)&DAT_1400101e0 - param_1) + (longlong)puVar2)
    ;
    puVar2 = (ulonglong *)((longlong)puVar2 + 1);
  } while (lVar3 != 0);
  lVar3 = 0x80;
  puVar1 = (undefined1 *)(param_1 + 0x11d);
  do {
    lVar3 = lVar3 + -1;
    *puVar1 = puVar1[(longlong)&DAT_1400101e0 - param_1];
    puVar1[1] = (puVar1 + 2)[0x1400101df - param_1];
    puVar1 = puVar1 + 2;
  } while (lVar3 != 0);
  return;
}



/* FUN_140003f40 @ 140003f40 (531 bytes) */

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_140003f40(longlong param_1)

{
  BYTE *pBVar1;
  byte bVar2;
  BOOL BVar3;
  uint uVar4;
  byte *pbVar5;
  int iVar6;
  ulonglong *puVar7;
  longlong lVar8;
  BYTE *pBVar9;
  longlong lVar10;
  ushort *puVar11;
  undefined1 auStackY_588 [32];
  _cpinfo local_538;
  ulonglong local_518 [32];
  byte local_418 [256];
  byte local_318 [256];
  WORD local_218 [256];
  ulonglong local_18;
  
  local_18 = DAT_140010db0 ^ (ulonglong)auStackY_588;
  BVar3 = GetCPInfo(*(UINT *)(param_1 + 4),&local_538);
  if (BVar3 == 0) {
    uVar4 = 0;
    pbVar5 = (byte *)(param_1 + 0x1d);
    do {
      if (uVar4 - 0x41 < 0x1a) {
        *pbVar5 = *pbVar5 | 0x10;
        pbVar5[0x100] = (char)uVar4 + 0x20;
      }
      else if (uVar4 - 0x61 < 0x1a) {
        *pbVar5 = *pbVar5 | 0x20;
        pbVar5[0x100] = (char)uVar4 - 0x20;
      }
      else {
        pbVar5[0x100] = 0;
      }
      uVar4 = uVar4 + 1;
      pbVar5 = pbVar5 + 1;
    } while (uVar4 < 0x100);
  }
  else {
    lVar8 = 0;
    puVar7 = local_518;
    uVar4 = 0;
    lVar10 = 0x100;
    do {
      *(char *)puVar7 = (char)uVar4;
      uVar4 = uVar4 + 1;
      puVar7 = (ulonglong *)((longlong)puVar7 + 1);
    } while (uVar4 < 0x100);
    local_518[0]._0_1_ = 0x20;
    pBVar9 = local_538.LeadByte;
    while (local_538.LeadByte[0] != 0) {
      if ((uint)local_538.LeadByte[0] <= (uint)pBVar9[1]) {
        iVar6 = (uint)pBVar9[1] - (uint)local_538.LeadByte[0];
        FUN_140003060((ulonglong *)((longlong)local_518 + (ulonglong)local_538.LeadByte[0]),
                      CONCAT71((uint7)(uint3)((uint)iVar6 >> 8),0x20),(ulonglong)(iVar6 + 1));
      }
      pBVar1 = pBVar9 + 2;
      pBVar9 = pBVar9 + 2;
      local_538.LeadByte[0] = *pBVar1;
    }
    FUN_140009b20((longlong *)0x0,1,(LPCSTR)local_518,0x100,local_218,*(UINT *)(param_1 + 4),
                  *(LCID *)(param_1 + 0xc),0);
    FUN_140009760((longlong *)0x0,*(LCID *)(param_1 + 0xc),0x100,(LPCSTR)local_518,0x100,
                  (LPSTR)local_418,0x100,*(UINT *)(param_1 + 4),0);
    FUN_140009760((longlong *)0x0,*(LCID *)(param_1 + 0xc),0x200,(LPCSTR)local_518,0x100,
                  (LPSTR)local_318,0x100,*(UINT *)(param_1 + 4),0);
    puVar11 = local_218;
    pbVar5 = (byte *)(param_1 + 0x1d);
    do {
      if ((*puVar11 & 1) == 0) {
        if ((*puVar11 & 2) == 0) {
          pbVar5[0x100] = 0;
        }
        else {
          bVar2 = local_318[lVar8];
          *pbVar5 = *pbVar5 | 0x20;
          pbVar5[0x100] = bVar2;
        }
      }
      else {
        bVar2 = local_418[lVar8];
        *pbVar5 = *pbVar5 | 0x10;
        pbVar5[0x100] = bVar2;
      }
      pbVar5 = pbVar5 + 1;
      lVar8 = lVar8 + 1;
      puVar11 = puVar11 + 1;
      lVar10 = lVar10 + -1;
    } while (lVar10 != 0);
  }
  return;
}



/* __updatetmbcinfo @ 140004160 (188 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */
/* Library Function - Single Match
    __updatetmbcinfo
   
   Library: Visual Studio 2008 Release */

pthreadmbcinfo __cdecl __updatetmbcinfo(void)

{
  DWORD *pDVar1;
  pthreadmbcinfo ptVar2;
  
  pDVar1 = FUN_140003600();
  if (((_DAT_140010718 & pDVar1[0x32]) == 0) || (*(longlong *)(pDVar1 + 0x30) == 0)) {
    _lock(0xd);
    ptVar2 = *(pthreadmbcinfo *)(pDVar1 + 0x2e);
    if (ptVar2 != (pthreadmbcinfo)PTR_DAT_140010610) {
      if (ptVar2 != (pthreadmbcinfo)0x0) {
        LOCK();
        ptVar2->refcount = ptVar2->refcount + -1;
        UNLOCK();
        if ((ptVar2->refcount == 0) && (ptVar2 != (pthreadmbcinfo)&DAT_1400101e0)) {
          FUN_140002d30(ptVar2);
        }
      }
      *(undefined **)(pDVar1 + 0x2e) = PTR_DAT_140010610;
      ptVar2 = (pthreadmbcinfo)PTR_DAT_140010610;
      LOCK();
      *(int *)PTR_DAT_140010610 = *(int *)PTR_DAT_140010610 + 1;
      UNLOCK();
    }
    FUN_140008880(0xd);
  }
  else {
    ptVar2 = *(pthreadmbcinfo *)(pDVar1 + 0x2e);
  }
  if (ptVar2 == (pthreadmbcinfo)0x0) {
    _amsg_exit(0x20);
  }
  return ptVar2;
}



/* FUN_140004220 @ 140004220 (25 bytes) */

void FUN_140004220(void)

{
  FUN_140008880(0xd);
  return;
}



/* FUN_140004240 @ 140004240 (266 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

UINT FUN_140004240(UINT param_1)

{
  undefined *puVar1;
  UINT UVar2;
  DWORD *pDVar3;
  pthreadlocinfo ptVar4;
  bool bVar5;
  
  pDVar3 = FUN_140003600();
  ptVar4 = *(pthreadlocinfo *)(pDVar3 + 0x30);
  puVar1 = *(undefined **)(pDVar3 + 0x2e);
  if ((ptVar4 != (pthreadlocinfo)PTR_DAT_140010890) && ((_DAT_140010718 & pDVar3[0x32]) == 0)) {
    ptVar4 = __updatetlocinfo();
  }
  if ((puVar1 != PTR_DAT_140010610) && ((_DAT_140010718 & pDVar3[0x32]) == 0)) {
    __updatetmbcinfo();
  }
  bVar5 = (pDVar3[0x32] & 2) == 0;
  if (bVar5) {
    pDVar3[0x32] = pDVar3[0x32] | 2;
  }
  DAT_140011528 = 0;
  if (param_1 == 0xfffffffe) {
    DAT_140011528 = 1;
    UVar2 = GetOEMCP();
  }
  else if (param_1 == 0xfffffffd) {
    DAT_140011528 = 1;
    UVar2 = GetACP();
  }
  else {
    if (param_1 != 0xfffffffc) {
      if (bVar5) {
        pDVar3[0x32] = pDVar3[0x32] & 0xfffffffd;
      }
      return param_1;
    }
    UVar2 = ptVar4->lc_codepage;
    DAT_140011528 = 1;
  }
  if (bVar5) {
    pDVar3[0x32] = pDVar3[0x32] & 0xfffffffd;
  }
  return UVar2;
}



/* FUN_140004350 @ 140004350 (956 bytes) */

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8 FUN_140004350(UINT param_1,longlong param_2)

{
  byte bVar1;
  byte bVar2;
  int iVar3;
  UINT CodePage;
  BOOL BVar4;
  UINT *pUVar5;
  byte *pbVar6;
  undefined8 uVar7;
  uint uVar8;
  undefined1 *puVar9;
  ulonglong uVar10;
  byte *pbVar11;
  BYTE *pBVar12;
  undefined4 uVar13;
  longlong lVar14;
  ulonglong *puVar15;
  byte *pbVar16;
  longlong lVar17;
  byte *pbVar18;
  undefined1 auStack_68 [32];
  _cpinfo local_48;
  ulonglong local_30;
  
  local_30 = DAT_140010db0 ^ (ulonglong)auStack_68;
  CodePage = FUN_140004240(param_1);
  if (CodePage == 0) {
    lVar14 = 0x101;
    FUN_140003060((ulonglong *)(param_2 + 0x1c),0,0x101);
    *(undefined4 *)(param_2 + 4) = 0;
    *(undefined4 *)(param_2 + 8) = 0;
    *(undefined4 *)(param_2 + 0xc) = 0;
    *(undefined8 *)(param_2 + 0x10) = 0;
    *(undefined4 *)(param_2 + 0x18) = 0;
    puVar15 = (ulonglong *)(param_2 + 0x1c);
    do {
      lVar14 = lVar14 + -1;
      *(undefined1 *)puVar15 =
           *(undefined1 *)(((longlong)&DAT_1400101e0 - param_2) + (longlong)puVar15);
      puVar15 = (ulonglong *)((longlong)puVar15 + 1);
    } while (lVar14 != 0);
    lVar14 = 0x80;
    puVar9 = (undefined1 *)(param_2 + 0x11d);
    do {
      lVar14 = lVar14 + -1;
      *puVar9 = puVar9[(longlong)&DAT_1400101e0 - param_2];
      puVar9[1] = (puVar9 + 2)[0x1400101df - param_2];
      puVar9 = puVar9 + 2;
    } while (lVar14 != 0);
    return 0;
  }
  uVar13 = 0;
  uVar8 = 0;
  lVar14 = 0;
  pUVar5 = &DAT_140010620;
LAB_140004420:
  if (*pUVar5 != CodePage) goto code_r0x000140004428;
  FUN_140003060((ulonglong *)(param_2 + 0x1c),0,0x101);
  pbVar18 = &DAT_140010618;
  lVar17 = 4;
  pbVar6 = &DAT_140010630 + lVar14 * 0x30;
  do {
    bVar1 = *pbVar6;
    pbVar16 = pbVar6;
    while ((bVar1 != 0 && (pbVar16[1] != 0))) {
      uVar10 = (ulonglong)*pbVar16;
      if (*pbVar16 <= pbVar16[1]) {
        pbVar11 = (byte *)(uVar10 + 0x1d + param_2);
        do {
          uVar8 = (int)uVar10 + 1;
          uVar10 = (ulonglong)uVar8;
          *pbVar11 = *pbVar11 | *pbVar18;
          pbVar11 = pbVar11 + 1;
        } while (uVar8 <= pbVar16[1]);
      }
      pbVar16 = pbVar16 + 2;
      bVar1 = *pbVar16;
    }
    pbVar6 = pbVar6 + 8;
    pbVar18 = pbVar18 + 1;
    lVar17 = lVar17 + -1;
  } while (lVar17 != 0);
  *(UINT *)(param_2 + 4) = CodePage;
  *(undefined4 *)(param_2 + 8) = 1;
  if (CodePage == 0x3a4) {
    uVar13 = 0x411;
  }
  else if (CodePage == 0x3a8) {
    uVar13 = 0x804;
  }
  else if (CodePage == 0x3b5) {
    uVar13 = 0x412;
  }
  else if (CodePage == 0x3b6) {
    uVar13 = 0x404;
  }
  *(undefined4 *)(param_2 + 0xc) = uVar13;
  *(undefined2 *)(param_2 + 0x10) = *(undefined2 *)(lVar14 * 0x30 + 0x140010624);
  *(undefined2 *)(param_2 + 0x12) = *(undefined2 *)(lVar14 * 0x30 + 0x140010626);
  *(undefined2 *)(param_2 + 0x14) = *(undefined2 *)(lVar14 * 0x30 + 0x140010628);
  *(undefined2 *)(param_2 + 0x16) = *(undefined2 *)(lVar14 * 0x30 + 0x14001062a);
  *(undefined2 *)(param_2 + 0x18) = *(undefined2 *)(lVar14 * 0x30 + 0x14001062c);
  *(undefined2 *)(param_2 + 0x1a) = *(undefined2 *)(lVar14 * 0x30 + 0x14001062e);
  goto LAB_1400046df;
code_r0x000140004428:
  uVar8 = uVar8 + 1;
  lVar14 = lVar14 + 1;
  pUVar5 = pUVar5 + 0xc;
  if (4 < uVar8) goto code_r0x000140004438;
  goto LAB_140004420;
code_r0x000140004438:
  if (((CodePage == 65000) || (CodePage == 0xfde9)) ||
     (BVar4 = IsValidCodePage(CodePage & 0xffff), BVar4 == 0)) {
LAB_1400045c3:
    uVar7 = 0xffffffff;
  }
  else {
    BVar4 = GetCPInfo(CodePage,&local_48);
    if (BVar4 == 0) {
      if (DAT_140011528 == 0) goto LAB_1400045c3;
      FUN_140003e90(param_2);
    }
    else {
      FUN_140003060((ulonglong *)(param_2 + 0x1c),0,0x101);
      *(UINT *)(param_2 + 4) = CodePage;
      *(undefined4 *)(param_2 + 0xc) = 0;
      if (local_48.MaxCharSize < 2) {
        *(undefined4 *)(param_2 + 8) = 0;
        *(undefined8 *)(param_2 + 0x10) = 0;
        *(undefined4 *)(param_2 + 0x18) = 0;
      }
      else {
        pBVar12 = local_48.LeadByte;
        while ((local_48.LeadByte[0] != 0 && (bVar1 = pBVar12[1], bVar1 != 0))) {
          bVar2 = *pBVar12;
          if ((uint)bVar2 <= (uint)bVar1) {
            pbVar6 = (byte *)((ulonglong)bVar2 + 0x1d + param_2);
            uVar10 = (ulonglong)(((uint)bVar1 - (uint)bVar2) + 1);
            do {
              *pbVar6 = *pbVar6 | 4;
              pbVar6 = pbVar6 + 1;
              uVar10 = uVar10 - 1;
            } while (uVar10 != 0);
          }
          pBVar12 = pBVar12 + 2;
          local_48.LeadByte[0] = *pBVar12;
        }
        pbVar6 = (byte *)(param_2 + 0x1f);
        lVar14 = 0x7f;
        do {
          pbVar6[-1] = pbVar6[-1] | 8;
          *pbVar6 = *pbVar6 | 8;
          pbVar6 = pbVar6 + 2;
          lVar14 = lVar14 + -1;
        } while (lVar14 != 0);
        iVar3 = *(int *)(param_2 + 4);
        if (iVar3 == 0x3a4) {
          *(undefined4 *)(param_2 + 8) = 1;
          *(undefined4 *)(param_2 + 0xc) = 0x411;
          *(undefined8 *)(param_2 + 0x10) = 0;
          *(undefined4 *)(param_2 + 0x18) = 0;
        }
        else if (iVar3 == 0x3a8) {
          *(undefined4 *)(param_2 + 8) = 1;
          *(undefined4 *)(param_2 + 0xc) = 0x804;
          *(undefined8 *)(param_2 + 0x10) = 0;
          *(undefined4 *)(param_2 + 0x18) = 0;
        }
        else if (iVar3 == 0x3b5) {
          *(undefined4 *)(param_2 + 8) = 1;
          *(undefined4 *)(param_2 + 0xc) = 0x412;
          *(undefined8 *)(param_2 + 0x10) = 0;
          *(undefined4 *)(param_2 + 0x18) = 0;
        }
        else if (iVar3 == 0x3b6) {
          *(undefined4 *)(param_2 + 8) = 1;
          *(undefined4 *)(param_2 + 0xc) = 0x404;
          *(undefined8 *)(param_2 + 0x10) = 0;
          *(undefined4 *)(param_2 + 0x18) = 0;
        }
        else {
          *(undefined4 *)(param_2 + 8) = 1;
          *(undefined4 *)(param_2 + 0xc) = 0;
          *(undefined8 *)(param_2 + 0x10) = 0;
          *(undefined4 *)(param_2 + 0x18) = 0;
        }
      }
LAB_1400046df:
      FUN_140003f40(param_2);
    }
    uVar7 = 0;
  }
  return uVar7;
}



/* FUN_140004710 @ 140004710 (513 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulonglong FUN_140004710(UINT param_1)

{
  longlong lVar1;
  int *piVar2;
  undefined *puVar3;
  UINT UVar4;
  DWORD *pDVar5;
  int *_Dst;
  ulonglong uVar6;
  undefined4 *puVar7;
  int iVar8;
  int iVar9;
  ulonglong uVar10;
  
  uVar10 = 0xffffffff;
  pDVar5 = FUN_140003600();
  __updatetmbcinfo();
  lVar1 = *(longlong *)(pDVar5 + 0x2e);
  UVar4 = FUN_140004240(param_1);
  if (UVar4 == *(UINT *)(lVar1 + 4)) {
    uVar10 = 0;
  }
  else {
    _Dst = FUN_140008560(0x220);
    if (_Dst != (int *)0x0) {
      memcpy(_Dst,*(void **)(pDVar5 + 0x2e),0x220);
      iVar9 = 0;
      *_Dst = 0;
      uVar6 = FUN_140004350(UVar4,(longlong)_Dst);
      uVar10 = uVar6 & 0xffffffff;
      if ((int)uVar6 == 0) {
        piVar2 = *(int **)(pDVar5 + 0x2e);
        LOCK();
        *piVar2 = *piVar2 + -1;
        UNLOCK();
        if ((*piVar2 == 0) && (*(undefined4 **)(pDVar5 + 0x2e) != &DAT_1400101e0)) {
          FUN_140002d30(*(undefined4 **)(pDVar5 + 0x2e));
        }
        *(int **)(pDVar5 + 0x2e) = _Dst;
        LOCK();
        *_Dst = *_Dst + 1;
        UNLOCK();
        if (((pDVar5[0x32] & 2) == 0) && ((DAT_140010718 & 1) == 0)) {
          _lock(0xd);
          _DAT_14001153c = _Dst[1];
          _DAT_140011540 = _Dst[2];
          _DAT_140011544 = _Dst[3];
          for (iVar8 = 0; iVar8 < 5; iVar8 = iVar8 + 1) {
            *(undefined2 *)(&DAT_140011530 + (longlong)iVar8 * 2) =
                 *(undefined2 *)((longlong)_Dst + (longlong)iVar8 * 2 + 0x10);
          }
          for (iVar8 = 0; iVar8 < 0x101; iVar8 = iVar8 + 1) {
            (&DAT_140010400)[iVar8] = *(undefined1 *)((longlong)iVar8 + 0x1c + (longlong)_Dst);
          }
          for (; puVar3 = PTR_DAT_140010610, iVar9 < 0x100; iVar9 = iVar9 + 1) {
            (&DAT_140010510)[iVar9] = *(undefined1 *)((longlong)iVar9 + 0x11d + (longlong)_Dst);
          }
          LOCK();
          *(int *)PTR_DAT_140010610 = *(int *)PTR_DAT_140010610 + -1;
          UNLOCK();
          if ((*(int *)puVar3 == 0) && ((undefined4 *)PTR_DAT_140010610 != &DAT_1400101e0)) {
            FUN_140002d30(PTR_DAT_140010610);
          }
          LOCK();
          PTR_DAT_140010610 = (undefined *)_Dst;
          *_Dst = *_Dst + 1;
          UNLOCK();
          FUN_140008880(0xd);
        }
      }
      else if ((int)uVar6 == -1) {
        if (_Dst != &DAT_1400101e0) {
          FUN_140002d30(_Dst);
        }
        puVar7 = (undefined4 *)FUN_1400050f0();
        *puVar7 = 0x16;
      }
    }
  }
  return uVar10;
}



/* FUN_140004920 @ 140004920 (25 bytes) */

void FUN_140004920(void)

{
  FUN_140008880(0xd);
  return;
}



/* FUN_140004940 @ 140004940 (40 bytes) */

undefined8 FUN_140004940(void)

{
  if (DAT_140012378 == 0) {
    FUN_140004710(0xfffffffd);
    DAT_140012378 = 1;
  }
  return 0;
}



/* FUN_140004970 @ 140004970 (392 bytes) */

void FUN_140004970(LPVOID param_1)

{
  int *piVar1;
  undefined **ppuVar2;
  undefined8 *puVar3;
  longlong lVar4;
  
  if ((((*(undefined ***)((longlong)param_1 + 0x128) != (undefined **)0x0) &&
       (*(undefined ***)((longlong)param_1 + 0x128) != &PTR_DAT_140010f50)) &&
      (*(int **)((longlong)param_1 + 0x110) != (int *)0x0)) &&
     (**(int **)((longlong)param_1 + 0x110) == 0)) {
    piVar1 = *(int **)((longlong)param_1 + 0x120);
    if ((piVar1 != (int *)0x0) && (*piVar1 == 0)) {
      FUN_140002d30(piVar1);
      __free_lconv_mon(*(longlong *)((longlong)param_1 + 0x128));
    }
    piVar1 = *(int **)((longlong)param_1 + 0x118);
    if ((piVar1 != (int *)0x0) && (*piVar1 == 0)) {
      FUN_140002d30(piVar1);
      __free_lconv_num(*(undefined8 **)((longlong)param_1 + 0x128));
    }
    FUN_140002d30(*(LPVOID *)((longlong)param_1 + 0x110));
    FUN_140002d30(*(LPVOID *)((longlong)param_1 + 0x128));
  }
  if ((*(int **)((longlong)param_1 + 0x130) != (int *)0x0) &&
     (**(int **)((longlong)param_1 + 0x130) == 0)) {
    FUN_140002d30((LPVOID)(*(longlong *)((longlong)param_1 + 0x138) + -0xfe));
    FUN_140002d30((LPVOID)(*(longlong *)((longlong)param_1 + 0x148) + -0x80));
    FUN_140002d30((LPVOID)(*(longlong *)((longlong)param_1 + 0x150) + -0x80));
    FUN_140002d30(*(LPVOID *)((longlong)param_1 + 0x130));
  }
  ppuVar2 = *(undefined ***)((longlong)param_1 + 0x158);
  if ((ppuVar2 != &PTR_DAT_140010dd0) && (*(int *)(ppuVar2 + 0x2c) == 0)) {
    __free_lc_time(ppuVar2);
    FUN_140002d30(*(LPVOID *)((longlong)param_1 + 0x158));
  }
  puVar3 = (undefined8 *)((longlong)param_1 + 0x58);
  lVar4 = 6;
  do {
    if ((((undefined *)puVar3[-2] != &DAT_140010720) &&
        (piVar1 = (int *)*puVar3, piVar1 != (int *)0x0)) && (*piVar1 == 0)) {
      FUN_140002d30(piVar1);
    }
    if (((puVar3[-1] != 0) && (piVar1 = (int *)puVar3[1], piVar1 != (int *)0x0)) && (*piVar1 == 0))
    {
      FUN_140002d30(piVar1);
    }
    puVar3 = puVar3 + 4;
    lVar4 = lVar4 + -1;
  } while (lVar4 != 0);
  FUN_140002d30(param_1);
  return;
}



/* __addlocaleref @ 140004b00 (152 bytes) */

/* Library Function - Single Match
    __addlocaleref
   
   Library: Visual Studio 2005 Release */

void __addlocaleref(int *param_1)

{
  int *piVar1;
  int *piVar2;
  longlong lVar3;
  
  LOCK();
  *param_1 = *param_1 + 1;
  UNLOCK();
  piVar2 = *(int **)(param_1 + 0x44);
  if (piVar2 != (int *)0x0) {
    LOCK();
    *piVar2 = *piVar2 + 1;
    UNLOCK();
  }
  piVar2 = *(int **)(param_1 + 0x48);
  if (piVar2 != (int *)0x0) {
    LOCK();
    *piVar2 = *piVar2 + 1;
    UNLOCK();
  }
  piVar2 = *(int **)(param_1 + 0x46);
  if (piVar2 != (int *)0x0) {
    LOCK();
    *piVar2 = *piVar2 + 1;
    UNLOCK();
  }
  piVar2 = *(int **)(param_1 + 0x4c);
  if (piVar2 != (int *)0x0) {
    LOCK();
    *piVar2 = *piVar2 + 1;
    UNLOCK();
  }
  piVar2 = param_1 + 0x16;
  lVar3 = 6;
  do {
    if ((*(undefined **)(piVar2 + -4) != &DAT_140010720) &&
       (piVar1 = *(int **)piVar2, piVar1 != (int *)0x0)) {
      LOCK();
      *piVar1 = *piVar1 + 1;
      UNLOCK();
    }
    if ((*(longlong *)(piVar2 + -2) != 0) && (piVar1 = *(int **)(piVar2 + 2), piVar1 != (int *)0x0))
    {
      LOCK();
      *piVar1 = *piVar1 + 1;
      UNLOCK();
    }
    piVar2 = piVar2 + 8;
    lVar3 = lVar3 + -1;
  } while (lVar3 != 0);
  LOCK();
  *(int *)(*(longlong *)(param_1 + 0x56) + 0x160) =
       *(int *)(*(longlong *)(param_1 + 0x56) + 0x160) + 1;
  UNLOCK();
  return;
}



/* __removelocaleref @ 140004ba0 (163 bytes) */

/* Library Function - Single Match
    __removelocaleref
   
   Library: Visual Studio 2005 Release */

int * __removelocaleref(int *param_1)

{
  int *piVar1;
  int *piVar2;
  longlong lVar3;
  
  if (param_1 != (int *)0x0) {
    LOCK();
    *param_1 = *param_1 + -1;
    UNLOCK();
    piVar2 = *(int **)(param_1 + 0x44);
    if (piVar2 != (int *)0x0) {
      LOCK();
      *piVar2 = *piVar2 + -1;
      UNLOCK();
    }
    piVar2 = *(int **)(param_1 + 0x48);
    if (piVar2 != (int *)0x0) {
      LOCK();
      *piVar2 = *piVar2 + -1;
      UNLOCK();
    }
    piVar2 = *(int **)(param_1 + 0x46);
    if (piVar2 != (int *)0x0) {
      LOCK();
      *piVar2 = *piVar2 + -1;
      UNLOCK();
    }
    piVar2 = *(int **)(param_1 + 0x4c);
    if (piVar2 != (int *)0x0) {
      LOCK();
      *piVar2 = *piVar2 + -1;
      UNLOCK();
    }
    piVar2 = param_1 + 0x16;
    lVar3 = 6;
    do {
      if ((*(undefined **)(piVar2 + -4) != &DAT_140010720) &&
         (piVar1 = *(int **)piVar2, piVar1 != (int *)0x0)) {
        LOCK();
        *piVar1 = *piVar1 + -1;
        UNLOCK();
      }
      if ((*(longlong *)(piVar2 + -2) != 0) &&
         (piVar1 = *(int **)(piVar2 + 2), piVar1 != (int *)0x0)) {
        LOCK();
        *piVar1 = *piVar1 + -1;
        UNLOCK();
      }
      piVar2 = piVar2 + 8;
      lVar3 = lVar3 + -1;
    } while (lVar3 != 0);
    LOCK();
    *(int *)(*(longlong *)(param_1 + 0x56) + 0x160) =
         *(int *)(*(longlong *)(param_1 + 0x56) + 0x160) + -1;
    UNLOCK();
  }
  return param_1;
}



/* _updatetlocinfoEx_nolock @ 140004c50 (91 bytes) */

/* Library Function - Single Match
    _updatetlocinfoEx_nolock
   
   Library: Visual Studio 2005 Release */

int * _updatetlocinfoEx_nolock(longlong *param_1,int *param_2)

{
  int *piVar1;
  int *piVar2;
  
  if ((param_2 == (int *)0x0) || (param_1 == (longlong *)0x0)) {
    return (int *)0x0;
  }
  piVar1 = (int *)*param_1;
  if (piVar1 != param_2) {
    *param_1 = (longlong)param_2;
    __addlocaleref(param_2);
    if (piVar1 != (int *)0x0) {
      piVar2 = piVar1;
      __removelocaleref(piVar1);
      if ((*piVar2 == 0) && (piVar2 != (int *)&DAT_140010730)) {
        FUN_140004970(piVar1);
      }
    }
  }
  return param_2;
}



/* __updatetlocinfo @ 140004cb0 (117 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */
/* Library Function - Single Match
    __updatetlocinfo
   
   Library: Visual Studio 2005 Release */

pthreadlocinfo __cdecl __updatetlocinfo(void)

{
  DWORD *pDVar1;
  pthreadlocinfo ptVar2;
  
  pDVar1 = FUN_140003600();
  if (((_DAT_140010718 & pDVar1[0x32]) == 0) || (*(longlong *)(pDVar1 + 0x30) == 0)) {
    _lock(0xc);
    ptVar2 = (pthreadlocinfo)
             _updatetlocinfoEx_nolock((longlong *)(pDVar1 + 0x30),(int *)PTR_DAT_140010890);
    FUN_140008880(0xc);
  }
  else {
    pDVar1 = FUN_140003600();
    ptVar2 = *(pthreadlocinfo *)(pDVar1 + 0x30);
  }
  if (ptVar2 == (pthreadlocinfo)0x0) {
    _amsg_exit(0x20);
  }
  return ptVar2;
}



/* FUN_140004d30 @ 140004d30 (25 bytes) */

void FUN_140004d30(void)

{
  FUN_140008880(0xc);
  return;
}



/* FUN_140004d50 @ 140004d50 (466 bytes) */

int FUN_140004d50(ushort param_1)

{
  if (0x2f < param_1) {
    if (param_1 < 0x3a) {
      return param_1 - 0x30;
    }
    if (param_1 < 0xff10) {
      if (0x65f < param_1) {
        if (param_1 < 0x66a) {
          return param_1 - 0x660;
        }
        if (0x6ef < param_1) {
          if (param_1 < 0x6fa) {
            return param_1 - 0x6f0;
          }
          if (0x965 < param_1) {
            if (param_1 < 0x970) {
              return param_1 - 0x966;
            }
            if (0x9e5 < param_1) {
              if (param_1 < 0x9f0) {
                return param_1 - 0x9e6;
              }
              if (0xa65 < param_1) {
                if (param_1 < 0xa70) {
                  return param_1 - 0xa66;
                }
                if (0xae5 < param_1) {
                  if (param_1 < 0xaf0) {
                    return param_1 - 0xae6;
                  }
                  if (0xb65 < param_1) {
                    if (param_1 < 0xb70) {
                      return param_1 - 0xb66;
                    }
                    if (0xc65 < param_1) {
                      if (param_1 < 0xc70) {
                        return param_1 - 0xc66;
                      }
                      if (0xce5 < param_1) {
                        if (param_1 < 0xcf0) {
                          return param_1 - 0xce6;
                        }
                        if (0xd65 < param_1) {
                          if (param_1 < 0xd70) {
                            return param_1 - 0xd66;
                          }
                          if (0xe4f < param_1) {
                            if (param_1 < 0xe5a) {
                              return param_1 - 0xe50;
                            }
                            if (0xecf < param_1) {
                              if (param_1 < 0xeda) {
                                return param_1 - 0xed0;
                              }
                              if (0xf1f < param_1) {
                                if (param_1 < 0xf2a) {
                                  return param_1 - 0xf20;
                                }
                                if (0x103f < param_1) {
                                  if (param_1 < 0x104a) {
                                    return param_1 - 0x1040;
                                  }
                                  if (0x17df < param_1) {
                                    if (param_1 < 0x17ea) {
                                      return param_1 - 0x17e0;
                                    }
                                    if ((0x180f < param_1) && (param_1 < 0x181a)) {
                                      return param_1 - 0x1810;
                                    }
                                  }
                                }
                              }
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
    else if (param_1 < 0xff1a) {
      return param_1 - 0xff10;
    }
  }
  return -1;
}



/* _iswctype_l @ 140004f30 (362 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */
/* Library Function - Single Match
    _iswctype_l
   
   Library: Visual Studio 2005 Release */

int __cdecl _iswctype_l(wint_t _C,wctype_t _Type,_locale_t _Locale)

{
  int iVar1;
  WCHAR local_res8 [4];
  ushort local_res10 [12];
  pthreadlocinfo local_28;
  pthreadmbcinfo local_20;
  DWORD *local_18;
  char local_10;
  
  if (_C == 0xffff) {
    return 0;
  }
  if (_C < 0x100) {
    return (uint)(*(ushort *)(PTR_DAT_140010dc8 + (ulonglong)_C * 2) & _Type & _Type);
  }
  local_10 = '\0';
  local_res8[0] = _C;
  if (_Locale == (_locale_t)0x0) {
    local_18 = FUN_140003600();
    local_28 = *(pthreadlocinfo *)(local_18 + 0x30);
    local_20 = *(pthreadmbcinfo *)(local_18 + 0x2e);
    if ((local_28 != (pthreadlocinfo)PTR_DAT_140010890) && ((_DAT_140010718 & local_18[0x32]) == 0))
    {
      local_28 = __updatetlocinfo();
    }
    if ((local_20 != (pthreadmbcinfo)PTR_DAT_140010610) && ((_DAT_140010718 & local_18[0x32]) == 0))
    {
      local_20 = __updatetmbcinfo();
    }
    if ((local_18[0x32] & 2) == 0) {
      local_18[0x32] = local_18[0x32] | 2;
      local_10 = '\x01';
    }
  }
  else {
    local_28 = _Locale->locinfo;
    local_20 = _Locale->mbcinfo;
  }
  iVar1 = FUN_14000a420((longlong *)&local_28,1,local_res8,1,local_res10,local_28->lc_codepage,
                        *(LCID *)((longlong)&local_28->lc_category[0].locale + 4));
  if (iVar1 == 0) {
    local_res10[0] = 0;
  }
  if (local_10 != '\0') {
    local_18[0x32] = local_18[0x32] & 0xfffffffd;
  }
  return (uint)(local_res10[0] & _Type);
}



/* FUN_1400050a0 @ 1400050a0 (78 bytes) */

undefined4 FUN_1400050a0(int param_1)

{
  undefined4 uVar1;
  int *piVar2;
  uint uVar3;
  
  uVar3 = 0;
  piVar2 = &DAT_1400108b0;
  do {
    if (param_1 == *piVar2) {
      return *(undefined4 *)(&DAT_1400108b4 + (longlong)(int)uVar3 * 8);
    }
    uVar3 = uVar3 + 1;
    piVar2 = piVar2 + 2;
  } while (uVar3 < 0x2d);
  if (param_1 - 0x13U < 0x12) {
    return 0xd;
  }
  uVar1 = 0x16;
  if (param_1 - 0xbcU < 0xf) {
    uVar1 = 8;
  }
  return uVar1;
}



/* FUN_1400050f0 @ 1400050f0 (35 bytes) */

undefined * FUN_1400050f0(void)

{
  DWORD *pDVar1;
  
  pDVar1 = FUN_140003570();
  if (pDVar1 == (DWORD *)0x0) {
    return &DAT_140010a18;
  }
  return (undefined *)(pDVar1 + 4);
}



/* memcpy @ 140005130 (720 bytes) */

/* Library Function - Single Match
    memcpy
   
   Libraries: Visual Studio 2005, Visual Studio 2008, Visual Studio 2010 */

void * __cdecl memcpy(void *_Dst,void *_Src,size_t _Size)

{
  undefined8 uVar1;
  int iVar2;
  undefined8 *puVar3;
  undefined8 *puVar4;
  ulonglong uVar5;
  ulonglong uVar6;
  
  uVar5 = (longlong)_Src - (longlong)_Dst;
  if (_Src < _Dst) {
    puVar4 = (undefined8 *)((longlong)_Dst + _Size);
    puVar3 = puVar4;
    if (_Size < 8) goto LAB_140005344;
    if (((ulonglong)puVar4 & 7) != 0) {
      if (((ulonglong)puVar4 & 1) != 0) {
        puVar4 = (undefined8 *)((longlong)puVar4 + -1);
        _Size = _Size - 1;
        *(undefined1 *)puVar4 = *(undefined1 *)(uVar5 + (longlong)puVar4);
      }
      if (((ulonglong)puVar4 & 2) != 0) {
        puVar4 = (undefined8 *)((longlong)puVar4 + -2);
        _Size = _Size - 2;
        *(undefined2 *)puVar4 = *(undefined2 *)(uVar5 + (longlong)puVar4);
      }
      if (((ulonglong)puVar4 & 4) != 0) {
        puVar4 = (undefined8 *)((longlong)puVar4 + -4);
        _Size = _Size - 4;
        *(undefined4 *)puVar4 = *(undefined4 *)(uVar5 + (longlong)puVar4);
      }
    }
    while (uVar6 = _Size >> 5, puVar3 = puVar4, uVar6 != 0) {
      if ((uVar6 < 0x2000) || (0xfffffffffffff000 < uVar5)) goto LAB_140005380;
      do {
        iVar2 = 0x20;
        do {
          puVar3 = puVar4;
          iVar2 = iVar2 + -1;
          puVar4 = puVar3 + -0x10;
        } while (iVar2 != 0);
        iVar2 = 0x40;
        puVar3 = puVar3 + 0x1f0;
        do {
          uVar1 = *(undefined8 *)((uVar5 - 0x10) + (longlong)puVar3);
          puVar3[-1] = *(undefined8 *)((uVar5 - 8) + (longlong)puVar3);
          puVar3[-2] = uVar1;
          uVar1 = *(undefined8 *)((uVar5 - 0x20) + (longlong)puVar3);
          puVar3[-3] = *(undefined8 *)((uVar5 - 0x18) + (longlong)puVar3);
          puVar3[-4] = uVar1;
          uVar1 = *(undefined8 *)((uVar5 - 0x30) + (longlong)puVar3);
          puVar4 = puVar3 + -8;
          puVar3[-5] = *(undefined8 *)((uVar5 - 0x28) + (longlong)puVar3);
          puVar3[-6] = uVar1;
          uVar1 = *(undefined8 *)(uVar5 + (longlong)puVar4);
          iVar2 = iVar2 + -1;
          puVar3[-7] = *(undefined8 *)(uVar5 + 8 + (longlong)puVar4);
          *puVar4 = uVar1;
          puVar3 = puVar4;
        } while (iVar2 != 0);
        _Size = _Size - 0x1000;
      } while (0xfff < _Size);
      LOCK();
      UNLOCK();
    }
    goto LAB_140005327;
  }
  puVar4 = _Dst;
  if (_Size < 8) goto LAB_1400051a3;
  puVar3 = _Dst;
  if (((ulonglong)_Dst & 7) != 0) {
    if (((ulonglong)_Dst & 1) != 0) {
      _Size = _Size - 1;
      *(undefined1 *)_Dst = *(undefined1 *)(uVar5 + (longlong)_Dst);
      puVar3 = (undefined8 *)((longlong)_Dst + 1);
    }
    if (((ulonglong)puVar3 & 2) != 0) {
      _Size = _Size - 2;
      *(undefined2 *)puVar3 = *(undefined2 *)(uVar5 + (longlong)puVar3);
      puVar3 = (undefined8 *)((longlong)puVar3 + 2);
    }
    if (((ulonglong)puVar3 & 4) != 0) {
      _Size = _Size - 4;
      *(undefined4 *)puVar3 = *(undefined4 *)(uVar5 + (longlong)puVar3);
      puVar3 = (undefined8 *)((longlong)puVar3 + 4);
    }
  }
  while (uVar6 = _Size >> 5, puVar4 = puVar3, uVar6 != 0) {
    if ((uVar6 < 0x2000) || (uVar5 < 0x1000)) goto LAB_1400051e0;
    do {
      iVar2 = 0x20;
      do {
        puVar4 = puVar3;
        iVar2 = iVar2 + -1;
        puVar3 = puVar4 + 0x10;
      } while (iVar2 != 0);
      iVar2 = 0x40;
      puVar4 = puVar4 + -0x1f0;
      do {
        uVar1 = *(undefined8 *)(uVar5 + 8 + (longlong)puVar4);
        *puVar4 = *(undefined8 *)(uVar5 + (longlong)puVar4);
        puVar4[1] = uVar1;
        uVar1 = *(undefined8 *)(uVar5 + 0x18 + (longlong)puVar4);
        puVar4[2] = *(undefined8 *)(uVar5 + 0x10 + (longlong)puVar4);
        puVar4[3] = uVar1;
        uVar1 = *(undefined8 *)(uVar5 + 0x28 + (longlong)puVar4);
        puVar3 = puVar4 + 8;
        puVar4[4] = *(undefined8 *)(uVar5 + 0x20 + (longlong)puVar4);
        puVar4[5] = uVar1;
        uVar1 = *(undefined8 *)((uVar5 - 8) + (longlong)puVar3);
        iVar2 = iVar2 + -1;
        puVar4[6] = *(undefined8 *)((uVar5 - 0x10) + (longlong)puVar3);
        puVar4[7] = uVar1;
        puVar4 = puVar3;
      } while (iVar2 != 0);
      _Size = _Size - 0x1000;
    } while (0xfff < _Size);
    LOCK();
    UNLOCK();
  }
  goto LAB_140005186;
LAB_140005380:
  do {
    uVar1 = *(undefined8 *)((uVar5 - 0x10) + (longlong)puVar4);
    puVar3 = puVar4 + -4;
    puVar4[-1] = *(undefined8 *)((uVar5 - 8) + (longlong)puVar4);
    puVar4[-2] = uVar1;
    uVar1 = *(undefined8 *)(uVar5 + (longlong)puVar3);
    uVar6 = uVar6 - 1;
    puVar4[-3] = *(undefined8 *)(uVar5 + 8 + (longlong)puVar3);
    *puVar3 = uVar1;
    puVar4 = puVar3;
  } while (uVar6 != 0);
  _Size = _Size & 0x1f;
LAB_140005327:
  uVar6 = _Size >> 3;
  if (uVar6 != 0) {
    do {
      puVar3 = puVar3 + -1;
      uVar6 = uVar6 - 1;
      *puVar3 = *(undefined8 *)(uVar5 + (longlong)puVar3);
    } while (uVar6 != 0);
    _Size = _Size & 7;
  }
LAB_140005344:
  if (_Size == 0) {
    return _Dst;
  }
  do {
    puVar3 = (undefined8 *)((longlong)puVar3 + -1);
    _Size = _Size - 1;
    *(undefined1 *)puVar3 = *(undefined1 *)(uVar5 + (longlong)puVar3);
  } while (_Size != 0);
  return _Dst;
LAB_1400051e0:
  do {
    uVar1 = *(undefined8 *)(uVar5 + 8 + (longlong)puVar3);
    puVar4 = puVar3 + 4;
    *puVar3 = *(undefined8 *)(uVar5 + (longlong)puVar3);
    puVar3[1] = uVar1;
    uVar1 = *(undefined8 *)((uVar5 - 8) + (longlong)puVar4);
    uVar6 = uVar6 - 1;
    puVar3[2] = *(undefined8 *)((uVar5 - 0x10) + (longlong)puVar4);
    puVar3[3] = uVar1;
    puVar3 = puVar4;
  } while (uVar6 != 0);
  _Size = _Size & 0x1f;
LAB_140005186:
  uVar6 = _Size >> 3;
  if (uVar6 != 0) {
    do {
      *puVar4 = *(undefined8 *)(uVar5 + (longlong)puVar4);
      puVar4 = puVar4 + 1;
      uVar6 = uVar6 - 1;
    } while (uVar6 != 0);
    _Size = _Size & 7;
  }
LAB_1400051a3:
  if (_Size == 0) {
    return _Dst;
  }
  do {
    *(undefined1 *)puVar4 = *(undefined1 *)(uVar5 + (longlong)puVar4);
    puVar4 = (undefined8 *)((longlong)puVar4 + 1);
    _Size = _Size - 1;
  } while (_Size != 0);
  return _Dst;
}



/* FUN_140005470 @ 140005470 (64 bytes) */

undefined8 FUN_140005470(undefined8 *param_1)

{
  int iVar1;
  int *piVar2;
  
  piVar2 = (int *)*param_1;
  if (((*piVar2 == -0x1f928c9d) && (piVar2[6] == 4)) &&
     ((iVar1 = piVar2[8], iVar1 == 0x19930520 ||
      (((iVar1 == 0x19930521 || (iVar1 == 0x19930522)) || (iVar1 == 0x1994000)))))) {
                    /* WARNING: Subroutine does not return */
    terminate();
  }
  return 0;
}



/* FUN_1400054c0 @ 1400054c0 (24 bytes) */

undefined8 FUN_1400054c0(void)

{
  SetUnhandledExceptionFilter(FUN_140005470);
  return 0;
}



/* _amsg_exit @ 1400054e0 (45 bytes) */

/* Library Function - Single Match
    _amsg_exit
   
   Library: Visual Studio 2008 Release */

void __cdecl _amsg_exit(int param_1)

{
  code *UNRECOVERED_JUMPTABLE;
  
  FUN_140003ce0();
  FUN_140003aa0(param_1);
  UNRECOVERED_JUMPTABLE = (code *)FUN_140003310((INT_PTR)PTR_FUN_140010a20);
                    /* WARNING: Could not recover jumptable at 0x00014000550a. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*UNRECOVERED_JUMPTABLE)(0xff);
  return;
}



/* FUN_140005510 @ 140005510 (59 bytes) */

void FUN_140005510(uint param_1)

{
  HMODULE hModule;
  FARPROC pFVar1;
  
  hModule = GetModuleHandleA("mscoree.dll");
  if (hModule != (HMODULE)0x0) {
    pFVar1 = GetProcAddress(hModule,"CorExitProcess");
    if (pFVar1 != (FARPROC)0x0) {
      (*pFVar1)((ulonglong)param_1);
    }
  }
                    /* WARNING: Subroutine does not return */
  ExitProcess(param_1);
}



/* FUN_140005550 @ 140005550 (10 bytes) */

void FUN_140005550(void)

{
  _lock(8);
  return;
}



/* FUN_140005560 @ 140005560 (10 bytes) */

void FUN_140005560(void)

{
  FUN_140008880(8);
  return;
}



/* FUN_140005570 @ 140005570 (53 bytes) */

void FUN_140005570(undefined8 *param_1,undefined8 *param_2)

{
  if (param_1 < param_2) {
    do {
      if ((code *)*param_1 != (code *)0x0) {
        (*(code *)*param_1)();
      }
      param_1 = param_1 + 1;
    } while (param_1 < param_2);
  }
  return;
}



/* _get_osplatform @ 1400055b0 (73 bytes) */

/* Library Function - Single Match
    _get_osplatform
   
   Library: Visual Studio 2005 Release */

undefined8 _get_osplatform(int *param_1)

{
  undefined4 *puVar1;
  
  if ((param_1 == (int *)0x0) || (DAT_140011574 == 0)) {
    puVar1 = (undefined4 *)FUN_1400050f0();
    *puVar1 = 0x16;
    FUN_1400019e0(0,0,0,0,0);
    return 0x16;
  }
  *param_1 = DAT_140011574;
  return 0;
}



/* FUN_140005600 @ 140005600 (78 bytes) */

undefined8 FUN_140005600(undefined4 *param_1)

{
  undefined4 *puVar1;
  
  if ((param_1 == (undefined4 *)0x0) || (DAT_140011574 == 0)) {
    puVar1 = (undefined4 *)FUN_1400050f0();
    *puVar1 = 0x16;
    FUN_1400019e0(0,0,0,0,0);
    return 0x16;
  }
  *param_1 = DAT_140011580;
  return 0;
}



/* FUN_140005650 @ 140005650 (203 bytes) */

undefined8 FUN_140005650(undefined4 param_1)

{
  BOOL BVar1;
  undefined8 uVar2;
  undefined8 *puVar3;
  
  if ((DAT_140012380 != (code *)0x0) &&
     (BVar1 = _IsNonwritableInCurrentImage((PBYTE)&DAT_140012380), BVar1 != 0)) {
    (*DAT_140012380)(param_1);
  }
  FUN_14000a560();
  puVar3 = &DAT_14000c248;
  uVar2 = 0;
  do {
    if ((int)uVar2 != 0) {
      return uVar2;
    }
    if ((code *)*puVar3 != (code *)0x0) {
      uVar2 = (*(code *)*puVar3)();
    }
    puVar3 = puVar3 + 1;
  } while (puVar3 < &DAT_14000c268);
  if ((int)uVar2 == 0) {
    FUN_140002f00(0x140006980);
    puVar3 = &DAT_14000c238;
    do {
      if ((code *)*puVar3 != (code *)0x0) {
        (*(code *)*puVar3)();
      }
      puVar3 = puVar3 + 1;
    } while (puVar3 < &DAT_14000c240);
    if ((DAT_140012388 != (code *)0x0) &&
       (BVar1 = _IsNonwritableInCurrentImage((PBYTE)&DAT_140012388), BVar1 != 0)) {
      (*DAT_140012388)(0,2);
    }
    uVar2 = 0;
  }
  return uVar2;
}



/* FUN_140005720 @ 140005720 (281 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_140005720(uint param_1,int param_2,int param_3)

{
  longlong lVar1;
  longlong *plVar2;
  longlong *plVar3;
  INT_PTR IVar4;
  code *pcVar5;
  
  _lock(8);
  if (DAT_1400115d4 != 1) {
    _DAT_1400115d0 = 1;
    DAT_14001158c = (undefined1)param_3;
    if (param_2 == 0) {
      plVar2 = (longlong *)FUN_140003310(DAT_140012370);
      plVar3 = (longlong *)FUN_140003310(DAT_140012368);
      if (plVar2 != (longlong *)0x0) {
        while (plVar3 = plVar3 + -1, plVar2 <= plVar3) {
          if (*plVar3 != 0) {
            lVar1 = *plVar3;
            IVar4 = FUN_140003220();
            if (lVar1 != IVar4) {
              pcVar5 = (code *)FUN_140003310(lVar1);
              (*pcVar5)();
            }
          }
        }
      }
      FUN_140005570((undefined8 *)&DAT_14000c270,(undefined8 *)&DAT_14000c278);
    }
    FUN_140005570((undefined8 *)&DAT_14000c280,(undefined8 *)&DAT_14000c288);
  }
  if (param_3 == 0) {
    DAT_1400115d4 = 1;
    FUN_140008880(8);
    FUN_140005510(param_1);
    pcVar5 = (code *)swi(3);
    (*pcVar5)();
    return;
  }
  FUN_140008880(8);
  return;
}



/* FUN_140005840 @ 140005840 (31 bytes) */

void FUN_140005840(undefined8 param_1,longlong param_2)

{
  if (*(int *)(param_2 + 0x60) != 0) {
    FUN_140008880(8);
  }
  return;
}



/* FUN_140005860 @ 140005860 (10 bytes) */

void FUN_140005860(uint param_1)

{
  FUN_140005720(param_1,0,0);
  return;
}



/* FUN_140005870 @ 140005870 (12 bytes) */

void FUN_140005870(uint param_1)

{
  FUN_140005720(param_1,1,0);
  return;
}



/* FUN_140005880 @ 140005880 (13 bytes) */

void FUN_140005880(void)

{
  FUN_140005720(0,0,1);
  return;
}



/* _init_pointers @ 1400058a0 (103 bytes) */

/* Library Function - Single Match
    _init_pointers
   
   Libraries: Visual Studio 2005 Release, Visual Studio 2008 Release */

void __cdecl _init_pointers(void)

{
  INT_PTR IVar1;
  
  IVar1 = FUN_140003220();
  FUN_140002f20(IVar1);
  FUN_14000a6a0(IVar1);
  FUN_140001930(IVar1);
  FUN_140003dd0(IVar1);
  FUN_14000a690(IVar1);
  _initp_misc_winsig(IVar1);
  FUN_140005ad0();
  _initp_eh_hooks();
  PTR_FUN_140010a20 = (undefined *)FUN_140003150(0x140005870);
  return;
}



/* FUN_140005910 @ 140005910 (438 bytes) */

undefined8
FUN_140005910(PEXCEPTION_RECORD param_1,PVOID param_2,undefined8 param_3,longlong *param_4)

{
  uint uVar1;
  longlong lVar2;
  uint *puVar3;
  int iVar4;
  BOOL BVar5;
  ulonglong uVar6;
  uint *puVar7;
  ulonglong uVar8;
  ulonglong uVar9;
  uint uVar10;
  PEXCEPTION_RECORD local_38;
  undefined8 local_30;
  
  lVar2 = param_4[1];
  puVar3 = (uint *)param_4[7];
  uVar8 = *param_4 - lVar2;
  uVar10 = 0;
  if ((param_1->ExceptionFlags & 0x66) == 0) {
    if (*puVar3 != 0) {
      puVar7 = puVar3 + 3;
      local_38 = param_1;
      local_30 = param_3;
      do {
        if (((puVar7[-2] <= uVar8) && (uVar8 < puVar7[-1])) && (puVar7[1] != 0)) {
          if (*puVar7 != 1) {
            iVar4 = (*(code *)((ulonglong)*puVar7 + lVar2))(&local_38,param_2);
            if (iVar4 < 0) {
              return 0;
            }
            if (iVar4 < 1) goto LAB_140005a23;
          }
          if ((param_1->ExceptionCode == 0xe06d7363) &&
             (BVar5 = _IsNonwritableInCurrentImage((PBYTE)&PTR___DestructExceptionObject_14000cab8),
             BVar5 != 0)) {
            __DestructExceptionObject((int *)param_1);
          }
          FUN_14000a830();
          RtlUnwindEx(param_2,(PVOID)((ulonglong)puVar7[1] + lVar2),param_1,
                      (PVOID)(longlong)(int)param_1->ExceptionCode,(PCONTEXT)param_4[5],
                      (PUNWIND_HISTORY_TABLE)param_4[8]);
          FUN_14000a860();
        }
LAB_140005a23:
        uVar10 = uVar10 + 1;
        puVar7 = puVar7 + 4;
      } while (uVar10 < *puVar3);
    }
  }
  else {
    uVar9 = param_4[4] - lVar2;
    if (*puVar3 != 0) {
      puVar7 = puVar3;
      do {
        if ((puVar7[1] <= uVar8) && (uVar6 = (ulonglong)puVar7[2], uVar8 < uVar6)) {
          if ((puVar7[1] <= uVar9) && ((uVar9 <= uVar6 && ((param_1->ExceptionFlags & 0x20) != 0))))
          {
            return 1;
          }
          uVar1 = puVar7[4];
          if (uVar1 == 0) {
            *param_4 = uVar6 + lVar2;
            (*(code *)((ulonglong)puVar7[3] + lVar2))(1,param_2);
          }
          else if (uVar9 == uVar1) {
            return 1;
          }
        }
        uVar10 = uVar10 + 1;
        puVar7 = puVar7 + 4;
      } while (uVar10 < *puVar3);
    }
  }
  return 1;
}



/* FUN_140005ad0 @ 140005ad0 (3 bytes) */

void FUN_140005ad0(void)

{
  return;
}



/* FUN_140005ae0 @ 140005ae0 (528 bytes) */

undefined4 FUN_140005ae0(int param_1,undefined8 param_2)

{
  int iVar1;
  DWORD DVar2;
  int *piVar3;
  code *pcVar4;
  undefined8 uVar5;
  DWORD *pDVar6;
  int *piVar7;
  uint uVar8;
  ulonglong uVar9;
  longlong lVar10;
  
  pDVar6 = FUN_140003570();
  if (pDVar6 != (DWORD *)0x0) {
    piVar3 = *(int **)(pDVar6 + 0x28);
    piVar7 = piVar3;
    do {
      if (*piVar7 == param_1) break;
      piVar7 = piVar7 + 4;
    } while (piVar7 < piVar3 + (longlong)DAT_140010adc * 4);
    if (((piVar7 < piVar3 + (longlong)DAT_140010adc * 4) && (*piVar7 == param_1)) &&
       (pcVar4 = *(code **)(piVar7 + 2), pcVar4 != (code *)0x0)) {
      if (pcVar4 == (code *)0x5) {
        piVar7[2] = 0;
        piVar7[3] = 0;
        return 1;
      }
      if (pcVar4 == (code *)0x1) {
        return 0xffffffff;
      }
      uVar5 = *(undefined8 *)(pDVar6 + 0x2a);
      *(undefined8 *)(pDVar6 + 0x2a) = param_2;
      if (piVar7[1] != 8) {
        piVar7[2] = 0;
        piVar7[3] = 0;
        (*pcVar4)();
        *(undefined8 *)(pDVar6 + 0x2a) = uVar5;
        return 0xffffffff;
      }
      uVar9 = (ulonglong)DAT_140010ad0;
      if (DAT_140010ad0 < DAT_140010ad4 + DAT_140010ad0) {
        lVar10 = uVar9 << 4;
        do {
          uVar8 = (int)uVar9 + 1;
          uVar9 = (ulonglong)uVar8;
          *(undefined8 *)(lVar10 + 8 + *(longlong *)(pDVar6 + 0x28)) = 0;
          lVar10 = lVar10 + 0x10;
        } while ((int)uVar8 < DAT_140010ad4 + DAT_140010ad0);
      }
      iVar1 = *piVar7;
      DVar2 = pDVar6[0x2c];
      if (iVar1 == -0x3fffff72) {
        pDVar6[0x2c] = 0x83;
      }
      else if (iVar1 == -0x3fffff70) {
        pDVar6[0x2c] = 0x81;
      }
      else if (iVar1 == -0x3fffff6f) {
        pDVar6[0x2c] = 0x84;
      }
      else if (iVar1 == -0x3fffff6d) {
        pDVar6[0x2c] = 0x85;
      }
      else if (iVar1 == -0x3fffff73) {
        pDVar6[0x2c] = 0x82;
      }
      else if (iVar1 == -0x3fffff71) {
        pDVar6[0x2c] = 0x86;
      }
      else if (iVar1 == -0x3fffff6e) {
        pDVar6[0x2c] = 0x8a;
      }
      (*pcVar4)(8,pDVar6[0x2c]);
      *(undefined8 *)(pDVar6 + 0x2a) = uVar5;
      pDVar6[0x2c] = DVar2;
      return 0xffffffff;
    }
  }
  return 0;
}



/* _wwincmdln @ 140005cf0 (93 bytes) */

/* Library Function - Single Match
    _wwincmdln
   
   Library: Visual Studio 2005 Release */

ushort * _wwincmdln(void)

{
  ushort *puVar1;
  ushort uVar2;
  bool bVar3;
  ushort *puVar4;
  
  bVar3 = false;
  puVar4 = DAT_140012398;
  if (DAT_140012398 == (ushort *)0x0) {
    puVar4 = &DAT_14000cab4;
  }
  do {
    uVar2 = *puVar4;
    if (uVar2 < 0x21) {
      if (uVar2 == 0) {
        return puVar4;
      }
      if (!bVar3) {
        uVar2 = *puVar4;
        while ((uVar2 != 0 && (uVar2 < 0x21))) {
          puVar1 = puVar4 + 1;
          puVar4 = puVar4 + 1;
          uVar2 = *puVar1;
        }
        return puVar4;
      }
    }
    if (uVar2 == 0x22) {
      bVar3 = !bVar3;
    }
    puVar4 = puVar4 + 1;
  } while( true );
}



/* FUN_140005d50 @ 140005d50 (365 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 FUN_140005d50(void)

{
  wchar_t wVar1;
  wchar_t wVar2;
  wchar_t *pwVar3;
  errno_t eVar4;
  undefined8 *puVar5;
  wchar_t *pwVar6;
  uint uVar7;
  ulonglong uVar8;
  longlong lVar9;
  int iVar10;
  
  iVar10 = 0;
  if (DAT_1400111d0 == (wchar_t *)0x0) {
    return 0xffffffff;
  }
  wVar2 = *DAT_1400111d0;
  pwVar3 = DAT_1400111d0;
  while (wVar2 != L'\0') {
    if (wVar2 != L'=') {
      iVar10 = iVar10 + 1;
    }
    uVar8 = 0xffffffffffffffff;
    pwVar6 = pwVar3;
    do {
      if (uVar8 == 0) break;
      uVar8 = uVar8 - 1;
      wVar2 = *pwVar6;
      pwVar6 = pwVar6 + 1;
    } while (wVar2 != L'\0');
    pwVar3 = pwVar3 + ~uVar8;
    wVar2 = *pwVar3;
  }
  puVar5 = FUN_1400085d0((longlong)(iVar10 + 1),8);
  DAT_1400115b0 = puVar5;
  if (puVar5 == (undefined8 *)0x0) {
    return 0xffffffff;
  }
  wVar2 = *DAT_1400111d0;
  pwVar3 = DAT_1400111d0;
  do {
    if (wVar2 == L'\0') {
      FUN_140002d30(DAT_1400111d0);
      DAT_1400111d0 = (wchar_t *)0x0;
      *puVar5 = 0;
      _DAT_140012360 = 1;
      return 0;
    }
    lVar9 = -1;
    pwVar6 = pwVar3;
    do {
      if (lVar9 == 0) break;
      lVar9 = lVar9 + -1;
      wVar1 = *pwVar6;
      pwVar6 = pwVar6 + 1;
    } while (wVar1 != L'\0');
    uVar7 = ~(uint)lVar9;
    if (wVar2 != L'=') {
      pwVar6 = FUN_1400085d0((longlong)(int)uVar7,2);
      *puVar5 = pwVar6;
      if (pwVar6 == (wchar_t *)0x0) {
        FUN_140002d30(DAT_1400115b0);
        DAT_1400115b0 = (undefined8 *)0x0;
        return 0xffffffff;
      }
      eVar4 = wcscpy_s(pwVar6,(longlong)(int)uVar7,pwVar3);
      if (eVar4 != 0) {
                    /* WARNING: Subroutine does not return */
        FID_conflict__invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
      }
      puVar5 = puVar5 + 1;
    }
    wVar2 = pwVar3[(int)uVar7];
    pwVar3 = pwVar3 + (int)uVar7;
  } while( true );
}



/* FUN_140005ec0 @ 140005ec0 (437 bytes) */

void FUN_140005ec0(short *param_1,undefined8 *param_2,short *param_3,int *param_4,int *param_5)

{
  bool bVar1;
  bool bVar2;
  short sVar3;
  uint uVar4;
  short *psVar5;
  
  *param_5 = 0;
  *param_4 = 1;
  if (param_2 != (undefined8 *)0x0) {
    *param_2 = param_3;
    param_2 = param_2 + 1;
  }
  bVar2 = false;
  do {
    psVar5 = param_3;
    if (*param_1 == 0x22) {
      bVar2 = !bVar2;
      sVar3 = 0x22;
    }
    else {
      *param_5 = *param_5 + 1;
      if (param_3 != (short *)0x0) {
        psVar5 = param_3 + 1;
        *param_3 = *param_1;
      }
      sVar3 = *param_1;
      if (sVar3 == 0) goto LAB_140005f53;
    }
    param_1 = param_1 + 1;
    param_3 = psVar5;
  } while ((bVar2) || ((sVar3 != 0x20 && (sVar3 != 9))));
  if (psVar5 != (short *)0x0) {
    psVar5[-1] = 0;
  }
LAB_140005f53:
  bVar2 = false;
  while (*param_1 != 0) {
    for (; (*param_1 == 0x20 || (*param_1 == 9)); param_1 = param_1 + 1) {
    }
    if (*param_1 == 0) break;
    if (param_2 != (undefined8 *)0x0) {
      *param_2 = psVar5;
      param_2 = param_2 + 1;
    }
    *param_4 = *param_4 + 1;
    while( true ) {
      uVar4 = 0;
      bVar1 = true;
      sVar3 = *param_1;
      while (sVar3 == 0x5c) {
        param_1 = param_1 + 1;
        uVar4 = uVar4 + 1;
        sVar3 = *param_1;
      }
      if (*param_1 == 0x22) {
        if ((uVar4 & 1) == 0) {
          if ((!bVar2) || (param_1[1] != 0x22)) {
            bVar1 = false;
            bVar2 = !bVar2;
          }
          else {
            param_1 = param_1 + 1;
          }
        }
        uVar4 = uVar4 >> 1;
      }
      while (uVar4 != 0) {
        uVar4 = uVar4 - 1;
        if (psVar5 != (short *)0x0) {
          *psVar5 = 0x5c;
          psVar5 = psVar5 + 1;
        }
        *param_5 = *param_5 + 1;
      }
      sVar3 = *param_1;
      if ((sVar3 == 0) || ((!bVar2 && ((sVar3 == 0x20 || (sVar3 == 9)))))) break;
      if (bVar1) {
        if (psVar5 != (short *)0x0) {
          *psVar5 = sVar3;
          psVar5 = psVar5 + 1;
        }
        *param_5 = *param_5 + 1;
      }
      param_1 = param_1 + 1;
    }
    if (psVar5 != (short *)0x0) {
      *psVar5 = 0;
      psVar5 = psVar5 + 1;
    }
    *param_5 = *param_5 + 1;
  }
  if (param_2 != (undefined8 *)0x0) {
    *param_2 = 0;
  }
  *param_4 = *param_4 + 1;
  return;
}



/* FUN_140006080 @ 140006080 (620 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 FUN_140006080(void)

{
  ulonglong uVar1;
  bool bVar2;
  bool bVar3;
  short sVar4;
  ulonglong uVar5;
  undefined8 *puVar6;
  uint uVar7;
  short *psVar8;
  short *psVar9;
  ulonglong uVar10;
  short *psVar11;
  int iVar12;
  int local_res8 [2];
  int local_res10 [2];
  
  _DAT_1400117e8 = 0;
  GetModuleFileNameW((HMODULE)0x0,&DAT_1400115e0,0x104);
  _DAT_1400115c8 = &DAT_1400115e0;
  if ((DAT_140012398 == (short *)0x0) || (psVar9 = DAT_140012398, *DAT_140012398 == 0)) {
    psVar9 = &DAT_1400115e0;
  }
  puVar6 = (undefined8 *)0x0;
  iVar12 = 0;
  psVar11 = (short *)0x0;
  bVar2 = false;
  local_res10[0] = 1;
  local_res8[0] = 0;
  psVar8 = psVar9;
  do {
    if (*psVar8 == 0x22) {
      bVar2 = !bVar2;
      sVar4 = 0x22;
    }
    else {
      iVar12 = iVar12 + 1;
      if (psVar11 != (short *)0x0) {
        *psVar11 = *psVar8;
        psVar11 = psVar11 + 1;
      }
      sVar4 = *psVar8;
      local_res8[0] = iVar12;
      if (sVar4 == 0) goto LAB_14000613e;
    }
    psVar8 = psVar8 + 1;
  } while ((bVar2) || ((sVar4 != 0x20 && (sVar4 != 9))));
  if (psVar11 != (short *)0x0) {
    psVar11[-1] = 0;
  }
LAB_14000613e:
  bVar2 = false;
  while (*psVar8 != 0) {
    for (; (*psVar8 == 0x20 || (*psVar8 == 9)); psVar8 = psVar8 + 1) {
    }
    if (*psVar8 == 0) break;
    if (puVar6 != (undefined8 *)0x0) {
      *puVar6 = psVar11;
      puVar6 = puVar6 + 1;
    }
    local_res10[0] = local_res10[0] + 1;
    while( true ) {
      uVar7 = 0;
      bVar3 = true;
      sVar4 = *psVar8;
      while (sVar4 == 0x5c) {
        psVar8 = psVar8 + 1;
        uVar7 = uVar7 + 1;
        sVar4 = *psVar8;
      }
      if (*psVar8 == 0x22) {
        if ((uVar7 & 1) == 0) {
          if ((!bVar2) || (psVar8[1] != 0x22)) {
            bVar3 = false;
            bVar2 = !bVar2;
          }
          else {
            psVar8 = psVar8 + 1;
          }
        }
        uVar7 = uVar7 >> 1;
      }
      if (uVar7 != 0) {
        iVar12 = iVar12 + uVar7;
        do {
          uVar7 = uVar7 - 1;
          if (psVar11 != (short *)0x0) {
            *psVar11 = 0x5c;
            psVar11 = psVar11 + 1;
          }
        } while (uVar7 != 0);
      }
      sVar4 = *psVar8;
      if ((sVar4 == 0) || ((!bVar2 && ((sVar4 == 0x20 || (sVar4 == 9)))))) break;
      if (bVar3) {
        if (psVar11 != (short *)0x0) {
          *psVar11 = sVar4;
          psVar11 = psVar11 + 1;
        }
        iVar12 = iVar12 + 1;
      }
      psVar8 = psVar8 + 1;
    }
    if (psVar11 != (short *)0x0) {
      *psVar11 = 0;
      psVar11 = psVar11 + 1;
    }
    iVar12 = iVar12 + 1;
    local_res8[0] = iVar12;
  }
  if (puVar6 != (undefined8 *)0x0) {
    *puVar6 = 0;
  }
  local_res10[0] = local_res10[0] + 1;
  uVar10 = (ulonglong)local_res10[0];
  if ((((uVar10 < 0x1fffffffffffffff) && (uVar5 = (ulonglong)iVar12, uVar5 < 0x7fffffffffffffff)) &&
      (uVar1 = (uVar5 + uVar10 * 4) * 2, uVar5 * 2 <= uVar1)) &&
     (puVar6 = FUN_140008560(uVar1), puVar6 != (undefined8 *)0x0)) {
    FUN_140005ec0(psVar9,puVar6,(short *)(puVar6 + uVar10),local_res10,local_res8);
    _DAT_140011598 = puVar6;
    _DAT_140011588 = local_res10[0] + -1;
    return 0;
  }
  return 0xffffffff;
}



/* FUN_1400062f0 @ 1400062f0 (499 bytes) */

LPWSTR FUN_1400062f0(void)

{
  char cVar1;
  WCHAR WVar2;
  LPWSTR lpWideCharStr;
  DWORD DVar3;
  int iVar4;
  LPWCH _Src;
  WCHAR *pWVar6;
  WCHAR *pWVar5;
  LPWSTR pWVar7;
  LPCH pCVar8;
  ulonglong uVar9;
  LPCSTR pCVar10;
  int iVar11;
  size_t _Size;
  LPCSTR pCVar12;
  LPWSTR pWVar13;
  
  iVar11 = 0;
  if (DAT_1400117ec == 0) {
    _Src = GetEnvironmentStringsW();
    if (_Src != (LPWCH)0x0) {
      DAT_1400117ec = 1;
      goto LAB_14000635f;
    }
    DVar3 = GetLastError();
    if (DVar3 == 0x78) {
      DAT_1400117ec = 2;
      goto LAB_1400063c9;
    }
  }
  if (DAT_1400117ec != 1) {
    if ((DAT_1400117ec != 2) && (DAT_1400117ec != 0)) {
      return (LPWSTR)0x0;
    }
LAB_1400063c9:
    pCVar8 = GetEnvironmentStrings();
    if (pCVar8 == (LPCH)0x0) {
      return (LPWSTR)0x0;
    }
    cVar1 = *pCVar8;
    pCVar10 = pCVar8;
    do {
      if (cVar1 == '\0') {
        pWVar7 = FUN_1400085d0((longlong)(iVar11 + 1),2);
        if (pWVar7 == (LPWSTR)0x0) {
          FreeEnvironmentStringsA(pCVar8);
          return (LPWSTR)0x0;
        }
        cVar1 = *pCVar8;
        lpWideCharStr = pWVar7;
        pCVar10 = pCVar8;
        do {
          if (cVar1 == '\0') {
            *lpWideCharStr = L'\0';
            FreeEnvironmentStringsA(pCVar8);
            return pWVar7;
          }
          iVar4 = MultiByteToWideChar(0,1,pCVar10,-1,lpWideCharStr,
                                      (iVar11 + 1) -
                                      (int)((longlong)lpWideCharStr - (longlong)pWVar7 >> 1));
          if (iVar4 == 0) {
            FUN_140002d30(pWVar7);
            FreeEnvironmentStringsA(pCVar8);
            return (LPWSTR)0x0;
          }
          uVar9 = 0xffffffffffffffff;
          pCVar12 = pCVar10;
          do {
            if (uVar9 == 0) break;
            uVar9 = uVar9 - 1;
            cVar1 = *pCVar12;
            pCVar12 = pCVar12 + 1;
          } while (cVar1 != '\0');
          pCVar10 = pCVar10 + ~uVar9;
          uVar9 = 0xffffffffffffffff;
          pWVar13 = lpWideCharStr;
          do {
            if (uVar9 == 0) break;
            uVar9 = uVar9 - 1;
            WVar2 = *pWVar13;
            pWVar13 = pWVar13 + 1;
          } while (WVar2 != L'\0');
          cVar1 = *pCVar10;
          lpWideCharStr = lpWideCharStr + ~uVar9;
        } while( true );
      }
      iVar4 = MultiByteToWideChar(0,1,pCVar10,-1,(LPWSTR)0x0,0);
      if (iVar4 == 0) {
        return (LPWSTR)0x0;
      }
      uVar9 = 0xffffffffffffffff;
      iVar11 = iVar11 + iVar4;
      pCVar12 = pCVar10;
      do {
        if (uVar9 == 0) break;
        uVar9 = uVar9 - 1;
        cVar1 = *pCVar12;
        pCVar12 = pCVar12 + 1;
      } while (cVar1 != '\0');
      pCVar10 = pCVar10 + ~uVar9;
      cVar1 = *pCVar10;
    } while( true );
  }
  _Src = GetEnvironmentStringsW();
  if (_Src == (LPWCH)0x0) {
    return (LPWSTR)0x0;
  }
LAB_14000635f:
  WVar2 = *_Src;
  pWVar5 = _Src;
  while (WVar2 != L'\0') {
    do {
      pWVar6 = pWVar5;
      pWVar5 = pWVar6 + 1;
    } while (*pWVar5 != L'\0');
    pWVar5 = pWVar6 + 2;
    WVar2 = *pWVar5;
  }
  _Size = (size_t)(((int)pWVar5 - (int)_Src) + 2);
  pWVar7 = FUN_140008560(_Size);
  if (pWVar7 == (LPWSTR)0x0) {
    FreeEnvironmentStringsW(_Src);
    return (LPWSTR)0x0;
  }
  memcpy(pWVar7,_Src,_Size);
  FreeEnvironmentStringsW(_Src);
  return pWVar7;
}



/* FUN_1400064f0 @ 1400064f0 (280 bytes) */

LPWSTR FUN_1400064f0(void)

{
  DWORD DVar1;
  int iVar2;
  LPWSTR pWVar3;
  LPSTR lpMultiByteStr;
  
  if (DAT_1400117f0 == 0) {
    pWVar3 = GetCommandLineW();
    if (pWVar3 != (LPWSTR)0x0) {
      DAT_1400117f0 = 1;
                    /* WARNING: Could not recover jumptable at 0x000140006517. Too many branches */
                    /* WARNING: Treating indirect jump as call */
      pWVar3 = GetCommandLineW();
      return pWVar3;
    }
    DVar1 = GetLastError();
    if (DVar1 != 0x78) {
      return (LPWSTR)0x0;
    }
    DAT_1400117f0 = 2;
  }
  else {
    if (DAT_1400117f0 == 1) {
                    /* WARNING: Could not recover jumptable at 0x000140006545. Too many branches */
                    /* WARNING: Treating indirect jump as call */
      pWVar3 = GetCommandLineW();
      return pWVar3;
    }
    if (DAT_1400117f0 != 2) {
      return (LPWSTR)0x0;
    }
  }
  lpMultiByteStr = GetCommandLineA();
  iVar2 = MultiByteToWideChar(0,1,lpMultiByteStr,-1,(LPWSTR)0x0,0);
  if (iVar2 == 0) {
    return (LPWSTR)0x0;
  }
  pWVar3 = FUN_1400085d0((longlong)iVar2,2);
  if (pWVar3 != (LPWSTR)0x0) {
    iVar2 = MultiByteToWideChar(0,1,lpMultiByteStr,-1,pWVar3,iVar2);
    if (iVar2 != 0) {
      return pWVar3;
    }
    FUN_140002d30(pWVar3);
  }
  return (LPWSTR)0x0;
}



/* FUN_140006610 @ 140006610 (779 bytes) */

undefined8 FUN_140006610(void)

{
  UINT UVar1;
  DWORD DVar2;
  undefined8 *puVar3;
  undefined8 uVar4;
  ulonglong uVar5;
  HANDLE pvVar6;
  uint uVar7;
  longlong lVar8;
  longlong *plVar9;
  int iVar10;
  byte *pbVar11;
  UINT *pUVar12;
  UINT UVar13;
  _STARTUPINFOA local_88;
  
  GetStartupInfoA(&local_88);
  puVar3 = FUN_1400085d0(0x20,0x50);
  if (puVar3 == (undefined8 *)0x0) {
    uVar4 = 0xffffffff;
  }
  else {
    DAT_14001215c = 0x20;
    DAT_140012160 = puVar3;
    if (puVar3 < puVar3 + 0x140) {
      do {
        *(undefined1 *)(puVar3 + 1) = 0;
        *puVar3 = 0xffffffffffffffff;
        *(undefined1 *)((longlong)puVar3 + 9) = 10;
        *(undefined4 *)((longlong)puVar3 + 0xc) = 0;
        *(undefined1 *)(puVar3 + 7) = 0;
        *(undefined1 *)((longlong)puVar3 + 0x39) = 10;
        *(undefined1 *)((longlong)puVar3 + 0x3a) = 10;
        puVar3 = puVar3 + 10;
      } while (puVar3 < DAT_140012160 + 0x140);
    }
    if ((local_88.cbReserved2 != 0) && ((UINT *)local_88.lpReserved2 != (UINT *)0x0)) {
      UVar1 = *(UINT *)local_88.lpReserved2;
      pUVar12 = (UINT *)((longlong)local_88.lpReserved2 + 4);
      pbVar11 = (byte *)((longlong)pUVar12 + (longlong)(int)UVar1);
      UVar13 = 0x800;
      if ((int)UVar1 < 0x800) {
        UVar13 = UVar1;
      }
      lVar8 = 1;
      while ((int)DAT_14001215c < (int)UVar13) {
        puVar3 = FUN_1400085d0(0x20,0x50);
        if (puVar3 == (undefined8 *)0x0) {
          UVar13 = DAT_14001215c;
          break;
        }
        (&DAT_140012160)[lVar8] = puVar3;
        DAT_14001215c = DAT_14001215c + 0x20;
        if (puVar3 < puVar3 + 0x140) {
          do {
            *(undefined1 *)(puVar3 + 1) = 0;
            *puVar3 = 0xffffffffffffffff;
            *(undefined1 *)((longlong)puVar3 + 9) = 10;
            *(undefined4 *)((longlong)puVar3 + 0xc) = 0;
            *(byte *)(puVar3 + 7) = *(byte *)(puVar3 + 7) & 0x80;
            *(undefined1 *)((longlong)puVar3 + 0x39) = 10;
            *(undefined1 *)((longlong)puVar3 + 0x3a) = 10;
            puVar3 = puVar3 + 10;
          } while (puVar3 < (undefined8 *)((longlong)(&DAT_140012160)[lVar8] + 0xa00));
        }
        lVar8 = lVar8 + 1;
      }
      uVar7 = 0;
      if (0 < (int)UVar13) {
        do {
          pvVar6 = *(HANDLE *)pbVar11;
          if ((((pvVar6 != (HANDLE)0xffffffffffffffff) && (pvVar6 != (HANDLE)0xfffffffffffffffe)) &&
              ((*pUVar12 & 1) != 0)) &&
             (((*pUVar12 & 8) != 0 || (DVar2 = GetFileType(pvVar6), DVar2 != 0)))) {
            puVar3 = (undefined8 *)
                     ((ulonglong)(uVar7 & 0x1f) * 0x50 +
                     (longlong)(&DAT_140012160)[(longlong)(int)uVar7 >> 5]);
            *puVar3 = *(undefined8 *)pbVar11;
            *(byte *)(puVar3 + 1) = (byte)*pUVar12;
            uVar5 = FUN_14000a6d0(puVar3 + 2,4000);
            if ((int)uVar5 == 0) {
              return 0xffffffff;
            }
            *(int *)((longlong)puVar3 + 0xc) = *(int *)((longlong)puVar3 + 0xc) + 1;
          }
          uVar7 = uVar7 + 1;
          pUVar12 = (UINT *)((longlong)pUVar12 + 1);
          pbVar11 = pbVar11 + 8;
        } while ((int)uVar7 < (int)UVar13);
      }
    }
    iVar10 = 0;
    lVar8 = 0;
    do {
      plVar9 = DAT_140012160 + lVar8 * 10;
      if ((*plVar9 == -1) || (*plVar9 == -2)) {
        *(undefined1 *)(plVar9 + 1) = 0x81;
        if (lVar8 == 0) {
          DVar2 = 0xfffffff6;
        }
        else {
          DVar2 = (iVar10 == 1) - 0xc;
        }
        pvVar6 = GetStdHandle(DVar2);
        if (((pvVar6 == (HANDLE)0xffffffffffffffff) || (pvVar6 == (HANDLE)0x0)) ||
           (DVar2 = GetFileType(pvVar6), DVar2 == 0)) {
          *(byte *)(plVar9 + 1) = *(byte *)(plVar9 + 1) | 0x40;
          *plVar9 = -2;
        }
        else {
          *plVar9 = (longlong)pvVar6;
          if ((DVar2 & 0xff) == 2) {
            *(byte *)(plVar9 + 1) = *(byte *)(plVar9 + 1) | 0x40;
          }
          else if ((DVar2 & 0xff) == 3) {
            *(byte *)(plVar9 + 1) = *(byte *)(plVar9 + 1) | 8;
          }
          uVar5 = FUN_14000a6d0(plVar9 + 2,4000);
          if ((int)uVar5 == 0) {
            return 0xffffffff;
          }
          *(int *)((longlong)plVar9 + 0xc) = *(int *)((longlong)plVar9 + 0xc) + 1;
        }
      }
      else {
        *(byte *)(plVar9 + 1) = *(byte *)(plVar9 + 1) | 0x80;
      }
      iVar10 = iVar10 + 1;
      lVar8 = lVar8 + 1;
    } while (lVar8 < 3);
    SetHandleCount(DAT_14001215c);
    uVar4 = 0;
  }
  return uVar4;
}



/* FUN_140006920 @ 140006920 (26 bytes) */

undefined8 FUN_140006920(void)

{
  return 1;
}



/* FUN_140006940 @ 140006940 (62 bytes) */

/* WARNING: Removing unreachable block (ram,0x000140006960) */
/* WARNING: Removing unreachable block (ram,0x000140006968) */
/* WARNING: Removing unreachable block (ram,0x00014000696a) */

void FUN_140006940(void)

{
  return;
}



/* FUN_140006980 @ 140006980 (62 bytes) */

/* WARNING: Removing unreachable block (ram,0x0001400069a0) */
/* WARNING: Removing unreachable block (ram,0x0001400069a8) */
/* WARNING: Removing unreachable block (ram,0x0001400069aa) */

void FUN_140006980(void)

{
  return;
}



/* _heap_init @ 1400069c0 (81 bytes) */

/* Library Function - Single Match
    _heap_init
   
   Library: Visual Studio 2005 Release */

int __cdecl _heap_init(void)

{
  undefined4 local_res8 [8];
  
  DAT_1400117f8 = HeapCreate(0,0x1000,0);
  if (DAT_1400117f8 == (HANDLE)0x0) {
    return 0;
  }
  local_res8[0] = 2;
  HeapSetInformation(DAT_1400117f8,HeapCompatibilityInformation,local_res8,4);
  return 1;
}



/* FUN_140006a20 @ 140006a20 (187 bytes) */

void FUN_140006a20(void)

{
  _FILETIME _Var1;
  DWORD DVar2;
  DWORD DVar3;
  DWORD DVar4;
  _FILETIME local_res8;
  LARGE_INTEGER local_res10;
  
  local_res8.dwLowDateTime = 0;
  local_res8.dwHighDateTime = 0;
  if (DAT_140010db0 != 0x2b992ddfa232) {
    DAT_140010db8 = ~DAT_140010db0;
    return;
  }
  GetSystemTimeAsFileTime(&local_res8);
  _Var1 = local_res8;
  DVar2 = GetCurrentProcessId();
  DVar3 = GetCurrentThreadId();
  DVar4 = GetTickCount();
  QueryPerformanceCounter(&local_res10);
  DAT_140010db0 =
       (local_res10.QuadPart ^
       (ulonglong)_Var1 ^ (ulonglong)DVar2 ^ (ulonglong)DVar3 ^ (ulonglong)DVar4) & 0xffffffffffff;
  if (DAT_140010db0 == 0x2b992ddfa232) {
    DAT_140010db0 = 0x2b992ddfa233;
  }
  DAT_140010db8 = ~DAT_140010db0;
  return;
}



/* FUN_140006ae0 @ 140006ae0 (144 bytes) */

undefined4 FUN_140006ae0(longlong param_1,longlong param_2,longlong param_3)

{
  uint uVar1;
  longlong lVar2;
  uint uVar3;
  int *piVar4;
  
  if (param_1 == 0) {
    FUN_140008510();
  }
  uVar1 = *(uint *)(param_1 + 0x14);
  if ((longlong)*(int *)(param_1 + 0x18) + *(longlong *)(param_2 + 8) == 0) {
    FUN_140008510();
  }
  uVar3 = 0;
  if (uVar1 != 0) {
    lVar2 = *(longlong *)(param_2 + 8);
    piVar4 = (int *)(lVar2 + *(int *)(param_1 + 0x18));
    do {
      if (param_3 < *piVar4 + lVar2) break;
      uVar3 = uVar3 + 1;
      piVar4 = piVar4 + 2;
    } while (uVar3 < uVar1);
    if (uVar3 != 0) {
      return *(undefined4 *)
              ((longlong)*(int *)(param_1 + 0x18) + (ulonglong)(uVar3 - 1) * 8 + 4 + lVar2);
    }
  }
  return 0xffffffff;
}



/* FUN_140006b70 @ 140006b70 (144 bytes) */

undefined4 FUN_140006b70(longlong param_1,longlong *param_2)

{
  uint uVar1;
  longlong lVar2;
  longlong lVar3;
  uint uVar4;
  int *piVar5;
  
  lVar2 = *param_2;
  if (param_1 == 0) {
    FUN_140008510();
  }
  uVar1 = *(uint *)(param_1 + 0x14);
  if ((longlong)*(int *)(param_1 + 0x18) + param_2[1] == 0) {
    FUN_140008510();
  }
  uVar4 = 0;
  if (uVar1 != 0) {
    lVar3 = param_2[1];
    piVar5 = (int *)(lVar3 + *(int *)(param_1 + 0x18));
    do {
      if (lVar2 < *piVar5 + lVar3) break;
      uVar4 = uVar4 + 1;
      piVar5 = piVar5 + 2;
    } while (uVar4 < uVar1);
    if (uVar4 != 0) {
      return *(undefined4 *)
              (lVar3 + (ulonglong)(uVar4 - 1) * 8 + 4 + (longlong)*(int *)(param_1 + 0x18));
    }
  }
  return 0xffffffff;
}



/* FUN_140006c00 @ 140006c00 (146 bytes) */

int FUN_140006c00(longlong *param_1,longlong *param_2,longlong param_3)

{
  uint uVar1;
  longlong lVar2;
  longlong lVar3;
  int iVar4;
  uint uVar5;
  int *piVar6;
  
  iVar4 = *(int *)((longlong)*(int *)(param_3 + 0x1c) + *param_1);
  if (iVar4 == -2) {
    uVar1 = *(uint *)(param_3 + 0x14);
    lVar2 = *param_2;
    if ((longlong)*(int *)(param_3 + 0x18) + param_2[1] == 0) {
      FUN_140008510();
    }
    uVar5 = 0;
    if (uVar1 != 0) {
      lVar3 = param_2[1];
      piVar6 = (int *)(lVar3 + *(int *)(param_3 + 0x18));
      do {
        if (lVar2 < *piVar6 + lVar3) break;
        uVar5 = uVar5 + 1;
        piVar6 = piVar6 + 2;
      } while (uVar5 < uVar1);
      if (uVar5 != 0) {
        return *(int *)((longlong)*(int *)(param_3 + 0x18) + (ulonglong)(uVar5 - 1) * 8 + 4 + lVar3)
        ;
      }
    }
    iVar4 = -1;
  }
  return iVar4;
}



/* FUN_140006ca0 @ 140006ca0 (12 bytes) */

void FUN_140006ca0(longlong *param_1,undefined8 param_2,longlong param_3,undefined4 param_4)

{
  *(undefined4 *)((longlong)*(int *)(param_3 + 0x1c) + *param_1) = param_4;
  return;
}



/* __SetUnwindTryBlock @ 140006cb0 (59 bytes) */

/* Library Function - Single Match
    void __cdecl __SetUnwindTryBlock(unsigned __int64 * __ptr64,struct _xDISPATCHER_CONTEXT *
   __ptr64,struct _s_FuncInfo const * __ptr64,int)
   
   Libraries: Visual Studio 2008 Release, Visual Studio 2010 Release, Visual Studio 2012 Release */

void __cdecl
__SetUnwindTryBlock(__uint64 *param_1,_xDISPATCHER_CONTEXT *param_2,_s_FuncInfo *param_3,int param_4
                   )

{
  longlong *plVar1;
  longlong local_res18 [2];
  
  plVar1 = FUN_140002520((longlong *)param_1,(DWORD64 *)param_2,(longlong)param_3,local_res18);
  if (*(int *)((longlong)param_3->dispUnwindHelp + 4 + *plVar1) < param_4) {
    *(int *)((longlong)param_3->dispUnwindHelp + 4 + *plVar1) = param_4;
  }
  return;
}



/* GetUnwindTryBlock @ 140006cf0 (41 bytes) */

/* Library Function - Multiple Matches With Same Base Name
    public: static int __cdecl __FrameHandler3::GetUnwindTryBlock(unsigned __int64 * __ptr64,struct
   _xDISPATCHER_CONTEXT * __ptr64,struct _s_FuncInfo const * __ptr64)
    int __cdecl __GetUnwindTryBlock(unsigned __int64 * __ptr64,struct _xDISPATCHER_CONTEXT *
   __ptr64,struct _s_FuncInfo const * __ptr64)
   
   Library: Visual Studio */

undefined4 GetUnwindTryBlock(longlong *param_1,DWORD64 *param_2,longlong param_3)

{
  longlong *plVar1;
  longlong local_res18 [2];
  
  plVar1 = FUN_140002520(param_1,param_2,param_3,local_res18);
  return *(undefined4 *)((longlong)*(int *)(param_3 + 0x1c) + 4 + *plVar1);
}



/* FUN_140006d30 @ 140006d30 (57 bytes) */

undefined8 * FUN_140006d30(undefined8 *param_1,uint param_2)

{
  *param_1 = std::bad_exception::vftable;
  FUN_140001d00(param_1);
  if ((param_2 & 1) != 0) {
    thunk_FUN_140002d30(param_1);
  }
  return param_1;
}



/* FUN_140006d70 @ 140006d70 (78 bytes) */

undefined8 FUN_140006d70(undefined8 *param_1)

{
  DWORD *pDVar1;
  
  if (*(int *)*param_1 == -0x1fbcb0b3) {
    pDVar1 = FUN_140003600();
    if (0 < (int)pDVar1[0x40]) {
      pDVar1 = FUN_140003600();
      pDVar1[0x40] = pDVar1[0x40] - 1;
    }
  }
  else if (*(int *)*param_1 == -0x1f928c9d) {
    pDVar1 = FUN_140003600();
    pDVar1[0x40] = 0;
                    /* WARNING: Subroutine does not return */
    terminate();
  }
  return 0;
}



/* FUN_140006dc0 @ 140006dc0 (372 bytes) */

void FUN_140006dc0(longlong *param_1,longlong *param_2,longlong param_3,int param_4)

{
  int iVar1;
  int iVar2;
  undefined8 uVar3;
  DWORD *pDVar4;
  longlong lVar5;
  longlong lVar6;
  
  iVar2 = FUN_140006c00(param_1,param_2,param_3);
  uVar3 = FUN_140002630();
  pDVar4 = FUN_140003600();
  pDVar4[0x40] = pDVar4[0x40] + 1;
  while ((iVar2 != -1 && (param_4 < iVar2))) {
    if ((iVar2 < 0) || (*(int *)(param_3 + 4) <= iVar2)) {
      FUN_140008510();
    }
    lVar6 = (longlong)iVar2;
    lVar5 = FUN_140002630();
    iVar2 = *(int *)((longlong)*(int *)(param_3 + 8) + lVar5 + lVar6 * 8);
    lVar5 = FUN_140002630();
    if (*(int *)((longlong)*(int *)(param_3 + 8) + 4 + lVar5 + lVar6 * 8) != 0) {
      lVar5 = FUN_140002630();
      iVar1 = *(int *)((longlong)*(int *)(param_3 + 8) + 4 + lVar5 + lVar6 * 8);
      lVar5 = FUN_140002630();
      if (lVar5 + iVar1 != 0) {
        FUN_140006ca0(param_1,param_2,param_3,iVar2);
        lVar5 = FUN_140002630();
        if (*(int *)((longlong)*(int *)(param_3 + 8) + 4 + lVar5 + lVar6 * 8) != 0) {
          FUN_140002630();
          FUN_140002630();
        }
        _CallSettingFrame();
        FUN_140002670(uVar3);
      }
    }
  }
  pDVar4 = FUN_140003600();
  if (0 < (int)pDVar4[0x40]) {
    pDVar4 = FUN_140003600();
    pDVar4[0x40] = pDVar4[0x40] - 1;
  }
  if ((iVar2 != -1) && (param_4 < iVar2)) {
    FUN_140008510();
  }
  FUN_140006ca0(param_1,param_2,param_3,iVar2);
  return;
}



/* FUN_140006f60 @ 140006f60 (20 bytes) */

void FUN_140006f60(undefined8 *param_1)

{
  FUN_140006d70(param_1);
  return;
}



/* FUN_140006f80 @ 140006f80 (41 bytes) */

void FUN_140006f80(void)

{
  DWORD *pDVar1;
  
  pDVar1 = FUN_140003600();
  if (0 < (int)pDVar1[0x40]) {
    pDVar1 = FUN_140003600();
    pDVar1[0x40] = pDVar1[0x40] - 1;
  }
  return;
}



/* ExFilterRethrow @ 140006fb0 (172 bytes) */

/* Library Function - Single Match
    int __cdecl ExFilterRethrow(struct _EXCEPTION_POINTERS * __ptr64,struct EHExceptionRecord *
   __ptr64,int * __ptr64)
   
   Library: Visual Studio 2005 Release */

int __cdecl ExFilterRethrow(_EXCEPTION_POINTERS *param_1,EHExceptionRecord *param_2,int *param_3)

{
  int iVar1;
  PEXCEPTION_RECORD pEVar2;
  DWORD *pDVar3;
  
  pEVar2 = param_1->ExceptionRecord;
  *param_3 = 0;
  if (pEVar2->ExceptionCode == 0xe06d7363) {
    if ((pEVar2->NumberParameters == 4) &&
       ((((iVar1 = (int)pEVar2->ExceptionInformation[0], iVar1 == 0x19930520 ||
          (iVar1 == 0x19930521)) || (iVar1 == 0x19930522)) &&
        (pEVar2->ExceptionInformation[1] == *(ULONG_PTR *)(param_2 + 0x28))))) {
      *param_3 = 1;
    }
    if ((((pEVar2->ExceptionCode == 0xe06d7363) && (pEVar2->NumberParameters == 4)) &&
        ((iVar1 = (int)pEVar2->ExceptionInformation[0], iVar1 == 0x19930520 ||
         ((iVar1 == 0x19930521 || (iVar1 == 0x19930522)))))) &&
       (pEVar2->ExceptionInformation[2] == 0)) {
      pDVar3 = FUN_140003600();
      pDVar3[0xb4] = 1;
      *param_3 = 1;
      return 1;
    }
  }
  return 0;
}



/* __DestructExceptionObject @ 140007060 (63 bytes) */

/* Library Function - Single Match
    __DestructExceptionObject
   
   Library: Visual Studio 2005 Release */

void __DestructExceptionObject(int *param_1)

{
  int iVar1;
  
  if ((((param_1 != (int *)0x0) && (*param_1 == -0x1f928c9d)) && (*(longlong *)(param_1 + 0xc) != 0)
      ) && (iVar1 = *(int *)(*(longlong *)(param_1 + 0xc) + 4), iVar1 != 0)) {
    (*(code *)(*(longlong *)(param_1 + 0xe) + (longlong)iVar1))(*(undefined8 *)(param_1 + 10));
  }
  return;
}



/* FUN_1400070b0 @ 1400070b0 (23 bytes) */

bool FUN_1400070b0(undefined8 param_1,longlong param_2)

{
  return *(char *)(param_2 + 0x38) != '\0';
}



/* __AdjustPointer @ 1400070d0 (37 bytes) */

/* Library Function - Single Match
    __AdjustPointer
   
   Library: Visual Studio 2005 Release */

longlong __AdjustPointer(longlong param_1,int *param_2)

{
  longlong lVar1;
  
  lVar1 = *param_2 + param_1;
  if (-1 < param_2[1]) {
    lVar1 = lVar1 + (longlong)*(int *)((longlong)param_2[2] + *(longlong *)(param_2[1] + param_1)) +
                    (longlong)param_2[1];
  }
  return lVar1;
}



/* FUN_140007100 @ 140007100 (579 bytes) */

undefined1 FUN_140007100(longlong param_1,int *param_2)

{
  char cVar1;
  char cVar2;
  uint uVar3;
  uint *puVar4;
  longlong lVar5;
  longlong lVar6;
  char *pcVar7;
  int iVar8;
  undefined1 uVar9;
  byte *pbVar10;
  int iVar11;
  byte *pbVar12;
  int *piVar13;
  int iVar14;
  longlong lVar15;
  undefined1 local_res18;
  
  if (param_2 == (int *)0x0) {
    FUN_140008510();
                    /* WARNING: Subroutine does not return */
    terminate();
  }
  uVar9 = 0;
  iVar14 = 0;
  local_res18 = 0;
  if (0 < *param_2) {
    lVar15 = 0;
    do {
      lVar5 = FUN_140002650();
      piVar13 = (int *)(lVar5 + 4 + (longlong)*(int *)(*(longlong *)(param_1 + 0x30) + 0xc));
      lVar5 = FUN_140002650();
      iVar11 = *(int *)(lVar5 + *(int *)(*(longlong *)(param_1 + 0x30) + 0xc));
      if (0 < iVar11) {
        do {
          lVar5 = FUN_140002650();
          puVar4 = *(uint **)(param_1 + 0x30);
          pbVar10 = (byte *)(lVar5 + *piVar13);
          lVar5 = FUN_140002630();
          pbVar12 = (byte *)((longlong)param_2[1] + lVar5 + lVar15);
          if (*(int *)(pbVar12 + 4) == 0) {
LAB_1400072ed:
            uVar9 = 1;
            local_res18 = 1;
            goto LAB_14000730b;
          }
          iVar8 = *(int *)(pbVar12 + 4);
          lVar5 = FUN_140002630();
          if (lVar5 + iVar8 == 0) {
            uVar9 = 1;
            local_res18 = 1;
            goto LAB_14000730b;
          }
          if (iVar8 == 0) {
            lVar5 = 0;
            iVar8 = 0;
          }
          else {
            iVar8 = *(int *)(pbVar12 + 4);
            lVar5 = FUN_140002630();
            lVar5 = iVar8 + lVar5;
          }
          if (*(char *)(lVar5 + 0x10) == '\0') {
            uVar9 = 1;
            local_res18 = 1;
            goto LAB_14000730b;
          }
          if (iVar8 == 0) {
            lVar5 = 0;
          }
          else {
            lVar5 = FUN_140002630();
            lVar5 = lVar5 + *(int *)(pbVar12 + 4);
          }
          lVar6 = FUN_140002650();
          if (lVar5 == lVar6 + *(int *)(pbVar10 + 4)) {
LAB_140007268:
            if (((((*pbVar10 & 2) == 0) || ((*pbVar12 & 8) != 0)) &&
                ((uVar3 = *puVar4, (uVar3 & 1) == 0 || ((*pbVar12 & 1) != 0)))) &&
               (((uVar3 & 4) == 0 || ((*pbVar12 & 4) != 0)))) {
              if ((uVar3 & 2) == 0) goto LAB_1400072ed;
              if ((*pbVar12 & 2) != 0) {
                uVar9 = 1;
                local_res18 = 1;
                goto LAB_14000730b;
              }
            }
          }
          else {
            if (*(int *)(pbVar12 + 4) == 0) {
              lVar5 = 0;
            }
            else {
              lVar5 = FUN_140002630();
              lVar5 = lVar5 + *(int *)(pbVar12 + 4);
            }
            lVar6 = FUN_140002650();
            pcVar7 = (char *)(lVar5 + 0x10);
            lVar5 = (lVar6 + 0x10 + (longlong)*(int *)(pbVar10 + 4)) - (longlong)pcVar7;
            do {
              cVar1 = *pcVar7;
              cVar2 = pcVar7[lVar5];
              if (cVar1 != cVar2) break;
              pcVar7 = pcVar7 + 1;
            } while (cVar2 != '\0');
            if (cVar1 == cVar2) goto LAB_140007268;
          }
          iVar11 = iVar11 + -1;
          piVar13 = piVar13 + 1;
        } while (0 < iVar11);
        uVar9 = local_res18;
      }
LAB_14000730b:
      iVar14 = iVar14 + 1;
      lVar15 = lVar15 + 0x14;
    } while (iVar14 < *param_2);
  }
  return uVar9;
}



/* FUN_140007350 @ 140007350 (138 bytes) */

ulonglong FUN_140007350(int *param_1)

{
  int iVar1;
  bool bVar2;
  ulonglong in_RAX;
  longlong lVar3;
  type_info *this;
  undefined7 extraout_var;
  longlong lVar4;
  int iVar5;
  
  iVar5 = 0;
  if (0 < *param_1) {
    lVar4 = 0;
    do {
      lVar3 = FUN_140002630();
      if (*(int *)((longlong)param_1[1] + 4 + lVar3 + lVar4) == 0) {
        this = (type_info *)0x0;
      }
      else {
        lVar3 = FUN_140002630();
        iVar1 = *(int *)((longlong)param_1[1] + 4 + lVar3 + lVar4);
        lVar3 = FUN_140002630();
        this = (type_info *)(lVar3 + iVar1);
      }
      bVar2 = type_info::operator==(this,(type_info *)&std::bad_exception::RTTI_Type_Descriptor);
      in_RAX = CONCAT71(extraout_var,bVar2);
      if (bVar2) {
        return CONCAT71(extraout_var,1);
      }
      iVar5 = iVar5 + 1;
      lVar4 = lVar4 + 0x14;
    } while (iVar5 < *param_1);
  }
  return in_RAX & 0xffffffffffffff00;
}



/* FUN_1400073e0 @ 1400073e0 (413 bytes) */

undefined8 FUN_1400073e0(longlong param_1)

{
  int iVar1;
  undefined8 uVar2;
  undefined8 uVar3;
  int *piVar4;
  longlong lVar5;
  longlong *plVar6;
  DWORD *pDVar7;
  undefined8 *puVar8;
  undefined8 uVar9;
  undefined8 uVar10;
  undefined8 local_48 [2];
  
  pDVar7 = FUN_140003600();
  uVar2 = *(undefined8 *)(pDVar7 + 0x3e);
  pDVar7 = FUN_140003600();
  uVar3 = *(undefined8 *)(pDVar7 + 0x3c);
  piVar4 = *(int **)(param_1 + 0x50);
  lVar5 = *(longlong *)(param_1 + 0x48);
  uVar9 = *(undefined8 *)(param_1 + 0x40);
  plVar6 = *(longlong **)(param_1 + 0x28);
  pDVar7 = FUN_140003600();
  *(int **)(pDVar7 + 0x3c) = piVar4;
  pDVar7 = FUN_140003600();
  *(undefined8 *)(pDVar7 + 0x3e) = uVar9;
  pDVar7 = FUN_140003600();
  puVar8 = _CreateFrameInfo(local_48,*(undefined8 *)(*(longlong *)(pDVar7 + 0x3c) + 0x28));
  if (*(longlong *)(param_1 + 0x58) != 0) {
    pDVar7 = FUN_140003600();
    uVar9 = *(undefined8 *)(pDVar7 + 0x4e);
    pDVar7 = FUN_140003600();
    *(undefined8 *)(pDVar7 + 0x3c) = uVar9;
  }
  uVar9 = _CallSettingFrame();
  FUN_140002bd0((longlong)puVar8);
  if ((((*piVar4 == -0x1f928c9d) && (piVar4[6] == 4)) &&
      ((iVar1 = piVar4[8], iVar1 == 0x19930520 || ((iVar1 == 0x19930521 || (iVar1 == 0x19930522)))))
      ) && (uVar10 = _IsExceptionObjectToBeDestroyed(*(longlong *)(piVar4 + 10)), (int)uVar10 != 0))
  {
    __DestructExceptionObject(piVar4);
  }
  pDVar7 = FUN_140003600();
  *(undefined8 *)(pDVar7 + 0x3c) = uVar3;
  pDVar7 = FUN_140003600();
  *(undefined8 *)(pDVar7 + 0x3e) = uVar2;
  *(undefined8 *)((longlong)*(int *)(lVar5 + 0x1c) + *plVar6) = 0xfffffffffffffffe;
  return uVar9;
}



/* FUN_140007610 @ 140007610 (35 bytes) */

void FUN_140007610(_EXCEPTION_POINTERS *param_1,longlong param_2)

{
  *(_EXCEPTION_POINTERS **)(param_2 + 0x58) = param_1;
  ExFilterRethrow(param_1,*(EHExceptionRecord **)(param_2 + 0xb8),(int *)(param_2 + 0x20));
  return;
}



/* FUN_140007640 @ 140007640 (135 bytes) */

void FUN_140007640(undefined8 param_1,longlong param_2)

{
  int iVar1;
  int *piVar2;
  undefined8 uVar3;
  DWORD *pDVar4;
  
  FUN_140002bd0(*(longlong *)(param_2 + 0x30));
  if ((((*(int *)(param_2 + 0x20) == 0) &&
       (piVar2 = *(int **)(param_2 + 0xb8), *piVar2 == -0x1f928c9d)) && (piVar2[6] == 4)) &&
     (((iVar1 = piVar2[8], iVar1 == 0x19930520 || (iVar1 == 0x19930521)) || (iVar1 == 0x19930522))))
  {
    uVar3 = _IsExceptionObjectToBeDestroyed(*(longlong *)(piVar2 + 10));
    if ((int)uVar3 != 0) {
      __DestructExceptionObject(piVar2);
    }
  }
  pDVar4 = FUN_140003600();
  *(undefined8 *)(pDVar4 + 0x3c) = *(undefined8 *)(param_2 + 0xc0);
  pDVar4 = FUN_140003600();
  *(undefined8 *)(pDVar4 + 0x3e) = *(undefined8 *)(param_2 + 0x28);
  return;
}



/* FUN_1400076d0 @ 1400076d0 (545 bytes) */

char FUN_1400076d0(longlong param_1,longlong *param_2,uint *param_3,byte *param_4)

{
  uint uVar1;
  bool bVar2;
  longlong lVar3;
  undefined7 extraout_var;
  undefined7 extraout_var_00;
  undefined7 extraout_var_01;
  undefined7 extraout_var_02;
  undefined7 extraout_var_03;
  undefined7 extraout_var_04;
  undefined7 extraout_var_05;
  undefined7 extraout_var_06;
  undefined7 extraout_var_07;
  void *_Src;
  size_t _Size;
  
  if (param_3[1] != 0) {
    uVar1 = param_3[1];
    lVar3 = FUN_140002630();
    if ((int)uVar1 + lVar3 != 0) {
      if (uVar1 == 0) {
        lVar3 = 0;
      }
      else {
        lVar3 = FUN_140002630();
        lVar3 = lVar3 + (int)param_3[1];
      }
      if ((*(char *)(lVar3 + 0x10) != '\0') && ((param_3[2] != 0 || ((int)*param_3 < 0)))) {
        if (-1 < (int)*param_3) {
          param_2 = (longlong *)((longlong)(int)param_3[2] + *param_2);
        }
        if ((*param_3 & 8) != 0) {
          bVar2 = FUN_14000a930(*(longlong *)(param_1 + 0x28));
          if (((int)CONCAT71(extraout_var,bVar2) == 0) ||
             (bVar2 = FUN_14000a930((longlong)param_2), (int)CONCAT71(extraout_var_00,bVar2) == 0))
          {
            FUN_140008510();
            return '\0';
          }
          lVar3 = *(longlong *)(param_1 + 0x28);
          *param_2 = lVar3;
          lVar3 = __AdjustPointer(lVar3,(int *)(param_4 + 8));
          *param_2 = lVar3;
          return '\0';
        }
        if ((*param_4 & 1) == 0) {
          if ((*(int *)(param_4 + 0x18) == 0) ||
             (lVar3 = FUN_140002650(), lVar3 + *(int *)(param_4 + 0x18) == 0)) {
            bVar2 = FUN_14000a930(*(longlong *)(param_1 + 0x28));
            if (((int)CONCAT71(extraout_var_06,bVar2) == 0) ||
               (bVar2 = FUN_14000a930((longlong)param_2), (int)CONCAT71(extraout_var_07,bVar2) == 0)
               ) {
              FUN_140008510();
              return '\0';
            }
            _Size = (size_t)*(int *)(param_4 + 0x14);
            _Src = (void *)__AdjustPointer(*(longlong *)(param_1 + 0x28),(int *)(param_4 + 8));
            memcpy(param_2,_Src,_Size);
            return '\0';
          }
          bVar2 = FUN_14000a930(*(longlong *)(param_1 + 0x28));
          if (((int)CONCAT71(extraout_var_03,bVar2) != 0) &&
             (bVar2 = FUN_14000a930((longlong)param_2), (int)CONCAT71(extraout_var_04,bVar2) != 0))
          {
            if (*(int *)(param_4 + 0x18) == 0) {
              lVar3 = 0;
            }
            else {
              lVar3 = FUN_140002650();
              lVar3 = lVar3 + *(int *)(param_4 + 0x18);
            }
            bVar2 = FUN_14000a930(lVar3);
            if ((int)CONCAT71(extraout_var_05,bVar2) != 0) {
              return ((*param_4 & 4) != 0) + '\x01';
            }
          }
          FUN_140008510();
          return '\0';
        }
        bVar2 = FUN_14000a930(*(longlong *)(param_1 + 0x28));
        if (((int)CONCAT71(extraout_var_01,bVar2) == 0) ||
           (bVar2 = FUN_14000a930((longlong)param_2), (int)CONCAT71(extraout_var_02,bVar2) == 0)) {
          FUN_140008510();
          return '\0';
        }
        memcpy(param_2,*(void **)(param_1 + 0x28),(longlong)*(int *)(param_4 + 0x14));
        if (*(int *)(param_4 + 0x14) != 8) {
          return '\0';
        }
        if (*param_2 == 0) {
          return '\0';
        }
        lVar3 = __AdjustPointer(*param_2,(int *)(param_4 + 8));
        *param_2 = lVar3;
        return '\0';
      }
    }
  }
  return '\0';
}



/* FUN_140007900 @ 140007900 (174 bytes) */

void FUN_140007900(longlong param_1,longlong *param_2,uint *param_3,byte *param_4)

{
  char cVar1;
  int iVar2;
  undefined7 extraout_var;
  longlong lVar3;
  longlong *plVar4;
  code *pcVar5;
  
  if ((int)*param_3 < 0) {
    plVar4 = param_2;
  }
  else {
    plVar4 = (longlong *)((longlong)(int)param_3[2] + *param_2);
  }
  cVar1 = FUN_1400076d0(param_1,param_2,param_3,param_4);
  iVar2 = (int)CONCAT71(extraout_var,cVar1);
  if (iVar2 == 1) {
    if (*(int *)(param_4 + 0x18) == 0) {
      pcVar5 = (code *)0x0;
    }
    else {
      lVar3 = FUN_140002650();
      pcVar5 = (code *)(*(int *)(param_4 + 0x18) + lVar3);
    }
    lVar3 = __AdjustPointer(*(longlong *)(param_1 + 0x28),(int *)(param_4 + 8));
    (*pcVar5)(plVar4,lVar3);
  }
  else if (iVar2 == 2) {
    if (*(int *)(param_4 + 0x18) == 0) {
      pcVar5 = (code *)0x0;
    }
    else {
      lVar3 = FUN_140002650();
      pcVar5 = (code *)(lVar3 + *(int *)(param_4 + 0x18));
    }
    lVar3 = __AdjustPointer(*(longlong *)(param_1 + 0x28),(int *)(param_4 + 8));
    (*pcVar5)(plVar4,lVar3,1);
  }
  return;
}



/* FUN_1400079c0 @ 1400079c0 (631 bytes) */

void FUN_1400079c0(int *param_1,longlong *param_2,ULONG_PTR param_3,DWORD64 *param_4,
                  ULONG_PTR param_5,int param_6,uint param_7)

{
  int iVar1;
  int iVar2;
  DWORD *pDVar3;
  INT_PTR IVar4;
  undefined8 uVar5;
  int *piVar6;
  longlong lVar7;
  longlong *plVar8;
  longlong lVar9;
  uint local_res8 [2];
  uint local_48 [2];
  longlong local_40;
  
  if (*param_1 != -0x7ffffffd) {
    pDVar3 = FUN_140003600();
    if (*(longlong *)(pDVar3 + 0x38) != 0) {
      pDVar3 = FUN_140003600();
      IVar4 = FUN_140003220();
      if (((*(longlong *)(pDVar3 + 0x38) != IVar4) && (*param_1 != -0x1fbcb0b3)) &&
         (uVar5 = FUN_140002940(param_1,param_2,param_3), (int)uVar5 != 0)) {
        return;
      }
    }
    if (*(int *)(param_5 + 0xc) == 0) {
      FUN_140008510();
    }
    piVar6 = (int *)FUN_1400029f0(param_2,param_5,(ulonglong)param_7,param_6,local_res8,
                                  (int *)local_48,(longlong *)param_4);
    if (local_res8[0] < local_48[0]) {
      do {
        if ((*piVar6 <= param_6) && (param_6 <= piVar6[1])) {
          lVar7 = FUN_140002630();
          if (*(int *)(lVar7 + -0x10 + (longlong)piVar6[4] + (longlong)piVar6[3] * 0x14) != 0) {
            lVar7 = FUN_140002630();
            iVar1 = *(int *)(lVar7 + -0x10 + (longlong)piVar6[4] + (longlong)piVar6[3] * 0x14);
            lVar7 = FUN_140002630();
            if (lVar7 + iVar1 != 0) {
              lVar7 = FUN_140002630();
              if (*(int *)(lVar7 + -0x10 + (longlong)piVar6[4] + (longlong)piVar6[3] * 0x14) == 0) {
                lVar7 = 0;
              }
              else {
                lVar7 = FUN_140002630();
                iVar1 = *(int *)(lVar7 + -0x10 + (longlong)piVar6[4] + (longlong)piVar6[3] * 0x14);
                lVar7 = FUN_140002630();
                lVar7 = lVar7 + iVar1;
              }
              if (*(char *)(lVar7 + 0x10) != '\0') goto LAB_140007bfc;
            }
          }
          lVar7 = FUN_140002630();
          if ((*(byte *)(lVar7 + -0x14 + (longlong)piVar6[4] + (longlong)piVar6[3] * 0x14) & 0x40)
              == 0) {
            lVar7 = FUN_140002630();
            iVar1 = piVar6[3];
            iVar2 = piVar6[4];
            plVar8 = FUN_140002520(param_2,param_4,param_5,&local_40);
            lVar9 = FUN_140002630();
            _UnwindNestedFrames(param_2,(ULONG_PTR)param_1,param_3,(ULONG_PTR)plVar8,
                                lVar9 + *(int *)(lVar7 + (longlong)(iVar1 + -1) * 0x14 +
                                                 (longlong)iVar2 + 0xc),*piVar6,param_5,param_4,0);
          }
        }
LAB_140007bfc:
        local_res8[0] = local_res8[0] + 1;
        piVar6 = piVar6 + 5;
      } while (local_res8[0] < local_48[0]);
    }
  }
  return;
}



/* FUN_140007c40 @ 140007c40 (1600 bytes) */

void FUN_140007c40(int *param_1,__uint64 *param_2,ULONG_PTR param_3,_xDISPATCHER_CONTEXT *param_4,
                  _s_FuncInfo *param_5,byte param_6,uint param_7)

{
  uint *puVar1;
  bool bVar2;
  char cVar3;
  char cVar4;
  int iVar5;
  int iVar6;
  DWORD *pDVar7;
  undefined7 extraout_var;
  ulonglong uVar8;
  longlong lVar9;
  longlong lVar10;
  longlong *plVar11;
  char *pcVar12;
  int *piVar13;
  uint uVar14;
  byte *pbVar15;
  uint *puVar16;
  char *local_res8;
  __uint64 *local_res10;
  ULONG_PTR local_res18;
  _xDISPATCHER_CONTEXT *local_res20;
  uint local_558;
  uint local_554;
  int local_550;
  int *local_548;
  longlong local_540;
  longlong local_538;
  undefined **local_530 [3];
  undefined1 local_518 [1240];
  
  cVar4 = '\0';
  local_res8 = (char *)((ulonglong)local_res8 & 0xffffffffffffff00);
  local_res10 = param_2;
  local_res18 = param_3;
  local_res20 = param_4;
  iVar5 = FUN_140006b70((longlong)param_5,(longlong *)param_4);
  local_550 = iVar5;
  FUN_140002520((longlong *)param_2,(DWORD64 *)param_4,(longlong)param_5,&local_540);
  iVar6 = GetUnwindTryBlock((longlong *)param_2,(DWORD64 *)param_4,(longlong)param_5);
  if (iVar6 < iVar5) {
    FUN_140006ca0(&local_540,param_4,(longlong)param_5,iVar5);
    __SetUnwindTryBlock(param_2,param_4,param_5,iVar5);
  }
  else {
    iVar5 = GetUnwindTryBlock((longlong *)param_2,(DWORD64 *)param_4,(longlong)param_5);
    local_550 = iVar5;
  }
  if ((iVar5 < -1) || (param_5->maxState <= iVar5)) {
    FUN_140008510();
  }
  if ((((*param_1 == -0x1f928c9d) && (param_1[6] == 4)) &&
      ((iVar6 = param_1[8], iVar6 == 0x19930520 || ((iVar6 == 0x19930521 || (iVar6 == 0x19930522))))
      )) && (*(longlong *)(param_1 + 0xc) == 0)) {
    pDVar7 = FUN_140003600();
    if (*(longlong *)(pDVar7 + 0x3c) == 0) {
      return;
    }
    pDVar7 = FUN_140003600();
    param_1 = *(int **)(pDVar7 + 0x3c);
    pDVar7 = FUN_140003600();
    param_3 = *(ULONG_PTR *)(pDVar7 + 0x3e);
    local_res18 = param_3;
    FUN_140002690(*(undefined8 *)(param_1 + 0xe));
    bVar2 = FUN_14000a930((longlong)param_1);
    if ((int)CONCAT71(extraout_var,bVar2) == 0) {
      FUN_140008510();
    }
    if (((*param_1 == -0x1f928c9d) && (param_1[6] == 4)) &&
       (((iVar6 = param_1[8], iVar6 == 0x19930520 ||
         ((iVar6 == 0x19930521 || (iVar6 == 0x19930522)))) && (*(longlong *)(param_1 + 0xc) == 0))))
    {
      FUN_140008510();
    }
    pDVar7 = FUN_140003600();
    if (*(longlong *)(pDVar7 + 0x42) != 0) {
      pDVar7 = FUN_140003600();
      piVar13 = *(int **)(pDVar7 + 0x42);
      pDVar7 = FUN_140003600();
      pDVar7[0x42] = 0;
      pDVar7[0x43] = 0;
      cVar3 = FUN_140007100((longlong)param_1,piVar13);
      if (cVar3 == '\0') {
        uVar8 = FUN_140007350(piVar13);
        if ((char)uVar8 == '\0') {
                    /* WARNING: Subroutine does not return */
          terminate();
        }
        __DestructExceptionObject(param_1);
        local_res8 = "bad exception";
        FUN_140001ba0(local_530,&local_res8);
        local_530[0] = std::bad_exception::vftable;
                    /* WARNING: Subroutine does not return */
        _CxxThrowException(local_530,(ThrowInfo *)&DAT_14000f028);
      }
      param_3 = local_res18;
    }
  }
  if (((*param_1 == -0x1f928c9d) && (param_1[6] == 4)) &&
     ((iVar6 = param_1[8], iVar6 == 0x19930520 || ((iVar6 == 0x19930521 || (iVar6 == 0x19930522)))))
     ) {
    if ((param_5->nTryBlocks != 0) &&
       (local_548 = (int *)FUN_1400029f0(param_2,(longlong)param_5,(ulonglong)param_7,iVar5,
                                         &local_558,(int *)&local_554,(longlong *)param_4),
       uVar14 = local_554, local_558 < local_554)) {
      do {
        piVar13 = local_548;
        if ((*local_548 <= iVar5) && (iVar5 <= local_548[1])) {
          lVar9 = FUN_140002630();
          iVar5 = piVar13[3];
          puVar16 = (uint *)(piVar13[4] + lVar9);
          if (iVar5 < 1) {
            cVar4 = (char)local_res8;
          }
          else {
            do {
              lVar9 = FUN_140002650();
              piVar13 = (int *)(lVar9 + 4 + (longlong)*(int *)(*(longlong *)(param_1 + 0xc) + 0xc));
              lVar9 = FUN_140002650();
              param_2 = local_res10;
              param_4 = local_res20;
              for (iVar6 = *(int *)(lVar9 + *(int *)(*(longlong *)(param_1 + 0xc) + 0xc));
                  local_res10 = param_2, local_res20 = param_4, 0 < iVar6; iVar6 = iVar6 + -1) {
                lVar9 = FUN_140002650();
                puVar1 = *(uint **)(param_1 + 0xc);
                pbVar15 = (byte *)(lVar9 + *piVar13);
                if (puVar16[1] == 0) {
LAB_14000807c:
                  param_4 = local_res20;
                  param_2 = local_res10;
                  local_res8 = (char *)CONCAT71(local_res8._1_7_,1);
                  plVar11 = FUN_140002520((longlong *)local_res10,(DWORD64 *)local_res20,
                                          (longlong)param_5,&local_538);
                  if (pbVar15 != (byte *)0x0) {
                    FUN_140007900((longlong)param_1,plVar11,puVar16,pbVar15);
                  }
                  lVar9 = FUN_140002630();
                  _UnwindNestedFrames(param_2,(ULONG_PTR)param_1,local_res18,(ULONG_PTR)plVar11,
                                      lVar9 + (int)puVar16[3],*local_548,(ULONG_PTR)param_5,
                                      (undefined8 *)param_4,param_6);
                  piVar13 = local_548;
                  cVar4 = '\x01';
                  goto LAB_140008122;
                }
                uVar14 = puVar16[1];
                lVar9 = FUN_140002630();
                if (lVar9 + (int)uVar14 == 0) goto LAB_14000807c;
                if (uVar14 == 0) {
                  lVar9 = 0;
                  uVar14 = 0;
                }
                else {
                  uVar14 = puVar16[1];
                  lVar9 = FUN_140002630();
                  lVar9 = lVar9 + (int)uVar14;
                }
                if (*(char *)(lVar9 + 0x10) == '\0') goto LAB_14000807c;
                if (uVar14 == 0) {
                  lVar9 = 0;
                }
                else {
                  lVar9 = FUN_140002630();
                  lVar9 = (int)puVar16[1] + lVar9;
                }
                lVar10 = FUN_140002650();
                if (lVar9 == lVar10 + *(int *)(pbVar15 + 4)) {
LAB_140008008:
                  if ((((((*pbVar15 & 2) == 0) || ((*puVar16 & 8) != 0)) &&
                       ((uVar14 = *puVar1, (uVar14 & 1) == 0 || ((*puVar16 & 1) != 0)))) &&
                      (((uVar14 & 4) == 0 || ((*puVar16 & 4) != 0)))) &&
                     (((uVar14 & 2) == 0 || ((*puVar16 & 2) != 0)))) goto LAB_14000807c;
                }
                else {
                  if (puVar16[1] == 0) {
                    lVar9 = 0;
                  }
                  else {
                    lVar9 = FUN_140002630();
                    lVar9 = (int)puVar16[1] + lVar9;
                  }
                  lVar10 = FUN_140002650();
                  pcVar12 = (char *)(lVar9 + 0x10);
                  lVar9 = (lVar10 + 0x10 + (longlong)*(int *)(pbVar15 + 4)) - (longlong)pcVar12;
                  do {
                    cVar4 = *pcVar12;
                    cVar3 = pcVar12[lVar9];
                    if (cVar4 != cVar3) break;
                    pcVar12 = pcVar12 + 1;
                  } while (cVar3 != '\0');
                  if (cVar4 == cVar3) goto LAB_140008008;
                }
                piVar13 = piVar13 + 1;
                param_2 = local_res10;
                param_4 = local_res20;
              }
              iVar5 = iVar5 + -1;
              puVar16 = puVar16 + 5;
            } while (0 < iVar5);
            piVar13 = local_548;
            cVar4 = (char)local_res8;
          }
LAB_140008122:
          iVar5 = local_550;
          uVar14 = local_554;
        }
        local_558 = local_558 + 1;
        local_548 = piVar13 + 5;
      } while (local_558 < uVar14);
      if (cVar4 != '\0') goto LAB_140008212;
    }
    if ((0x19930520 < (param_5->magicNumber_and_bbtFlags & 0x1fffffff)) &&
       (param_5->dispESTypeList != 0)) {
      iVar5 = param_5->dispESTypeList;
      lVar9 = FUN_140002630();
      if (lVar9 + iVar5 != 0) {
        if (iVar5 == 0) {
          piVar13 = (int *)0x0;
        }
        else {
          lVar9 = FUN_140002630();
          piVar13 = (int *)(lVar9 + (int)param_5->dispESTypeList);
        }
        cVar4 = FUN_140007100((longlong)param_1,piVar13);
        if (cVar4 == '\0') {
          plVar11 = FUN_140002520((longlong *)param_2,(DWORD64 *)param_4,(longlong)param_5,
                                  (longlong *)&local_res8);
          pDVar7 = FUN_140003600();
          *(undefined1 **)(pDVar7 + 0x44) = local_518;
          _UnwindNestedFrames(param_2,(ULONG_PTR)param_1,local_res18,(ULONG_PTR)plVar11,0,-1,
                              (ULONG_PTR)param_5,(undefined8 *)param_4,param_6);
        }
      }
    }
  }
  else if (param_5->nTryBlocks != 0) {
    if (param_6 != 0) {
                    /* WARNING: Subroutine does not return */
      terminate();
    }
    FUN_1400079c0(param_1,(longlong *)param_2,param_3,(DWORD64 *)param_4,(ULONG_PTR)param_5,iVar5,
                  param_7);
  }
LAB_140008212:
  pDVar7 = FUN_140003600();
  if (*(longlong *)(pDVar7 + 0x42) != 0) {
    FUN_140008510();
  }
  return;
}



/* FUN_140008290 @ 140008290 (33 bytes) */

undefined8 * FUN_140008290(undefined8 *param_1,longlong param_2)

{
  FUN_140001c50(param_1,param_2);
  *param_1 = std::bad_exception::vftable;
  return param_1;
}



/* FUN_1400082c0 @ 1400082c0 (539 bytes) */

undefined8
FUN_1400082c0(int *param_1,__uint64 *param_2,ULONG_PTR param_3,_xDISPATCHER_CONTEXT *param_4,
             _s_FuncInfo *param_5,uint param_6,undefined8 param_7,byte param_8)

{
  uint uVar1;
  int iVar2;
  DWORD *pDVar3;
  longlong lVar4;
  code *pcVar5;
  undefined8 uVar6;
  undefined8 in_stack_fffffffffffffff0;
  undefined4 uVar7;
  
  uVar7 = (undefined4)((ulonglong)in_stack_fffffffffffffff0 >> 0x20);
  pDVar3 = FUN_140003600();
  if (((((pDVar3[0xb4] != 0) || (iVar2 = *param_1, iVar2 == -0x1f928c9d)) ||
       ((iVar2 == -0x7fffffd7 &&
        ((param_1[6] == 0xf && (*(longlong *)(param_1 + 0x18) == 0x19930520)))))) ||
      (iVar2 == -0x7fffffda)) ||
     (((param_5->magicNumber_and_bbtFlags & 0x1fffffff) < 0x19930522 ||
      ((param_5->EHFlags & 1) == 0)))) {
    if ((param_1[1] & 0x66U) == 0) {
      if ((param_5->nTryBlocks != 0) ||
         (((0x19930520 < (param_5->magicNumber_and_bbtFlags & 0x1fffffff) &&
           (param_5->dispESTypeList != 0)) &&
          (lVar4 = FUN_140002630(), lVar4 + (int)param_5->dispESTypeList != 0)))) {
        if ((((*param_1 == -0x1f928c9d) && (2 < (uint)param_1[6])) &&
            (0x19930522 < (uint)param_1[8])) && (*(int *)(*(longlong *)(param_1 + 0xc) + 8) != 0)) {
          lVar4 = FUN_140002650();
          pcVar5 = (code *)(lVar4 + *(int *)(*(longlong *)(param_1 + 0xc) + 8));
          if (pcVar5 != (code *)0x0) {
            uVar6 = (*pcVar5)(param_1,param_2,param_3,param_4,param_5,param_6,param_7,
                              CONCAT44(uVar7,(uint)param_8));
            return uVar6;
          }
        }
        FUN_140007c40(param_1,param_2,param_3,param_4,param_5,param_8,param_6);
      }
    }
    else if ((param_5->maxState != 0) && (param_6 == 0)) {
      uVar1 = param_1[1] & 0x20;
      if ((uVar1 == 0) || (*param_1 != -0x7fffffda)) {
        if ((uVar1 == 0) || (*param_1 != -0x7fffffd7)) {
          FUN_1400026b0((longlong *)param_2,(DWORD64 *)param_4,(longlong)param_5);
        }
        else {
          iVar2 = param_1[0xe];
          if ((iVar2 < -1) || (param_5->maxState <= iVar2)) {
            FUN_140008510();
          }
          FUN_140006dc0(*(longlong **)(param_1 + 10),(longlong *)param_4,(longlong)param_5,iVar2);
        }
      }
      else {
        iVar2 = FUN_140006ae0((longlong)param_5,(longlong)param_4,*(longlong *)(param_3 + 0xf8));
        if ((iVar2 < -1) || (param_5->maxState <= iVar2)) {
          FUN_140008510();
        }
        FUN_140006dc0((longlong *)param_2,(longlong *)param_4,(longlong)param_5,iVar2);
      }
    }
  }
  return 1;
}



/* terminate @ 1400084e0 (30 bytes) */

/* Library Function - Single Match
    void __cdecl terminate(void)
   
   Libraries: Visual Studio 2005 Release, Visual Studio 2008 Release */

void __cdecl terminate(void)

{
  DWORD *pDVar1;
  
  pDVar1 = FUN_140003600();
  if (*(code **)(pDVar1 + 0x34) != (code *)0x0) {
    (**(code **)(pDVar1 + 0x34))();
  }
                    /* WARNING: Subroutine does not return */
  abort();
}



/* FUN_140008510 @ 140008510 (30 bytes) */

void FUN_140008510(void)

{
  code *pcVar1;
  
  pcVar1 = (code *)FUN_140003310(DAT_140011800);
  if (pcVar1 != (code *)0x0) {
    (*pcVar1)();
  }
                    /* WARNING: Subroutine does not return */
  terminate();
}



/* _initp_eh_hooks @ 140008540 (28 bytes) */

/* Library Function - Single Match
    _initp_eh_hooks
   
   Libraries: Visual Studio 2005 Release, Visual Studio 2008 Release */

void _initp_eh_hooks(void)

{
  DAT_140011800 = FUN_140003150(0x1400084e0);
  return;
}



/* FUN_140008560 @ 140008560 (112 bytes) */

LPVOID FUN_140008560(size_t param_1)

{
  LPVOID pvVar1;
  DWORD dwMilliseconds;
  
  dwMilliseconds = 0;
  while( true ) {
    pvVar1 = FUN_140002f70(param_1);
    if (pvVar1 != (LPVOID)0x0) {
      return pvVar1;
    }
    if (DAT_140011808 == 0) break;
    Sleep(dwMilliseconds);
    dwMilliseconds = dwMilliseconds + 1000;
    if (DAT_140011808 < dwMilliseconds) {
      dwMilliseconds = 0xffffffff;
    }
    if (dwMilliseconds == 0xffffffff) {
      return (LPVOID)0x0;
    }
  }
  return (LPVOID)0x0;
}



/* FUN_1400085d0 @ 1400085d0 (142 bytes) */

LPVOID FUN_1400085d0(ulonglong param_1,ulonglong param_2)

{
  LPVOID pvVar1;
  DWORD dwMilliseconds;
  
  dwMilliseconds = 0;
  while( true ) {
    pvVar1 = FUN_14000a940(param_1,param_2,(undefined4 *)0x0);
    if (pvVar1 != (LPVOID)0x0) {
      return pvVar1;
    }
    if (DAT_140011808 == 0) break;
    Sleep(dwMilliseconds);
    dwMilliseconds = dwMilliseconds + 1000;
    if (DAT_140011808 < dwMilliseconds) {
      dwMilliseconds = 0xffffffff;
    }
    if (dwMilliseconds == 0xffffffff) {
      return (LPVOID)0x0;
    }
  }
  return (LPVOID)0x0;
}



/* FUN_140008660 @ 140008660 (144 bytes) */

LPVOID FUN_140008660(LPVOID param_1,ulonglong param_2)

{
  LPVOID pvVar1;
  DWORD dwMilliseconds;
  
  dwMilliseconds = 0;
  do {
    pvVar1 = FUN_14000aa10(param_1,param_2);
    if (pvVar1 != (LPVOID)0x0) {
      return pvVar1;
    }
    if (param_2 == 0) {
      return (LPVOID)0x0;
    }
    if (DAT_140011808 == 0) {
      return (LPVOID)0x0;
    }
    Sleep(dwMilliseconds);
    dwMilliseconds = dwMilliseconds + 1000;
    if (DAT_140011808 < dwMilliseconds) {
      dwMilliseconds = 0xffffffff;
    }
  } while (dwMilliseconds != 0xffffffff);
  return (LPVOID)0x0;
}



/* FUN_1400086f0 @ 1400086f0 (76 bytes) */

undefined8 FUN_1400086f0(longlong param_1)

{
  undefined4 *puVar1;
  undefined8 uVar2;
  
  if (param_1 == 0) {
    puVar1 = (undefined4 *)FUN_1400050f0();
    *puVar1 = 0x16;
    FUN_1400019e0(0,0,0,0,0);
    return 0xffffffffffffffff;
  }
                    /* WARNING: Could not recover jumptable at 0x000140008735. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar2 = HeapSize(DAT_1400117f8,0,param_1);
  return uVar2;
}



/* FUN_140008740 @ 140008740 (150 bytes) */

undefined8 FUN_140008740(void)

{
  longlong lVar1;
  ulonglong uVar2;
  undefined8 *puVar3;
  int iVar4;
  int iVar5;
  
  iVar4 = 0;
  iVar5 = 0;
  puVar3 = &DAT_140010b70;
  do {
    if (*(int *)(puVar3 + 1) == 1) {
      lVar1 = (longlong)iVar4;
      iVar4 = iVar4 + 1;
      *puVar3 = &DAT_140011810 + lVar1 * 0x28;
      uVar2 = FUN_14000a6d0(&DAT_140011810 + lVar1 * 0x28,4000);
      if ((int)uVar2 == 0) {
        (&DAT_140010b70)[(longlong)iVar5 * 2] = 0;
        return 0;
      }
    }
    puVar3 = puVar3 + 2;
    iVar5 = iVar5 + 1;
  } while ((longlong)puVar3 < 0x140010db0);
  return 1;
}



/* FUN_1400087e0 @ 1400087e0 (152 bytes) */

void FUN_1400087e0(void)

{
  LPCRITICAL_SECTION lpCriticalSection;
  undefined8 *puVar1;
  undefined8 *puVar2;
  
  puVar1 = &DAT_140010b70;
  puVar2 = &DAT_140010b70;
  do {
    lpCriticalSection = (LPCRITICAL_SECTION)*puVar2;
    if ((lpCriticalSection != (LPCRITICAL_SECTION)0x0) && (*(int *)(puVar2 + 1) != 1)) {
      DeleteCriticalSection(lpCriticalSection);
      FUN_140002d30(lpCriticalSection);
      *puVar2 = 0;
    }
    puVar2 = puVar2 + 2;
  } while ((longlong)puVar2 < 0x140010db0);
  do {
    if (((LPCRITICAL_SECTION)*puVar1 != (LPCRITICAL_SECTION)0x0) && (*(int *)(puVar1 + 1) == 1)) {
      DeleteCriticalSection((LPCRITICAL_SECTION)*puVar1);
    }
    puVar1 = puVar1 + 2;
  } while ((longlong)puVar1 < 0x140010db0);
  return;
}



/* FUN_140008880 @ 140008880 (24 bytes) */

void FUN_140008880(int param_1)

{
                    /* WARNING: Could not recover jumptable at 0x000140008891. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  LeaveCriticalSection((LPCRITICAL_SECTION)(&DAT_140010b70)[(longlong)param_1 * 2]);
  return;
}



/* FUN_1400088a0 @ 1400088a0 (229 bytes) */

undefined8 FUN_1400088a0(int param_1)

{
  LPVOID pvVar1;
  undefined4 *puVar2;
  ulonglong uVar3;
  longlong lVar4;
  undefined8 uVar5;
  
  lVar4 = (longlong)param_1;
  uVar5 = 1;
  if (DAT_1400117f8 == 0) {
    FUN_140003ce0();
    FUN_140003aa0(0x1e);
    FUN_140005510(0xff);
  }
  if ((&DAT_140010b70)[lVar4 * 2] == 0) {
    pvVar1 = FUN_140008560(0x28);
    if (pvVar1 == (LPVOID)0x0) {
      puVar2 = (undefined4 *)FUN_1400050f0();
      *puVar2 = 0xc;
      uVar5 = 0;
    }
    else {
      _lock(10);
      if ((&DAT_140010b70)[lVar4 * 2] == 0) {
        uVar3 = FUN_14000a6d0(pvVar1,4000);
        if ((int)uVar3 == 0) {
          FUN_140002d30(pvVar1);
          puVar2 = (undefined4 *)FUN_1400050f0();
          *puVar2 = 0xc;
          uVar5 = 0;
        }
        else {
          (&DAT_140010b70)[lVar4 * 2] = pvVar1;
        }
      }
      else {
        FUN_140002d30(pvVar1);
      }
      LeaveCriticalSection(DAT_140010c10);
    }
  }
  else {
    uVar5 = 1;
  }
  return uVar5;
}



/* FUN_140008990 @ 140008990 (28 bytes) */

void FUN_140008990(void)

{
  LeaveCriticalSection(DAT_140010c10);
  return;
}



/* _lock @ 1400089b0 (68 bytes) */

/* Library Function - Single Match
    _lock
   
   Library: Visual Studio 2008 Release */

void __cdecl _lock(int _File)

{
  undefined8 uVar1;
  
  if ((&DAT_140010b70)[(longlong)_File * 2] == 0) {
    uVar1 = FUN_1400088a0(_File);
    if ((int)uVar1 == 0) {
      _amsg_exit(0x11);
    }
  }
                    /* WARNING: Could not recover jumptable at 0x0001400089ed. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  EnterCriticalSection((&DAT_140010b70)[(longlong)_File * 2]);
  return;
}



/* _initp_misc_winsig @ 140008a00 (29 bytes) */

/* Library Function - Single Match
    _initp_misc_winsig
   
   Libraries: Visual Studio 2005 Release, Visual Studio 2008 Release */

void _initp_misc_winsig(undefined8 param_1)

{
  DAT_140011ab8 = param_1;
  DAT_140011ac0 = param_1;
  DAT_140011ac8 = param_1;
  DAT_140011ad0 = param_1;
  return;
}



/* FUN_140008a20 @ 140008a20 (12 bytes) */

void FUN_140008a20(void)

{
  FUN_140003310(DAT_140011ac8);
  return;
}



/* FUN_140008a30 @ 140008a30 (603 bytes) */

undefined8 FUN_140008a30(int param_1)

{
  ulonglong uVar1;
  bool bVar2;
  code *pcVar3;
  undefined8 uVar4;
  INT_PTR IVar5;
  undefined4 *puVar6;
  ulonglong uVar7;
  int iVar8;
  DWORD *pDVar9;
  INT_PTR *pIVar10;
  DWORD local_res8;
  undefined8 local_30;
  
  bVar2 = false;
  local_res8 = 0;
  pDVar9 = (DWORD *)0x0;
  switch(param_1) {
  case 2:
    pIVar10 = &DAT_140011ab8;
    IVar5 = DAT_140011ab8;
    break;
  default:
    puVar6 = (undefined4 *)FUN_1400050f0();
    *puVar6 = 0x16;
    FUN_1400019e0(0,0,0,0,0);
    return 0xffffffff;
  case 4:
  case 8:
  case 0xb:
    pDVar9 = FUN_140003570();
    if (pDVar9 == (DWORD *)0x0) {
      return 0xffffffff;
    }
    uVar1 = *(ulonglong *)(pDVar9 + 0x28);
    uVar7 = uVar1;
    do {
      if (*(int *)(uVar7 + 4) == param_1) break;
      uVar7 = uVar7 + 0x10;
    } while (uVar7 < (longlong)DAT_140010adc * 0x10 + uVar1);
    if (((longlong)DAT_140010adc * 0x10 + uVar1 <= uVar7) || (*(int *)(uVar7 + 4) != param_1)) {
      uVar7 = 0;
    }
    pIVar10 = (INT_PTR *)(uVar7 + 8);
    pcVar3 = (code *)*pIVar10;
    goto LAB_140008b49;
  case 6:
  case 0x16:
    pIVar10 = &DAT_140011ac8;
    IVar5 = DAT_140011ac8;
    break;
  case 0xf:
    pIVar10 = &DAT_140011ad0;
    IVar5 = DAT_140011ad0;
    break;
  case 0x15:
    pIVar10 = &DAT_140011ac0;
    IVar5 = DAT_140011ac0;
  }
  local_res8 = 1;
  bVar2 = true;
  pcVar3 = (code *)FUN_140003310(IVar5);
LAB_140008b49:
  if (pcVar3 == (code *)0x1) {
    return 0;
  }
  if (pcVar3 == (code *)0x0) {
    FUN_140005870(3);
    pcVar3 = (code *)swi(3);
    uVar4 = (*pcVar3)();
    return uVar4;
  }
  if (bVar2) {
    _lock(0);
  }
  if (((param_1 == 8) || (param_1 == 0xb)) || (param_1 == 4)) {
    local_30 = *(undefined8 *)(pDVar9 + 0x2a);
    pDVar9[0x2a] = 0;
    pDVar9[0x2b] = 0;
    if (param_1 == 8) {
      local_res8 = pDVar9[0x2c];
      pDVar9[0x2c] = 0x8c;
    }
  }
  if (param_1 == 8) {
    for (iVar8 = DAT_140010ad0; iVar8 < DAT_140010ad0 + DAT_140010ad4; iVar8 = iVar8 + 1) {
      *(undefined8 *)(*(longlong *)(pDVar9 + 0x28) + 8 + (longlong)iVar8 * 0x10) = 0;
    }
  }
  else {
    IVar5 = FUN_140003220();
    *pIVar10 = IVar5;
  }
  if (bVar2) {
    FUN_140008880(0);
  }
  if (param_1 == 8) {
    (*pcVar3)(8,pDVar9[0x2c]);
  }
  else {
    (*pcVar3)(param_1);
    if ((param_1 != 0xb) && (param_1 != 4)) {
      return 0;
    }
  }
  *(undefined8 *)(pDVar9 + 0x2a) = local_30;
  if (param_1 == 8) {
    pDVar9[0x2c] = local_res8;
  }
  return 0;
}



/* FUN_140008cc0 @ 140008cc0 (28 bytes) */

void FUN_140008cc0(undefined8 param_1,longlong param_2)

{
  if (*(int *)(param_2 + 0x70) != 0) {
    FUN_140008880(0);
  }
  return;
}



/* FUN_140008ce0 @ 140008ce0 (597 bytes) */

undefined8 FUN_140008ce0(undefined8 param_1,undefined8 param_2,uint param_3)

{
  int iVar1;
  INT_PTR IVar2;
  HMODULE hModule;
  FARPROC pFVar3;
  undefined8 uVar4;
  code *pcVar5;
  code *pcVar6;
  longlong lVar7;
  longlong lVar8;
  int local_res20 [2];
  uint local_48 [4];
  byte local_38;
  
  IVar2 = FUN_140003220();
  lVar8 = 0;
  local_res20[0] = 0;
  local_48[0] = 0;
  if (DAT_140011ae0 == 0) {
    hModule = LoadLibraryA("USER32.DLL");
    if (hModule == (HMODULE)0x0) {
      return 0;
    }
    pFVar3 = GetProcAddress(hModule,"MessageBoxA");
    if (pFVar3 == (FARPROC)0x0) {
      return 0;
    }
    DAT_140011ae0 = FUN_140003150((INT_PTR)pFVar3);
    pFVar3 = GetProcAddress(hModule,"GetActiveWindow");
    DAT_140011ae8 = FUN_140003150((INT_PTR)pFVar3);
    pFVar3 = GetProcAddress(hModule,"GetLastActivePopup");
    DAT_140011af0 = FUN_140003150((INT_PTR)pFVar3);
    uVar4 = _get_osplatform(local_res20);
    if ((int)uVar4 != 0) {
                    /* WARNING: Subroutine does not return */
      FID_conflict__invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
    }
    if (local_res20[0] == 2) {
      pFVar3 = GetProcAddress(hModule,"GetUserObjectInformationA");
      DAT_140011b00 = FUN_140003150((INT_PTR)pFVar3);
      if (DAT_140011b00 != 0) {
        pFVar3 = GetProcAddress(hModule,"GetProcessWindowStation");
        DAT_140011af8 = FUN_140003150((INT_PTR)pFVar3);
      }
    }
  }
  if ((DAT_140011af8 != IVar2) && (DAT_140011b00 != IVar2)) {
    pcVar5 = (code *)FUN_140003310(DAT_140011af8);
    pcVar6 = (code *)FUN_140003310(DAT_140011b00);
    if (((pcVar5 != (code *)0x0) && (pcVar6 != (code *)0x0)) &&
       (((lVar7 = (*pcVar5)(), lVar7 == 0 || (iVar1 = (*pcVar6)(lVar7), iVar1 == 0)) ||
        ((local_38 & 1) == 0)))) {
      uVar4 = FUN_140005600(local_48);
      if ((int)uVar4 != 0) {
                    /* WARNING: Subroutine does not return */
        FID_conflict__invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
      }
      if (local_48[0] < 4) {
        param_3 = param_3 | 0x40000;
      }
      else {
        param_3 = param_3 | 0x200000;
      }
      goto LAB_140008ef6;
    }
  }
  if ((((DAT_140011ae8 != IVar2) &&
       (pcVar5 = (code *)FUN_140003310(DAT_140011ae8), pcVar5 != (code *)0x0)) &&
      (lVar8 = (*pcVar5)(), lVar8 != 0)) &&
     ((DAT_140011af0 != IVar2 &&
      (pcVar5 = (code *)FUN_140003310(DAT_140011af0), pcVar5 != (code *)0x0)))) {
    lVar8 = (*pcVar5)(lVar8);
  }
LAB_140008ef6:
  pcVar5 = (code *)FUN_140003310(DAT_140011ae0);
  if (pcVar5 == (code *)0x0) {
    return 0;
  }
  uVar4 = (*pcVar5)(lVar8,param_1,param_2,param_3);
  return uVar4;
}



/* strcat_s @ 140008f40 (180 bytes) */

/* Library Function - Single Match
    strcat_s
   
   Library: Visual Studio 2005 Release */

errno_t __cdecl strcat_s(char *_Dst,rsize_t _SizeInBytes,char *_Src)

{
  char cVar1;
  undefined4 *puVar2;
  char *pcVar3;
  
  if ((_Dst != (char *)0x0) && (_SizeInBytes != 0)) {
    pcVar3 = _Dst;
    if (_Src == (char *)0x0) {
      *_Dst = '\0';
    }
    else {
      do {
        if (*pcVar3 == '\0') break;
        pcVar3 = pcVar3 + 1;
        _SizeInBytes = _SizeInBytes - 1;
      } while (_SizeInBytes != 0);
      if (_SizeInBytes != 0) {
        do {
          cVar1 = *_Src;
          _Src = _Src + 1;
          *pcVar3 = cVar1;
          if (cVar1 == '\0') break;
          _SizeInBytes = _SizeInBytes - 1;
          pcVar3 = pcVar3 + 1;
        } while (_SizeInBytes != 0);
        if (_SizeInBytes == 0) {
          *_Dst = '\0';
          puVar2 = (undefined4 *)FUN_1400050f0();
          *puVar2 = 0x22;
          FUN_1400019e0(0,0,0,0,0);
          return 0x22;
        }
        return 0;
      }
      *_Dst = '\0';
    }
  }
  puVar2 = (undefined4 *)FUN_1400050f0();
  *puVar2 = 0x16;
  FUN_1400019e0(0,0,0,0,0);
  return 0x16;
}



/* strncpy_s @ 140009000 (271 bytes) */

/* Library Function - Single Match
    strncpy_s
   
   Library: Visual Studio 2005 Release */

errno_t __cdecl strncpy_s(char *_Dst,rsize_t _SizeInBytes,char *_Src,rsize_t _MaxCount)

{
  char cVar1;
  undefined4 *puVar2;
  rsize_t rVar3;
  char *pcVar4;
  char *pcVar5;
  
  if (_MaxCount == 0) {
    if (_Dst == (char *)0x0) {
      if (_SizeInBytes == 0) {
        return 0;
      }
      goto LAB_140009041;
    }
  }
  else if (_Dst == (char *)0x0) goto LAB_140009041;
  if (_SizeInBytes != 0) {
    if (_MaxCount == 0) {
      *_Dst = '\0';
      return 0;
    }
    if (_Src != (char *)0x0) {
      rVar3 = _SizeInBytes;
      pcVar4 = _Dst;
      if (_MaxCount == 0xffffffffffffffff) {
        do {
          cVar1 = *_Src;
          _Src = _Src + 1;
          *pcVar4 = cVar1;
          if (cVar1 == '\0') break;
          rVar3 = rVar3 - 1;
          pcVar4 = pcVar4 + 1;
        } while (rVar3 != 0);
      }
      else {
        do {
          cVar1 = *_Src;
          pcVar5 = pcVar4 + 1;
          _Src = _Src + 1;
          *pcVar4 = cVar1;
          if ((cVar1 == '\0') || (rVar3 = rVar3 - 1, rVar3 == 0)) break;
          _MaxCount = _MaxCount - 1;
          pcVar4 = pcVar5;
        } while (_MaxCount != 0);
        if (_MaxCount == 0) {
          *pcVar5 = '\0';
        }
      }
      if (rVar3 != 0) {
        return 0;
      }
      if (_MaxCount == 0xffffffffffffffff) {
        _Dst[_SizeInBytes - 1] = '\0';
        return 0x50;
      }
      *_Dst = '\0';
      puVar2 = (undefined4 *)FUN_1400050f0();
      *puVar2 = 0x22;
      FUN_1400019e0(0,0,0,0,0);
      return 0x22;
    }
    *_Dst = '\0';
  }
LAB_140009041:
  puVar2 = (undefined4 *)FUN_1400050f0();
  *puVar2 = 0x16;
  FUN_1400019e0(0,0,0,0,0);
  return 0x16;
}



/* FUN_140009120 @ 140009120 (89 bytes) */

undefined4 FUN_140009120(int param_1)

{
  undefined4 uVar1;
  undefined4 *puVar2;
  
  uVar1 = DAT_1400111d8;
  if (-1 < param_1) {
    if (param_1 < 3) {
      DAT_1400111d8 = param_1;
      return uVar1;
    }
    if (param_1 == 3) {
      return DAT_1400111d8;
    }
  }
  puVar2 = (undefined4 *)FUN_1400050f0();
  *puVar2 = 0x16;
  FUN_1400019e0(0,0,0,0,0);
  return 0xffffffff;
}



/* __GSHandlerCheck @ 140009180 (103 bytes) */

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* Library Function - Single Match
    __GSHandlerCheck
   
   Library: Visual Studio 2005 Release */

undefined8 __GSHandlerCheck(void)

{
  return 1;
}



/* __security_check_cookie @ 140009200 (31 bytes) */

/* WARNING: This is an inlined function */
/* Library Function - Single Match
    __security_check_cookie
   
   Libraries: Visual Studio 2005 Debug, Visual Studio 2005 Release, Visual Studio 2010 Debug, Visual
   Studio 2010 Release */

void __cdecl __security_check_cookie(uintptr_t _StackCookie)

{
  if ((_StackCookie != DAT_140010db0) || ((short)(_StackCookie >> 0x30) != 0)) {
                    /* WARNING: Subroutine does not return */
    __report_gsfailure(_StackCookie);
  }
  return;
}



/* FUN_140009220 @ 140009220 (1340 bytes) */

/* WARNING: Function: __chkstk replaced with injection: alloca_probe */
/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

ulonglong FUN_140009220(longlong *param_1,LCID param_2,DWORD param_3,LPCSTR param_4,uint param_5,
                       LPSTR param_6,int param_7,UINT param_8,int param_9)

{
  longlong lVar1;
  LPSTR pCVar2;
  LCID Locale;
  int iVar3;
  DWORD DVar4;
  uint uVar5;
  int iVar6;
  UINT UVar7;
  ulonglong uVar8;
  undefined4 *puVar9;
  undefined8 uVar10;
  uint uVar11;
  LPCSTR pCVar12;
  size_t sVar13;
  undefined1 *puVar14;
  undefined1 *puVar15;
  undefined1 *puVar16;
  undefined1 *puVar17;
  LPCWSTR lpSrcStr;
  LPCWSTR lpWideCharStr;
  ulonglong *puVar18;
  ulonglong uVar19;
  LPSTR pCVar20;
  UINT UVar21;
  undefined1 auStackY_88 [32];
  DWORD local_48 [2];
  LPCSTR local_40;
  LCID local_38;
  ulonglong local_30;
  
  local_30 = DAT_140010db0 ^ (ulonglong)local_48;
  uVar19 = 0;
  local_48[0] = param_3;
  local_40 = param_4;
  local_38 = param_2;
  if (DAT_140011b08 == 0) {
    iVar3 = LCMapStringW(0,0x100,L"",1,(LPWSTR)0x0,0);
    if (iVar3 == 0) {
      DVar4 = GetLastError();
      if (DVar4 == 0x78) {
        DAT_140011b08 = 2;
      }
    }
    else {
      DAT_140011b08 = 1;
    }
  }
  if (0 < (int)param_5) {
    pCVar12 = param_4;
    uVar5 = param_5;
    do {
      uVar5 = uVar5 - 1;
      if (*pCVar12 == '\0') goto LAB_1400092e2;
      pCVar12 = pCVar12 + 1;
    } while (uVar5 != 0);
    uVar5 = 0xffffffff;
LAB_1400092e2:
    uVar11 = (param_5 - uVar5) - 1;
    if ((int)uVar11 < (int)param_5) {
      param_5 = param_5 - uVar5;
    }
    else {
      param_5 = uVar11;
    }
  }
  if ((DAT_140011b08 == 2) || (DAT_140011b08 == 0)) {
    pCVar20 = (LPSTR)0x0;
    if (param_2 == 0) {
      param_2 = *(LCID *)(*param_1 + 0x14);
      local_38 = param_2;
    }
    UVar21 = param_8;
    if (param_8 == 0) {
      UVar21 = *(UINT *)(*param_1 + 4);
    }
    uVar10 = FUN_14000ae50(param_2);
    puVar16 = auStackY_88;
    UVar7 = (UINT)uVar10;
    if (UVar7 != 0xffffffff) {
      if (UVar7 == UVar21) {
        uVar5 = LCMapStringA(param_2,local_48[0],param_4,param_5,param_6,param_7);
        puVar16 = auStackY_88;
        uVar19 = (ulonglong)uVar5;
        goto LAB_140009736;
      }
      pCVar12 = FUN_14000aec0(UVar21,UVar7,param_4,&param_5,(LPVOID)0x0,0);
      puVar16 = auStackY_88;
      if (pCVar12 != (LPCSTR)0x0) {
        iVar3 = LCMapStringA(param_2,local_48[0],pCVar12,param_5,(LPSTR)0x0,0);
        pCVar2 = param_6;
        uVar8 = (ulonglong)iVar3;
        local_40 = (LPCSTR)CONCAT44(local_40._4_4_,iVar3);
        puVar16 = auStackY_88;
        if ((0 < iVar3) && (puVar16 = auStackY_88, uVar8 < 0xffffffffffffffe1)) {
          sVar13 = uVar8 + 0x10;
          if (sVar13 < 0x401) {
            uVar8 = uVar8 + 0x1f;
            if (uVar8 <= sVar13) {
              uVar8 = 0xffffffffffffff0;
            }
            lVar1 = -(uVar8 & 0xfffffffffffffff0);
            puVar16 = auStackY_88 + lVar1;
            puVar17 = auStackY_88 + lVar1;
            puVar9 = (undefined4 *)((longlong)local_48 + lVar1);
            if (puVar9 != (undefined4 *)0x0) {
              *puVar9 = 0xcccc;
              goto LAB_140009671;
            }
          }
          else {
            puVar9 = FUN_140002f70(sVar13);
            puVar16 = auStackY_88;
            puVar17 = auStackY_88;
            puVar18 = (ulonglong *)0x0;
            if (puVar9 != (undefined4 *)0x0) {
              *puVar9 = 0xdddd;
LAB_140009671:
              puVar18 = (ulonglong *)(puVar9 + 4);
              puVar16 = puVar17;
            }
            if (puVar18 != (ulonglong *)0x0) {
              uVar8 = (ulonglong)(int)(uint)local_40;
              *(undefined8 *)(puVar16 + -8) = 0x14000968b;
              FUN_140003060(puVar18,0,uVar8);
              Locale = local_38;
              DVar4 = local_48[0];
              *(uint *)(puVar16 + 0x28) = (uint)local_40;
              *(ulonglong **)(puVar16 + 0x20) = puVar18;
              *(undefined8 *)(puVar16 + -8) = 0x1400096ac;
              iVar3 = LCMapStringA(Locale,DVar4,pCVar12,param_5,*(LPSTR *)(puVar16 + 0x20),
                                   *(int *)(puVar16 + 0x28));
              local_40 = (LPCSTR)CONCAT44(local_40._4_4_,iVar3);
              if (iVar3 != 0) {
                *(int *)(puVar16 + 0x28) = param_7;
                *(LPSTR *)(puVar16 + 0x20) = pCVar2;
                *(undefined8 *)(puVar16 + -8) = 0x1400096d3;
                pCVar20 = FUN_14000aec0(UVar7,UVar21,(LPCSTR)puVar18,(uint *)&local_40,
                                        *(LPVOID *)(puVar16 + 0x20),*(undefined4 *)(puVar16 + 0x28))
                ;
                uVar5 = (uint)local_40;
                if (pCVar20 == (LPSTR)0x0) {
                  uVar5 = 0;
                }
                uVar19 = (ulonglong)uVar5;
              }
              if ((int)puVar18[-2] == 0xdddd) {
                *(undefined8 *)(puVar16 + -8) = 0x1400096f3;
                FUN_140002d30(puVar18 + -2);
              }
            }
          }
        }
        *(undefined8 *)(puVar16 + -8) = 0x1400096fb;
        FUN_140002d30(pCVar12);
        if ((pCVar20 != (LPSTR)0x0) && (pCVar2 != pCVar20)) {
          *(undefined8 *)(puVar16 + -8) = 0x14000970d;
          FUN_140002d30(pCVar20);
        }
        goto LAB_140009736;
      }
    }
  }
  else {
    puVar16 = auStackY_88;
    if (DAT_140011b08 == 1) {
      uVar19 = 0;
      UVar21 = param_8;
      if (param_8 == 0) {
        UVar21 = *(UINT *)(*param_1 + 4);
      }
      DVar4 = 1;
      if (param_9 != 0) {
        DVar4 = 9;
      }
      iVar3 = MultiByteToWideChar(UVar21,DVar4,param_4,param_5,(LPWSTR)0x0,0);
      puVar16 = auStackY_88;
      if (((iVar3 != 0) && (puVar16 = auStackY_88, 0 < iVar3)) &&
         (puVar16 = auStackY_88, 1 < 0xffffffffffffffe0U / (ulonglong)(longlong)iVar3)) {
        lVar1 = (longlong)iVar3 * 2;
        sVar13 = lVar1 + 0x10;
        if (sVar13 < 0x401) {
          uVar8 = lVar1 + 0x1f;
          if (uVar8 <= sVar13) {
            uVar8 = 0xffffffffffffff0;
          }
          lVar1 = -(uVar8 & 0xfffffffffffffff0);
          puVar14 = auStackY_88 + lVar1;
          puVar9 = (undefined4 *)((longlong)local_48 + lVar1);
          puVar16 = auStackY_88 + lVar1;
          if (puVar9 != (undefined4 *)0x0) {
            *puVar9 = 0xcccc;
            goto LAB_1400093da;
          }
        }
        else {
          puVar9 = FUN_140002f70(sVar13);
          puVar15 = auStackY_88;
          puVar14 = auStackY_88;
          lpSrcStr = (LPCWSTR)0x0;
          if (puVar9 != (undefined4 *)0x0) {
            *puVar9 = 0xdddd;
LAB_1400093da:
            lpSrcStr = (LPCWSTR)(puVar9 + 4);
            puVar15 = puVar14;
          }
          pCVar12 = local_40;
          puVar16 = puVar15;
          if (lpSrcStr != (LPCWSTR)0x0) {
            *(int *)(puVar15 + 0x28) = iVar3;
            *(LPCWSTR *)(puVar15 + 0x20) = lpSrcStr;
            *(undefined8 *)(puVar15 + -8) = 0x140009407;
            iVar6 = MultiByteToWideChar(UVar21,1,pCVar12,param_5,*(LPWSTR *)(puVar15 + 0x20),
                                        *(int *)(puVar15 + 0x28));
            DVar4 = local_48[0];
            if (iVar6 != 0) {
              *(undefined4 *)(puVar15 + 0x28) = 0;
              *(undefined8 *)(puVar15 + 0x20) = 0;
              *(undefined8 *)(puVar15 + -8) = 0x14000942a;
              iVar6 = LCMapStringW(param_2,DVar4,lpSrcStr,iVar3,*(LPWSTR *)(puVar15 + 0x20),
                                   *(int *)(puVar15 + 0x28));
              DVar4 = local_48[0];
              uVar19 = (ulonglong)iVar6;
              if (iVar6 != 0) {
                if ((local_48[0] >> 10 & 1) == 0) {
                  if ((0 < iVar6) && (1 < 0xffffffffffffffe0 / uVar19)) {
                    sVar13 = uVar19 * 2 + 0x10;
                    if (sVar13 < 0x401) {
                      uVar8 = uVar19 * 2 + 0x1f;
                      if (uVar8 <= sVar13) {
                        uVar8 = 0xffffffffffffff0;
                      }
                      *(undefined8 *)(puVar15 + -8) = 0x1400094b9;
                      lVar1 = -(uVar8 & 0xfffffffffffffff0);
                      puVar16 = puVar15 + lVar1;
                      puVar9 = (undefined4 *)(puVar15 + lVar1 + 0x40);
                      if (puVar9 != (undefined4 *)0x0) {
                        *puVar9 = 0xcccc;
                        puVar15 = puVar15 + lVar1;
                        goto LAB_1400094e5;
                      }
                    }
                    else {
                      *(undefined8 *)(puVar15 + -8) = 0x1400094d7;
                      puVar9 = FUN_140002f70(sVar13);
                      lpWideCharStr = (LPCWSTR)0x0;
                      if (puVar9 != (undefined4 *)0x0) {
                        *puVar9 = 0xdddd;
LAB_1400094e5:
                        lpWideCharStr = (LPCWSTR)(puVar9 + 4);
                        puVar16 = puVar15;
                      }
                      DVar4 = local_48[0];
                      if (lpWideCharStr != (LPCWSTR)0x0) {
                        *(int *)(puVar16 + 0x28) = iVar6;
                        *(LPCWSTR *)(puVar16 + 0x20) = lpWideCharStr;
                        *(undefined8 *)(puVar16 + -8) = 0x14000950a;
                        iVar3 = LCMapStringW(param_2,DVar4,lpSrcStr,iVar3,
                                             *(LPWSTR *)(puVar16 + 0x20),*(int *)(puVar16 + 0x28));
                        if (iVar3 != 0) {
                          *(undefined8 *)(puVar16 + 0x38) = 0;
                          *(undefined8 *)(puVar16 + 0x30) = 0;
                          if (param_7 == 0) {
                            *(undefined4 *)(puVar16 + 0x28) = 0;
                            *(undefined8 *)(puVar16 + 0x20) = 0;
                          }
                          else {
                            *(int *)(puVar16 + 0x28) = param_7;
                            *(LPSTR *)(puVar16 + 0x20) = param_6;
                          }
                          *(undefined8 *)(puVar16 + -8) = 0x14000954b;
                          uVar5 = WideCharToMultiByte(UVar21,0,lpWideCharStr,iVar6,
                                                      *(LPSTR *)(puVar16 + 0x20),
                                                      *(int *)(puVar16 + 0x28),
                                                      *(LPCSTR *)(puVar16 + 0x30),
                                                      *(LPBOOL *)(puVar16 + 0x38));
                          uVar19 = (ulonglong)uVar5;
                        }
                        if (*(int *)(lpWideCharStr + -8) == 0xdddd) {
                          *(undefined8 *)(puVar16 + -8) = 0x140009560;
                          FUN_140002d30(lpWideCharStr + -8);
                        }
                      }
                    }
                  }
                }
                else if ((param_7 != 0) && (iVar6 <= param_7)) {
                  *(int *)(puVar15 + 0x28) = param_7;
                  *(LPSTR *)(puVar15 + 0x20) = param_6;
                  *(undefined8 *)(puVar15 + -8) = 0x140009473;
                  LCMapStringW(param_2,DVar4,lpSrcStr,iVar3,*(LPWSTR *)(puVar15 + 0x20),
                               *(int *)(puVar15 + 0x28));
                }
              }
            }
            if (*(int *)(lpSrcStr + -8) == 0xdddd) {
              *(undefined8 *)(puVar16 + -8) = 0x140009572;
              FUN_140002d30(lpSrcStr + -8);
            }
            uVar19 = uVar19 & 0xffffffff;
            goto LAB_140009736;
          }
        }
      }
    }
  }
  uVar19 = 0;
LAB_140009736:
  *(undefined8 *)(puVar16 + -8) = 0x140009742;
  return uVar19;
}



/* FUN_140009760 @ 140009760 (345 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_140009760(longlong *param_1,LCID param_2,DWORD param_3,LPCSTR param_4,uint param_5,
                  LPSTR param_6,int param_7,UINT param_8,int param_9)

{
  pthreadmbcinfo ptVar1;
  bool bVar2;
  DWORD *pDVar3;
  pthreadlocinfo local_38;
  pthreadmbcinfo local_30;
  DWORD *local_28;
  undefined1 local_20;
  
  bVar2 = false;
  local_20 = 0;
  if (param_1 == (longlong *)0x0) {
    pDVar3 = FUN_140003600();
    local_38 = *(pthreadlocinfo *)(pDVar3 + 0x30);
    ptVar1 = *(pthreadmbcinfo *)(pDVar3 + 0x2e);
    local_30 = ptVar1;
    local_28 = pDVar3;
    if ((local_38 != (pthreadlocinfo)PTR_DAT_140010890) && ((_DAT_140010718 & pDVar3[0x32]) == 0)) {
      local_38 = __updatetlocinfo();
    }
    if ((ptVar1 != (pthreadmbcinfo)PTR_DAT_140010610) && ((_DAT_140010718 & pDVar3[0x32]) == 0)) {
      local_30 = __updatetmbcinfo();
    }
    if ((pDVar3[0x32] & 2) == 0) {
      pDVar3[0x32] = pDVar3[0x32] | 2;
      bVar2 = true;
      local_20 = 1;
    }
  }
  else {
    local_38 = (pthreadlocinfo)*param_1;
    local_30 = (pthreadmbcinfo)param_1[1];
    bVar2 = false;
    pDVar3 = local_28;
  }
  FUN_140009220((longlong *)&local_38,param_2,param_3,param_4,param_5,param_6,param_7,param_8,
                param_9);
  if (bVar2) {
    pDVar3[0x32] = pDVar3[0x32] & 0xfffffffd;
  }
  return;
}



/* FUN_1400098c0 @ 1400098c0 (600 bytes) */

/* WARNING: Function: __chkstk replaced with injection: alloca_probe */
/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

BOOL FUN_1400098c0(longlong *param_1,DWORD param_2,LPCSTR param_3,uint param_4,LPWORD param_5,
                  UINT param_6,LCID param_7,int param_8)

{
  size_t sVar1;
  longlong lVar2;
  BOOL BVar3;
  DWORD DVar4;
  UINT UVar5;
  int iVar6;
  undefined8 uVar7;
  ulonglong uVar8;
  undefined4 *puVar9;
  LPCSTR pCVar10;
  LPCWSTR lpSrcStr;
  undefined1 *puVar11;
  undefined1 *puVar12;
  ulonglong uVar13;
  uint local_res20 [2];
  undefined1 auStackY_68 [32];
  WORD local_38 [4];
  ulonglong local_30;
  
  local_30 = DAT_140010db0 ^ (ulonglong)local_38;
  local_res20[0] = param_4;
  if (DAT_140011b0c == 0) {
    BVar3 = GetStringTypeW(1,L"",1,local_38);
    if (BVar3 == 0) {
      DVar4 = GetLastError();
      if (DVar4 != 0x78) goto LAB_14000997e;
      DAT_140011b0c = 2;
      goto LAB_140009943;
    }
    DAT_140011b0c = 1;
LAB_14000998c:
    BVar3 = 0;
    if (param_6 == 0) {
      param_6 = *(UINT *)(*param_1 + 4);
    }
    DVar4 = 1;
    if (param_8 != 0) {
      DVar4 = 9;
    }
    iVar6 = MultiByteToWideChar(param_6,DVar4,param_3,local_res20[0],(LPWSTR)0x0,0);
    uVar13 = (ulonglong)iVar6;
    puVar12 = auStackY_68;
    if (((iVar6 != 0) && (puVar12 = auStackY_68, 0 < iVar6)) &&
       (puVar12 = auStackY_68, uVar13 < 0x7ffffffffffffff1)) {
      sVar1 = uVar13 * 2 + 0x10;
      if (sVar1 < 0x401) {
        uVar8 = uVar13 * 2 + 0x1f;
        if (uVar8 <= sVar1) {
          uVar8 = 0xffffffffffffff0;
        }
        lVar2 = -(uVar8 & 0xfffffffffffffff0);
        puVar12 = auStackY_68 + lVar2;
        puVar11 = auStackY_68 + lVar2;
        puVar9 = (undefined4 *)((longlong)local_38 + lVar2);
        if (puVar9 != (undefined4 *)0x0) {
          *puVar9 = 0xcccc;
          goto LAB_140009a32;
        }
      }
      else {
        puVar9 = FUN_140002f70(sVar1);
        puVar12 = auStackY_68;
        puVar11 = auStackY_68;
        lpSrcStr = (LPCWSTR)0x0;
        if (puVar9 != (undefined4 *)0x0) {
          *puVar9 = 0xdddd;
LAB_140009a32:
          lpSrcStr = (LPCWSTR)(puVar9 + 4);
          puVar12 = puVar11;
        }
        if (lpSrcStr != (LPCWSTR)0x0) {
          *(undefined8 *)(puVar12 + -8) = 0x140009a4d;
          FUN_140003060((ulonglong *)lpSrcStr,0,uVar13 * 2);
          *(int *)(puVar12 + 0x28) = iVar6;
          *(LPCWSTR *)(puVar12 + 0x20) = lpSrcStr;
          *(undefined8 *)(puVar12 + -8) = 0x140009a6b;
          iVar6 = MultiByteToWideChar(param_6,1,param_3,local_res20[0],*(LPWSTR *)(puVar12 + 0x20),
                                      *(int *)(puVar12 + 0x28));
          if (iVar6 != 0) {
            *(undefined8 *)(puVar12 + -8) = 0x140009a82;
            BVar3 = GetStringTypeW(param_2,lpSrcStr,iVar6,param_5);
          }
          if (*(int *)(lpSrcStr + -8) == 0xdddd) {
            *(undefined8 *)(puVar12 + -8) = 0x140009a96;
            FUN_140002d30(lpSrcStr + -8);
          }
          goto LAB_140009af2;
        }
      }
    }
  }
  else {
LAB_14000997e:
    puVar12 = auStackY_68;
    if ((DAT_140011b0c != 2) && (DAT_140011b0c != 0)) {
      if (DAT_140011b0c == 1) goto LAB_14000998c;
      goto LAB_140009971;
    }
LAB_140009943:
    pCVar10 = (LPCSTR)0x0;
    if (param_7 == 0) {
      param_7 = *(LCID *)(*param_1 + 0x14);
    }
    if (param_6 == 0) {
      param_6 = *(UINT *)(*param_1 + 4);
    }
    uVar7 = FUN_14000ae50(param_7);
    puVar12 = auStackY_68;
    UVar5 = (UINT)uVar7;
    if (UVar5 != 0xffffffff) {
      if (UVar5 != param_6) {
        pCVar10 = FUN_14000aec0(param_6,UVar5,param_3,local_res20,(LPVOID)0x0,0);
        puVar12 = auStackY_68;
        if (pCVar10 == (LPCSTR)0x0) goto LAB_140009971;
        param_3 = pCVar10;
      }
      BVar3 = GetStringTypeA(param_7,param_2,param_3,local_res20[0],param_5);
      if (pCVar10 != (LPCSTR)0x0) {
        FUN_140002d30(pCVar10);
      }
      puVar12 = auStackY_68;
      goto LAB_140009af2;
    }
  }
LAB_140009971:
  BVar3 = 0;
LAB_140009af2:
  *(undefined8 *)(puVar12 + -8) = 0x140009afe;
  return BVar3;
}



/* FUN_140009b20 @ 140009b20 (328 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_140009b20(longlong *param_1,DWORD param_2,LPCSTR param_3,uint param_4,LPWORD param_5,
                  UINT param_6,LCID param_7,int param_8)

{
  pthreadmbcinfo ptVar1;
  bool bVar2;
  DWORD *pDVar3;
  pthreadlocinfo local_38;
  pthreadmbcinfo local_30;
  DWORD *local_28;
  undefined1 local_20;
  
  bVar2 = false;
  local_20 = 0;
  if (param_1 == (longlong *)0x0) {
    pDVar3 = FUN_140003600();
    local_38 = *(pthreadlocinfo *)(pDVar3 + 0x30);
    ptVar1 = *(pthreadmbcinfo *)(pDVar3 + 0x2e);
    local_30 = ptVar1;
    local_28 = pDVar3;
    if ((local_38 != (pthreadlocinfo)PTR_DAT_140010890) && ((_DAT_140010718 & pDVar3[0x32]) == 0)) {
      local_38 = __updatetlocinfo();
    }
    if ((ptVar1 != (pthreadmbcinfo)PTR_DAT_140010610) && ((_DAT_140010718 & pDVar3[0x32]) == 0)) {
      local_30 = __updatetmbcinfo();
    }
    if ((pDVar3[0x32] & 2) == 0) {
      pDVar3[0x32] = pDVar3[0x32] | 2;
      bVar2 = true;
      local_20 = 1;
    }
  }
  else {
    local_38 = (pthreadlocinfo)*param_1;
    local_30 = (pthreadmbcinfo)param_1[1];
    bVar2 = false;
    pDVar3 = local_28;
  }
  FUN_1400098c0((longlong *)&local_38,param_2,param_3,param_4,param_5,param_6,param_7,param_8);
  if (bVar2) {
    pDVar3[0x32] = pDVar3[0x32] & 0xfffffffd;
  }
  return;
}



/* __free_lc_time @ 140009c70 (492 bytes) */

/* Library Function - Single Match
    __free_lc_time
   
   Library: Visual Studio 2005 Release */

void __free_lc_time(undefined8 *param_1)

{
  if (param_1 != (undefined8 *)0x0) {
    FUN_140002d30((LPVOID)param_1[1]);
    FUN_140002d30((LPVOID)param_1[2]);
    FUN_140002d30((LPVOID)param_1[3]);
    FUN_140002d30((LPVOID)param_1[4]);
    FUN_140002d30((LPVOID)param_1[5]);
    FUN_140002d30((LPVOID)param_1[6]);
    FUN_140002d30((LPVOID)*param_1);
    FUN_140002d30((LPVOID)param_1[8]);
    FUN_140002d30((LPVOID)param_1[9]);
    FUN_140002d30((LPVOID)param_1[10]);
    FUN_140002d30((LPVOID)param_1[0xb]);
    FUN_140002d30((LPVOID)param_1[0xc]);
    FUN_140002d30((LPVOID)param_1[0xd]);
    FUN_140002d30((LPVOID)param_1[7]);
    FUN_140002d30((LPVOID)param_1[0xe]);
    FUN_140002d30((LPVOID)param_1[0xf]);
    FUN_140002d30((LPVOID)param_1[0x10]);
    FUN_140002d30((LPVOID)param_1[0x11]);
    FUN_140002d30((LPVOID)param_1[0x12]);
    FUN_140002d30((LPVOID)param_1[0x13]);
    FUN_140002d30((LPVOID)param_1[0x14]);
    FUN_140002d30((LPVOID)param_1[0x15]);
    FUN_140002d30((LPVOID)param_1[0x16]);
    FUN_140002d30((LPVOID)param_1[0x17]);
    FUN_140002d30((LPVOID)param_1[0x18]);
    FUN_140002d30((LPVOID)param_1[0x19]);
    FUN_140002d30((LPVOID)param_1[0x1a]);
    FUN_140002d30((LPVOID)param_1[0x1b]);
    FUN_140002d30((LPVOID)param_1[0x1c]);
    FUN_140002d30((LPVOID)param_1[0x1d]);
    FUN_140002d30((LPVOID)param_1[0x1e]);
    FUN_140002d30((LPVOID)param_1[0x1f]);
    FUN_140002d30((LPVOID)param_1[0x20]);
    FUN_140002d30((LPVOID)param_1[0x21]);
    FUN_140002d30((LPVOID)param_1[0x22]);
    FUN_140002d30((LPVOID)param_1[0x23]);
    FUN_140002d30((LPVOID)param_1[0x24]);
    FUN_140002d30((LPVOID)param_1[0x25]);
    FUN_140002d30((LPVOID)param_1[0x26]);
    FUN_140002d30((LPVOID)param_1[0x27]);
    FUN_140002d30((LPVOID)param_1[0x28]);
    FUN_140002d30((LPVOID)param_1[0x29]);
    FUN_140002d30((LPVOID)param_1[0x2a]);
  }
  return;
}



/* __free_lconv_num @ 140009e60 (74 bytes) */

/* Library Function - Single Match
    __free_lconv_num
   
   Library: Visual Studio 2005 Release */

void __free_lconv_num(undefined8 *param_1)

{
  if (param_1 != (undefined8 *)0x0) {
    if ((undefined *)*param_1 != PTR_DAT_140010f50) {
      FUN_140002d30((undefined *)*param_1);
    }
    if ((undefined *)param_1[1] != PTR_DAT_140010f58) {
      FUN_140002d30((undefined *)param_1[1]);
    }
    if ((undefined *)param_1[2] != PTR_DAT_140010f60) {
      FUN_140002d30((undefined *)param_1[2]);
    }
  }
  return;
}



/* __free_lconv_mon @ 140009eb0 (151 bytes) */

/* Library Function - Single Match
    __free_lconv_mon
   
   Library: Visual Studio 2005 Release */

void __free_lconv_mon(longlong param_1)

{
  if (param_1 != 0) {
    if (*(undefined **)(param_1 + 0x18) != PTR_DAT_140010f68) {
      FUN_140002d30(*(undefined **)(param_1 + 0x18));
    }
    if (*(undefined **)(param_1 + 0x20) != PTR_DAT_140010f70) {
      FUN_140002d30(*(undefined **)(param_1 + 0x20));
    }
    if (*(undefined **)(param_1 + 0x28) != PTR_DAT_140010f78) {
      FUN_140002d30(*(undefined **)(param_1 + 0x28));
    }
    if (*(undefined **)(param_1 + 0x30) != PTR_DAT_140010f80) {
      FUN_140002d30(*(undefined **)(param_1 + 0x30));
    }
    if (*(undefined **)(param_1 + 0x38) != PTR_DAT_140010f88) {
      FUN_140002d30(*(undefined **)(param_1 + 0x38));
    }
    if (*(undefined **)(param_1 + 0x40) != PTR_DAT_140010f90) {
      FUN_140002d30(*(undefined **)(param_1 + 0x40));
    }
    if (*(undefined **)(param_1 + 0x48) != PTR_DAT_140010f98) {
      FUN_140002d30(*(undefined **)(param_1 + 0x48));
    }
  }
  return;
}



/* FUN_14000a100 @ 14000a100 (786 bytes) */

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Function: __chkstk replaced with injection: alloca_probe */

BOOL FUN_14000a100(longlong *param_1,DWORD param_2,LPCWSTR param_3,int param_4,LPWORD param_5,
                  UINT param_6,LCID param_7)

{
  size_t sVar1;
  longlong lVar2;
  BOOL BVar3;
  DWORD DVar4;
  UINT UVar5;
  int cchSrc;
  int iVar6;
  undefined8 uVar7;
  ulonglong uVar8;
  undefined4 *puVar9;
  undefined1 *puVar10;
  undefined1 *puVar11;
  undefined1 *puVar12;
  ulonglong *lpSrcStr;
  undefined4 *_Src;
  longlong lVar13;
  ulonglong uVar14;
  undefined1 auStackY_88 [32];
  DWORD local_48;
  WORD aWStack_44 [6];
  longlong *local_38;
  ulonglong local_30;
  
  local_30 = DAT_140010db0 ^ (ulonglong)&local_48;
  lVar13 = (longlong)param_4;
  puVar12 = auStackY_88;
  if (param_4 < -1) {
LAB_14000a3ea:
    BVar3 = 0;
  }
  else {
    local_48 = param_2;
    local_38 = param_1;
    if (DAT_140011b14 == 0) {
      BVar3 = GetStringTypeW(1,L"",1,aWStack_44);
      if (BVar3 == 0) {
        DVar4 = GetLastError();
        if (DVar4 != 0x78) goto LAB_14000a19a;
        DAT_140011b14 = 2;
LAB_14000a1c3:
        BVar3 = 0;
        if (param_7 == 0) {
          param_7 = *(LCID *)(*param_1 + 0x14);
        }
        if (param_6 == 0) {
          param_6 = *(UINT *)(*param_1 + 4);
        }
        uVar7 = FUN_14000ae50(param_7);
        UVar5 = (UINT)uVar7;
        if ((param_6 != UVar5) && (UVar5 != 0xffffffff)) {
          param_6 = UVar5;
        }
        cchSrc = WideCharToMultiByte(param_6,0,param_3,param_4,(LPSTR)0x0,0,(LPCSTR)0x0,(LPBOOL)0x0)
        ;
        uVar14 = (ulonglong)cchSrc;
        puVar12 = auStackY_88;
        if (((cchSrc != 0) && (puVar12 = auStackY_88, 0 < cchSrc)) &&
           (puVar12 = auStackY_88, uVar14 < 0xffffffffffffffe1)) {
          sVar1 = uVar14 + 0x10;
          if (sVar1 < 0x401) {
            uVar8 = uVar14 + 0x1f;
            if (uVar8 <= sVar1) {
              uVar8 = 0xffffffffffffff0;
            }
            lVar2 = -(uVar8 & 0xfffffffffffffff0);
            puVar10 = auStackY_88 + lVar2;
            puVar9 = (undefined4 *)((longlong)aWStack_44 + lVar2 + -4);
            puVar12 = auStackY_88 + lVar2;
            if (puVar9 != (undefined4 *)0x0) {
              *puVar9 = 0xcccc;
              goto LAB_14000a292;
            }
          }
          else {
            puVar9 = FUN_140002f70(sVar1);
            puVar11 = auStackY_88;
            puVar10 = auStackY_88;
            lpSrcStr = (ulonglong *)0x0;
            if (puVar9 != (undefined4 *)0x0) {
              *puVar9 = 0xdddd;
LAB_14000a292:
              lpSrcStr = (ulonglong *)(puVar9 + 4);
              puVar11 = puVar10;
            }
            puVar12 = puVar11;
            if (lpSrcStr != (ulonglong *)0x0) {
              *(undefined8 *)(puVar11 + -8) = 0x14000a2ac;
              FUN_140003060(lpSrcStr,0,uVar14);
              *(undefined8 *)(puVar11 + 0x38) = 0;
              *(undefined8 *)(puVar11 + 0x30) = 0;
              *(int *)(puVar11 + 0x28) = cchSrc;
              *(ulonglong **)(puVar11 + 0x20) = lpSrcStr;
              *(undefined8 *)(puVar11 + -8) = 0x14000a2d2;
              iVar6 = WideCharToMultiByte(param_6,0,param_3,param_4,*(LPSTR *)(puVar11 + 0x20),
                                          *(int *)(puVar11 + 0x28),*(LPCSTR *)(puVar11 + 0x30),
                                          *(LPBOOL *)(puVar11 + 0x38));
              if (((iVar6 != 0) && (iVar6 = cchSrc + 1, 0 < iVar6)) &&
                 ((ulonglong)(longlong)iVar6 < 0x7ffffffffffffff1)) {
                lVar2 = (longlong)iVar6 * 2;
                sVar1 = lVar2 + 0x10;
                if (sVar1 < 0x401) {
                  uVar14 = lVar2 + 0x1f;
                  if (uVar14 <= sVar1) {
                    uVar14 = 0xffffffffffffff0;
                  }
                  *(undefined8 *)(puVar11 + -8) = 0x14000a326;
                  lVar2 = -(uVar14 & 0xfffffffffffffff0);
                  puVar12 = puVar11 + lVar2;
                  puVar9 = (undefined4 *)(puVar11 + lVar2 + 0x40);
                  if (puVar9 != (undefined4 *)0x0) {
                    *puVar9 = 0xcccc;
                    puVar11 = puVar11 + lVar2;
                    goto LAB_14000a352;
                  }
                }
                else {
                  *(undefined8 *)(puVar11 + -8) = 0x14000a344;
                  puVar9 = FUN_140002f70(sVar1);
                  _Src = (undefined4 *)0x0;
                  if (puVar9 != (undefined4 *)0x0) {
                    *puVar9 = 0xdddd;
LAB_14000a352:
                    _Src = puVar9 + 4;
                    puVar12 = puVar11;
                  }
                  DVar4 = local_48;
                  if (_Src != (undefined4 *)0x0) {
                    if (param_7 == 0) {
                      param_7 = *(LCID *)(*local_38 + 0x14);
                    }
                    sVar1 = lVar13 * 2;
                    *(undefined2 *)(sVar1 + (longlong)_Src) = 0xffff;
                    *(undefined2 *)((longlong)_Src + lVar13 * 2 + -2) = 0xffff;
                    *(undefined4 **)(puVar12 + 0x20) = _Src;
                    *(undefined8 *)(puVar12 + -8) = 0x14000a397;
                    BVar3 = GetStringTypeA(param_7,DVar4,(LPCSTR)lpSrcStr,cchSrc,
                                           *(LPWORD *)(puVar12 + 0x20));
                    if ((*(short *)((longlong)_Src + lVar13 * 2 + -2) == -1) ||
                       (*(short *)(sVar1 + (longlong)_Src) != -1)) {
                      BVar3 = 0;
                    }
                    else {
                      *(undefined8 *)(puVar12 + -8) = 0x14000a3bc;
                      memcpy(param_5,_Src,sVar1);
                    }
                    if (_Src[-4] == 0xdddd) {
                      *(undefined8 *)(puVar12 + -8) = 0x14000a3d3;
                      FUN_140002d30(_Src + -4);
                    }
                  }
                }
              }
              if ((int)lpSrcStr[-2] == 0xdddd) {
                *(undefined8 *)(puVar12 + -8) = 0x14000a3e5;
                FUN_140002d30(lpSrcStr + -2);
              }
              goto LAB_14000a3ec;
            }
          }
        }
        goto LAB_14000a3ea;
      }
      DAT_140011b14 = 1;
    }
    else {
LAB_14000a19a:
      puVar12 = auStackY_88;
      if (DAT_140011b14 != 1) {
        if ((DAT_140011b14 == 2) || (DAT_140011b14 == 0)) goto LAB_14000a1c3;
        goto LAB_14000a3ea;
      }
    }
    BVar3 = GetStringTypeW(param_2,param_3,param_4,param_5);
    puVar12 = auStackY_88;
  }
LAB_14000a3ec:
  *(undefined8 *)(puVar12 + -8) = 0x14000a3f8;
  return BVar3;
}



/* FUN_14000a420 @ 14000a420 (317 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_14000a420(longlong *param_1,DWORD param_2,LPCWSTR param_3,int param_4,LPWORD param_5,
                  UINT param_6,LCID param_7)

{
  pthreadmbcinfo ptVar1;
  bool bVar2;
  DWORD *pDVar3;
  pthreadlocinfo local_38;
  pthreadmbcinfo local_30;
  DWORD *local_28;
  undefined1 local_20;
  
  bVar2 = false;
  local_20 = 0;
  if (param_1 == (longlong *)0x0) {
    pDVar3 = FUN_140003600();
    local_38 = *(pthreadlocinfo *)(pDVar3 + 0x30);
    ptVar1 = *(pthreadmbcinfo *)(pDVar3 + 0x2e);
    local_30 = ptVar1;
    local_28 = pDVar3;
    if ((local_38 != (pthreadlocinfo)PTR_DAT_140010890) && ((_DAT_140010718 & pDVar3[0x32]) == 0)) {
      local_38 = __updatetlocinfo();
    }
    if ((ptVar1 != (pthreadmbcinfo)PTR_DAT_140010610) && ((_DAT_140010718 & pDVar3[0x32]) == 0)) {
      local_30 = __updatetmbcinfo();
    }
    if ((pDVar3[0x32] & 2) == 0) {
      pDVar3[0x32] = pDVar3[0x32] | 2;
      bVar2 = true;
      local_20 = 1;
    }
  }
  else {
    local_38 = (pthreadlocinfo)*param_1;
    local_30 = (pthreadmbcinfo)param_1[1];
    bVar2 = false;
    pDVar3 = local_28;
  }
  FUN_14000a100((longlong *)&local_38,param_2,param_3,param_4,param_5,param_6,param_7);
  if (bVar2) {
    pDVar3[0x32] = pDVar3[0x32] & 0xfffffffd;
  }
  return;
}



/* FUN_14000a560 @ 14000a560 (55 bytes) */

void FUN_14000a560(void)

{
  undefined *puVar1;
  undefined **ppuVar2;
  longlong lVar3;
  
  lVar3 = 10;
  ppuVar2 = &PTR_LAB_140010fc0;
  do {
    puVar1 = (undefined *)FUN_140003150((INT_PTR)*ppuVar2);
    lVar3 = lVar3 + -1;
    *ppuVar2 = puVar1;
    ppuVar2 = ppuVar2 + 1;
  } while (lVar3 != 0);
  return;
}



/* _ValidateImageBase @ 14000a5a0 (35 bytes) */

/* Library Function - Single Match
    _ValidateImageBase
   
   Library: Visual Studio 2005 Release */

BOOL __cdecl _ValidateImageBase(PBYTE pImageBase)

{
  uint uVar1;
  
  uVar1 = 0;
  if ((*(short *)pImageBase == 0x5a4d) &&
     (*(int *)(pImageBase + *(int *)(pImageBase + 0x3c)) == 0x4550)) {
    uVar1 = (uint)(*(short *)(pImageBase + (longlong)*(int *)(pImageBase + 0x3c) + 0x18) == 0x20b);
  }
  return uVar1;
}



/* _FindPESection @ 14000a5d0 (71 bytes) */

/* Library Function - Single Match
    _FindPESection
   
   Library: Visual Studio 2005 Release */

PIMAGE_SECTION_HEADER __cdecl _FindPESection(PBYTE pImageBase,DWORD_PTR rva)

{
  int iVar1;
  PIMAGE_SECTION_HEADER p_Var2;
  uint uVar3;
  
  iVar1 = *(int *)(pImageBase + 0x3c);
  uVar3 = 0;
  p_Var2 = (PIMAGE_SECTION_HEADER)
           (pImageBase +
           (ulonglong)*(ushort *)(pImageBase + (longlong)iVar1 + 0x14) + 0x18 + (longlong)iVar1);
  if (*(ushort *)(pImageBase + (longlong)iVar1 + 6) != 0) {
    do {
      if ((p_Var2->VirtualAddress <= rva) &&
         (rva < (p_Var2->Misc).PhysicalAddress + p_Var2->VirtualAddress)) {
        return p_Var2;
      }
      uVar3 = uVar3 + 1;
      p_Var2 = p_Var2 + 1;
    } while (uVar3 < *(ushort *)(pImageBase + (longlong)iVar1 + 6));
  }
  return (PIMAGE_SECTION_HEADER)0x0;
}



/* _IsNonwritableInCurrentImage @ 14000a620 (57 bytes) */

/* Library Function - Single Match
    _IsNonwritableInCurrentImage
   
   Library: Visual Studio 2005 Release */

BOOL __cdecl _IsNonwritableInCurrentImage(PBYTE pTarget)

{
  BOOL BVar1;
  uint uVar2;
  PIMAGE_SECTION_HEADER p_Var3;
  IMAGE_DOS_HEADER *pImageBase;
  
  pImageBase = &IMAGE_DOS_HEADER_140000000;
  BVar1 = _ValidateImageBase((PBYTE)&IMAGE_DOS_HEADER_140000000);
  uVar2 = 0;
  if (BVar1 != 0) {
    p_Var3 = _FindPESection((PBYTE)pImageBase,(longlong)pTarget - (longlong)pImageBase);
    uVar2 = 0;
    if (p_Var3 != (PIMAGE_SECTION_HEADER)0x0) {
      uVar2 = ~(p_Var3->Characteristics >> 0x1f) & 1;
    }
  }
  return uVar2;
}



/* FUN_14000a660 @ 14000a660 (33 bytes) */

bool FUN_14000a660(undefined8 *param_1)

{
  return *(int *)*param_1 == -0x3ffffffb;
}



/* FUN_14000a690 @ 14000a690 (8 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_14000a690(undefined8 param_1)

{
  _DAT_140011b18 = param_1;
  return;
}



/* FUN_14000a6a0 @ 14000a6a0 (8 bytes) */

void FUN_14000a6a0(undefined8 param_1)

{
  DAT_140011b20 = param_1;
  return;
}



/* FUN_14000a6b0 @ 14000a6b0 (20 bytes) */

undefined8 FUN_14000a6b0(LPCRITICAL_SECTION param_1)

{
  InitializeCriticalSection(param_1);
  return 1;
}



/* FUN_14000a6d0 @ 14000a6d0 (214 bytes) */

ulonglong FUN_14000a6d0(undefined8 param_1,ulonglong param_2)

{
  code *pcVar1;
  undefined8 uVar2;
  HMODULE hModule;
  ulonglong uVar3;
  int local_res18 [2];
  
  local_res18[0] = 0;
  pcVar1 = (code *)FUN_140003310(DAT_140011b20);
  if (pcVar1 == (FARPROC)0x0) {
    uVar2 = _get_osplatform(local_res18);
    if ((int)uVar2 != 0) {
                    /* WARNING: Subroutine does not return */
      FID_conflict__invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
    }
    if (local_res18[0] == 1) {
      pcVar1 = FUN_14000a6b0;
    }
    else {
      hModule = GetModuleHandleA("kernel32.dll");
      if (hModule == (HMODULE)0x0) {
        pcVar1 = FUN_14000a6b0;
      }
      else {
        pcVar1 = GetProcAddress(hModule,"InitializeCriticalSectionAndSpinCount");
        if (pcVar1 == (FARPROC)0x0) {
          pcVar1 = FUN_14000a6b0;
        }
      }
    }
    DAT_140011b20 = FUN_140003150((INT_PTR)pcVar1);
  }
  uVar3 = (*pcVar1)(param_1,param_2 & 0xffffffff);
  return uVar3 & 0xffffffff;
}



/* FUN_14000a7c0 @ 14000a7c0 (34 bytes) */

bool FUN_14000a7c0(undefined8 *param_1)

{
  return *(int *)*param_1 == -0x3fffffe9;
}



/* FUN_14000a800 @ 14000a800 (36 bytes) */

void FUN_14000a800(PVOID param_1,PVOID param_2)

{
  undefined1 auStackY_4d8 [32];
  
  RtlUnwindEx(param_1,param_2,(PEXCEPTION_RECORD)0x0,(PVOID)0x0,(PCONTEXT)auStackY_4d8,
              (PUNWIND_HISTORY_TABLE)0x0);
  return;
}



/* FUN_14000a830 @ 14000a830 (25 bytes) */

void FUN_14000a830(void)

{
  return;
}



/* FUN_14000a860 @ 14000a860 (1 bytes) */

void FUN_14000a860(void)

{
  return;
}



/* wcscpy_s @ 14000a870 (159 bytes) */

/* Library Function - Single Match
    wcscpy_s
   
   Library: Visual Studio 2005 Release */

errno_t __cdecl wcscpy_s(wchar_t *_Dst,rsize_t _SizeInWords,wchar_t *_Src)

{
  wchar_t wVar1;
  undefined4 *puVar2;
  wchar_t *pwVar3;
  
  if ((_Dst != (wchar_t *)0x0) && (_SizeInWords != 0)) {
    pwVar3 = _Dst;
    if (_Src != (wchar_t *)0x0) {
      do {
        wVar1 = *_Src;
        _Src = _Src + 1;
        *pwVar3 = wVar1;
        if (wVar1 == L'\0') break;
        _SizeInWords = _SizeInWords - 1;
        pwVar3 = pwVar3 + 1;
      } while (_SizeInWords != 0);
      if (_SizeInWords == 0) {
        *_Dst = L'\0';
        puVar2 = (undefined4 *)FUN_1400050f0();
        *puVar2 = 0x22;
        FUN_1400019e0(0,0,0,0,0);
        return 0x22;
      }
      return 0;
    }
    *_Dst = L'\0';
  }
  puVar2 = (undefined4 *)FUN_1400050f0();
  *puVar2 = 0x16;
  FUN_1400019e0(0,0,0,0,0);
  return 0x16;
}



/* FUN_14000a930 @ 14000a930 (14 bytes) */

bool FUN_14000a930(longlong param_1)

{
  return param_1 != 0;
}



/* FUN_14000a940 @ 14000a940 (201 bytes) */

LPVOID FUN_14000a940(ulonglong param_1,ulonglong param_2,undefined4 *param_3)

{
  int iVar1;
  undefined4 *puVar2;
  LPVOID pvVar3;
  ulonglong dwBytes;
  
  if ((param_1 != 0) && (0xffffffffffffffe0 / param_1 < param_2)) {
    puVar2 = (undefined4 *)FUN_1400050f0();
    *puVar2 = 0xc;
    FUN_1400019e0(0,0,0,0,0);
    return (LPVOID)0x0;
  }
  dwBytes = param_2 * param_1;
  if (dwBytes == 0) {
    dwBytes = 1;
  }
  do {
    if ((dwBytes < 0xffffffffffffffe1) &&
       (pvVar3 = HeapAlloc(DAT_1400117f8,8,dwBytes), pvVar3 != (LPVOID)0x0)) {
      return pvVar3;
    }
    if (DAT_140011a40 == 0) {
      if (param_3 != (undefined4 *)0x0) {
        *param_3 = 0xc;
      }
      return (LPVOID)0x0;
    }
    iVar1 = _callnewh(dwBytes);
  } while (iVar1 != 0);
  if (param_3 != (undefined4 *)0x0) {
    *param_3 = 0xc;
  }
  return (LPVOID)0x0;
}



/* FUN_14000aa10 @ 14000aa10 (240 bytes) */

LPVOID FUN_14000aa10(LPVOID param_1,ulonglong param_2)

{
  int iVar1;
  DWORD DVar2;
  undefined4 uVar3;
  LPVOID pvVar4;
  undefined4 *puVar5;
  
  if (param_1 == (LPVOID)0x0) {
    pvVar4 = FUN_140002f70(param_2);
    return pvVar4;
  }
  if (param_2 == 0) {
    FUN_140002d30(param_1);
    return (LPVOID)0x0;
  }
  do {
    if (0xffffffffffffffe0 < param_2) {
      _callnewh(param_2);
      puVar5 = (undefined4 *)FUN_1400050f0();
      *puVar5 = 0xc;
      return (LPVOID)0x0;
    }
    if (param_2 == 0) {
      param_2 = 1;
    }
    pvVar4 = HeapReAlloc(DAT_1400117f8,0,param_1,param_2);
    if (pvVar4 != (LPVOID)0x0) {
      return pvVar4;
    }
    if (DAT_140011a40 == 0) {
      puVar5 = (undefined4 *)FUN_1400050f0();
      DVar2 = GetLastError();
      uVar3 = FUN_1400050a0(DVar2);
      *puVar5 = uVar3;
      return (LPVOID)0x0;
    }
    iVar1 = _callnewh(param_2);
  } while (iVar1 != 0);
  puVar5 = (undefined4 *)FUN_1400050f0();
  DVar2 = GetLastError();
  uVar3 = FUN_1400050a0(DVar2);
  *puVar5 = uVar3;
  return (LPVOID)0x0;
}



/* FUN_14000ab00 @ 14000ab00 (11 bytes) */

void FUN_14000ab00(byte *param_1)

{
  FUN_14000b5e0(param_1,(undefined8 *)0x0,10);
  return;
}



/* FUN_14000ab10 @ 14000ab10 (487 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ushort FUN_14000ab10(int param_1,ushort param_2,undefined8 *param_3)

{
  ushort uVar1;
  int iVar2;
  undefined6 extraout_var;
  uint uVar3;
  ushort local_res8 [4];
  CHAR local_res18;
  CHAR local_res19;
  undefined1 local_res1a;
  pthreadlocinfo local_28;
  pthreadmbcinfo local_20;
  DWORD *local_18;
  char local_10;
  
  local_10 = '\0';
  if (param_3 == (undefined8 *)0x0) {
    local_18 = FUN_140003600();
    local_28 = *(pthreadlocinfo *)(local_18 + 0x30);
    local_20 = *(pthreadmbcinfo *)(local_18 + 0x2e);
    if ((local_28 != (pthreadlocinfo)PTR_DAT_140010890) && ((_DAT_140010718 & local_18[0x32]) == 0))
    {
      local_28 = __updatetlocinfo();
    }
    if ((local_20 != (pthreadmbcinfo)PTR_DAT_140010610) && ((_DAT_140010718 & local_18[0x32]) == 0))
    {
      local_20 = __updatetmbcinfo();
    }
    if ((local_18[0x32] & 2) == 0) {
      local_18[0x32] = local_18[0x32] | 2;
      local_10 = '\x01';
    }
  }
  else {
    local_28 = (pthreadlocinfo)*param_3;
    local_20 = (pthreadmbcinfo)param_3[1];
  }
  if (param_1 + 1U < 0x101) {
    local_res8[0] = local_28->locale_name[3][param_1] & param_2;
    if (local_10 != '\0') {
      local_18[0x32] = local_18[0x32] & 0xfffffffd;
      return local_res8[0];
    }
  }
  else {
    uVar1 = FUN_14000b150(param_1 >> 8 & 0xff,&local_28);
    if ((int)CONCAT62(extraout_var,uVar1) == 0) {
      local_res19 = '\0';
      uVar3 = 1;
      local_res18 = (CHAR)param_1;
    }
    else {
      local_res1a = 0;
      uVar3 = 2;
      local_res18 = (CHAR)((uint)param_1 >> 8);
      local_res19 = (CHAR)param_1;
    }
    iVar2 = FUN_140009b20((longlong *)&local_28,1,&local_res18,uVar3,local_res8,
                          local_28->lc_codepage,
                          *(LCID *)((longlong)&local_28->lc_category[0].locale + 4),1);
    if (iVar2 == 0) {
      if (local_10 != '\0') {
        local_18[0x32] = local_18[0x32] & 0xfffffffd;
      }
      return 0;
    }
    local_res8[0] = local_res8[0] & param_2;
    if (local_10 != '\0') {
      local_18[0x32] = local_18[0x32] & 0xfffffffd;
    }
  }
  return local_res8[0];
}



/* __report_gsfailure @ 14000ad00 (330 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */
/* Library Function - Single Match
    __report_gsfailure
   
   Libraries: Visual Studio 2005 Debug, Visual Studio 2005 Release, Visual Studio 2010 Debug, Visual
   Studio 2010 Release */

void __cdecl __report_gsfailure(uintptr_t _StackCookie)

{
  HANDLE hProcess;
  DWORD64 unaff_retaddr;
  uintptr_t local_res8 [4];
  PVOID local_48;
  ulonglong local_40;
  PRUNTIME_FUNCTION local_38;
  DWORD64 local_30;
  DWORD64 local_28;
  undefined8 local_20;
  undefined8 local_18;
  
  local_res8[0] = _StackCookie;
  RtlCaptureContext(&DAT_140011bd0);
  local_30 = DAT_140011cc8;
  local_38 = RtlLookupFunctionEntry(DAT_140011cc8,&local_28,(PUNWIND_HISTORY_TABLE)0x0);
  if (local_38 == (PRUNTIME_FUNCTION)0x0) {
    _DAT_140011c68 = local_res8;
    DAT_140011cc8 = unaff_retaddr;
  }
  else {
    RtlVirtualUnwind(0,local_28,local_30,local_38,(PCONTEXT)&DAT_140011bd0,&local_48,&local_40,
                     (PKNONVOLATILE_CONTEXT_POINTERS)0x0);
  }
  _DAT_140011b40 = DAT_140011cc8;
  _DAT_140011c50 = local_res8[0];
  _DAT_140011b30 = 0xc0000409;
  _DAT_140011b34 = 1;
  local_20 = DAT_140010db0;
  local_18 = DAT_140010db8;
  DAT_140011bc8 = IsDebuggerPresent();
  FUN_140003040();
  SetUnhandledExceptionFilter((LPTOP_LEVEL_EXCEPTION_FILTER)0x0);
  UnhandledExceptionFilter((_EXCEPTION_POINTERS *)&PTR_DAT_14000de20);
  if (DAT_140011bc8 == 0) {
    FUN_140003040();
  }
  hProcess = GetCurrentProcess();
  TerminateProcess(hProcess,0xc0000409);
  return;
}



/* FUN_14000ae50 @ 14000ae50 (99 bytes) */

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8 FUN_14000ae50(LCID param_1)

{
  int iVar1;
  undefined8 uVar2;
  undefined1 auStack_38 [32];
  byte local_18 [6];
  undefined1 local_12;
  ulonglong local_10;
  
  local_10 = DAT_140010db0 ^ (ulonglong)auStack_38;
  local_12 = 0;
  iVar1 = GetLocaleInfoA(param_1,0x1004,(LPSTR)local_18,6);
  if (iVar1 == 0) {
    return 0xffffffff;
  }
  uVar2 = FUN_14000ab00(local_18);
  return uVar2;
}



/* FUN_14000aec0 @ 14000aec0 (643 bytes) */

/* WARNING: Function: __chkstk replaced with injection: alloca_probe */
/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

LPVOID FUN_14000aec0(UINT param_1,UINT param_2,LPCSTR param_3,uint *param_4,LPVOID param_5,
                    undefined4 param_6)

{
  size_t sVar1;
  char cVar2;
  uint cbMultiByte;
  LPCSTR lpMultiByteStr;
  BOOL BVar3;
  int iVar4;
  uint uVar5;
  ulonglong uVar6;
  undefined4 *puVar7;
  longlong lVar8;
  undefined1 *puVar9;
  undefined1 *puVar10;
  LPVOID pvVar11;
  LPCWSTR lpWideCharStr;
  ulonglong uVar12;
  undefined1 auStackY_c8 [32];
  int local_88 [2];
  LPCSTR local_80;
  uint *local_78;
  _cpinfo local_70;
  ulonglong local_58;
  
  puVar9 = auStackY_c8;
  local_58 = DAT_140010db0 ^ (ulonglong)local_88;
  cbMultiByte = *param_4;
  pvVar11 = (LPVOID)0x0;
  local_88[0] = 0;
  if (param_1 == param_2) goto LAB_14000b126;
  local_88[1] = param_1;
  local_80 = param_3;
  local_78 = param_4;
  BVar3 = GetCPInfo(param_1,&local_70);
  if ((((BVar3 == 0) || (local_70.MaxCharSize != 1)) ||
      (BVar3 = GetCPInfo(param_2,&local_70), BVar3 == 0)) || (local_70.MaxCharSize != 1)) {
    uVar5 = MultiByteToWideChar(param_1,1,param_3,cbMultiByte,(LPWSTR)0x0,0);
    puVar9 = auStackY_c8;
    if (uVar5 != 0) goto LAB_14000af5d;
  }
  else {
    local_88[0] = 1;
    if (cbMultiByte == 0xffffffff) {
      lVar8 = -1;
      do {
        if (lVar8 == 0) break;
        lVar8 = lVar8 + -1;
        cVar2 = *param_3;
        param_3 = param_3 + 1;
      } while (cVar2 != '\0');
      uVar5 = ~(uint)lVar8;
    }
    else {
      uVar5 = cbMultiByte;
    }
LAB_14000af5d:
    puVar10 = auStackY_c8;
    puVar9 = auStackY_c8;
    if (0 < (int)uVar5) {
      uVar12 = (ulonglong)(int)uVar5;
      puVar9 = auStackY_c8;
      if (uVar12 < 0x7ffffffffffffff1) {
        sVar1 = uVar12 * 2 + 0x10;
        if (sVar1 < 0x401) {
          uVar6 = uVar12 * 2 + 0x1f;
          if (uVar6 <= sVar1) {
            uVar6 = 0xffffffffffffff0;
          }
          lVar8 = -(uVar6 & 0xfffffffffffffff0);
          puVar9 = auStackY_c8 + lVar8;
          puVar10 = auStackY_c8 + lVar8;
          puVar7 = (undefined4 *)((longlong)local_88 + lVar8);
          if (puVar7 != (undefined4 *)0x0) {
            *puVar7 = 0xcccc;
            goto LAB_14000b009;
          }
        }
        else {
          puVar7 = FUN_140002f70(sVar1);
          lpWideCharStr = (LPCWSTR)0x0;
          puVar9 = auStackY_c8;
          if (puVar7 != (undefined4 *)0x0) {
            *puVar7 = 0xdddd;
LAB_14000b009:
            lpWideCharStr = (LPCWSTR)(puVar7 + 4);
            puVar9 = puVar10;
          }
          if (lpWideCharStr != (LPCWSTR)0x0) {
            *(undefined8 *)(puVar9 + -8) = 0x14000b021;
            FUN_140003060((ulonglong *)lpWideCharStr,0,uVar12 * 2);
            lpMultiByteStr = local_80;
            iVar4 = local_88[1];
            *(uint *)(puVar9 + 0x28) = uVar5;
            *(LPCWSTR *)(puVar9 + 0x20) = lpWideCharStr;
            *(undefined8 *)(puVar9 + -8) = 0x14000b03f;
            iVar4 = MultiByteToWideChar(iVar4,1,lpMultiByteStr,cbMultiByte,
                                        *(LPWSTR *)(puVar9 + 0x20),*(int *)(puVar9 + 0x28));
            if (iVar4 != 0) {
              if (param_5 == (LPVOID)0x0) {
                if (local_88[0] == 0) {
                  *(undefined8 *)(puVar9 + 0x38) = 0;
                  *(undefined8 *)(puVar9 + 0x30) = 0;
                  *(undefined4 *)(puVar9 + 0x28) = 0;
                  *(undefined8 *)(puVar9 + 0x20) = 0;
                  *(undefined8 *)(puVar9 + -8) = 0x14000b0b5;
                  uVar5 = WideCharToMultiByte(param_2,0,lpWideCharStr,uVar5,
                                              *(LPSTR *)(puVar9 + 0x20),*(int *)(puVar9 + 0x28),
                                              *(LPCSTR *)(puVar9 + 0x30),*(LPBOOL *)(puVar9 + 0x38))
                  ;
                  if (uVar5 == 0) goto LAB_14000b111;
                }
                *(undefined8 *)(puVar9 + -8) = 0x14000b0c8;
                pvVar11 = FUN_1400085d0(1,(longlong)(int)uVar5);
                if (pvVar11 != (LPVOID)0x0) {
                  *(undefined8 *)(puVar9 + 0x38) = 0;
                  *(undefined8 *)(puVar9 + 0x30) = 0;
                  *(uint *)(puVar9 + 0x28) = uVar5;
                  *(LPVOID *)(puVar9 + 0x20) = pvVar11;
                  *(undefined8 *)(puVar9 + -8) = 0x14000b0f4;
                  uVar5 = WideCharToMultiByte(param_2,0,lpWideCharStr,uVar5,
                                              *(LPSTR *)(puVar9 + 0x20),*(int *)(puVar9 + 0x28),
                                              *(LPCSTR *)(puVar9 + 0x30),*(LPBOOL *)(puVar9 + 0x38))
                  ;
                  if (uVar5 == 0) {
                    *(undefined8 *)(puVar9 + -8) = 0x14000b100;
                    FUN_140002d30(pvVar11);
                    pvVar11 = (LPVOID)0x0;
                  }
                  else if (cbMultiByte != 0xffffffff) {
                    *local_78 = uVar5;
                  }
                }
              }
              else {
                *(undefined8 *)(puVar9 + 0x38) = 0;
                *(undefined8 *)(puVar9 + 0x30) = 0;
                *(undefined4 *)(puVar9 + 0x28) = param_6;
                *(LPVOID *)(puVar9 + 0x20) = param_5;
                *(undefined8 *)(puVar9 + -8) = 0x14000b078;
                iVar4 = WideCharToMultiByte(param_2,0,lpWideCharStr,uVar5,*(LPSTR *)(puVar9 + 0x20),
                                            *(int *)(puVar9 + 0x28),*(LPCSTR *)(puVar9 + 0x30),
                                            *(LPBOOL *)(puVar9 + 0x38));
                if (iVar4 != 0) {
                  pvVar11 = param_5;
                }
              }
            }
LAB_14000b111:
            if (*(int *)(lpWideCharStr + -8) == 0xdddd) {
              *(undefined8 *)(puVar9 + -8) = 0x14000b123;
              FUN_140002d30(lpWideCharStr + -8);
            }
            goto LAB_14000b126;
          }
        }
      }
    }
  }
  pvVar11 = (LPVOID)0x0;
LAB_14000b126:
  *(undefined8 *)(puVar9 + -8) = 0x14000b132;
  return pvVar11;
}



/* FUN_14000b150 @ 14000b150 (240 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ushort FUN_14000b150(uint param_1,undefined8 *param_2)

{
  wchar_t wVar1;
  undefined *puVar2;
  bool bVar3;
  pthreadlocinfo ptVar4;
  DWORD *local_18;
  
  bVar3 = false;
  if (param_2 == (undefined8 *)0x0) {
    local_18 = FUN_140003600();
    ptVar4 = *(pthreadlocinfo *)(local_18 + 0x30);
    puVar2 = *(undefined **)(local_18 + 0x2e);
    if ((ptVar4 != (pthreadlocinfo)PTR_DAT_140010890) && ((_DAT_140010718 & local_18[0x32]) == 0)) {
      ptVar4 = __updatetlocinfo();
    }
    if ((puVar2 != PTR_DAT_140010610) && ((_DAT_140010718 & local_18[0x32]) == 0)) {
      __updatetmbcinfo();
    }
    if ((local_18[0x32] & 2) == 0) {
      bVar3 = true;
      local_18[0x32] = local_18[0x32] | 2;
    }
  }
  else {
    ptVar4 = (pthreadlocinfo)*param_2;
    bVar3 = false;
  }
  wVar1 = ptVar4->locale_name[3][param_1 & 0xff];
  if (bVar3) {
    local_18[0x32] = local_18[0x32] & 0xfffffffd;
  }
  return wVar1 & 0x8000;
}



/* FUN_14000b250 @ 14000b250 (901 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

uint FUN_14000b250(longlong *param_1,byte *param_2,undefined8 *param_3,uint param_4,uint param_5)

{
  byte *pbVar1;
  ushort uVar2;
  undefined4 *puVar3;
  undefined6 extraout_var;
  uint uVar4;
  int iVar5;
  byte *pbVar6;
  uint uVar7;
  byte bVar8;
  uint uVar9;
  pthreadlocinfo ptVar10;
  pthreadlocinfo local_38;
  pthreadmbcinfo local_30;
  DWORD *local_28;
  char local_20;
  
  local_20 = '\0';
  if (param_1 == (longlong *)0x0) {
    local_28 = FUN_140003600();
    local_38 = *(pthreadlocinfo *)(local_28 + 0x30);
    local_30 = *(pthreadmbcinfo *)(local_28 + 0x2e);
    if ((local_38 != (pthreadlocinfo)PTR_DAT_140010890) && ((_DAT_140010718 & local_28[0x32]) == 0))
    {
      local_38 = __updatetlocinfo();
    }
    if ((local_30 != (pthreadmbcinfo)PTR_DAT_140010610) && ((_DAT_140010718 & local_28[0x32]) == 0))
    {
      local_30 = __updatetmbcinfo();
    }
    if ((local_28[0x32] & 2) == 0) {
      local_28[0x32] = local_28[0x32] | 2;
      local_20 = '\x01';
    }
  }
  else {
    local_38 = (pthreadlocinfo)*param_1;
    local_30 = (pthreadmbcinfo)param_1[1];
  }
  if (param_3 != (undefined8 *)0x0) {
    *param_3 = param_2;
  }
  if ((param_2 == (byte *)0x0) || ((param_4 != 0 && (((int)param_4 < 2 || (0x24 < (int)param_4))))))
  {
    puVar3 = (undefined4 *)FUN_1400050f0();
    *puVar3 = 0x16;
    FUN_1400019e0(0,0,0,0,0);
    if (local_20 != '\0') {
      local_28[0x32] = local_28[0x32] & 0xfffffffd;
    }
    return 0;
  }
  bVar8 = *param_2;
  uVar7 = 0;
  ptVar10 = local_38;
  pbVar1 = param_2;
  while( true ) {
    pbVar6 = pbVar1 + 1;
    if (*(int *)((longlong)&ptVar10->pctype + 4) < 2) {
      uVar4 = (byte)ptVar10->locale_name[3][bVar8] & 8;
    }
    else {
      uVar2 = FUN_14000ab10((uint)bVar8,8,&local_38);
      uVar4 = (uint)CONCAT62(extraout_var,uVar2);
      ptVar10 = local_38;
    }
    if (uVar4 == 0) break;
    bVar8 = *pbVar6;
    pbVar1 = pbVar6;
  }
  if (bVar8 == 0x2d) {
    bVar8 = *pbVar6;
    param_5 = param_5 | 2;
    pbVar6 = pbVar1 + 2;
  }
  else if (bVar8 == 0x2b) {
    bVar8 = *pbVar6;
    pbVar6 = pbVar1 + 2;
  }
  if ((((int)param_4 < 0) || (param_4 == 1)) || (0x24 < (int)param_4)) {
    if (param_3 != (undefined8 *)0x0) {
      *param_3 = param_2;
    }
    if (local_20 != '\0') {
      local_28[0x32] = local_28[0x32] & 0xfffffffd;
    }
    return 0;
  }
  if (param_4 == 0) {
    if (bVar8 != 0x30) {
      param_4 = 10;
      goto LAB_14000b488;
    }
    if ((*pbVar6 != 0x78) && (*pbVar6 != 0x58)) {
      param_4 = 8;
      goto LAB_14000b488;
    }
    param_4 = 0x10;
  }
  else if ((param_4 != 0x10) || (bVar8 != 0x30)) goto LAB_14000b488;
  if ((*pbVar6 == 0x78) || (*pbVar6 == 0x58)) {
    bVar8 = pbVar6[1];
    pbVar6 = pbVar6 + 2;
  }
LAB_14000b488:
  do {
    if ((ptVar10->locale_name[3][bVar8] & 4U) == 0) {
      if ((ptVar10->locale_name[3][bVar8] & 0x103U) == 0) {
LAB_14000b4f6:
        pbVar6 = pbVar6 + -1;
        if ((param_5 & 8) == 0) {
          if (param_3 != (undefined8 *)0x0) {
            pbVar6 = param_2;
          }
          uVar7 = 0;
        }
        else if (((param_5 & 4) != 0) ||
                (((param_5 & 1) == 0 &&
                 ((((param_5 & 2) != 0 && (0x80000000 < uVar7)) ||
                  (((param_5 & 2) == 0 && (0x7fffffff < uVar7)))))))) {
          puVar3 = (undefined4 *)FUN_1400050f0();
          *puVar3 = 0x22;
          if ((param_5 & 1) == 0) {
            uVar7 = ((param_5 & 2) != 0) + 0x7fffffff;
          }
          else {
            uVar7 = 0xffffffff;
          }
        }
        if (param_3 != (undefined8 *)0x0) {
          *param_3 = pbVar6;
        }
        if ((param_5 & 2) != 0) {
          uVar7 = -uVar7;
        }
        if (local_20 != '\0') {
          local_28[0x32] = local_28[0x32] & 0xfffffffd;
        }
        return uVar7;
      }
      if ((byte)(bVar8 + 0x9f) < 0x1a) {
        iVar5 = (char)bVar8 + -0x20;
      }
      else {
        iVar5 = (int)(char)bVar8;
      }
      uVar4 = iVar5 - 0x37;
    }
    else {
      uVar4 = (int)(char)bVar8 - 0x30;
    }
    if (param_4 <= uVar4) goto LAB_14000b4f6;
    uVar9 = (uint)(0xffffffff / (ulonglong)param_4);
    if ((uVar7 < uVar9) || ((uVar7 == uVar9 && (uVar4 <= (uint)(0xffffffff % (ulonglong)param_4)))))
    {
      uVar7 = uVar7 * param_4 + uVar4;
      param_5 = param_5 | 8;
    }
    else {
      param_5 = param_5 | 0xc;
      if (param_3 == (undefined8 *)0x0) goto LAB_14000b4f6;
    }
    bVar8 = *pbVar6;
    pbVar6 = pbVar6 + 1;
  } while( true );
}



/* FUN_14000b5e0 @ 14000b5e0 (59 bytes) */

void FUN_14000b5e0(byte *param_1,undefined8 *param_2,uint param_3)

{
  if (DAT_140011548 == 0) {
    FUN_14000b250((longlong *)&PTR_DAT_1400108a0,param_1,param_2,param_3,0);
    return;
  }
  FUN_14000b250((longlong *)0x0,param_1,param_2,param_3,0);
  return;
}



/* _CallSettingFrame @ 14000b650 (69 bytes) */

/* Library Function - Single Match
    _CallSettingFrame
   
   Libraries: Visual Studio 2005 Debug, Visual Studio 2005 Release */

void _CallSettingFrame(void)

{
  code *pcVar1;
  
  pcVar1 = (code *)FUN_14000a830();
  (*pcVar1)();
  FUN_14000a860();
  FUN_14000a830();
  return;
}



/* __chkstk @ 14000b6b0 (78 bytes) */

/* WARNING: This is an inlined function */
/* Library Function - Single Match
    __chkstk
   
   Libraries: Visual Studio 2005, Visual Studio 2008, Visual Studio 2010, Visual Studio 2012 */

void __chkstk(void)

{
  undefined1 *in_RAX;
  undefined1 *puVar1;
  undefined1 *puVar2;
  undefined1 local_res8 [32];
  
  puVar1 = local_res8 + -(longlong)in_RAX;
  if (local_res8 < in_RAX) {
    puVar1 = (undefined1 *)0x0;
  }
  if (puVar1 < StackLimit) {
    puVar2 = StackLimit;
    do {
      puVar2 = puVar2 + -0x1000;
      *puVar2 = 0;
    } while ((undefined1 *)((ulonglong)puVar1 & 0xfffffffffffff000) != puVar2);
  }
  return;
}



