/* FUN_00401010 @ 00401010 (41 bytes) */

exception * __thiscall FUN_00401010(void *this,byte param_1)

{
  *(undefined ***)this = std::bad_alloc::vftable;
  std::exception::~exception(this);
  if ((param_1 & 1) != 0) {
    operator_delete(this);
  }
  return this;
}



/* FUN_00401040 @ 00401040 (181 bytes) */

void FUN_00401040(void)

{
  HANDLE hObject;
  int iVar1;
  wchar_t *unaff_EDI;
  undefined4 local_234 [9];
  wchar_t local_210 [260];
  undefined4 local_8;
  
  local_8 = DAT_00406018 ^ (uint)(local_210 + 0x106);
  local_234[0] = 0x22c;
  hObject = (HANDLE)CreateToolhelp32Snapshot(2,0);
  if (hObject == (HANDLE)0xffffffff) {
    __security_check_cookie(local_8 ^ (uint)(local_210 + 0x106));
    return;
  }
  iVar1 = Process32FirstW(hObject,local_234);
  while( true ) {
    if (iVar1 == 0) {
      CloseHandle(hObject);
      __security_check_cookie(local_8 ^ (uint)(local_210 + 0x106));
      return;
    }
    iVar1 = _wcsicmp(unaff_EDI,local_210);
    if (iVar1 == 0) break;
    iVar1 = Process32NextW(hObject,local_234);
  }
  CloseHandle(hObject);
  __security_check_cookie(local_8 ^ (uint)(local_210 + 0x106));
  return;
}



/* FUN_00401100 @ 00401100 (257 bytes) */

void __cdecl FUN_00401100(wchar_t *param_1)

{
  HANDLE hObject;
  int iVar1;
  HANDLE hProcess;
  BOOL BVar2;
  UINT local_238;
  UINT local_234 [2];
  DWORD local_22c;
  wchar_t local_210 [260];
  undefined4 local_8;
  
  local_8 = DAT_00406018 ^ (uint)(local_210 + 0x106);
  local_234[0] = 0x22c;
  hObject = (HANDLE)CreateToolhelp32Snapshot(2,0);
  if (hObject == (HANDLE)0xffffffff) {
    __security_check_cookie(local_8 ^ (uint)(local_210 + 0x106));
    return;
  }
  iVar1 = Process32FirstW(hObject,local_234);
  while (iVar1 != 0) {
    iVar1 = _wcsicmp(param_1,local_210);
    if (iVar1 == 0) {
      hProcess = OpenProcess(0x1fffff,1,local_22c);
      GetExitCodeProcess(hProcess,&local_238);
      BVar2 = TerminateProcess(hProcess,local_238);
      if (BVar2 != 0) {
        WaitForSingleObject(hProcess,0xffffffff);
      }
      CloseHandle(hProcess);
    }
    iVar1 = Process32NextW(hObject,local_234);
  }
  CloseHandle(hObject);
  __security_check_cookie(local_8 ^ (uint)(local_210 + 0x106));
  return;
}



/* FUN_00401210 @ 00401210 (357 bytes) */

/* WARNING: Function: __alloca_probe replaced with injection: alloca_probe */

void FUN_00401210(void)

{
  short *psVar1;
  wchar_t wVar2;
  short sVar3;
  wchar_t *pwVar4;
  WCHAR *pWVar5;
  BOOL BVar6;
  undefined4 *puVar7;
  wchar_t awStackY_4045f0 [2105986];
  WCHAR local_c4;
  undefined4 local_c2 [9];
  undefined4 uStack_9c;
  _STARTUPINFOW local_84;
  _PROCESS_INFORMATION local_38;
  DWORD local_28;
  undefined4 local_24;
  undefined4 local_14;
  uint local_10;
  undefined4 local_8;
  
  local_8 = DAT_00406018 ^ (int)register0x00000010 - 4U;
  local_38.hThread = (HANDLE)0x0;
  local_38.dwProcessId = 0;
  local_38.dwThreadId = 0;
  local_28 = 0;
  local_38.hProcess = (HANDLE)0x0;
  uStack_9c = 0x40124a;
  memset(&local_84.lpReserved,0,0x40);
  local_84.cb = 0x44;
  local_84.wShowWindow = 0;
  local_84.dwFlags = 1;
  pWVar5 = &local_c4;
  memset(&local_c4,0,0x36);
  pwVar4 = L"upgrade\\UpdateProduct.exe";
  do {
    wVar2 = *pwVar4;
    *(wchar_t *)((int)awStackY_4045f0 + (int)pwVar4) = wVar2;
    pwVar4 = pwVar4 + 1;
  } while (wVar2 != L'\0');
  puVar7 = local_c2 + -1;
  do {
    psVar1 = (short *)((int)puVar7 + 2);
    puVar7 = (undefined4 *)((int)puVar7 + 2);
  } while (*psVar1 != 0);
  *puVar7 = 0x20;
  puVar7 = local_c2 + -1;
  do {
    psVar1 = (short *)((int)puVar7 + 2);
    puVar7 = (undefined4 *)((int)puVar7 + 2);
  } while (*psVar1 != 0);
  *(undefined2 *)puVar7 = 0;
  local_10 = 7;
  local_14 = 0;
  local_24 = (void *)((uint)local_24._2_2_ << 0x10);
  do {
    sVar3 = *pWVar5;
    pWVar5 = pWVar5 + 1;
  } while (sVar3 != 0);
  FUN_00402220(&local_24,(int)pWVar5 - (int)local_c2 >> 1);
  BVar6 = CreateProcessW((LPCWSTR)0x0,&local_c4,(LPSECURITY_ATTRIBUTES)0x0,
                         (LPSECURITY_ATTRIBUTES)0x0,0,0,(LPVOID)0x0,(LPCWSTR)0x0,&local_84,&local_38
                        );
  if (BVar6 != 0) {
    WaitForSingleObject(local_38.hProcess,0xffffffff);
    GetExitCodeProcess(local_38.hProcess,&local_28);
    CloseHandle(local_38.hProcess);
    CloseHandle(local_38.hThread);
  }
  if (7 < local_10) {
    operator_delete(local_24);
  }
  __security_check_cookie(local_8 ^ (int)register0x00000010 - 4U);
  return;
}



/* FUN_00401380 @ 00401380 (261 bytes) */

void FUN_00401380(void)

{
  BOOL BVar1;
  DWORD DVar2;
  LPPROCESS_INFORMATION unaff_EDI;
  _STARTUPINFOA local_154;
  DWORD local_110;
  char local_10c;
  undefined1 local_10b [259];
  undefined4 local_8;
  
  local_8 = DAT_00406018 ^ (uint)(local_10b + 0x107);
  memset(&local_154.lpReserved,0,0x40);
  local_154.cb = 0x44;
  local_154.wShowWindow = 0;
  local_154.dwFlags = 1;
  local_10c = '\0';
  memset(local_10b,0,0x103);
  strcat_s(&local_10c,0x104,"\"");
  strcat_s(&local_10c,0x104,"upgrade\\AUC.exe");
  strcat_s(&local_10c,0x104,"\"");
  BVar1 = CreateProcessA((LPCSTR)0x0,&local_10c,(LPSECURITY_ATTRIBUTES)0x0,
                         (LPSECURITY_ATTRIBUTES)0x0,0,0x30,(LPVOID)0x0,(LPCSTR)0x0,&local_154,
                         unaff_EDI);
  if (BVar1 != 0) {
    DVar2 = WaitForSingleObject(unaff_EDI->hProcess,1000);
    if (DVar2 != 0) {
      __security_check_cookie(local_8 ^ (uint)(local_10b + 0x107));
      return;
    }
    GetExitCodeProcess(unaff_EDI->hProcess,&local_110);
  }
  __security_check_cookie(local_8 ^ (uint)(local_10b + 0x107));
  return;
}



/* FUN_00401490 @ 00401490 (2616 bytes) */

void FUN_00401490(void)

{
  WCHAR WVar1;
  char cVar2;
  wchar_t *pwVar3;
  HDC hdc;
  LPCWSTR pWVar4;
  WCHAR *pWVar5;
  undefined4 extraout_ECX;
  undefined4 extraout_EDX;
  ulonglong uVar6;
  _STARTUPINFOW local_6e4;
  _STARTUPINFOW local_69c;
  _STARTUPINFOW local_654;
  _STARTUPINFOW local_60c;
  _STARTUPINFOW local_5c4;
  _PROCESS_INFORMATION local_57c;
  _PROCESS_INFORMATION local_56c;
  _PROCESS_INFORMATION local_55c;
  _PROCESS_INFORMATION local_54c;
  _PROCESS_INFORMATION local_53c;
  double local_52c;
  int local_524;
  undefined4 local_520;
  undefined4 local_510;
  uint local_50c;
  undefined4 local_504;
  undefined4 local_4f4;
  uint local_4f0;
  undefined4 local_4e8;
  undefined4 local_4d8;
  uint local_4d4;
  undefined4 local_4cc;
  undefined4 local_4bc;
  uint local_4b8;
  undefined4 local_4b0;
  undefined4 local_4a0;
  uint local_49c;
  undefined4 local_494;
  undefined4 local_484;
  uint local_480;
  undefined4 local_478;
  undefined4 local_468;
  uint local_464;
  WCHAR local_45c;
  undefined1 local_45a [510];
  WCHAR local_25c;
  undefined1 local_25a [530];
  wchar_t local_48;
  undefined1 local_46 [50];
  uint local_14;
  void *local_10;
  undefined1 *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &LAB_0040308d;
  local_10 = ExceptionList;
  local_14 = DAT_00406018 ^ (uint)(local_46 + 0x42);
  ExceptionList = &local_10;
  local_25c = L'\0';
  memset(local_25a,0,0x208);
  GetModuleFileNameW((HMODULE)0x0,&local_25c,0x104);
  pwVar3 = wcsrchr(&local_25c,L'\\');
  *pwVar3 = L'\0';
  pwVar3 = wcsrchr(&local_25c,L'\\');
  *pwVar3 = L'\0';
  local_464 = 7;
  local_468 = 0;
  local_478 = (LPCWSTR)((uint)local_478._2_2_ << 0x10);
  pWVar5 = &local_25c;
  local_8 = 0;
  do {
    WVar1 = *pWVar5;
    pWVar5 = pWVar5 + 1;
  } while (WVar1 != L'\0');
  FUN_00401fe0(&local_478,(int)pWVar5 - (int)local_25a >> 1);
  FUN_00401fe0(&local_478,5);
  cVar2 = FUN_00401040();
  if (cVar2 != '\0') {
    FUN_00401100(L"ut-cache.exe");
  }
  local_57c.hProcess = (HANDLE)0x0;
  local_57c.hThread = (HANDLE)0x0;
  local_57c.dwProcessId = 0;
  local_57c.dwThreadId = 0;
  memset(&local_60c,0,0x44);
  local_60c.wShowWindow = 0;
  local_60c.hStdError = (HANDLE)0x0;
  local_60c.hStdOutput = (HANDLE)0x0;
  local_60c.dwFlags = 0x101;
  local_4d4 = 7;
  local_4d8 = 0;
  local_4e8 = (wchar_t *)((uint)local_4e8._2_2_ << 0x10);
  local_8._0_1_ = 1;
  FUN_00401fe0(&local_4e8,0x11);
  pWVar5 = &local_25c;
  do {
    WVar1 = *pWVar5;
    pWVar5 = pWVar5 + 1;
  } while (WVar1 != L'\0');
  FUN_00401fe0(&local_4e8,(int)pWVar5 - (int)local_25a >> 1);
  FUN_00401fe0(&local_4e8,0x29);
  pWVar5 = &local_25c;
  do {
    WVar1 = *pWVar5;
    pWVar5 = pWVar5 + 1;
  } while (WVar1 != L'\0');
  FUN_00401fe0(&local_4e8,(int)pWVar5 - (int)local_25a >> 1);
  FUN_00401fe0(&local_4e8,0x19);
  pwVar3 = local_4e8;
  if (local_4d4 < 8) {
    pwVar3 = (wchar_t *)&local_4e8;
  }
  pwVar3 = _wcsdup(pwVar3);
  CreateProcessW((LPCWSTR)0x0,pwVar3,(LPSECURITY_ATTRIBUTES)0x0,(LPSECURITY_ATTRIBUTES)0x0,0,0,
                 (LPVOID)0x0,(LPCWSTR)0x0,&local_60c,&local_57c);
  local_56c.hProcess = (HANDLE)0x0;
  local_56c.hThread = (HANDLE)0x0;
  local_56c.dwProcessId = 0;
  local_56c.dwThreadId = 0;
  memset(&local_69c,0,0x44);
  local_69c.wShowWindow = 0;
  local_69c.hStdError = (HANDLE)0x0;
  local_69c.hStdOutput = (HANDLE)0x0;
  local_69c.dwFlags = 0x101;
  local_49c = 7;
  local_4a0 = 0;
  local_4b0 = (wchar_t *)((uint)local_4b0._2_2_ << 0x10);
  local_8._0_1_ = 2;
  FUN_00401fe0(&local_4b0,1);
  pWVar5 = &local_25c;
  do {
    WVar1 = *pWVar5;
    pWVar5 = pWVar5 + 1;
  } while (WVar1 != L'\0');
  FUN_00401fe0(&local_4b0,(int)pWVar5 - (int)local_25a >> 1);
  FUN_00401fe0(&local_4b0,0x1c);
  pWVar5 = &local_25c;
  do {
    WVar1 = *pWVar5;
    pWVar5 = pWVar5 + 1;
  } while (WVar1 != L'\0');
  FUN_00401fe0(&local_4b0,(int)pWVar5 - (int)local_25a >> 1);
  FUN_00401fe0(&local_4b0,0xd);
  FUN_00401fe0(&local_4b0,0x10);
  pwVar3 = local_4b0;
  if (local_49c < 8) {
    pwVar3 = (wchar_t *)&local_4b0;
  }
  pwVar3 = _wcsdup(pwVar3);
  pWVar4 = local_478;
  if (local_464 < 8) {
    pWVar4 = (LPCWSTR)&local_478;
  }
  CreateProcessW((LPCWSTR)0x0,pwVar3,(LPSECURITY_ATTRIBUTES)0x0,(LPSECURITY_ATTRIBUTES)0x0,0,0,
                 (LPVOID)0x0,pWVar4,&local_69c,&local_56c);
  local_4b8 = 7;
  local_4bc = 0;
  local_4cc = (LPCWSTR)((uint)local_4cc._2_2_ << 0x10);
  pWVar5 = &local_25c;
  local_8 = CONCAT31(local_8._1_3_,3);
  do {
    WVar1 = *pWVar5;
    pWVar5 = pWVar5 + 1;
  } while (WVar1 != L'\0');
  FUN_00401fe0(&local_4cc,(int)pWVar5 - (int)local_25a >> 1);
  FUN_00401fe0(&local_4cc,0x10);
  cVar2 = FUN_00401040();
  if (cVar2 != '\0') {
    FUN_00401100(L"ut-executor.exe");
  }
  local_54c.hProcess = (HANDLE)0x0;
  local_54c.hThread = (HANDLE)0x0;
  local_54c.dwProcessId = 0;
  local_54c.dwThreadId = 0;
  memset(&local_654,0,0x44);
  local_654.wShowWindow = 0;
  local_654.hStdError = (HANDLE)0x0;
  local_654.hStdOutput = (HANDLE)0x0;
  local_654.dwFlags = 0x101;
  local_45c = L'\0';
  memset(local_45a,0,0x1fe);
  pWVar4 = local_4cc;
  if (local_4b8 < 8) {
    pWVar4 = (LPCWSTR)&local_4cc;
  }
  GetPrivateProfileStringW(L"Config",L"Startup",(LPCWSTR)0x0,&local_45c,0x200,pWVar4);
  local_480 = 7;
  local_484 = 0;
  local_494 = (wchar_t *)((uint)local_494._2_2_ << 0x10);
  local_8 = CONCAT31(local_8._1_3_,4);
  FUN_00401fe0(&local_494,1);
  pWVar5 = &local_25c;
  do {
    WVar1 = *pWVar5;
    pWVar5 = pWVar5 + 1;
  } while (WVar1 != L'\0');
  FUN_00401fe0(&local_494,(int)pWVar5 - (int)local_25a >> 1);
  FUN_00401fe0(&local_494,0x20);
  pWVar5 = &local_45c;
  do {
    WVar1 = *pWVar5;
    pWVar5 = pWVar5 + 1;
  } while (WVar1 != L'\0');
  FUN_00401fe0(&local_494,(int)pWVar5 - (int)local_45a >> 1);
  FUN_00401fe0(&local_494,0x2e);
  FUN_00401fe0(&local_494,0x1a);
  pwVar3 = local_494;
  if (local_480 < 8) {
    pwVar3 = (wchar_t *)&local_494;
  }
  pwVar3 = _wcsdup(pwVar3);
  pWVar4 = local_478;
  if (local_464 < 8) {
    pWVar4 = (LPCWSTR)&local_478;
  }
  CreateProcessW((LPCWSTR)0x0,pwVar3,(LPSECURITY_ATTRIBUTES)0x0,(LPSECURITY_ATTRIBUTES)0x0,0,0,
                 (LPVOID)0x0,pWVar4,&local_654,&local_54c);
  cVar2 = FUN_00401040();
  if (cVar2 != '\0') {
    FUN_00401100(L"ftpSvr.exe");
  }
  local_53c.hProcess = (HANDLE)0x0;
  local_53c.hThread = (HANDLE)0x0;
  local_53c.dwProcessId = 0;
  local_53c.dwThreadId = 0;
  memset(&local_6e4,0,0x44);
  local_6e4.wShowWindow = 0;
  local_6e4.dwFlags = 1;
  local_4f0 = 7;
  local_4f4 = 0;
  local_504 = (wchar_t *)((uint)local_504._2_2_ << 0x10);
  local_8 = CONCAT31(local_8._1_3_,5);
  FUN_00401fe0(&local_504,1);
  pWVar5 = &local_25c;
  do {
    WVar1 = *pWVar5;
    pWVar5 = pWVar5 + 1;
  } while (WVar1 != L'\0');
  FUN_00401fe0(&local_504,(int)pWVar5 - (int)local_25a >> 1);
  FUN_00401fe0(&local_504,0x19);
  pwVar3 = local_504;
  if (local_4f0 < 8) {
    pwVar3 = (wchar_t *)&local_504;
  }
  pwVar3 = _wcsdup(pwVar3);
  pWVar4 = local_478;
  if (local_464 < 8) {
    pWVar4 = (LPCWSTR)&local_478;
  }
  CreateProcessW((LPCWSTR)0x0,pwVar3,(LPSECURITY_ATTRIBUTES)0x0,(LPSECURITY_ATTRIBUTES)0x0,0,0,
                 (LPVOID)0x0,pWVar4,&local_6e4,&local_53c);
  hdc = GetDC((HWND)0x0);
  local_524 = GetDeviceCaps(hdc,0x76);
  local_52c = (double)local_524;
  local_524 = GetDeviceCaps(hdc,8);
  local_52c = local_52c / (double)local_524;
  GetDeviceCaps(hdc,0x75);
  GetDeviceCaps(hdc,10);
  uVar6 = FUN_00402f30(extraout_ECX,extraout_EDX);
  local_48 = L'\0';
  memset(local_46,0,0x30);
  _itow((int)uVar6,&local_48,10);
  pWVar4 = local_4cc;
  if (local_4b8 < 8) {
    pWVar4 = (LPCWSTR)&local_4cc;
  }
  WritePrivateProfileStringW(L"ShellConfig",L"WindowScale",&local_48,pWVar4);
  cVar2 = FUN_00401040();
  if (cVar2 != '\0') {
    FUN_00401100(L"shell.exe");
  }
  local_55c.hProcess = (HANDLE)0x0;
  local_55c.hThread = (HANDLE)0x0;
  local_55c.dwProcessId = 0;
  local_55c.dwThreadId = 0;
  memset(&local_5c4,0,0x44);
  local_5c4.wShowWindow = 1;
  local_5c4.hStdError = (HANDLE)0x0;
  local_5c4.hStdOutput = (HANDLE)0x0;
  local_5c4.dwFlags = 0x101;
  local_50c = 7;
  local_510 = 0;
  local_520 = (wchar_t *)((uint)local_520._2_2_ << 0x10);
  local_8 = CONCAT31(local_8._1_3_,6);
  FUN_00401fe0(&local_520,1);
  pWVar5 = &local_25c;
  do {
    WVar1 = *pWVar5;
    pWVar5 = pWVar5 + 1;
  } while (WVar1 != L'\0');
  FUN_00401fe0(&local_520,(int)pWVar5 - (int)local_25a >> 1);
  FUN_00401fe0(&local_520,0x11);
  pwVar3 = local_520;
  if (local_50c < 8) {
    pwVar3 = (wchar_t *)&local_520;
  }
  pwVar3 = _wcsdup(pwVar3);
  pWVar4 = local_478;
  if (local_464 < 8) {
    pWVar4 = (LPCWSTR)&local_478;
  }
  CreateProcessW((LPCWSTR)0x0,pwVar3,(LPSECURITY_ATTRIBUTES)0x0,(LPSECURITY_ATTRIBUTES)0x0,0,0,
                 (LPVOID)0x0,pWVar4,&local_5c4,&local_55c);
  WaitForSingleObject(local_55c.hProcess,0xffffffff);
  if (local_54c.hProcess != (HANDLE)0x0) {
    TerminateProcess(local_54c.hProcess,0);
    CloseHandle(local_54c.hThread);
  }
  if (local_53c.hProcess != (HANDLE)0x0) {
    TerminateProcess(local_53c.hProcess,0);
    CloseHandle(local_53c.hThread);
  }
  local_8._0_1_ = 5;
  if (7 < local_50c) {
    operator_delete(local_520);
  }
  local_8._0_1_ = 4;
  local_50c = 7;
  local_510 = 0;
  local_520 = (wchar_t *)((uint)local_520 & 0xffff0000);
  if (7 < local_4f0) {
    operator_delete(local_504);
  }
  local_8._0_1_ = 3;
  local_4f0 = 7;
  local_4f4 = 0;
  local_504 = (wchar_t *)((uint)local_504 & 0xffff0000);
  if (7 < local_480) {
    operator_delete(local_494);
  }
  local_8._0_1_ = 2;
  local_480 = 7;
  local_484 = 0;
  local_494 = (wchar_t *)((uint)local_494 & 0xffff0000);
  if (7 < local_4b8) {
    operator_delete(local_4cc);
  }
  local_8._0_1_ = 1;
  local_4b8 = 7;
  local_4bc = 0;
  local_4cc = (LPCWSTR)((uint)local_4cc & 0xffff0000);
  if (7 < local_49c) {
    operator_delete(local_4b0);
  }
  local_8 = (uint)local_8._1_3_ << 8;
  local_49c = 7;
  local_4a0 = 0;
  local_4b0 = (wchar_t *)((uint)local_4b0 & 0xffff0000);
  if (7 < local_4d4) {
    operator_delete(local_4e8);
  }
  local_8 = 0xffffffff;
  local_4d4 = 7;
  local_4d8 = 0;
  local_4e8 = (wchar_t *)((uint)local_4e8 & 0xffff0000);
  if (7 < local_464) {
    operator_delete(local_478);
  }
  ExceptionList = local_10;
  __security_check_cookie(local_14 ^ (uint)(local_46 + 0x42));
  return;
}



/* FUN_00401ed0 @ 00401ed0 (111 bytes) */

undefined4 FUN_00401ed0(void)

{
  HWND hWnd;
  DWORD idAttach;
  DWORD idAttachTo;
  HWND unaff_ESI;
  
  hWnd = GetForegroundWindow();
  idAttach = GetCurrentThreadId();
  idAttachTo = GetWindowThreadProcessId(hWnd,(LPDWORD)0x0);
  AttachThreadInput(idAttach,idAttachTo,1);
  ShowWindow(unaff_ESI,1);
  SetWindowPos(unaff_ESI,(HWND)0xffffffff,0,0,0,0,3);
  SetWindowPos(unaff_ESI,(HWND)0xfffffffe,0,0,0,0,3);
  SetForegroundWindow(unaff_ESI);
  AttachThreadInput(idAttach,idAttachTo,0);
  return 1;
}



/* FUN_00401f40 @ 00401f40 (97 bytes) */

undefined4 __cdecl FUN_00401f40(int param_1)

{
  HWND pHVar1;
  int iVar2;
  
  pHVar1 = FindWindowW(L"SHELL",L"英语听说模拟测试系统");
  if (pHVar1 != (HWND)0x0) {
    FUN_00401ed0();
    return 0;
  }
  if (param_1 == 1) {
    iVar2 = FUN_00401210();
    if ((iVar2 == 1) || (iVar2 == 2)) {
      FUN_00401380();
      return 0;
    }
  }
  FUN_00401490();
  return 0;
}



/* FUN_00401fb0 @ 00401fb0 (38 bytes) */

void FUN_00401fb0(void)

{
  undefined4 *unaff_ESI;
  
  if (7 < (uint)unaff_ESI[5]) {
    operator_delete((void *)*unaff_ESI);
  }
  unaff_ESI[5] = 7;
  unaff_ESI[4] = 0;
  *(undefined2 *)unaff_ESI = 0;
  return;
}



/* FUN_00401fe0 @ 00401fe0 (224 bytes) */

int * __thiscall FUN_00401fe0(void *this,uint param_1)

{
  int iVar1;
  uint uVar2;
  bool bVar3;
  void *in_EAX;
  int *piVar4;
  void *pvVar5;
  
  if (in_EAX != (void *)0x0) {
    uVar2 = *(uint *)((int)this + 0x14);
    if (uVar2 < 8) {
      pvVar5 = this;
    }
    else {
      pvVar5 = *(void **)this;
    }
    if (pvVar5 <= in_EAX) {
      if (uVar2 < 8) {
        pvVar5 = this;
      }
      else {
        pvVar5 = *(void **)this;
      }
      if (in_EAX < (void *)((int)pvVar5 + *(int *)((int)this + 0x10) * 2)) {
        if (uVar2 < 8) {
          piVar4 = (int *)FUN_00402170(this,(int)in_EAX - (int)this >> 1);
          return piVar4;
        }
        piVar4 = (int *)FUN_00402170(this,(int)in_EAX - *(int *)this >> 1);
        return piVar4;
      }
    }
  }
  if (-*(int *)((int)this + 0x10) - 1U <= param_1) {
                    /* WARNING: Subroutine does not return */
    std::_Xlength_error("string too long");
  }
  if (param_1 != 0) {
    iVar1 = *(int *)((int)this + 0x10) + param_1;
    bVar3 = FUN_004023b0();
    if (bVar3) {
      if (*(uint *)((int)this + 0x14) < 8) {
        pvVar5 = this;
      }
      else {
        pvVar5 = *(void **)this;
      }
      memcpy((void *)((int)pvVar5 + *(int *)((int)this + 0x10) * 2),in_EAX,param_1 * 2);
      *(int *)((int)this + 0x10) = iVar1;
      if (7 < *(uint *)((int)this + 0x14)) {
        *(undefined2 *)(*(int *)this + iVar1 * 2) = 0;
        return this;
      }
      *(undefined2 *)((int)this + iVar1 * 2) = 0;
    }
  }
  return this;
}



/* FUN_004020c0 @ 004020c0 (169 bytes) */

void FUN_004020c0(int *param_1,uint param_2)

{
  size_t _Size;
  bool bVar1;
  uint in_EAX;
  int *_Dst;
  uint uVar2;
  int *unaff_EDI;
  
  if ((uint)param_1[4] < param_2) {
                    /* WARNING: Subroutine does not return */
    std::_Xout_of_range("invalid string position");
  }
  uVar2 = param_1[4] - param_2;
  if (in_EAX < uVar2) {
    uVar2 = in_EAX;
  }
  if (unaff_EDI == param_1) {
    FUN_00402330(uVar2 + param_2);
    FUN_00402330(0);
    return;
  }
  bVar1 = FUN_004023b0();
  if (bVar1) {
    if (7 < (uint)param_1[5]) {
      param_1 = (int *)*param_1;
    }
    if ((uint)unaff_EDI[5] < 8) {
      _Dst = unaff_EDI;
    }
    else {
      _Dst = (int *)*unaff_EDI;
    }
    _Size = uVar2 * 2;
    memcpy(_Dst,(void *)((int)param_1 + param_2 * 2),_Size);
    unaff_EDI[4] = uVar2;
    if (7 < (uint)unaff_EDI[5]) {
      *(undefined2 *)(_Size + *unaff_EDI) = 0;
      return;
    }
    *(undefined2 *)(_Size + (int)unaff_EDI) = 0;
  }
  return;
}



/* FUN_00402170 @ 00402170 (173 bytes) */

void FUN_00402170(undefined4 *param_1,uint param_2)

{
  int iVar1;
  bool bVar2;
  uint in_EAX;
  uint uVar3;
  int *piVar4;
  int *unaff_EDI;
  
  if ((uint)param_1[4] < param_2) {
                    /* WARNING: Subroutine does not return */
    std::_Xout_of_range("invalid string position");
  }
  uVar3 = param_1[4] - param_2;
  if (uVar3 < in_EAX) {
    in_EAX = uVar3;
  }
  if (-unaff_EDI[4] - 1U <= in_EAX) {
                    /* WARNING: Subroutine does not return */
    std::_Xlength_error("string too long");
  }
  if (in_EAX != 0) {
    iVar1 = unaff_EDI[4] + in_EAX;
    bVar2 = FUN_004023b0();
    if (bVar2) {
      if (7 < (uint)param_1[5]) {
        param_1 = (undefined4 *)*param_1;
      }
      if ((uint)unaff_EDI[5] < 8) {
        piVar4 = unaff_EDI;
      }
      else {
        piVar4 = (int *)*unaff_EDI;
      }
      memcpy((void *)((int)piVar4 + unaff_EDI[4] * 2),(void *)((int)param_1 + param_2 * 2),
             in_EAX * 2);
      unaff_EDI[4] = iVar1;
      if (7 < (uint)unaff_EDI[5]) {
        *(undefined2 *)(*unaff_EDI + iVar1 * 2) = 0;
        return;
      }
      *(undefined2 *)((int)unaff_EDI + iVar1 * 2) = 0;
    }
  }
  return;
}



/* FUN_00402220 @ 00402220 (259 bytes) */

int * __thiscall FUN_00402220(void *this,uint param_1)

{
  uint uVar1;
  size_t _Size;
  void *in_EAX;
  int *piVar2;
  void *pvVar3;
  
  if (in_EAX != (void *)0x0) {
    uVar1 = *(uint *)((int)this + 0x14);
    if (uVar1 < 8) {
      pvVar3 = this;
    }
    else {
      pvVar3 = *(void **)this;
    }
    if (pvVar3 <= in_EAX) {
      if (uVar1 < 8) {
        pvVar3 = this;
      }
      else {
        pvVar3 = *(void **)this;
      }
      if (in_EAX < (void *)((int)pvVar3 + *(int *)((int)this + 0x10) * 2)) {
        if (uVar1 < 8) {
          piVar2 = (int *)FUN_004020c0(this,(int)in_EAX - (int)this >> 1);
          return piVar2;
        }
        piVar2 = (int *)FUN_004020c0(this,(int)in_EAX - *(int *)this >> 1);
        return piVar2;
      }
    }
  }
  if (0x7ffffffe < param_1) {
                    /* WARNING: Subroutine does not return */
    std::_Xlength_error("string too long");
  }
  if (*(uint *)((int)this + 0x14) < param_1) {
    FUN_00402400((int)this,param_1);
    if (param_1 == 0) {
      return this;
    }
  }
  else if (param_1 == 0) {
    *(undefined4 *)((int)this + 0x10) = 0;
    if (*(uint *)((int)this + 0x14) < 8) {
      *(undefined2 *)this = 0;
      return this;
    }
    **(undefined2 **)this = 0;
    return this;
  }
  if (*(uint *)((int)this + 0x14) < 8) {
    pvVar3 = this;
  }
  else {
    pvVar3 = *(void **)this;
  }
  _Size = param_1 * 2;
  memcpy(pvVar3,in_EAX,_Size);
  *(uint *)((int)this + 0x10) = param_1;
  if (*(uint *)((int)this + 0x14) < 8) {
    *(undefined2 *)(_Size + (int)this) = 0;
    return this;
  }
  *(undefined2 *)(_Size + *(int *)this) = 0;
  return this;
}



/* FUN_00402330 @ 00402330 (123 bytes) */

void __fastcall FUN_00402330(uint param_1)

{
  int *piVar1;
  uint in_EAX;
  uint uVar2;
  int iVar3;
  int *piVar4;
  int *unaff_ESI;
  
  if ((uint)unaff_ESI[4] < param_1) {
                    /* WARNING: Subroutine does not return */
    std::_Xout_of_range("invalid string position");
  }
  uVar2 = unaff_ESI[4] - param_1;
  if (uVar2 < in_EAX) {
    in_EAX = uVar2;
  }
  if (in_EAX != 0) {
    if ((uint)unaff_ESI[5] < 8) {
      piVar4 = unaff_ESI;
      piVar1 = unaff_ESI;
    }
    else {
      piVar4 = (int *)*unaff_ESI;
      piVar1 = (int *)*unaff_ESI;
    }
    memmove((void *)((int)piVar4 + param_1 * 2),(void *)((int)piVar1 + (param_1 + in_EAX) * 2),
            (uVar2 - in_EAX) * 2);
    iVar3 = unaff_ESI[4] - in_EAX;
    unaff_ESI[4] = iVar3;
    if (7 < (uint)unaff_ESI[5]) {
      *(undefined2 *)(*unaff_ESI + iVar3 * 2) = 0;
      return;
    }
    *(undefined2 *)((int)unaff_ESI + iVar3 * 2) = 0;
  }
  return;
}



/* FUN_004023b0 @ 004023b0 (74 bytes) */

bool FUN_004023b0(void)

{
  undefined4 *in_EAX;
  uint unaff_ESI;
  
  if (0x7ffffffe < unaff_ESI) {
                    /* WARNING: Subroutine does not return */
    std::_Xlength_error("string too long");
  }
  if ((uint)in_EAX[5] < unaff_ESI) {
    FUN_00402400((int)in_EAX,unaff_ESI);
    return unaff_ESI != 0;
  }
  if (unaff_ESI == 0) {
    in_EAX[4] = 0;
    if (7 < (uint)in_EAX[5]) {
      in_EAX = (undefined4 *)*in_EAX;
    }
    *(undefined2 *)in_EAX = 0;
  }
  return unaff_ESI != 0;
}



/* FUN_00402400 @ 00402400 (193 bytes) */

void FUN_00402400(int param_1,uint param_2)

{
  uint uVar1;
  uint *puVar2;
  void *pvVar3;
  uint uVar4;
  uint uVar5;
  uint uStack_38;
  undefined **local_28 [4];
  char *local_18;
  undefined1 *local_14;
  void *local_10;
  undefined1 *puStack_c;
  undefined **local_8;
  
  puStack_c = &LAB_00403020;
  local_10 = ExceptionList;
  uStack_38 = DAT_00406018 ^ (uint)(local_28 + 9);
  local_14 = (undefined1 *)&uStack_38;
  ExceptionList = &local_10;
  uVar5 = param_2 | 7;
  if (uVar5 < 0x7fffffff) {
    uVar1 = *(uint *)(param_1 + 0x14);
    uVar4 = uVar1 >> 1;
    if ((uVar5 / 3 < uVar4) && (uVar5 = uVar4 + uVar1, 0x7ffffffe - uVar4 < uVar1)) {
      uVar5 = 0x7ffffffe;
    }
  }
  else {
    uVar5 = param_2;
  }
  uVar5 = uVar5 + 1;
  local_8 = (undefined **)0x0;
  puVar2 = &uStack_38;
  if (uVar5 == 0) {
LAB_0040248d:
    local_14 = (undefined1 *)puVar2;
    local_8 = (undefined **)0xffffffff;
    FUN_004024ef();
    return;
  }
  puVar2 = &uStack_38;
  if (uVar5 < 0x80000000) {
    pvVar3 = operator_new(uVar5 * 2);
    puVar2 = (uint *)local_14;
    if (pvVar3 != (void *)0x0) goto LAB_0040248d;
  }
  local_14 = (undefined1 *)puVar2;
  local_18 = (char *)0x0;
  std::exception::exception((exception *)local_28,&local_18);
  local_28[0] = std::bad_alloc::vftable;
                    /* WARNING: Subroutine does not return */
  _CxxThrowException(local_28,(ThrowInfo *)&DAT_00404860);
}



/* Catch_All@004024c1 @ 004024c1 (37 bytes) */

undefined * Catch_All_004024c1(void)

{
  int iVar1;
  void *pvVar2;
  int unaff_EBP;
  
  iVar1 = *(int *)(unaff_EBP + 0xc);
  *(BADSPACEBASE **)(unaff_EBP + -0x10) = register0x00000010;
  *(int *)(unaff_EBP + 0xc) = iVar1;
  *(undefined1 *)(unaff_EBP + -4) = 2;
  pvVar2 = FUN_00402580(iVar1 + 1);
  *(void **)(unaff_EBP + -0x18) = pvVar2;
  *(undefined4 *)(unaff_EBP + -4) = 1;
  return &DAT_004024e6;
}



/* FUN_004024ef @ 004024ef (97 bytes) */

void FUN_004024ef(void)

{
  undefined4 *_Src;
  int iVar1;
  undefined4 *unaff_EBX;
  int unaff_EBP;
  uint unaff_ESI;
  undefined4 *unaff_EDI;
  
  iVar1 = 0;
  if (*(int *)(unaff_EBP + 0x10) != 0) {
    if ((uint)unaff_EDI[5] < 8) {
      _Src = unaff_EDI;
    }
    else {
      _Src = (undefined4 *)*unaff_EDI;
    }
    memcpy(unaff_EBX,_Src,*(int *)(unaff_EBP + 0x10) * 2);
    iVar1 = *(int *)(unaff_EBP + 0x10);
  }
  if (7 < (uint)unaff_EDI[5]) {
    operator_delete((void *)*unaff_EDI);
    iVar1 = *(int *)(unaff_EBP + 0x10);
  }
  *unaff_EDI = unaff_EBX;
  unaff_EDI[5] = unaff_ESI;
  unaff_EDI[4] = iVar1;
  if (7 < unaff_ESI) {
    unaff_EDI = unaff_EBX;
  }
  *(undefined2 *)((int)unaff_EDI + iVar1 * 2) = 0;
  ExceptionList = *(void **)(unaff_EBP + -0xc);
  return;
}



/* Catch_All@00402550 @ 00402550 (47 bytes) */

void Catch_All_00402550(void)

{
  undefined4 *puVar1;
  int unaff_EBP;
  
  puVar1 = *(undefined4 **)(unaff_EBP + 8);
  if (7 < (uint)puVar1[5]) {
    operator_delete((void *)*puVar1);
  }
  puVar1[5] = 7;
  puVar1[4] = 0;
  *(undefined2 *)puVar1 = 0;
                    /* WARNING: Subroutine does not return */
  _CxxThrowException((void *)0x0,(ThrowInfo *)0x0);
}



/* FUN_00402580 @ 00402580 (82 bytes) */

void * __fastcall FUN_00402580(uint param_1)

{
  void *pvVar1;
  undefined **local_14 [3];
  char *local_8;
  
  if (param_1 == 0) {
    return (void *)0x0;
  }
  if ((0x7fffffff < param_1) || (pvVar1 = operator_new(param_1 * 2), pvVar1 == (void *)0x0)) {
    local_8 = (char *)0x0;
    std::exception::exception((exception *)local_14,&local_8);
    local_14[0] = std::bad_alloc::vftable;
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_14,(ThrowInfo *)&DAT_00404860);
  }
  return pvVar1;
}



/* FUN_004025e0 @ 004025e0 (29 bytes) */

exception * __thiscall FUN_004025e0(void *this,exception *param_1)

{
  std::exception::exception(this,param_1);
  *(undefined ***)this = std::bad_alloc::vftable;
  return this;
}



/* __security_check_cookie @ 004025fd (15 bytes) */

/* Library Function - Single Match
    @__security_check_cookie@4
   
   Libraries: Visual Studio 2005 Release, Visual Studio 2008 Release, Visual Studio 2010 Release
   __fastcall __security_check_cookie,4 */

void __fastcall __security_check_cookie(int param_1)

{
  if (param_1 != DAT_00406018) {
                    /* WARNING: Subroutine does not return */
    ___report_gsfailure();
  }
  return;
}



/* FID_conflict:`vector_deleting_destructor' @ 00402612 (76 bytes) */

/* Library Function - Multiple Matches With Different Base Names
    public: virtual void * __thiscall CDaoRelationFieldInfo::`vector deleting destructor'(unsigned
   int)
    public: virtual void * __thiscall exception::`vector deleting destructor'(unsigned int)
    public: virtual void * __thiscall std::exception::`vector deleting destructor'(unsigned int)
    public: virtual void * __thiscall logic_error::`vector deleting destructor'(unsigned int)
     5 names - too many to list
   
   Libraries: Visual Studio 2008 Release, Visual Studio 2010 Release */

void * __thiscall FID_conflict__vector_deleting_destructor_(void *this,uint param_1)

{
  int *piVar1;
  
  if ((param_1 & 2) == 0) {
    type_info::_type_info_dtor_internal_method(this);
    if ((param_1 & 1) != 0) {
      operator_delete(this);
    }
  }
  else {
    piVar1 = (int *)((int)this + -4);
    _eh_vector_destructor_iterator_(this,0xc,*piVar1,type_info::_type_info_dtor_internal_method);
    if ((param_1 & 1) != 0) {
      operator_delete(piVar1);
    }
    this = piVar1;
  }
  return this;
}



/* ___tmainCRTStartup @ 004026b5 (365 bytes) */

/* WARNING: Function: __SEH_prolog4 replaced with injection: SEH_prolog4 */
/* WARNING: Function: __SEH_epilog4 replaced with injection: EH_epilog3 */
/* Library Function - Single Match
    ___tmainCRTStartup
   
   Library: Visual Studio 2010 Release */

int ___tmainCRTStartup(void)

{
  bool bVar1;
  void *Exchange;
  void *pvVar2;
  int iVar3;
  BOOL BVar4;
  
  if (DAT_004063d8 == 0) {
    HeapSetInformation((HANDLE)0x0,HeapEnableTerminationOnCorruption,(PVOID)0x0,0);
  }
  Exchange = StackBase;
  bVar1 = false;
  do {
    pvVar2 = (void *)InterlockedCompareExchange((LONG *)&DAT_004063cc,(LONG)Exchange,0);
    if (pvVar2 == (void *)0x0) {
LAB_00402713:
      if (DAT_004063c8 == 1) {
        _amsg_exit(0x1f);
      }
      else if (DAT_004063c8 == 0) {
        DAT_004063c8 = 1;
        iVar3 = initterm_e(&DAT_00404160,&DAT_00404170);
        if (iVar3 != 0) {
          return 0xff;
        }
      }
      else {
        DAT_0040608c = 1;
      }
      if (DAT_004063c8 == 1) {
        initterm(&DAT_00404154,&DAT_0040415c);
        DAT_004063c8 = 2;
      }
      if (!bVar1) {
        InterlockedExchange((LONG *)&DAT_004063cc,0);
      }
      if ((DAT_004063dc != (code *)0x0) &&
         (BVar4 = __IsNonwritableInCurrentImage((PBYTE)&DAT_004063dc), BVar4 != 0)) {
        (*DAT_004063dc)(0,2,0);
      }
      *(undefined4 *)__initenv_exref = DAT_00406074;
      DAT_00406088 = FUN_00401f40(DAT_00406070);
      if (DAT_0040607c == 0) {
                    /* WARNING: Subroutine does not return */
        exit(DAT_00406088);
      }
      if (DAT_0040608c == 0) {
        _cexit();
      }
      return DAT_00406088;
    }
    if (pvVar2 == Exchange) {
      bVar1 = true;
      goto LAB_00402713;
    }
    Sleep(1000);
  } while( true );
}



/* entry @ 004028f8 (10 bytes) */

void entry(void)

{
  ___security_init_cookie();
  ___tmainCRTStartup();
  return;
}



/* ___report_gsfailure @ 00402902 (262 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */
/* Library Function - Single Match
    ___report_gsfailure
   
   Libraries: Visual Studio 2005 Release, Visual Studio 2008 Release, Visual Studio 2010 Release */

void __cdecl ___report_gsfailure(void)

{
  undefined4 in_EAX;
  HANDLE hProcess;
  undefined4 in_ECX;
  undefined4 in_EDX;
  undefined4 unaff_EBX;
  undefined4 unaff_EBP;
  undefined4 unaff_ESI;
  undefined4 unaff_EDI;
  undefined2 in_ES;
  undefined2 in_CS;
  undefined2 in_SS;
  undefined2 in_DS;
  undefined2 in_FS;
  undefined2 in_GS;
  byte in_AF;
  byte in_TF;
  byte in_IF;
  byte in_NT;
  byte in_AC;
  byte in_VIF;
  byte in_VIP;
  byte in_ID;
  undefined1 local_res0;
  undefined1 uStack00000004;
  UINT uExitCode;
  undefined4 local_32c;
  undefined4 local_328;
  undefined1 local_324 [800];
  
  _DAT_004061a8 =
       (uint)(in_NT & 1) * 0x4000 | (uint)SBORROW4((int)(local_324 + 800),0x328) * 0x800 |
       (uint)(in_IF & 1) * 0x200 | (uint)(in_TF & 1) * 0x100 | (uint)((int)&local_32c < 0) * 0x80 |
       (uint)(&local_res0 == (undefined1 *)0x32c) * 0x40 | (uint)(in_AF & 1) * 0x10 |
       (uint)((POPCOUNT((uint)&local_32c & 0xff) & 1U) == 0) * 4 |
       (uint)(local_324 + 800 < (undefined1 *)0x328) | (uint)(in_ID & 1) * 0x200000 |
       (uint)(in_VIP & 1) * 0x100000 | (uint)(in_VIF & 1) * 0x80000 | (uint)(in_AC & 1) * 0x40000;
  _DAT_004061ac = &uStack00000004;
  _DAT_004060e8 = 0x10001;
  _DAT_00406090 = 0xc0000409;
  _DAT_00406094 = 1;
  local_32c = DAT_00406018;
  local_328 = DAT_0040601c;
  _DAT_0040609c = _local_res0;
  _DAT_00406174 = in_GS;
  _DAT_00406178 = in_FS;
  _DAT_0040617c = in_ES;
  _DAT_00406180 = in_DS;
  _DAT_00406184 = unaff_EDI;
  _DAT_00406188 = unaff_ESI;
  _DAT_0040618c = unaff_EBX;
  _DAT_00406190 = in_EDX;
  _DAT_00406194 = in_ECX;
  _DAT_00406198 = in_EAX;
  _DAT_0040619c = unaff_EBP;
  DAT_004061a0 = _local_res0;
  _DAT_004061a4 = in_CS;
  _DAT_004061b0 = in_SS;
  DAT_004060e0 = IsDebuggerPresent();
  _crt_debugger_hook(1);
  SetUnhandledExceptionFilter((LPTOP_LEVEL_EXCEPTION_FILTER)0x0);
  UnhandledExceptionFilter((_EXCEPTION_POINTERS *)&PTR_DAT_004041a4);
  if (DAT_004060e0 == 0) {
    _crt_debugger_hook(1);
  }
  uExitCode = 0xc0000409;
  hProcess = GetCurrentProcess();
  TerminateProcess(hProcess,uExitCode);
  return;
}



/* __ArrayUnwind @ 00402a08 (50 bytes) */

/* WARNING: Function: __SEH_prolog4 replaced with injection: SEH_prolog4 */
/* WARNING: Function: __SEH_epilog4 replaced with injection: EH_epilog3 */
/* Library Function - Single Match
    void __stdcall __ArrayUnwind(void *,unsigned int,int,void (__thiscall*)(void *))
   
   Libraries: Visual Studio 2005 Release, Visual Studio 2008 Release, Visual Studio 2010 Release */

void __ArrayUnwind(void *param_1,uint param_2,int param_3,_func_void_void_ptr *param_4)

{
  void *in_stack_ffffffc8;
  
  while( true ) {
    param_3 = param_3 + -1;
    if (param_3 < 0) break;
    (*param_4)(in_stack_ffffffc8);
  }
  return;
}



/* `eh_vector_destructor_iterator' @ 00402a66 (75 bytes) */

/* WARNING: Function: __SEH_prolog4 replaced with injection: SEH_prolog4 */
/* WARNING: Function: __SEH_epilog4 replaced with injection: EH_epilog3 */
/* Library Function - Single Match
    void __stdcall `eh vector destructor iterator'(void *,unsigned int,int,void (__thiscall*)(void
   *))
   
   Libraries: Visual Studio 2008 Release, Visual Studio 2010 Release */

void _eh_vector_destructor_iterator_
               (void *param_1,uint param_2,int param_3,_func_void_void_ptr *param_4)

{
  void *in_stack_ffffffd0;
  
  while( true ) {
    param_3 = param_3 + -1;
    if (param_3 < 0) break;
    (*param_4)(in_stack_ffffffd0);
  }
  FUN_00402ab1();
  return;
}



/* FUN_00402ab1 @ 00402ab1 (24 bytes) */

void FUN_00402ab1(void)

{
  int unaff_EBP;
  
  if (*(int *)(unaff_EBP + -0x1c) == 0) {
    __ArrayUnwind(*(void **)(unaff_EBP + 8),*(uint *)(unaff_EBP + 0xc),*(int *)(unaff_EBP + 0x10),
                  *(_func_void_void_ptr **)(unaff_EBP + 0x14));
  }
  return;
}



/* __CxxUnhandledExceptionFilter @ 00402ac9 (66 bytes) */

/* Library Function - Single Match
    long __stdcall __CxxUnhandledExceptionFilter(struct _EXCEPTION_POINTERS *)
   
   Libraries: Visual Studio 2008 Release, Visual Studio 2010 Release */

long __CxxUnhandledExceptionFilter(_EXCEPTION_POINTERS *param_1)

{
  PEXCEPTION_RECORD pEVar1;
  ULONG_PTR UVar2;
  
  pEVar1 = param_1->ExceptionRecord;
  if (((pEVar1->ExceptionCode == 0xe06d7363) && (pEVar1->NumberParameters == 3)) &&
     ((UVar2 = pEVar1->ExceptionInformation[0], UVar2 == 0x19930520 ||
      (((UVar2 == 0x19930521 || (UVar2 == 0x19930522)) || (UVar2 == 0x1994000)))))) {
                    /* WARNING: Subroutine does not return */
    terminate();
  }
  return 0;
}



/* __onexit @ 00402b20 (152 bytes) */

/* WARNING: Function: __SEH_prolog4 replaced with injection: SEH_prolog4 */
/* WARNING: Function: __SEH_epilog4 replaced with injection: EH_epilog3 */
/* Library Function - Single Match
    __onexit
   
   Library: Visual Studio 2010 Release */

_onexit_t __cdecl __onexit(_onexit_t param_1)

{
  _onexit_t p_Var1;
  PVOID pvVar2;
  PVOID *ppvVar3;
  PVOID *ppvVar4;
  PVOID local_24;
  PVOID local_20 [5];
  undefined4 uStack_c;
  undefined *local_8;
  
  local_8 = &DAT_004047e0;
  uStack_c = 0x402b2c;
  local_20[0] = DecodePointer(DAT_004063d4);
  if (local_20[0] == (PVOID)0xffffffff) {
    p_Var1 = _onexit(param_1);
  }
  else {
    _lock(8);
    local_8 = (undefined *)0x0;
    local_20[0] = DecodePointer(DAT_004063d4);
    local_24 = DecodePointer(DAT_004063d0);
    ppvVar4 = &local_24;
    ppvVar3 = local_20;
    pvVar2 = EncodePointer(param_1);
    p_Var1 = (_onexit_t)__dllonexit(pvVar2,ppvVar3,ppvVar4);
    DAT_004063d4 = EncodePointer(local_20[0]);
    DAT_004063d0 = EncodePointer(local_24);
    local_8 = (undefined *)0xfffffffe;
    FUN_00402bb8();
  }
  return p_Var1;
}



/* FUN_00402bb8 @ 00402bb8 (9 bytes) */

void FUN_00402bb8(void)

{
  _unlock(8);
  return;
}



/* _atexit @ 00402bc1 (23 bytes) */

/* Library Function - Single Match
    _atexit
   
   Library: Visual Studio 2010 Release */

int __cdecl _atexit(_func_4879 *param_1)

{
  _onexit_t p_Var1;
  
  p_Var1 = __onexit((_onexit_t)param_1);
  return (p_Var1 != (_onexit_t)0x0) - 1;
}



/* FUN_00402bd8 @ 00402bd8 (38 bytes) */

/* WARNING: Removing unreachable block (ram,0x00402bec) */
/* WARNING: Removing unreachable block (ram,0x00402bf2) */
/* WARNING: Removing unreachable block (ram,0x00402bf4) */

void FUN_00402bd8(void)

{
  return;
}



/* __ValidateImageBase @ 00402c30 (53 bytes) */

/* Library Function - Single Match
    __ValidateImageBase
   
   Libraries: Visual Studio 2008 Release, Visual Studio 2010 Release */

BOOL __cdecl __ValidateImageBase(PBYTE pImageBase)

{
  if ((*(short *)pImageBase == 0x5a4d) &&
     (*(int *)(pImageBase + *(int *)(pImageBase + 0x3c)) == 0x4550)) {
    return (uint)((short)*(int *)((int)(pImageBase + *(int *)(pImageBase + 0x3c)) + 0x18) == 0x10b);
  }
  return 0;
}



/* __FindPESection @ 00402c70 (68 bytes) */

/* Library Function - Single Match
    __FindPESection
   
   Library: Visual Studio 2010 Release */

PIMAGE_SECTION_HEADER __cdecl __FindPESection(PBYTE pImageBase,DWORD_PTR rva)

{
  int iVar1;
  PIMAGE_SECTION_HEADER p_Var2;
  uint uVar3;
  
  iVar1 = *(int *)(pImageBase + 0x3c);
  uVar3 = 0;
  p_Var2 = (PIMAGE_SECTION_HEADER)
           (pImageBase + *(ushort *)(pImageBase + iVar1 + 0x14) + 0x18 + iVar1);
  if (*(ushort *)(pImageBase + iVar1 + 6) != 0) {
    do {
      if ((p_Var2->VirtualAddress <= rva) &&
         (rva < (p_Var2->Misc).PhysicalAddress + p_Var2->VirtualAddress)) {
        return p_Var2;
      }
      uVar3 = uVar3 + 1;
      p_Var2 = p_Var2 + 1;
    } while (uVar3 < *(ushort *)(pImageBase + iVar1 + 6));
  }
  return (PIMAGE_SECTION_HEADER)0x0;
}



/* __IsNonwritableInCurrentImage @ 00402cc0 (166 bytes) */

/* Library Function - Single Match
    __IsNonwritableInCurrentImage
   
   Library: Visual Studio 2010 Release */

BOOL __cdecl __IsNonwritableInCurrentImage(PBYTE pTarget)

{
  BOOL BVar1;
  PIMAGE_SECTION_HEADER p_Var2;
  void *local_14;
  code *pcStack_10;
  uint local_c;
  undefined4 local_8;
  
  pcStack_10 = FUN_00402de9;
  local_14 = ExceptionList;
  local_c = DAT_00406018 ^ 0x404800;
  ExceptionList = &local_14;
  local_8 = 0;
  BVar1 = __ValidateImageBase((PBYTE)&IMAGE_DOS_HEADER_00400000);
  if (BVar1 != 0) {
    p_Var2 = __FindPESection((PBYTE)&IMAGE_DOS_HEADER_00400000,(DWORD_PTR)(pTarget + -0x400000));
    if (p_Var2 != (PIMAGE_SECTION_HEADER)0x0) {
      ExceptionList = local_14;
      return ~(p_Var2->Characteristics >> 0x1f) & 1;
    }
  }
  ExceptionList = local_14;
  return 0;
}



/* __SEH_prolog4 @ 00402d90 (69 bytes) */

/* WARNING: This is an inlined function */
/* WARNING: Unable to track spacebase fully for stack */
/* WARNING: Variable defined which should be unmapped: param_2 */
/* Library Function - Single Match
    __SEH_prolog4
   
   Library: Visual Studio */

void __cdecl __SEH_prolog4(undefined4 param_1,int param_2)

{
  int iVar1;
  undefined4 unaff_EBX;
  undefined4 unaff_ESI;
  undefined4 unaff_EDI;
  undefined4 unaff_retaddr;
  uint auStack_1c [5];
  undefined1 local_8 [8];
  
  iVar1 = -param_2;
  *(undefined4 *)((int)auStack_1c + iVar1 + 0x10) = unaff_EBX;
  *(undefined4 *)((int)auStack_1c + iVar1 + 0xc) = unaff_ESI;
  *(undefined4 *)((int)auStack_1c + iVar1 + 8) = unaff_EDI;
  *(uint *)((int)auStack_1c + iVar1 + 4) = DAT_00406018 ^ (uint)&param_2;
  *(undefined4 *)((int)auStack_1c + iVar1) = unaff_retaddr;
  ExceptionList = local_8;
  return;
}



/* __SEH_epilog4 @ 00402dd5 (20 bytes) */

/* WARNING: This is an inlined function */
/* Library Function - Single Match
    __SEH_epilog4
   
   Library: Visual Studio */

void __SEH_epilog4(void)

{
  undefined4 *unaff_EBP;
  undefined4 unaff_retaddr;
  
  ExceptionList = (void *)unaff_EBP[-4];
  *unaff_EBP = unaff_retaddr;
  return;
}



/* FUN_00402de9 @ 00402de9 (37 bytes) */

void __cdecl
FUN_00402de9(undefined4 param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4)

{
  except_handler4_common(&DAT_00406018,__security_check_cookie,param_1,param_2,param_3,param_4);
  return;
}



/* FUN_00402e0e @ 00402e0e (40 bytes) */

void FUN_00402e0e(void)

{
  errno_t eVar1;
  
  eVar1 = _controlfp_s((uint *)0x0,0x10000,0x30000);
  if (eVar1 != 0) {
                    /* WARNING: Subroutine does not return */
    _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
  }
  return;
}



/* FUN_00402e36 @ 00402e36 (3 bytes) */

undefined4 FUN_00402e36(void)

{
  return 0;
}



/* ___security_init_cookie @ 00402e39 (155 bytes) */

/* Library Function - Single Match
    ___security_init_cookie
   
   Library: Visual Studio 2010 Release */

void __cdecl ___security_init_cookie(void)

{
  DWORD DVar1;
  DWORD DVar2;
  DWORD DVar3;
  uint uVar4;
  LARGE_INTEGER local_14;
  _FILETIME local_c;
  
  local_c.dwLowDateTime = 0;
  local_c.dwHighDateTime = 0;
  if ((DAT_00406018 == 0xbb40e64e) || ((DAT_00406018 & 0xffff0000) == 0)) {
    GetSystemTimeAsFileTime(&local_c);
    uVar4 = local_c.dwHighDateTime ^ local_c.dwLowDateTime;
    DVar1 = GetCurrentProcessId();
    DVar2 = GetCurrentThreadId();
    DVar3 = GetTickCount();
    QueryPerformanceCounter(&local_14);
    DAT_00406018 = uVar4 ^ DVar1 ^ DVar2 ^ DVar3 ^ local_14.s.HighPart ^ local_14.s.LowPart;
    if (DAT_00406018 == 0xbb40e64e) {
      DAT_00406018 = 0xbb40e64f;
    }
    else if ((DAT_00406018 & 0xffff0000) == 0) {
      DAT_00406018 = DAT_00406018 | (DAT_00406018 | 0x4711) << 0x10;
    }
  }
  DAT_0040601c = ~DAT_00406018;
  return;
}



/* FUN_00402f30 @ 00402f30 (145 bytes) */

ulonglong __fastcall FUN_00402f30(undefined4 param_1,undefined4 param_2)

{
  ulonglong uVar1;
  uint uVar2;
  float fVar3;
  float10 in_ST0;
  uint local_20;
  float fStack_1c;
  
  if (DAT_004063c4 != 0) {
    return CONCAT44(param_2,(int)in_ST0);
  }
  uVar1 = (ulonglong)ROUND(in_ST0);
  local_20 = (uint)uVar1;
  fStack_1c = (float)(uVar1 >> 0x20);
  fVar3 = (float)in_ST0;
  if ((local_20 != 0) || (fVar3 = fStack_1c, (uVar1 & 0x7fffffff00000000) != 0)) {
    if ((int)fVar3 < 0) {
      uVar1 = uVar1 + (0x80000000 < (uint)-(float)(in_ST0 - (float10)(longlong)uVar1));
    }
    else {
      uVar2 = (uint)(0x80000000 < (uint)(float)(in_ST0 - (float10)(longlong)uVar1));
      uVar1 = CONCAT44((int)fStack_1c - (uint)(local_20 < uVar2),local_20 - uVar2);
    }
  }
  return uVar1;
}



/* __alloca_probe @ 00402fe0 (43 bytes) */

/* WARNING: This is an inlined function */

void __alloca_probe(void)

{
  undefined1 *in_EAX;
  undefined4 *puVar1;
  undefined4 *puVar2;
  undefined1 local_res0;
  undefined1 auStack_4 [4];
  
  puVar2 = (undefined4 *)((int)&local_res0 - (int)in_EAX & ~-(uint)(&local_res0 < in_EAX));
  for (puVar1 = (undefined4 *)((uint)auStack_4 & 0xfffff000); puVar2 < puVar1;
      puVar1 = puVar1 + -0x400) {
  }
  *puVar2 = _local_res0;
  return;
}



/* Unwind@00403040 @ 00403040 (11 bytes) */

void Unwind_00403040(void)

{
  FUN_00401fb0();
  return;
}



/* Unwind@0040304b @ 0040304b (11 bytes) */

void Unwind_0040304b(void)

{
  FUN_00401fb0();
  return;
}



/* Unwind@00403056 @ 00403056 (11 bytes) */

void Unwind_00403056(void)

{
  FUN_00401fb0();
  return;
}



/* Unwind@00403061 @ 00403061 (11 bytes) */

void Unwind_00403061(void)

{
  FUN_00401fb0();
  return;
}



/* Unwind@0040306c @ 0040306c (11 bytes) */

void Unwind_0040306c(void)

{
  FUN_00401fb0();
  return;
}



/* Unwind@00403077 @ 00403077 (11 bytes) */

void Unwind_00403077(void)

{
  FUN_00401fb0();
  return;
}



/* Unwind@00403082 @ 00403082 (11 bytes) */

void Unwind_00403082(void)

{
  FUN_00401fb0();
  return;
}



