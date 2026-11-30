/* FUN_100012d0 @ 100012d0 (88 bytes) */

undefined4 * __fastcall FUN_100012d0(undefined4 *param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_4c [16];
  int local_c;
  
  puVar2 = local_4c;
  for (iVar1 = 0x12; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  *param_1 = 1;
  for (local_c = 0; local_c < 0x23; local_c = local_c + 1) {
    param_1[local_c + 1] = 0;
  }
  return param_1;
}



/* FUN_10001340 @ 10001340 (36 bytes) */

void FUN_10001340(void)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_48 [17];
  
  puVar2 = local_48;
  for (iVar1 = 0x11; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  return;
}



/* FUN_10001370 @ 10001370 (162 bytes) */

undefined4 __thiscall FUN_10001370(void *this,uint *param_1)

{
  uint *puVar1;
  undefined4 uVar2;
  int iVar3;
  undefined4 *puVar4;
  undefined4 local_4c [16];
  int local_c;
  
  puVar4 = local_4c;
  for (iVar3 = 0x12; iVar3 != 0; iVar3 = iVar3 + -1) {
    *puVar4 = 0xcccccccc;
    puVar4 = puVar4 + 1;
  }
  if (*param_1 < *(uint *)this) {
    uVar2 = 1;
  }
  else if (*(uint *)this < *param_1) {
    uVar2 = 0xffffffff;
  }
  else {
    iVar3 = *(int *)this;
    do {
      local_c = iVar3 + -1;
      if (local_c < 0) {
        return 0;
      }
      if (param_1[iVar3] < *(uint *)((int)this + local_c * 4 + 4)) {
        return 1;
      }
      puVar1 = param_1 + iVar3;
      iVar3 = local_c;
    } while (*puVar1 <= *(uint *)((int)this + local_c * 4 + 4));
    uVar2 = 0xffffffff;
  }
  return uVar2;
}



/* FUN_10001440 @ 10001440 (94 bytes) */

void __thiscall FUN_10001440(void *this,undefined4 *param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_4c [16];
  int local_c;
  
  puVar2 = local_4c;
  for (iVar1 = 0x12; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  *(undefined4 *)this = *param_1;
  for (local_c = 0; local_c < 0x23; local_c = local_c + 1) {
    *(undefined4 *)((int)this + local_c * 4 + 4) = param_1[local_c + 1];
  }
  return;
}



/* FUN_100014c0 @ 100014c0 (161 bytes) */

void __thiscall FUN_100014c0(void *this,int param_1,uint param_2)

{
  int iVar1;
  undefined4 *puVar2;
  ulonglong uVar3;
  undefined4 local_4c [16];
  int local_c;
  int *local_8;
  
  puVar2 = local_4c;
  for (iVar1 = 0x12; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  local_8 = this;
  if (param_2 == 0) {
    *(undefined4 *)this = 1;
    *(int *)((int)this + 4) = param_1;
  }
  else {
    *(undefined4 *)this = 2;
    uVar3 = __aullshr(0x20,param_2);
    local_8[2] = (int)uVar3;
    local_8[1] = param_1;
  }
  for (local_c = *local_8; local_c < 0x23; local_c = local_c + 1) {
    local_8[local_c + 1] = 0;
  }
  local_8 = (int *)0x1000155b;
  __chkesp();
  return;
}



/* FUN_10001590 @ 10001590 (450 bytes) */

void FUN_10001590(uint *param_1,uint *param_2)

{
  int iVar1;
  uint uVar2;
  uint *puVar3;
  undefined4 *puVar4;
  ulonglong uVar5;
  undefined4 local_f8 [16];
  uint local_b8;
  uint local_b4;
  uint local_b0;
  uint local_ac;
  uint local_a8;
  uint local_a4 [36];
  undefined4 *local_14;
  void *local_10;
  undefined1 *puStack_c;
  uint local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &LAB_10022566;
  local_10 = ExceptionList;
  puVar4 = local_f8;
  for (iVar1 = 0x3a; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar4 = 0xcccccccc;
    puVar4 = puVar4 + 1;
  }
  local_b8 = 0;
  ExceptionList = &local_10;
  thunk_FUN_100012d0(local_a4);
  local_8 = 1;
  thunk_FUN_10001440(local_a4,local_14);
  local_a8 = 0;
  local_b0 = 0;
  local_ac = 0;
  if (local_a4[0] < *param_2) {
    local_a4[0] = *param_2;
  }
  for (local_b4 = 0; local_b4 < local_a4[0]; local_b4 = local_b4 + 1) {
    uVar2 = param_2[local_b4 + 1] + local_a4[local_b4 + 1];
    local_b0 = uVar2 + local_a8;
    local_ac = (uint)CARRY4(param_2[local_b4 + 1],local_a4[local_b4 + 1]) +
               (uint)CARRY4(uVar2,local_a8);
    local_a4[local_b4 + 1] = local_b0;
    uVar5 = __aullshr(0x20,local_ac);
    local_a8 = (uint)uVar5;
  }
  local_a4[local_a4[0] + 1] = local_a8;
  local_a4[0] = local_a4[0] + local_a8;
  puVar3 = local_a4;
  for (iVar1 = 0x24; iVar1 != 0; iVar1 = iVar1 + -1) {
    *param_1 = *puVar3;
    puVar3 = puVar3 + 1;
    param_1 = param_1 + 1;
  }
  local_b8 = local_b8 | 1;
  local_8 = local_8 & 0xffffff00;
  thunk_FUN_10001340();
  ExceptionList = local_10;
  local_8 = 0x1000174c;
  __chkesp();
  return;
}



/* FUN_100017d0 @ 100017d0 (378 bytes) */

void FUN_100017d0(uint *param_1,uint param_2)

{
  int iVar1;
  uint *puVar2;
  undefined4 *puVar3;
  undefined4 local_f4 [16];
  uint local_b4;
  int local_b0;
  int local_ac;
  uint local_a8;
  uint local_a4 [36];
  int *local_14;
  void *local_10;
  undefined1 *puStack_c;
  uint local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &LAB_100225a6;
  local_10 = ExceptionList;
  puVar3 = local_f4;
  for (iVar1 = 0x39; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar3 = 0xcccccccc;
    puVar3 = puVar3 + 1;
  }
  local_b4 = 0;
  ExceptionList = &local_10;
  thunk_FUN_100012d0(local_a4);
  local_8 = 1;
  thunk_FUN_10001440(local_a4,local_14);
  local_ac = local_a4[1] + param_2;
  local_a8 = (uint)CARRY4(local_a4[1],param_2);
  local_a4[1] = local_ac;
  if (local_a8 != 0) {
    for (local_b0 = 1; local_a4[local_b0 + 1] == 0xffffffff; local_b0 = local_b0 + 1) {
      local_a4[local_b0 + 1] = 0;
    }
    local_a4[local_b0 + 1] = local_a4[local_b0 + 1] + 1;
    if (*local_14 == local_b0) {
      *local_14 = *local_14 + 1;
    }
  }
  puVar2 = local_a4;
  for (iVar1 = 0x24; iVar1 != 0; iVar1 = iVar1 + -1) {
    *param_1 = *puVar2;
    puVar2 = puVar2 + 1;
    param_1 = param_1 + 1;
  }
  local_b4 = local_b4 | 1;
  local_8 = local_8 & 0xffffff00;
  thunk_FUN_10001340();
  ExceptionList = local_10;
  local_8 = 0x10001944;
  __chkesp();
  return;
}



/* FUN_100019b0 @ 100019b0 (581 bytes) */

void FUN_100019b0(int *param_1,uint *param_2)

{
  int iVar1;
  int *piVar2;
  undefined4 *puVar3;
  undefined4 local_f8 [16];
  uint local_b8;
  uint local_b4;
  uint local_b0;
  undefined4 local_ac;
  int local_a8;
  int local_a4 [36];
  uint *local_14;
  void *local_10;
  undefined1 *puStack_c;
  uint local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &LAB_100225e6;
  local_10 = ExceptionList;
  puVar3 = local_f8;
  for (iVar1 = 0x3a; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar3 = 0xcccccccc;
    puVar3 = puVar3 + 1;
  }
  local_b8 = 0;
  ExceptionList = &local_10;
  thunk_FUN_100012d0(local_a4);
  local_8 = 1;
  thunk_FUN_10001440(local_a4,local_14);
  iVar1 = thunk_FUN_10001370(local_a4,param_2);
  if (iVar1 < 1) {
    thunk_FUN_100014c0(local_a4,0,0);
    piVar2 = local_a4;
    for (iVar1 = 0x24; iVar1 != 0; iVar1 = iVar1 + -1) {
      *param_1 = *piVar2;
      piVar2 = piVar2 + 1;
      param_1 = param_1 + 1;
    }
    local_b8 = local_b8 | 1;
    local_8 = local_8 & 0xffffff00;
    thunk_FUN_10001340();
  }
  else {
    local_a8 = 0;
    for (local_b4 = 0; local_b4 < *local_14; local_b4 = local_b4 + 1) {
      if ((param_2[local_b4 + 1] < local_14[local_b4 + 1]) ||
         ((local_14[local_b4 + 1] == param_2[local_b4 + 1] && (local_a8 == 0)))) {
        local_a4[local_b4 + 1] = (local_14[local_b4 + 1] - local_a8) - param_2[local_b4 + 1];
        local_a8 = 0;
      }
      else {
        local_b0 = local_14[local_b4 + 1];
        local_ac = 1;
        local_a4[local_b4 + 1] = (local_b0 - local_a8) - param_2[local_b4 + 1];
        local_a8 = 1;
      }
    }
    for (; local_a4[local_a4[0]] == 0; local_a4[0] = local_a4[0] + -1) {
    }
    piVar2 = local_a4;
    for (iVar1 = 0x24; iVar1 != 0; iVar1 = iVar1 + -1) {
      *param_1 = *piVar2;
      piVar2 = piVar2 + 1;
      param_1 = param_1 + 1;
    }
    local_b8 = local_b8 | 1;
    local_8 = local_8 & 0xffffff00;
    thunk_FUN_10001340();
  }
  ExceptionList = local_10;
  local_8 = 0x10001bef;
  __chkesp();
  return;
}



/* FUN_10001c90 @ 10001c90 (510 bytes) */

void FUN_10001c90(int *param_1,uint param_2)

{
  int iVar1;
  int *piVar2;
  undefined4 *puVar3;
  undefined4 local_f4 [16];
  uint local_b4;
  int local_b0;
  uint local_ac;
  undefined4 local_a8;
  int local_a4 [36];
  undefined4 *local_14;
  void *local_10;
  undefined1 *puStack_c;
  uint local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &LAB_10022626;
  local_10 = ExceptionList;
  puVar3 = local_f4;
  for (iVar1 = 0x39; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar3 = 0xcccccccc;
    puVar3 = puVar3 + 1;
  }
  local_b4 = 0;
  ExceptionList = &local_10;
  thunk_FUN_100012d0(local_a4);
  local_8 = 1;
  thunk_FUN_10001440(local_a4,local_14);
  if ((uint)local_a4[1] < param_2) {
    if (local_a4[0] == 1) {
      thunk_FUN_100014c0(local_a4,0,0);
      piVar2 = local_a4;
      for (iVar1 = 0x24; iVar1 != 0; iVar1 = iVar1 + -1) {
        *param_1 = *piVar2;
        piVar2 = piVar2 + 1;
        param_1 = param_1 + 1;
      }
      local_b4 = local_b4 | 1;
      local_8 = local_8 & 0xffffff00;
      thunk_FUN_10001340();
    }
    else {
      local_ac = local_a4[1];
      local_a8 = 1;
      local_a4[1] = local_a4[1] - param_2;
      for (local_b0 = 1; local_a4[local_b0 + 1] == 0; local_b0 = local_b0 + 1) {
        local_a4[local_b0 + 1] = -1;
      }
      local_a4[local_b0 + 1] = local_a4[local_b0 + 1] + -1;
      if (local_a4[local_b0 + 1] == 0) {
        local_a4[0] = local_a4[0] + -1;
      }
      piVar2 = local_a4;
      for (iVar1 = 0x24; iVar1 != 0; iVar1 = iVar1 + -1) {
        *param_1 = *piVar2;
        piVar2 = piVar2 + 1;
        param_1 = param_1 + 1;
      }
      local_b4 = local_b4 | 1;
      local_8 = local_8 & 0xffffff00;
      thunk_FUN_10001340();
    }
  }
  else {
    local_a4[1] = local_a4[1] - param_2;
    piVar2 = local_a4;
    for (iVar1 = 0x24; iVar1 != 0; iVar1 = iVar1 + -1) {
      *param_1 = *piVar2;
      piVar2 = piVar2 + 1;
      param_1 = param_1 + 1;
    }
    local_b4 = local_b4 | 1;
    local_8 = local_8 & 0xffffff00;
    thunk_FUN_10001340();
  }
  ExceptionList = local_10;
  local_8 = 0x10001e88;
  __chkesp();
  return;
}



/* FUN_10001f10 @ 10001f10 (763 bytes) */

void FUN_10001f10(uint *param_1,uint *param_2)

{
  longlong lVar1;
  uint uVar2;
  int iVar3;
  uint *puVar4;
  undefined4 *puVar5;
  ulonglong uVar6;
  undefined4 local_108 [16];
  uint local_c8;
  uint local_c4;
  uint local_c0;
  undefined8 local_bc;
  undefined8 local_b4;
  undefined8 local_ac;
  uint local_a4 [36];
  uint *local_14;
  void *local_10;
  undefined1 *puStack_c;
  undefined4 uStack_8;
  
  uStack_8 = 0xffffffff;
  puStack_c = &LAB_1002265a;
  local_10 = ExceptionList;
  puVar5 = local_108;
  for (iVar3 = 0x3e; iVar3 != 0; iVar3 = iVar3 + -1) {
    *puVar5 = 0xcccccccc;
    puVar5 = puVar5 + 1;
  }
  local_c8 = 0;
  if (*param_2 == 1) {
    ExceptionList = &local_10;
    thunk_FUN_100022d0(param_1,param_2[1]);
    local_c8 = local_c8 | 1;
  }
  else {
    ExceptionList = &local_10;
    thunk_FUN_100012d0(local_a4);
    local_b4 = 0;
    lVar1 = 0;
    local_a4[0] = (*local_14 - 1) + *param_2;
    for (local_c0 = 0; local_bc._0_4_ = (uint)lVar1, local_c0 < local_a4[0]; local_c0 = local_c0 + 1
        ) {
      local_bc = 0;
      for (local_c4 = 0; local_ac._4_4_ = (uint)((ulonglong)lVar1 >> 0x20), local_c4 < *param_2;
          local_c4 = local_c4 + 1) {
        if (local_c0 - local_c4 < *local_14) {
          local_b4 = (ulonglong)local_14[(local_c0 - local_c4) + 1];
          local_ac = lVar1;
          uVar6 = __allmul(local_14[(local_c0 - local_c4) + 1],0,param_2[local_c4 + 1],0);
          local_b4._4_4_ = (uint)(uVar6 >> 0x20);
          uVar2 = local_b4._4_4_;
          local_b4 = uVar6;
          uVar6 = __aullshr(0x20,uVar2);
          local_bc = uVar6 + local_bc;
          uVar6 = local_b4 & 0xffffffff;
          local_b4 = local_b4 & 0xffffffff;
          lVar1 = local_ac + uVar6;
        }
      }
      uVar6 = __aullshr(0x20,local_ac._4_4_);
      local_ac = lVar1;
      lVar1 = uVar6 + local_bc;
      local_a4[local_c0 + 1] = (uint)local_ac;
    }
    if (lVar1 != 0) {
      local_a4[0] = local_a4[0] + 1;
      local_a4[local_a4[0]] = (uint)local_bc;
    }
    puVar4 = local_a4;
    for (iVar3 = 0x24; iVar3 != 0; iVar3 = iVar3 + -1) {
      *param_1 = *puVar4;
      puVar4 = puVar4 + 1;
      param_1 = param_1 + 1;
    }
    local_c8 = local_c8 | 1;
    local_bc = lVar1;
    thunk_FUN_10001340();
  }
  ExceptionList = local_10;
  uStack_8 = 0x10002205;
  __chkesp();
  return;
}



/* FUN_100022d0 @ 100022d0 (406 bytes) */

void FUN_100022d0(uint *param_1,uint param_2)

{
  uint uVar1;
  int iVar2;
  uint *puVar3;
  undefined4 *puVar4;
  longlong lVar5;
  ulonglong uVar6;
  undefined4 local_f8 [16];
  uint local_b8;
  uint local_b4;
  uint local_b0;
  undefined8 local_ac;
  uint local_a4 [36];
  uint *local_14;
  void *local_10;
  undefined1 *puStack_c;
  uint local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &LAB_10022696;
  local_10 = ExceptionList;
  puVar4 = local_f8;
  for (iVar2 = 0x3a; iVar2 != 0; iVar2 = iVar2 + -1) {
    *puVar4 = 0xcccccccc;
    puVar4 = puVar4 + 1;
  }
  local_b8 = 0;
  ExceptionList = &local_10;
  thunk_FUN_100012d0(local_a4);
  local_8 = 1;
  local_b0 = 0;
  thunk_FUN_10001440(local_a4,local_14);
  for (local_b4 = 0; local_b4 < *local_14; local_b4 = local_b4 + 1) {
    local_ac = (ulonglong)local_14[local_b4 + 1];
    lVar5 = __allmul(local_14[local_b4 + 1],0,param_2,0);
    lVar5 = lVar5 + (ulonglong)local_b0;
    local_ac._0_4_ = (uint)lVar5;
    local_a4[local_b4 + 1] = (uint)local_ac;
    local_ac._4_4_ = (uint)((ulonglong)lVar5 >> 0x20);
    uVar1 = local_ac._4_4_;
    local_ac = lVar5;
    uVar6 = __aullshr(0x20,uVar1);
    local_b0 = (uint)uVar6;
  }
  if (local_b0 != 0) {
    local_a4[0] = local_a4[0] + 1;
    local_a4[local_a4[0]] = local_b0;
  }
  puVar3 = local_a4;
  for (iVar2 = 0x24; iVar2 != 0; iVar2 = iVar2 + -1) {
    *param_1 = *puVar3;
    puVar3 = puVar3 + 1;
    param_1 = param_1 + 1;
  }
  local_b8 = local_b8 | 1;
  local_8 = local_8 & 0xffffff00;
  thunk_FUN_10001340();
  ExceptionList = local_10;
  local_8 = 0x10002460;
  __chkesp();
  return;
}



/* FUN_100024d0 @ 100024d0 (1077 bytes) */

void FUN_100024d0(uint *param_1,uint *param_2)

{
  uint uVar1;
  int iVar2;
  uint *puVar3;
  undefined4 *puVar4;
  longlong lVar5;
  ulonglong uVar6;
  undefined4 local_480 [16];
  undefined4 *local_440;
  undefined4 *local_43c;
  uint *local_438;
  uint *local_434;
  undefined4 *local_430;
  undefined4 *local_42c;
  undefined4 *local_428;
  undefined4 *local_424;
  uint local_420;
  int local_41c [36];
  uint local_38c [36];
  uint local_2fc [36];
  uint local_26c [36];
  undefined8 local_1dc;
  uint local_1d4;
  int local_1d0;
  uint local_1cc;
  uint local_1c8;
  uint local_1c4;
  undefined4 auStack_1c0 [34];
  uint auStack_138 [37];
  uint local_a4 [36];
  undefined4 *local_14;
  void *local_10;
  undefined1 *puStack_c;
  int local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &LAB_1002271e;
  local_10 = ExceptionList;
  puVar4 = local_480;
  for (iVar2 = 0x11c; iVar2 != 0; iVar2 = iVar2 + -1) {
    *puVar4 = 0xcccccccc;
    puVar4 = puVar4 + 1;
  }
  local_420 = 0;
  if (*param_2 == 1) {
    ExceptionList = &local_10;
    thunk_FUN_10002a20(param_1,param_2[1]);
    local_420 = local_420 | 1;
  }
  else {
    ExceptionList = &local_10;
    thunk_FUN_100012d0(local_a4);
    local_8 = 1;
    thunk_FUN_100012d0(auStack_138 + 1);
    local_8._0_1_ = 2;
    thunk_FUN_100012d0(&local_1c4);
    local_8 = CONCAT31(local_8._1_3_,3);
    thunk_FUN_10001440(auStack_138 + 1,local_14);
    while (iVar2 = thunk_FUN_10001370(auStack_138 + 1,param_2), -1 < iVar2) {
      uVar1 = auStack_138[auStack_138[1] + 1];
      local_1dc = (ulonglong)uVar1;
      local_1d4 = param_2[*param_2];
      local_1d0 = 0;
      local_1cc = auStack_138[1] - *param_2;
      if ((uVar1 == local_1d4) && (local_1cc == 0)) {
        local_428 = (undefined4 *)thunk_FUN_100017d0(local_26c,1);
        local_8._0_1_ = 4;
        local_424 = local_428;
        thunk_FUN_10001440(local_a4,local_428);
        local_8 = CONCAT31(local_8._1_3_,3);
        thunk_FUN_10001340();
        break;
      }
      if ((uVar1 <= local_1d4) && (local_1cc != 0)) {
        local_1cc = local_1cc - 1;
        lVar5 = __allshl(0x20,0);
        local_1dc = lVar5 + (ulonglong)auStack_138[auStack_138[1]];
      }
      uVar6 = __aulldiv((uint)local_1dc,local_1dc._4_4_,local_1d4 + 1,
                        local_1d0 + (uint)(0xfffffffe < local_1d4));
      local_1dc._4_4_ = (uint)(uVar6 >> 0x20);
      uVar1 = local_1dc._4_4_;
      local_1dc._0_4_ = (uint)uVar6;
      iVar2 = (uint)local_1dc;
      local_1dc = uVar6;
      thunk_FUN_100014c0(&local_1c4,iVar2,uVar1);
      if (local_1cc != 0) {
        local_1c4 = local_1c4 + local_1cc;
        local_1c8 = local_1c4;
        while (local_1c8 = local_1c8 - 1, local_1cc <= local_1c8) {
          auStack_1c0[local_1c8] = auStack_1c0[local_1c8 - local_1cc];
        }
        for (local_1c8 = 0; local_1c8 < local_1cc; local_1c8 = local_1c8 + 1) {
          auStack_1c0[local_1c8] = 0;
        }
      }
      local_430 = (undefined4 *)thunk_FUN_10001590(local_2fc,&local_1c4);
      local_8._0_1_ = 5;
      local_42c = local_430;
      thunk_FUN_10001440(local_a4,local_430);
      local_8._0_1_ = 3;
      thunk_FUN_10001340();
      local_438 = (uint *)thunk_FUN_10001f10(local_38c,&local_1c4);
      local_8._0_1_ = 6;
      local_434 = local_438;
      local_440 = (undefined4 *)thunk_FUN_100019b0(local_41c,local_438);
      local_8._0_1_ = 7;
      local_43c = local_440;
      thunk_FUN_10001440(auStack_138 + 1,local_440);
      local_8._0_1_ = 6;
      thunk_FUN_10001340();
      local_8 = CONCAT31(local_8._1_3_,3);
      thunk_FUN_10001340();
    }
    puVar3 = local_a4;
    for (iVar2 = 0x24; iVar2 != 0; iVar2 = iVar2 + -1) {
      *param_1 = *puVar3;
      puVar3 = puVar3 + 1;
      param_1 = param_1 + 1;
    }
    local_420 = local_420 | 1;
    local_8._0_1_ = 2;
    thunk_FUN_10001340();
    local_8._0_1_ = 1;
    thunk_FUN_10001340();
    local_8 = (uint)local_8._1_3_ << 8;
    thunk_FUN_10001340();
  }
  ExceptionList = local_10;
  local_8 = 0x100028ff;
  __chkesp();
  return;
}



/* FUN_10002a20 @ 10002a20 (544 bytes) */

void FUN_10002a20(uint *param_1,uint param_2)

{
  int iVar1;
  uint *puVar2;
  undefined4 *puVar3;
  longlong lVar4;
  undefined8 uVar5;
  undefined4 local_100 [16];
  uint local_c0;
  uint local_bc;
  uint local_b8;
  longlong local_b4;
  ulonglong local_ac;
  uint local_a4 [36];
  undefined4 *local_14;
  void *local_10;
  undefined1 *puStack_c;
  uint local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &LAB_10022776;
  local_10 = ExceptionList;
  puVar3 = local_100;
  for (iVar1 = 0x3c; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar3 = 0xcccccccc;
    puVar3 = puVar3 + 1;
  }
  local_c0 = 0;
  ExceptionList = &local_10;
  thunk_FUN_100012d0(local_a4);
  local_8 = 1;
  thunk_FUN_10001440(local_a4,local_14);
  if (local_a4[0] == 1) {
    local_a4[1] = local_a4[1] / param_2;
    puVar2 = local_a4;
    for (iVar1 = 0x24; iVar1 != 0; iVar1 = iVar1 + -1) {
      *param_1 = *puVar2;
      puVar2 = puVar2 + 1;
      param_1 = param_1 + 1;
    }
    local_c0 = local_c0 | 1;
    local_8 = local_8 & 0xffffff00;
    thunk_FUN_10001340();
  }
  else {
    local_b8 = 0;
    local_bc = local_a4[0];
    while (local_bc = local_bc - 1, -1 < (int)local_bc) {
      local_ac = (ulonglong)local_b8;
      lVar4 = __allshl(0x20,0);
      local_ac = lVar4 + (ulonglong)local_a4[local_bc + 1];
      uVar5 = __aulldiv((uint)local_ac,(uint)(local_ac >> 0x20),param_2,0);
      local_a4[local_bc + 1] = (uint)uVar5;
      uVar5 = __aulldiv((uint)local_ac,(uint)(local_ac >> 0x20),param_2,0);
      local_b4 = __allmul((uint)uVar5,(int)((ulonglong)uVar5 >> 0x20),param_2,0);
      local_b8 = (uint)local_ac - (int)local_b4;
    }
    if (local_a4[local_a4[0]] == 0) {
      local_a4[0] = local_a4[0] - 1;
    }
    puVar2 = local_a4;
    for (iVar1 = 0x24; iVar1 != 0; iVar1 = iVar1 + -1) {
      *param_1 = *puVar2;
      puVar2 = puVar2 + 1;
      param_1 = param_1 + 1;
    }
    local_c0 = local_c0 | 1;
    local_8 = local_8 & 0xffffff00;
    thunk_FUN_10001340();
  }
  ExceptionList = local_10;
  local_8 = 0x10002c3a;
  __chkesp();
  return;
}



/* FUN_10002cd0 @ 10002cd0 (947 bytes) */

void FUN_10002cd0(uint *param_1,uint *param_2)

{
  uint uVar1;
  int iVar2;
  uint *puVar3;
  undefined4 *puVar4;
  longlong lVar5;
  ulonglong uVar6;
  undefined4 local_35c [16];
  undefined4 *local_31c;
  undefined4 *local_318;
  undefined4 *local_314;
  undefined4 *local_310;
  undefined4 *local_30c;
  undefined4 *local_308;
  uint local_304;
  int local_300 [36];
  uint local_270 [36];
  int local_1e0 [36];
  uint local_150;
  uint local_14c;
  undefined4 local_148;
  uint local_144;
  int local_140;
  undefined8 local_13c;
  uint local_134;
  undefined4 auStack_130 [34];
  uint auStack_a8 [37];
  undefined4 *local_14;
  void *local_10;
  undefined1 *puStack_c;
  int local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &LAB_100227e6;
  local_10 = ExceptionList;
  puVar4 = local_35c;
  for (iVar2 = 0xd3; iVar2 != 0; iVar2 = iVar2 + -1) {
    *puVar4 = 0xcccccccc;
    puVar4 = puVar4 + 1;
  }
  local_304 = 0;
  ExceptionList = &local_10;
  thunk_FUN_100012d0(auStack_a8 + 1);
  local_8 = 1;
  thunk_FUN_100012d0(&local_134);
  local_8 = CONCAT31(local_8._1_3_,2);
  local_148 = 0;
  thunk_FUN_10001440(auStack_a8 + 1,local_14);
  do {
    iVar2 = thunk_FUN_10001370(auStack_a8 + 1,param_2);
    if (iVar2 < 0) {
LAB_10003023:
      puVar3 = auStack_a8;
      for (iVar2 = 0x24; puVar3 = puVar3 + 1, iVar2 != 0; iVar2 = iVar2 + -1) {
        *param_1 = *puVar3;
        param_1 = param_1 + 1;
      }
      local_304 = local_304 | 1;
      local_8._0_1_ = 1;
      thunk_FUN_10001340();
      local_8 = (uint)local_8._1_3_ << 8;
      thunk_FUN_10001340();
      ExceptionList = local_10;
      local_8 = 0x1000307d;
      __chkesp();
      return;
    }
    uVar1 = auStack_a8[auStack_a8[1] + 1];
    local_13c = (ulonglong)uVar1;
    local_144 = param_2[*param_2];
    local_140 = 0;
    local_150 = auStack_a8[1] - *param_2;
    if ((uVar1 == local_144) && (local_150 == 0)) {
      local_30c = (undefined4 *)thunk_FUN_100019b0(local_1e0,param_2);
      local_8._0_1_ = 3;
      local_308 = local_30c;
      thunk_FUN_10001440(auStack_a8 + 1,local_30c);
      local_8 = CONCAT31(local_8._1_3_,2);
      thunk_FUN_10001340();
      goto LAB_10003023;
    }
    if ((uVar1 <= local_144) && (local_150 != 0)) {
      local_150 = local_150 - 1;
      lVar5 = __allshl(0x20,0);
      local_13c = lVar5 + (ulonglong)auStack_a8[auStack_a8[1]];
    }
    uVar6 = __aulldiv((uint)local_13c,local_13c._4_4_,local_144 + 1,
                      local_140 + (uint)(0xfffffffe < local_144));
    local_13c._4_4_ = (uint)(uVar6 >> 0x20);
    uVar1 = local_13c._4_4_;
    local_13c._0_4_ = (uint)uVar6;
    iVar2 = (uint)local_13c;
    local_13c = uVar6;
    thunk_FUN_100014c0(&local_134,iVar2,uVar1);
    local_314 = (undefined4 *)thunk_FUN_10001f10(local_270,&local_134);
    local_8._0_1_ = 4;
    local_310 = local_314;
    thunk_FUN_10001440(&local_134,local_314);
    local_8 = CONCAT31(local_8._1_3_,2);
    thunk_FUN_10001340();
    if (local_150 != 0) {
      local_134 = local_134 + local_150;
      local_14c = local_134;
      while (local_14c = local_14c - 1, local_150 <= local_14c) {
        auStack_130[local_14c] = auStack_130[local_14c - local_150];
      }
      for (local_14c = 0; local_14c < local_150; local_14c = local_14c + 1) {
        auStack_130[local_14c] = 0;
      }
    }
    local_31c = (undefined4 *)thunk_FUN_100019b0(local_300,&local_134);
    local_8._0_1_ = 5;
    local_318 = local_31c;
    thunk_FUN_10001440(auStack_a8 + 1,local_31c);
    local_8 = CONCAT31(local_8._1_3_,2);
    thunk_FUN_10001340();
  } while( true );
}



/* FUN_10003170 @ 10003170 (184 bytes) */

void __thiscall FUN_10003170(void *this,uint param_1)

{
  int iVar1;
  undefined4 *puVar2;
  longlong lVar3;
  undefined8 uVar4;
  undefined4 local_58 [16];
  int local_18;
  uint local_14;
  undefined8 local_10;
  void *local_8;
  
  puVar2 = local_58;
  for (iVar1 = 0x15; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  if (*(int *)this != 1) {
    local_14 = 0;
    local_18 = *(int *)this;
    local_8 = this;
    while (local_18 = local_18 + -1, -1 < local_18) {
      local_10._0_4_ = *(undefined4 *)((int)local_8 + local_18 * 4 + 4);
      local_10._4_4_ = 0;
      lVar3 = __allmul(local_14,0,0,1);
      local_10 = lVar3 + CONCAT44(local_10._4_4_,(undefined4)local_10);
      uVar4 = __aullrem((uint)local_10,(uint)((ulonglong)local_10 >> 0x20),param_1,0);
      local_14 = (uint)uVar4;
    }
  }
  local_8 = (void *)0x10003222;
  __chkesp();
  return;
}



/* FUN_10003260 @ 10003260 (499 bytes) */

void FUN_10003260(void *param_1,uint param_2)

{
  char *pcVar1;
  int iVar2;
  undefined4 *puVar3;
  undefined4 local_190 [16];
  undefined4 *local_150;
  undefined4 *local_14c;
  undefined4 *local_148;
  undefined4 *local_144;
  uint local_140 [36];
  uint local_b0 [36];
  uint local_20;
  uint local_1c;
  int local_18;
  void *local_14;
  void *local_10;
  undefined1 *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &LAB_10022828;
  local_10 = ExceptionList;
  puVar3 = local_190;
  for (iVar2 = 0x60; iVar2 != 0; iVar2 = iVar2 + -1) {
    *puVar3 = 0xcccccccc;
    puVar3 = puVar3 + 1;
  }
  ExceptionList = &local_10;
  local_18 = thunk_FUN_10004050((int)param_1);
  thunk_FUN_100014c0(local_14,0,0);
  local_20 = 0;
  do {
    if (local_18 <= (int)local_20) {
      ExceptionList = local_10;
      local_8 = 0x1000344d;
      __chkesp();
      return;
    }
    local_148 = (undefined4 *)thunk_FUN_100022d0(local_b0,param_2);
    local_8 = 0;
    local_144 = local_148;
    thunk_FUN_10001440(local_14,local_148);
    local_8 = 0xffffffff;
    thunk_FUN_10001340();
    pcVar1 = (char *)thunk_FUN_10003fd0(param_1,local_20);
    if (*pcVar1 < '0') {
LAB_1000335c:
      pcVar1 = (char *)thunk_FUN_10003fd0(param_1,local_20);
      if ('@' < *pcVar1) {
        pcVar1 = (char *)thunk_FUN_10003fd0(param_1,local_20);
        if (*pcVar1 < 'G') {
          pcVar1 = (char *)thunk_FUN_10003fd0(param_1,local_20);
          local_1c = (int)*pcVar1 - 0x37;
          goto LAB_100032b8;
        }
      }
      pcVar1 = (char *)thunk_FUN_10003fd0(param_1,local_20);
      if ('`' < *pcVar1) {
        pcVar1 = (char *)thunk_FUN_10003fd0(param_1,local_20);
        if (*pcVar1 < 'g') {
          pcVar1 = (char *)thunk_FUN_10003fd0(param_1,local_20);
          local_1c = (int)*pcVar1 - 0x57;
          goto LAB_100032b8;
        }
      }
      local_1c = 0;
    }
    else {
      pcVar1 = (char *)thunk_FUN_10003fd0(param_1,local_20);
      if ('9' < *pcVar1) goto LAB_1000335c;
      pcVar1 = (char *)thunk_FUN_10003fd0(param_1,local_20);
      local_1c = (int)*pcVar1 - 0x30;
    }
LAB_100032b8:
    local_150 = (undefined4 *)thunk_FUN_100017d0(local_140,local_1c);
    local_8 = 1;
    local_14c = local_150;
    thunk_FUN_10001440(local_14,local_150);
    local_8 = 0xffffffff;
    thunk_FUN_10001340();
    local_20 = local_20 + 1;
  } while( true );
}



/* FUN_100034d0 @ 100034d0 (383 bytes) */

void __thiscall FUN_100034d0(void *this,void *param_1,uint param_2)

{
  char *pcVar1;
  int iVar2;
  undefined4 *puVar3;
  uint uVar4;
  char cVar5;
  undefined4 local_198 [16];
  undefined4 *local_158;
  undefined4 *local_154;
  uint local_150 [36];
  undefined1 local_c0 [4];
  int local_bc [36];
  char local_2c;
  uint local_28;
  undefined1 local_24 [16];
  undefined4 *local_14;
  void *local_10;
  undefined1 *puStack_c;
  uint local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &LAB_10022861;
  local_10 = ExceptionList;
  puVar3 = local_198;
  for (iVar2 = 0x62; iVar2 != 0; iVar2 = iVar2 + -1) {
    *puVar3 = 0xcccccccc;
    puVar3 = puVar3 + 1;
  }
  local_14 = this;
  if ((*(int *)this == 1) && (*(int *)((int)this + 4) == 0)) {
    ExceptionList = &local_10;
    thunk_FUN_10003eb0("0");
  }
  else {
    ExceptionList = &local_10;
    thunk_FUN_10003eb0("");
    thunk_FUN_10003df0(local_24,"0123456789ABCDEF",local_c0);
    local_8 = 0;
    thunk_FUN_100012d0(local_bc);
    local_8 = CONCAT31(local_8._1_3_,1);
    thunk_FUN_10001440(local_bc,local_14);
    while (local_bc[local_bc[0]] != 0) {
      local_28 = thunk_FUN_10003170(local_bc,param_2);
      pcVar1 = (char *)thunk_FUN_10003fd0(local_24,local_28);
      local_2c = *pcVar1;
      uVar4 = 1;
      cVar5 = local_2c;
      iVar2 = thunk_FUN_10003f80((int)param_1);
      thunk_FUN_10003f00(param_1,iVar2,uVar4,cVar5);
      local_158 = (undefined4 *)thunk_FUN_10002a20(local_150,param_2);
      local_8._0_1_ = 2;
      local_154 = local_158;
      thunk_FUN_10001440(local_bc,local_158);
      local_8 = CONCAT31(local_8._1_3_,1);
      thunk_FUN_10001340();
    }
    local_8 = local_8 & 0xffffff00;
    thunk_FUN_10001340();
    local_8 = 0xffffffff;
    thunk_FUN_10003e60(local_24);
  }
  ExceptionList = local_10;
  local_8 = 0x10003649;
  __chkesp();
  return;
}



/* FUN_100036b0 @ 100036b0 (1475 bytes) */

void FUN_100036b0(uint *param_1,int *param_2,uint *param_3)

{
  int iVar1;
  uint *puVar2;
  undefined4 *puVar3;
  undefined4 local_77c [16];
  undefined4 *local_73c;
  undefined4 *local_738;
  undefined4 *local_734;
  undefined4 *local_730;
  uint *local_72c;
  uint *local_728;
  undefined4 *local_724;
  undefined4 *local_720;
  undefined4 *local_71c;
  undefined4 *local_718;
  undefined4 *local_714;
  undefined4 *local_710;
  undefined4 *local_70c;
  undefined4 *local_708;
  uint *local_704;
  uint *local_700;
  undefined4 *local_6fc;
  undefined4 *local_6f8;
  undefined4 *local_6f4;
  undefined4 *local_6f0;
  uint local_6ec;
  uint local_6e8 [36];
  uint local_658 [36];
  uint local_5c8 [36];
  uint local_538 [36];
  uint local_4a8 [36];
  uint local_418 [36];
  uint local_388 [36];
  uint local_2f8 [36];
  uint local_268 [36];
  uint local_1d8 [36];
  uint local_148;
  uint local_144;
  int local_140;
  int local_13c;
  int local_138;
  int local_134 [36];
  uint local_a4 [36];
  undefined4 *local_14;
  void *local_10;
  undefined1 *puStack_c;
  int local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &LAB_1002292a;
  local_10 = ExceptionList;
  puVar3 = local_77c;
  for (iVar1 = 0x1db; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar3 = 0xcccccccc;
    puVar3 = puVar3 + 1;
  }
  local_6ec = 0;
  ExceptionList = &local_10;
  thunk_FUN_100012d0(local_a4);
  local_8 = 1;
  thunk_FUN_100012d0(local_134);
  local_8 = CONCAT31(local_8._1_3_,2);
  local_140 = *param_2 * 0x20 + -0x20;
  for (local_148 = param_2[*param_2]; local_148 != 0; local_148 = local_148 >> 1) {
    local_140 = local_140 + 1;
  }
  thunk_FUN_10001440(local_a4,local_14);
  for (local_138 = local_140 + -2; -1 < local_138; local_138 = local_138 + -1) {
    local_6f4 = (undefined4 *)thunk_FUN_100022d0(local_1d8,local_a4[local_a4[0]]);
    local_8._0_1_ = 3;
    local_6f0 = local_6f4;
    thunk_FUN_10001440(local_134,local_6f4);
    local_8._0_1_ = 2;
    thunk_FUN_10001340();
    local_6fc = (undefined4 *)thunk_FUN_10002cd0(local_268,param_3);
    local_8._0_1_ = 4;
    local_6f8 = local_6fc;
    thunk_FUN_10001440(local_134,local_6fc);
    local_8 = CONCAT31(local_8._1_3_,2);
    thunk_FUN_10001340();
    for (local_144 = 1; local_144 < local_a4[0]; local_144 = local_144 + 1) {
      for (local_13c = local_134[0]; 0 < local_13c; local_13c = local_13c + -1) {
        local_134[local_13c + 1] = local_134[local_13c];
      }
      local_134[1] = 0;
      local_134[0] = local_134[0] + 1;
      local_704 = (uint *)thunk_FUN_100022d0(local_2f8,local_a4[local_a4[0] - local_144]);
      local_8._0_1_ = 5;
      local_700 = local_704;
      local_70c = (undefined4 *)thunk_FUN_10001590(local_388,local_704);
      local_8._0_1_ = 6;
      local_708 = local_70c;
      thunk_FUN_10001440(local_134,local_70c);
      local_8._0_1_ = 5;
      thunk_FUN_10001340();
      local_8._0_1_ = 2;
      thunk_FUN_10001340();
      local_714 = (undefined4 *)thunk_FUN_10002cd0(local_418,param_3);
      local_8._0_1_ = 7;
      local_710 = local_714;
      thunk_FUN_10001440(local_134,local_714);
      local_8 = CONCAT31(local_8._1_3_,2);
      thunk_FUN_10001340();
    }
    thunk_FUN_10001440(local_a4,local_134);
    if (((uint)param_2[(local_138 >> 5) + 1] >> ((byte)local_138 & 0x1f) & 1) != 0) {
      local_71c = (undefined4 *)thunk_FUN_100022d0(local_4a8,local_a4[local_a4[0]]);
      local_8._0_1_ = 8;
      local_718 = local_71c;
      thunk_FUN_10001440(local_134,local_71c);
      local_8._0_1_ = 2;
      thunk_FUN_10001340();
      local_724 = (undefined4 *)thunk_FUN_10002cd0(local_538,param_3);
      local_8._0_1_ = 9;
      local_720 = local_724;
      thunk_FUN_10001440(local_134,local_724);
      local_8 = CONCAT31(local_8._1_3_,2);
      thunk_FUN_10001340();
      for (local_144 = 1; local_144 < local_a4[0]; local_144 = local_144 + 1) {
        for (local_13c = local_134[0]; 0 < local_13c; local_13c = local_13c + -1) {
          local_134[local_13c + 1] = local_134[local_13c];
        }
        local_134[1] = 0;
        local_134[0] = local_134[0] + 1;
        local_72c = (uint *)thunk_FUN_100022d0(local_5c8,local_a4[local_a4[0] - local_144]);
        local_8._0_1_ = 10;
        local_728 = local_72c;
        local_734 = (undefined4 *)thunk_FUN_10001590(local_658,local_72c);
        local_8._0_1_ = 0xb;
        local_730 = local_734;
        thunk_FUN_10001440(local_134,local_734);
        local_8._0_1_ = 10;
        thunk_FUN_10001340();
        local_8._0_1_ = 2;
        thunk_FUN_10001340();
        local_73c = (undefined4 *)thunk_FUN_10002cd0(local_6e8,param_3);
        local_8._0_1_ = 0xc;
        local_738 = local_73c;
        thunk_FUN_10001440(local_134,local_73c);
        local_8 = CONCAT31(local_8._1_3_,2);
        thunk_FUN_10001340();
      }
      thunk_FUN_10001440(local_a4,local_134);
    }
  }
  puVar2 = local_a4;
  for (iVar1 = 0x24; iVar1 != 0; iVar1 = iVar1 + -1) {
    *param_1 = *puVar2;
    puVar2 = puVar2 + 1;
    param_1 = param_1 + 1;
  }
  local_6ec = local_6ec | 1;
  local_8._0_1_ = 1;
  thunk_FUN_10001340();
  local_8 = (uint)local_8._1_3_ << 8;
  thunk_FUN_10001340();
  ExceptionList = local_10;
  local_8 = 0x10003c6d;
  __chkesp();
  return;
}



/* FUN_10003df0 @ 10003df0 (83 bytes) */

void __thiscall FUN_10003df0(void *this,char *param_1,undefined1 *param_2)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_48 [16];
  void *local_8;
  
  puVar2 = local_48;
  for (iVar1 = 0x11; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  *(undefined1 *)this = *param_2;
  local_8 = this;
  thunk_FUN_10004430(this,'\0');
  thunk_FUN_10004090(param_1);
  local_8 = (void *)0x10003e3d;
  __chkesp();
  return;
}



/* FUN_10003e60 @ 10003e60 (56 bytes) */

void __fastcall FUN_10003e60(void *param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_48 [16];
  void *local_8;
  
  puVar2 = local_48;
  for (iVar1 = 0x11; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  local_8 = param_1;
  thunk_FUN_10004430(param_1,'\x01');
  local_8 = (void *)0x10003e94;
  __chkesp();
  return;
}



/* FUN_10003eb0 @ 10003eb0 (60 bytes) */

void FUN_10003eb0(char *param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_48 [16];
  undefined4 local_8;
  
  puVar2 = local_48;
  for (iVar1 = 0x11; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  thunk_FUN_10004090(param_1);
  local_8 = 0x10003ee6;
  __chkesp();
  return;
}



/* FUN_10003f00 @ 10003f00 (92 bytes) */

void __thiscall FUN_10003f00(void *this,int param_1,uint param_2,char param_3)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_4c [16];
  uint local_c;
  void *local_8;
  
  puVar2 = local_4c;
  for (iVar1 = 0x12; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  local_8 = this;
  iVar1 = thunk_FUN_10003f80((int)this);
  local_c = thunk_FUN_100043e0(param_1,iVar1);
  thunk_FUN_10004140(local_8,local_c,param_2,param_3);
  local_8 = (void *)0x10003f56;
  __chkesp();
  return;
}



/* FUN_10003f80 @ 10003f80 (60 bytes) */

void __fastcall FUN_10003f80(int param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_48 [16];
  int local_8;
  
  puVar2 = local_48;
  for (iVar1 = 0x11; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  local_8 = param_1;
  thunk_FUN_100042f0(param_1);
  local_8 = 0x10003fb8;
  __chkesp();
  return;
}



/* FUN_10003fd0 @ 10003fd0 (92 bytes) */

void __thiscall FUN_10003fd0(void *this,uint param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_48 [16];
  void *local_8;
  
  puVar2 = local_48;
  for (iVar1 = 0x11; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  local_8 = this;
  if ((*(uint *)((int)this + 8) < param_1) || (*(int *)((int)this + 4) == 0)) {
    thunk_FUN_100043b0();
  }
  else {
    thunk_FUN_100042f0((int)this);
  }
  local_8 = (void *)0x10004026;
  __chkesp();
  return;
}



/* FUN_10004050 @ 10004050 (42 bytes) */

undefined4 __fastcall FUN_10004050(int param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_48 [17];
  
  puVar2 = local_48;
  for (iVar1 = 0x11; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  return *(undefined4 *)(param_1 + 8);
}



/* FUN_10004090 @ 10004090 (73 bytes) */

void FUN_10004090(char *param_1)

{
  uint uVar1;
  int iVar2;
  undefined4 *puVar3;
  undefined4 local_48 [16];
  undefined4 local_8;
  
  puVar3 = local_48;
  for (iVar2 = 0x11; iVar2 != 0; iVar2 = iVar2 + -1) {
    *puVar3 = 0xcccccccc;
    puVar3 = puVar3 + 1;
  }
  uVar1 = thunk_FUN_100040f0(param_1);
  thunk_FUN_10004540((undefined4 *)param_1,uVar1);
  local_8 = 0x100040d3;
  __chkesp();
  return;
}



/* FUN_100040f0 @ 100040f0 (53 bytes) */

void __cdecl FUN_100040f0(char *param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_44 [15];
  undefined4 uStack_8;
  
  puVar2 = local_44;
  for (iVar1 = 0x10; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  _strlen(param_1);
  uStack_8 = 0x10004121;
  __chkesp();
  return;
}



/* FUN_10004140 @ 10004140 (208 bytes) */

void __thiscall FUN_10004140(void *this,uint param_1,uint param_2,char param_3)

{
  char cVar1;
  int iVar2;
  undefined4 *puVar3;
  undefined4 local_4c [16];
  uint local_c;
  void *local_8;
  
  puVar3 = local_4c;
  for (iVar2 = 0x12; iVar2 != 0; iVar2 = iVar2 + -1) {
    *puVar3 = 0xcccccccc;
    puVar3 = puVar3 + 1;
  }
  local_8 = this;
  if (*(uint *)((int)this + 8) < param_1) {
    FUN_100064a0();
  }
  if (-*(int *)((int)local_8 + 8) - 1U <= param_2) {
    FUN_100061a0();
  }
  if (param_2 != 0) {
    local_c = *(int *)((int)local_8 + 8) + param_2;
    cVar1 = thunk_FUN_100046d0(local_c,'\0');
    if (cVar1 != '\0') {
      thunk_FUN_10004250((undefined4 *)(*(int *)((int)local_8 + 4) + param_1 + param_2),
                         (undefined4 *)(*(int *)((int)local_8 + 4) + param_1),
                         *(int *)((int)local_8 + 8) - param_1);
      thunk_FUN_100042a0((void *)(*(int *)((int)local_8 + 4) + param_1),param_2,&param_3);
      thunk_FUN_10004620(local_8,local_c);
    }
  }
  local_8 = (void *)0x1000420a;
  __chkesp();
  return;
}



/* FUN_10004250 @ 10004250 (61 bytes) */

void __cdecl FUN_10004250(undefined4 *param_1,undefined4 *param_2,uint param_3)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_44 [15];
  undefined4 uStack_8;
  
  puVar2 = local_44;
  for (iVar1 = 0x10; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  FUN_10006da0(param_1,param_2,param_3);
  uStack_8 = 0x10004289;
  __chkesp();
  return;
}



/* FUN_100042a0 @ 100042a0 (64 bytes) */

void __cdecl FUN_100042a0(void *param_1,size_t param_2,char *param_3)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_44 [15];
  undefined4 uStack_8;
  
  puVar2 = local_44;
  for (iVar1 = 0x10; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  _memset(param_1,(int)*param_3,param_2);
  uStack_8 = 0x100042dc;
  __chkesp();
  return;
}



/* FUN_100042f0 @ 100042f0 (149 bytes) */

void __fastcall FUN_100042f0(int param_1)

{
  char *pcVar1;
  undefined1 *puVar2;
  int iVar3;
  undefined4 *puVar4;
  undefined4 local_48 [16];
  int local_8;
  
  puVar4 = local_48;
  for (iVar3 = 0x11; iVar3 != 0; iVar3 = iVar3 + -1) {
    *puVar4 = 0xcccccccc;
    puVar4 = puVar4 + 1;
  }
  local_8 = param_1;
  if (*(int *)(param_1 + 4) != 0) {
    pcVar1 = (char *)thunk_FUN_10004880(*(int *)(param_1 + 4));
    if (*pcVar1 != '\0') {
      pcVar1 = (char *)thunk_FUN_10004880(*(int *)(local_8 + 4));
      if (*pcVar1 != -1) {
        thunk_FUN_100046d0(*(uint *)(local_8 + 8),'\0');
      }
    }
  }
  if (*(int *)(local_8 + 4) != 0) {
    puVar2 = (undefined1 *)thunk_FUN_10004880(*(int *)(local_8 + 4));
    *puVar2 = 0xff;
  }
  local_8 = 0x10004381;
  __chkesp();
  return;
}



/* FUN_100043b0 @ 100043b0 (36 bytes) */

undefined * FUN_100043b0(void)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_44 [16];
  
  puVar2 = local_44;
  for (iVar1 = 0x10; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  return &DAT_1003403c;
}



/* FUN_100043e0 @ 100043e0 (58 bytes) */

int __cdecl FUN_100043e0(int param_1,int param_2)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_48 [16];
  int local_8;
  
  puVar2 = local_48;
  for (iVar1 = 0x11; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  if (param_1 == 0) {
    local_8 = 0;
  }
  else {
    local_8 = param_1 - param_2;
  }
  return local_8;
}



/* FUN_10004430 @ 10004430 (211 bytes) */

void __thiscall FUN_10004430(void *this,char param_1)

{
  char *pcVar1;
  int iVar2;
  undefined4 *puVar3;
  undefined4 local_4c [16];
  char *local_c;
  void *local_8;
  
  puVar3 = local_4c;
  for (iVar2 = 0x12; iVar2 != 0; iVar2 = iVar2 + -1) {
    *puVar3 = 0xcccccccc;
    puVar3 = puVar3 + 1;
  }
  local_8 = this;
  if ((param_1 != '\0') && (*(int *)((int)this + 4) != 0)) {
    pcVar1 = (char *)thunk_FUN_10004880(*(int *)((int)this + 4));
    if ((*pcVar1 == '\0') ||
       (pcVar1 = (char *)thunk_FUN_10004880(*(int *)((int)local_8 + 4)), *pcVar1 == -1)) {
      thunk_FUN_100048c0((void *)(*(int *)((int)local_8 + 4) + -1));
    }
    else {
      local_c = (char *)thunk_FUN_10004880(*(int *)((int)local_8 + 4));
      *local_c = *local_c + -1;
    }
  }
  *(undefined4 *)((int)local_8 + 4) = 0;
  *(undefined4 *)((int)local_8 + 8) = 0;
  *(undefined4 *)((int)local_8 + 0xc) = 0;
  local_8 = (void *)0x100044fd;
  __chkesp();
  return;
}



/* FUN_10004540 @ 10004540 (109 bytes) */

void FUN_10004540(undefined4 *param_1,uint param_2)

{
  char cVar1;
  int iVar2;
  undefined4 *puVar3;
  undefined4 local_48 [16];
  void *local_8;
  
  puVar3 = local_48;
  for (iVar2 = 0x11; iVar2 != 0; iVar2 = iVar2 + -1) {
    *puVar3 = 0xcccccccc;
    puVar3 = puVar3 + 1;
  }
  cVar1 = thunk_FUN_100046d0(param_2,'\x01');
  if (cVar1 != '\0') {
    thunk_FUN_100045d0(*(undefined4 **)((int)local_8 + 4),param_1,param_2);
    thunk_FUN_10004620(local_8,param_2);
  }
  local_8 = (void *)0x100045a7;
  __chkesp();
  return;
}



/* FUN_100045d0 @ 100045d0 (61 bytes) */

void __cdecl FUN_100045d0(undefined4 *param_1,undefined4 *param_2,uint param_3)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_44 [15];
  undefined4 uStack_8;
  
  puVar2 = local_44;
  for (iVar1 = 0x10; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  FUN_10007140(param_1,param_2,param_3);
  uStack_8 = 0x10004609;
  __chkesp();
  return;
}



/* FUN_10004620 @ 10004620 (83 bytes) */

void __thiscall FUN_10004620(void *this,int param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_4c [16];
  undefined1 local_c [4];
  void *local_8;
  
  puVar2 = local_4c;
  for (iVar1 = 0x12; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  local_c[0] = 0;
  *(int *)((int)this + 8) = param_1;
  local_8 = this;
  thunk_FUN_10004690((undefined1 *)(*(int *)((int)this + 4) + param_1),local_c);
  local_8 = (void *)0x1000466d;
  __chkesp();
  return;
}



/* FUN_10004690 @ 10004690 (41 bytes) */

void __cdecl FUN_10004690(undefined1 *param_1,undefined1 *param_2)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_44 [16];
  
  puVar2 = local_44;
  for (iVar1 = 0x10; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  *param_1 = *param_2;
  return;
}



/* FUN_100046d0 @ 100046d0 (346 bytes) */

void FUN_100046d0(uint param_1,char param_2)

{
  uint uVar1;
  char *pcVar2;
  int iVar3;
  undefined4 *puVar4;
  undefined4 local_4c [16];
  char *local_c;
  void *local_8;
  
  puVar4 = local_4c;
  for (iVar3 = 0x12; iVar3 != 0; iVar3 = iVar3 + -1) {
    *puVar4 = 0xcccccccc;
    puVar4 = puVar4 + 1;
  }
  uVar1 = thunk_FUN_10004910();
  if (uVar1 < param_1) {
    FUN_100061a0();
  }
  if (((*(int *)((int)local_8 + 4) == 0) ||
      (pcVar2 = (char *)thunk_FUN_10004880(*(int *)((int)local_8 + 4)), *pcVar2 == '\0')) ||
     (pcVar2 = (char *)thunk_FUN_10004880(*(int *)((int)local_8 + 4)), *pcVar2 == -1)) {
    if (param_1 == 0) {
      if (param_2 == '\0') {
        if (*(int *)((int)local_8 + 4) != 0) {
          thunk_FUN_10004620(local_8,0);
        }
      }
      else {
        thunk_FUN_10004430(local_8,'\x01');
      }
    }
    else if ((param_2 == '\0') ||
            ((*(uint *)((int)local_8 + 0xc) < 0x20 && (param_1 <= *(uint *)((int)local_8 + 0xc)))))
    {
      if ((param_2 == '\0') && (*(uint *)((int)local_8 + 0xc) < param_1)) {
        thunk_FUN_10004980(param_1);
      }
    }
    else {
      thunk_FUN_10004430(local_8,'\x01');
      thunk_FUN_10004980(param_1);
    }
  }
  else if (param_1 == 0) {
    local_c = (char *)thunk_FUN_10004880(*(int *)((int)local_8 + 4));
    *local_c = *local_c + -1;
    thunk_FUN_10004430(local_8,'\0');
  }
  else {
    thunk_FUN_10004980(param_1);
  }
  local_8 = (void *)0x10004824;
  __chkesp();
  return;
}



/* FUN_10004880 @ 10004880 (44 bytes) */

int FUN_10004880(int param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_48 [17];
  
  puVar2 = local_48;
  for (iVar1 = 0x11; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  return param_1 + -1;
}



/* FUN_100048c0 @ 100048c0 (60 bytes) */

void FUN_100048c0(void *param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_48 [16];
  undefined4 local_8;
  
  puVar2 = local_48;
  for (iVar1 = 0x11; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  FUN_10006680(param_1);
  local_8 = 0x100048f6;
  __chkesp();
  return;
}



/* FUN_10004910 @ 10004910 (84 bytes) */

void FUN_10004910(void)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_50 [16];
  int local_10;
  uint local_c;
  undefined4 local_8;
  
  puVar2 = local_50;
  for (iVar1 = 0x13; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  local_c = thunk_FUN_10004b80();
  if (local_c < 3) {
    local_10 = 1;
  }
  else {
    local_10 = local_c - 2;
  }
  local_8 = 0x10004960;
  __chkesp();
  return;
}



/* FUN_10004980 @ 10004980 (116 bytes) */

void FUN_10004980(uint param_1)

{
  uint uVar1;
  int iVar2;
  undefined4 *puVar3;
  undefined1 auStack_80 [4];
  undefined4 local_70 [18];
  undefined4 local_28;
  undefined4 local_20;
  uint local_1c;
  undefined1 *local_14;
  void *pvStack_10;
  undefined1 *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &LAB_10022970;
  pvStack_10 = ExceptionList;
  local_14 = auStack_80 + 4;
  puVar3 = local_70;
  for (iVar2 = 0x17; iVar2 != 0; iVar2 = iVar2 + -1) {
    *puVar3 = 0xcccccccc;
    puVar3 = puVar3 + 1;
  }
  local_1c = param_1 | 0x1f;
  ExceptionList = &pvStack_10;
  uVar1 = thunk_FUN_10004910();
  if (uVar1 < local_1c) {
    local_1c = param_1;
  }
  local_8 = 0;
  local_28 = thunk_FUN_10004b30(local_1c + 2);
  local_20 = local_28;
  FUN_10004a14();
  return;
}



/* Catch@100049f4 @ 100049f4 (32 bytes) */

undefined * Catch_100049f4(void)

{
  undefined4 uVar1;
  int unaff_EBP;
  
  *(undefined4 *)(unaff_EBP + -0x18) = *(undefined4 *)(unaff_EBP + 8);
  uVar1 = thunk_FUN_10004b30(*(int *)(unaff_EBP + -0x18) + 2);
  *(undefined4 *)(unaff_EBP + -0x1c) = uVar1;
  return FUN_10004a14;
}



/* FUN_10004a14 @ 10004a14 (191 bytes) */

void FUN_10004a14(void)

{
  undefined1 *puVar1;
  int unaff_EBP;
  undefined4 uStack00000074;
  
  *(undefined4 *)(unaff_EBP + -4) = 0xffffffff;
  if (*(int *)(*(int *)(unaff_EBP + -0x14) + 8) != 0) {
    if (*(uint *)(unaff_EBP + -0x18) < *(uint *)(*(int *)(unaff_EBP + -0x14) + 8)) {
      *(undefined4 *)(unaff_EBP + -0x28) = *(undefined4 *)(unaff_EBP + -0x18);
    }
    else {
      *(undefined4 *)(unaff_EBP + -0x28) = *(undefined4 *)(*(int *)(unaff_EBP + -0x14) + 8);
    }
    thunk_FUN_100045d0((undefined4 *)(*(int *)(unaff_EBP + -0x1c) + 1),
                       *(undefined4 **)(*(int *)(unaff_EBP + -0x14) + 4),
                       *(uint *)(unaff_EBP + -0x28));
  }
  *(undefined4 *)(unaff_EBP + -0x20) = *(undefined4 *)(*(int *)(unaff_EBP + -0x14) + 8);
  thunk_FUN_10004430(*(void **)(unaff_EBP + -0x14),'\x01');
  *(int *)(*(int *)(unaff_EBP + -0x14) + 4) = *(int *)(unaff_EBP + -0x1c) + 1;
  puVar1 = (undefined1 *)thunk_FUN_10004880(*(int *)(*(int *)(unaff_EBP + -0x14) + 4));
  *puVar1 = 0;
  *(undefined4 *)(*(int *)(unaff_EBP + -0x14) + 0xc) = *(undefined4 *)(unaff_EBP + -0x18);
  if (*(uint *)(unaff_EBP + -0x18) < *(uint *)(unaff_EBP + -0x20)) {
    *(undefined4 *)(unaff_EBP + -0x2c) = *(undefined4 *)(unaff_EBP + -0x18);
  }
  else {
    *(undefined4 *)(unaff_EBP + -0x2c) = *(undefined4 *)(unaff_EBP + -0x20);
  }
  thunk_FUN_10004620(*(void **)(unaff_EBP + -0x14),*(int *)(unaff_EBP + -0x2c));
  ExceptionList = *(void **)(unaff_EBP + -0xc);
  uStack00000074 = 0x10004acd;
  __chkesp();
  return;
}



/* FUN_10004b30 @ 10004b30 (62 bytes) */

void FUN_10004b30(uint param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_48 [16];
  undefined4 local_8;
  
  puVar2 = local_48;
  for (iVar1 = 0x11; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  thunk_FUN_10004be0(param_1);
  local_8 = 0x10004b68;
  __chkesp();
  return;
}



/* FUN_10004b80 @ 10004b80 (67 bytes) */

/* WARNING: Removing unreachable block (ram,0x10004bb2) */

undefined4 FUN_10004b80(void)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_50 [19];
  
  puVar2 = local_50;
  for (iVar1 = 0x13; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  return 0xffffffff;
}



/* FUN_10004be0 @ 10004be0 (66 bytes) */

void __cdecl FUN_10004be0(uint param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_44 [15];
  undefined4 uStack_8;
  
  puVar2 = local_44;
  for (iVar1 = 0x10; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  if ((int)param_1 < 0) {
    param_1 = 0;
  }
  operator_new(param_1);
  uStack_8 = 0x10004c1e;
  __chkesp();
  return;
}



/* FUN_10004c40 @ 10004c40 (51 bytes) */

void FUN_10004c40(void)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_44 [15];
  undefined4 uStack_8;
  
  puVar2 = local_44;
  for (iVar1 = 0x10; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  thunk_FUN_10004c80();
  FUN_10004cd0();
  uStack_8 = 0x10004c6f;
  __chkesp();
  return;
}



/* FUN_10004c80 @ 10004c80 (60 bytes) */

void FUN_10004c80(void)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_44 [16];
  
  puVar2 = local_44;
  for (iVar1 = 0x10; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  if ((DAT_1003c300 & 1) == 0) {
    DAT_1003c300 = DAT_1003c300 | 1;
  }
  return;
}



/* FUN_10004cd0 @ 10004cd0 (54 bytes) */

void FUN_10004cd0(void)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_44 [15];
  undefined4 uStack_8;
  
  puVar2 = local_44;
  for (iVar1 = 0x10; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  FUN_10007560(0x100010e1);
  uStack_8 = 0x10004d02;
  __chkesp();
  return;
}



/* FUN_10004d20 @ 10004d20 (31 bytes) */

void FUN_10004d20(void)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_44 [16];
  
  puVar2 = local_44;
  for (iVar1 = 0x10; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  return;
}



/* FUN_10004d50 @ 10004d50 (38 bytes) */

undefined4 FUN_10004d50(void)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_44 [16];
  
  puVar2 = local_44;
  for (iVar1 = 0x10; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  return 1;
}



/* FUN_10004d80 @ 10004d80 (114 bytes) */

int __cdecl FUN_10004d80(char param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_44 [16];
  
  puVar2 = local_44;
  for (iVar1 = 0x10; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  if ((param_1 < '0') || ('9' < param_1)) {
    if ((param_1 < 'A') || ('F' < param_1)) {
      if ((param_1 < 'a') || ('f' < param_1)) {
        iVar1 = CONCAT31((int3)((uint)(int)param_1 >> 8),0xff);
      }
      else {
        iVar1 = param_1 + -0x57;
      }
    }
    else {
      iVar1 = param_1 + -0x37;
    }
  }
  else {
    iVar1 = param_1 + -0x30;
  }
  return iVar1;
}



/* FUN_10004e10 @ 10004e10 (364 bytes) */

void __cdecl FUN_10004e10(undefined1 param_1)

{
  char *pcVar1;
  int iVar2;
  undefined4 *puVar3;
  int in_stack_00000014;
  int *in_stack_00000018;
  undefined4 local_70 [16];
  int local_30;
  char local_2c;
  char local_28;
  uint local_24;
  int local_20;
  int local_1c;
  int local_18;
  int local_14;
  void *local_10;
  undefined1 *puStack_c;
  undefined4 local_8;
  
  puStack_c = &LAB_10022989;
  local_10 = ExceptionList;
  puVar3 = local_70;
  for (iVar2 = 0x18; iVar2 != 0; iVar2 = iVar2 + -1) {
    *puVar3 = 0xcccccccc;
    puVar3 = puVar3 + 1;
  }
  local_8 = 0;
  local_1c = 0;
  ExceptionList = &local_10;
  local_20 = thunk_FUN_10004050((int)&param_1);
  if (local_20 == 1) {
    thunk_FUN_10005990(&param_1,'0');
    local_20 = 2;
    *in_stack_00000018 = 1;
  }
  else {
    *in_stack_00000018 = local_20 / 2;
  }
  local_24 = 0;
  while ((int)local_24 < local_20) {
    pcVar1 = (char *)thunk_FUN_10003fd0(&param_1,local_24);
    local_2c = *pcVar1;
    if (local_2c == ' ') {
      local_24 = local_24 + 1;
    }
    else {
      local_24 = local_24 + 1;
      if (local_20 <= (int)local_24) break;
      pcVar1 = (char *)thunk_FUN_10003fd0(&param_1,local_24);
      local_28 = *pcVar1;
      iVar2 = thunk_FUN_10004d80(local_2c);
      local_14 = (int)(char)iVar2;
      iVar2 = thunk_FUN_10004d80(local_28);
      local_18 = (int)(char)iVar2;
      if ((local_14 == 0x10) || (local_18 == 0x10)) break;
      local_14 = local_14 * 0x10 + local_18;
      local_24 = local_24 + 1;
      *(undefined1 *)(in_stack_00000014 + local_1c) = (undefined1)local_14;
      local_1c = local_1c + 1;
    }
  }
  *in_stack_00000018 = local_1c;
  local_30 = local_1c;
  local_8 = 0xffffffff;
  thunk_FUN_10003e60(&param_1);
  ExceptionList = local_10;
  local_8 = 0x10004f78;
  __chkesp();
  return;
}



/* FUN_10004fe0 @ 10004fe0 (112 bytes) */

void __cdecl FUN_10004fe0(int param_1,int param_2)

{
  undefined1 uVar1;
  int iVar2;
  undefined4 *puVar3;
  undefined4 local_4c [16];
  int local_c;
  
  puVar3 = local_4c;
  for (iVar2 = 0x12; iVar2 != 0; iVar2 = iVar2 + -1) {
    *puVar3 = 0xcccccccc;
    puVar3 = puVar3 + 1;
  }
  for (local_c = 0; local_c < param_2 / 2; local_c = local_c + 1) {
    uVar1 = *(undefined1 *)(param_1 + local_c);
    *(undefined1 *)(param_1 + local_c) = *(undefined1 *)(param_1 + -1 + (param_2 - local_c));
    *(undefined1 *)(param_1 + -1 + (param_2 - local_c)) = uVar1;
  }
  return;
}



/* FUN_10005070 @ 10005070 (256 bytes) */

void __cdecl FUN_10005070(void *param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_78 [16];
  uint local_38;
  undefined1 local_34 [4];
  uint local_30;
  char local_2c [4];
  int local_28;
  int local_24;
  undefined1 local_20 [16];
  void *local_10;
  undefined1 *puStack_c;
  uint local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &LAB_100229c0;
  local_10 = ExceptionList;
  puVar2 = local_78;
  for (iVar1 = 0x1a; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  local_38 = 0;
  ExceptionList = &local_10;
  thunk_FUN_10005860(local_20,local_34);
  local_8 = 1;
  local_24 = 0x7f;
  for (local_28 = 0x7f; -1 < local_28; local_28 = local_28 + -1) {
    local_30 = CONCAT31(local_30._1_3_,*(byte *)(local_28 + 0x10037dd4));
    if ((*(byte *)(local_28 + 0x10037dd4) < 0x10) && (local_28 != local_24)) {
      thunk_FUN_10005990(local_20,'0');
    }
    __itoa(local_30 & 0xff,local_2c,0x10);
    thunk_FUN_10005940(local_2c);
  }
  thunk_FUN_100058c0(param_1,local_20);
  local_38 = local_38 | 1;
  local_8 = local_8 & 0xffffff00;
  thunk_FUN_10003e60(local_20);
  ExceptionList = local_10;
  local_8 = 0x1000516c;
  __chkesp();
  return;
}



/* FUN_100051b0 @ 100051b0 (256 bytes) */

void __cdecl FUN_100051b0(void *param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_78 [16];
  uint local_38;
  undefined1 local_34 [4];
  uint local_30;
  char local_2c [4];
  int local_28;
  int local_24;
  undefined1 local_20 [16];
  void *local_10;
  undefined1 *puStack_c;
  uint local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &LAB_10022a00;
  local_10 = ExceptionList;
  puVar2 = local_78;
  for (iVar1 = 0x1a; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  local_38 = 0;
  ExceptionList = &local_10;
  thunk_FUN_10005860(local_20,local_34);
  local_8 = 1;
  local_24 = 0x7f;
  for (local_28 = 0x7f; -1 < local_28; local_28 = local_28 + -1) {
    local_30 = CONCAT31(local_30._1_3_,*(byte *)(local_28 + 0x10037d54));
    if ((*(byte *)(local_28 + 0x10037d54) < 0x10) && (local_28 != local_24)) {
      thunk_FUN_10005990(local_20,'0');
    }
    __itoa(local_30 & 0xff,local_2c,0x10);
    thunk_FUN_10005940(local_2c);
  }
  thunk_FUN_100058c0(param_1,local_20);
  local_38 = local_38 | 1;
  local_8 = local_8 & 0xffffff00;
  thunk_FUN_10003e60(local_20);
  ExceptionList = local_10;
  local_8 = 0x100052ac;
  __chkesp();
  return;
}



/* FUN_100052f0 @ 100052f0 (256 bytes) */

void __cdecl FUN_100052f0(void *param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_78 [16];
  uint local_38;
  undefined1 local_34 [4];
  uint local_30;
  char local_2c [4];
  int local_28;
  int local_24;
  undefined1 local_20 [16];
  void *local_10;
  undefined1 *puStack_c;
  uint local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &LAB_10022a40;
  local_10 = ExceptionList;
  puVar2 = local_78;
  for (iVar1 = 0x1a; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  local_38 = 0;
  ExceptionList = &local_10;
  thunk_FUN_10005860(local_20,local_34);
  local_8 = 1;
  local_24 = 2;
  for (local_28 = 2; -1 < local_28; local_28 = local_28 + -1) {
    local_30 = CONCAT31(local_30._1_3_,*(byte *)(local_28 + 0x10037d50));
    if ((*(byte *)(local_28 + 0x10037d50) < 0x10) && (local_28 != local_24)) {
      thunk_FUN_10005990(local_20,'0');
    }
    __itoa(local_30 & 0xff,local_2c,0x10);
    thunk_FUN_10005940(local_2c);
  }
  thunk_FUN_100058c0(param_1,local_20);
  local_38 = local_38 | 1;
  local_8 = local_8 & 0xffffff00;
  thunk_FUN_10003e60(local_20);
  ExceptionList = local_10;
  local_8 = 0x100053ec;
  __chkesp();
  return;
}



/* FUN_10005430 @ 10005430 (509 bytes) */

void __cdecl FUN_10005430(undefined1 param_1)

{
  int iVar1;
  undefined4 *puVar2;
  void *in_stack_00000014;
  undefined4 local_3e8 [16];
  undefined4 *local_3a8;
  undefined4 *local_3a4;
  uint local_3a0 [36];
  undefined4 local_310 [36];
  undefined4 local_280 [36];
  undefined4 local_1f0 [36];
  int local_160 [36];
  uint local_d0 [36];
  undefined1 local_40 [16];
  undefined1 local_30 [16];
  undefined1 local_20 [16];
  void *local_10;
  undefined1 *puStack_c;
  int local_8;
  
  puStack_c = &LAB_10022acc;
  local_10 = ExceptionList;
  puVar2 = local_3e8;
  for (iVar1 = 0xf6; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  local_8 = 0;
  ExceptionList = &local_10;
  thunk_FUN_100051b0(local_20);
  local_8._0_1_ = 1;
  thunk_FUN_10005070(local_30);
  local_8._0_1_ = 2;
  thunk_FUN_100052f0(local_40);
  local_8._0_1_ = 3;
  thunk_FUN_100012d0(local_d0);
  local_8._0_1_ = 4;
  thunk_FUN_100012d0(local_160);
  local_8._0_1_ = 5;
  thunk_FUN_100012d0(local_1f0);
  local_8._0_1_ = 6;
  thunk_FUN_10003260(local_30,0x10);
  thunk_FUN_10003260(local_20,0x10);
  thunk_FUN_10003260(local_40,0x10);
  thunk_FUN_100012d0(local_280);
  local_8._0_1_ = 7;
  thunk_FUN_100012d0(local_310);
  local_8._0_1_ = 8;
  thunk_FUN_10003260(&param_1,0x10);
  local_3a8 = (undefined4 *)thunk_FUN_100036b0(local_3a0,local_160,local_d0);
  local_8._0_1_ = 9;
  local_3a4 = local_3a8;
  thunk_FUN_10001440(local_310,local_3a8);
  local_8._0_1_ = 8;
  thunk_FUN_10001340();
  thunk_FUN_100034d0(local_310,in_stack_00000014,0x10);
  local_8._0_1_ = 7;
  thunk_FUN_10001340();
  local_8._0_1_ = 6;
  thunk_FUN_10001340();
  local_8._0_1_ = 5;
  thunk_FUN_10001340();
  local_8._0_1_ = 4;
  thunk_FUN_10001340();
  local_8._0_1_ = 3;
  thunk_FUN_10001340();
  local_8._0_1_ = 2;
  thunk_FUN_10003e60(local_40);
  local_8._0_1_ = 1;
  thunk_FUN_10003e60(local_30);
  local_8 = (uint)local_8._1_3_ << 8;
  thunk_FUN_10003e60(local_20);
  local_8 = 0xffffffff;
  thunk_FUN_10003e60(&param_1);
  ExceptionList = local_10;
  local_8 = 0x10005629;
  __chkesp();
  return;
}



/* FUN_100056a0 @ 100056a0 (371 bytes) */

void __cdecl FUN_100056a0(int param_1,int param_2,int *param_3)

{
  int iVar1;
  undefined4 *puVar2;
  undefined1 auStackY_22c [128];
  undefined1 uVar3;
  undefined1 in_stack_fffffe5c;
  undefined1 auStack_1a1 [5];
  undefined4 local_184 [16];
  undefined4 local_144;
  undefined1 *local_140;
  undefined1 *local_13c;
  undefined1 local_138 [4];
  undefined1 local_134 [4];
  int local_130;
  int local_12c;
  int local_128;
  undefined1 local_124 [256];
  undefined1 local_24 [16];
  undefined1 local_14 [12];
  undefined4 uStack_8;
  
  puVar2 = local_184;
  for (iVar1 = 0x60; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  thunk_FUN_10005860(local_14,local_134);
  thunk_FUN_10005860(local_24,local_138);
  _memset(local_124,0,0x100);
  for (local_128 = 0; local_128 < param_2; local_128 = local_128 + 1) {
    thunk_FUN_10005990(local_14,*(char *)(param_1 + local_128));
  }
  local_13c = auStack_1a1 + -3;
  thunk_FUN_100058c0(auStack_1a1 + -3,local_14);
  uVar3 = 0x4b;
  thunk_FUN_10005430(in_stack_fffffe5c);
  local_140 = auStackY_22c + 0x84;
  thunk_FUN_100058c0(auStackY_22c + 0x84,local_24);
  thunk_FUN_10004e10(uVar3);
  thunk_FUN_10004fe0((int)(local_124 + 4),local_12c);
  for (local_130 = 0; local_130 < 0x100; local_130 = local_130 + 1) {
    *(undefined1 *)(*param_3 + local_130) = local_124[local_130];
  }
  *(undefined1 *)*param_3 = (undefined1)local_12c;
  local_144 = 1;
  thunk_FUN_10003e60(local_24);
  thunk_FUN_10003e60(local_14);
  uStack_8 = 0x1000580f;
  __chkesp();
  return;
}



/* FUN_10005860 @ 10005860 (71 bytes) */

void __thiscall FUN_10005860(void *this,undefined1 *param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_48 [16];
  void *local_8;
  
  puVar2 = local_48;
  for (iVar1 = 0x11; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  *(undefined1 *)this = *param_1;
  local_8 = this;
  thunk_FUN_10004430(this,'\0');
  local_8 = (void *)0x100058a1;
  __chkesp();
  return;
}



/* FUN_100058c0 @ 100058c0 (91 bytes) */

void __thiscall FUN_100058c0(void *this,undefined1 *param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_48 [16];
  void *local_8;
  
  puVar2 = local_48;
  for (iVar1 = 0x11; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  *(undefined1 *)this = *param_1;
  local_8 = this;
  thunk_FUN_10004430(this,'\0');
  thunk_FUN_10005b10(param_1,0,0xffffffff);
  local_8 = (void *)0x10005915;
  __chkesp();
  return;
}



/* FUN_10005940 @ 10005940 (60 bytes) */

void FUN_10005940(char *param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_48 [16];
  undefined4 local_8;
  
  puVar2 = local_48;
  for (iVar1 = 0x11; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  thunk_FUN_100059e0(param_1);
  local_8 = 0x10005976;
  __chkesp();
  return;
}



/* FUN_10005990 @ 10005990 (62 bytes) */

void __thiscall FUN_10005990(void *this,char param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_48 [16];
  void *local_8;
  
  puVar2 = local_48;
  for (iVar1 = 0x11; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  local_8 = this;
  thunk_FUN_10005a40(this,1,param_1);
  local_8 = (void *)0x100059c8;
  __chkesp();
  return;
}



/* FUN_100059e0 @ 100059e0 (73 bytes) */

void FUN_100059e0(char *param_1)

{
  uint uVar1;
  int iVar2;
  undefined4 *puVar3;
  undefined4 local_48 [16];
  void *local_8;
  
  puVar3 = local_48;
  for (iVar2 = 0x11; iVar2 != 0; iVar2 = iVar2 + -1) {
    *puVar3 = 0xcccccccc;
    puVar3 = puVar3 + 1;
  }
  uVar1 = thunk_FUN_100040f0(param_1);
  thunk_FUN_10005d90(local_8,(undefined4 *)param_1,uVar1);
  local_8 = (void *)0x10005a23;
  __chkesp();
  return;
}



/* FUN_10005a40 @ 10005a40 (155 bytes) */

void __thiscall FUN_10005a40(void *this,uint param_1,char param_2)

{
  char cVar1;
  int iVar2;
  undefined4 *puVar3;
  undefined4 local_4c [16];
  uint local_c;
  void *local_8;
  
  puVar3 = local_4c;
  for (iVar2 = 0x12; iVar2 != 0; iVar2 = iVar2 + -1) {
    *puVar3 = 0xcccccccc;
    puVar3 = puVar3 + 1;
  }
  local_8 = this;
  if (-*(int *)((int)this + 8) - 1U <= param_1) {
    FUN_100061a0();
  }
  if (param_1 != 0) {
    local_c = *(int *)((int)local_8 + 8) + param_1;
    cVar1 = thunk_FUN_100046d0(local_c,'\0');
    if (cVar1 != '\0') {
      thunk_FUN_100042a0((void *)(*(int *)((int)local_8 + 4) + *(int *)((int)local_8 + 8)),param_1,
                         &param_2);
      thunk_FUN_10004620(local_8,local_c);
    }
  }
  local_8 = (void *)0x10005ad5;
  __chkesp();
  return;
}



/* FUN_10005b10 @ 10005b10 (377 bytes) */

void FUN_10005b10(void *param_1,uint param_2,uint param_3)

{
  char cVar1;
  uint uVar2;
  byte *pbVar3;
  undefined4 uVar4;
  int iVar5;
  undefined4 *puVar6;
  undefined4 local_50 [16];
  char *local_10;
  uint local_c;
  void *local_8;
  
  puVar6 = local_50;
  for (iVar5 = 0x13; iVar5 != 0; iVar5 = iVar5 + -1) {
    *puVar6 = 0xcccccccc;
    puVar6 = puVar6 + 1;
  }
  uVar2 = thunk_FUN_10005d50((int)param_1);
  if (uVar2 < param_2) {
    FUN_100064a0();
  }
  iVar5 = thunk_FUN_10005d50((int)param_1);
  local_c = iVar5 - param_2;
  if (param_3 < local_c) {
    local_c = param_3;
  }
  if (local_8 == param_1) {
    thunk_FUN_10005e60(local_8,param_2 + local_c,0xffffffff);
    thunk_FUN_10005e60(local_8,0,param_2);
  }
  else {
    if (local_c != 0) {
      uVar2 = thunk_FUN_10005d50((int)param_1);
      if (local_c == uVar2) {
        iVar5 = thunk_FUN_10005cf0((int)param_1);
        pbVar3 = (byte *)thunk_FUN_10004880(iVar5);
        if (*pbVar3 < 0xfe) {
          uVar2 = thunk_FUN_10006050();
          if ((uVar2 & 0xff) != 0) {
            thunk_FUN_10004430(local_8,'\x01');
            uVar4 = thunk_FUN_10005cf0((int)param_1);
            *(undefined4 *)((int)local_8 + 4) = uVar4;
            uVar4 = thunk_FUN_10005d50((int)param_1);
            *(undefined4 *)((int)local_8 + 8) = uVar4;
            uVar4 = thunk_FUN_10005f60((int)param_1);
            *(undefined4 *)((int)local_8 + 0xc) = uVar4;
            local_10 = (char *)thunk_FUN_10004880(*(int *)((int)local_8 + 4));
            *local_10 = *local_10 + '\x01';
            goto LAB_10005c73;
          }
        }
      }
    }
    cVar1 = thunk_FUN_100046d0(local_c,'\x01');
    if (cVar1 != '\0') {
      uVar2 = local_c;
      iVar5 = thunk_FUN_10005cf0((int)param_1);
      thunk_FUN_100045d0(*(undefined4 **)((int)local_8 + 4),(undefined4 *)(iVar5 + param_2),uVar2);
      thunk_FUN_10004620(local_8,local_c);
    }
  }
LAB_10005c73:
  local_8 = (void *)0x10005c83;
  __chkesp();
  return;
}



/* FUN_10005cf0 @ 10005cf0 (77 bytes) */

void __fastcall FUN_10005cf0(int param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_4c [16];
  undefined *local_c;
  int local_8;
  
  puVar2 = local_4c;
  for (iVar1 = 0x12; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  if (*(int *)(param_1 + 4) == 0) {
    local_8 = param_1;
    local_c = thunk_FUN_100043b0();
  }
  else {
    local_c = *(undefined **)(param_1 + 4);
  }
  local_8 = 0x10005d39;
  __chkesp();
  return;
}



/* FUN_10005d50 @ 10005d50 (42 bytes) */

undefined4 __fastcall FUN_10005d50(int param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_48 [17];
  
  puVar2 = local_48;
  for (iVar1 = 0x11; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  return *(undefined4 *)(param_1 + 8);
}



/* FUN_10005d90 @ 10005d90 (155 bytes) */

void __thiscall FUN_10005d90(void *this,undefined4 *param_1,uint param_2)

{
  char cVar1;
  int iVar2;
  undefined4 *puVar3;
  undefined4 local_4c [16];
  uint local_c;
  void *local_8;
  
  puVar3 = local_4c;
  for (iVar2 = 0x12; iVar2 != 0; iVar2 = iVar2 + -1) {
    *puVar3 = 0xcccccccc;
    puVar3 = puVar3 + 1;
  }
  local_8 = this;
  if (-*(int *)((int)this + 8) - 1U <= param_2) {
    FUN_100061a0();
  }
  if (param_2 != 0) {
    local_c = *(int *)((int)local_8 + 8) + param_2;
    cVar1 = thunk_FUN_100046d0(local_c,'\0');
    if (cVar1 != '\0') {
      thunk_FUN_100045d0((undefined4 *)(*(int *)((int)local_8 + 4) + *(int *)((int)local_8 + 8)),
                         param_1,param_2);
      thunk_FUN_10004620(local_8,local_c);
    }
  }
  local_8 = (void *)0x10005e25;
  __chkesp();
  return;
}



/* FUN_10005e60 @ 10005e60 (198 bytes) */

void __thiscall FUN_10005e60(void *this,uint param_1,uint param_2)

{
  char cVar1;
  int iVar2;
  undefined4 *puVar3;
  undefined4 local_4c [16];
  uint local_c;
  void *local_8;
  
  puVar3 = local_4c;
  for (iVar2 = 0x12; iVar2 != 0; iVar2 = iVar2 + -1) {
    *puVar3 = 0xcccccccc;
    puVar3 = puVar3 + 1;
  }
  local_8 = this;
  if (*(uint *)((int)this + 8) < param_1) {
    FUN_100064a0();
  }
  thunk_FUN_10005fa0(local_8);
  if (*(int *)((int)local_8 + 8) - param_1 < param_2) {
    param_2 = *(int *)((int)local_8 + 8) - param_1;
  }
  if (param_2 != 0) {
    thunk_FUN_10004250((undefined4 *)(*(int *)((int)local_8 + 4) + param_1),
                       (undefined4 *)(*(int *)((int)local_8 + 4) + param_1 + param_2),
                       (*(int *)((int)local_8 + 8) - param_1) - param_2);
    local_c = *(int *)((int)local_8 + 8) - param_2;
    cVar1 = thunk_FUN_100046d0(local_c,'\0');
    if (cVar1 != '\0') {
      thunk_FUN_10004620(local_8,local_c);
    }
  }
  local_8 = (void *)0x10005f20;
  __chkesp();
  return;
}



/* FUN_10005f60 @ 10005f60 (42 bytes) */

undefined4 __fastcall FUN_10005f60(int param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_48 [17];
  
  puVar2 = local_48;
  for (iVar1 = 0x11; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  return *(undefined4 *)(param_1 + 0xc);
}



/* FUN_10005fa0 @ 10005fa0 (136 bytes) */

void __fastcall FUN_10005fa0(void *param_1)

{
  char *pcVar1;
  int iVar2;
  undefined4 *puVar3;
  undefined4 local_4c [16];
  char *local_c;
  void *local_8;
  
  puVar3 = local_4c;
  for (iVar2 = 0x12; iVar2 != 0; iVar2 = iVar2 + -1) {
    *puVar3 = 0xcccccccc;
    puVar3 = puVar3 + 1;
  }
  if (*(int *)((int)param_1 + 4) != 0) {
    local_8 = param_1;
    pcVar1 = (char *)thunk_FUN_10004880(*(int *)((int)param_1 + 4));
    if (*pcVar1 != '\0') {
      pcVar1 = (char *)thunk_FUN_10004880(*(int *)((int)local_8 + 4));
      if (*pcVar1 != -1) {
        local_c = *(char **)((int)local_8 + 4);
        thunk_FUN_10004430(local_8,'\x01');
        thunk_FUN_10004090(local_c);
      }
    }
  }
  local_8 = (void *)0x10006024;
  __chkesp();
  return;
}



/* FUN_10006050 @ 10006050 (33 bytes) */

undefined4 FUN_10006050(void)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_44 [16];
  
  puVar2 = local_44;
  for (iVar1 = 0x10; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  return 0xcccccc01;
}



/* FUN_10006080 @ 10006080 (51 bytes) */

void FUN_10006080(void)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_44 [15];
  undefined4 uStack_8;
  
  puVar2 = local_44;
  for (iVar1 = 0x10; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  thunk_FUN_10004c80();
  FUN_100060c0();
  uStack_8 = 0x100060af;
  __chkesp();
  return;
}



/* FUN_100060c0 @ 100060c0 (54 bytes) */

void FUN_100060c0(void)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_44 [15];
  undefined4 uStack_8;
  
  puVar2 = local_44;
  for (iVar1 = 0x10; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  FUN_10007560(0x100010e1);
  uStack_8 = 0x100060f2;
  __chkesp();
  return;
}



/* FUN_10006110 @ 10006110 (51 bytes) */

void FUN_10006110(void)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_44 [15];
  undefined4 uStack_8;
  
  puVar2 = local_44;
  for (iVar1 = 0x10; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  thunk_FUN_10004c80();
  FUN_10006150();
  uStack_8 = 0x1000613f;
  __chkesp();
  return;
}



/* FUN_10006150 @ 10006150 (54 bytes) */

void FUN_10006150(void)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 local_44 [15];
  undefined4 uStack_8;
  
  puVar2 = local_44;
  for (iVar1 = 0x10; iVar1 != 0; iVar1 = iVar1 + -1) {
    *puVar2 = 0xcccccccc;
    puVar2 = puVar2 + 1;
  }
  FUN_10007560(0x100010e1);
  uStack_8 = 0x10006182;
  __chkesp();
  return;
}



/* FUN_100061a0 @ 100061a0 (91 bytes) */

void FUN_100061a0(void)

{
  undefined1 local_40 [4];
  undefined1 local_3c [16];
  undefined1 local_2c [28];
  void *local_10;
  undefined1 *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &LAB_10022af9;
  local_10 = ExceptionList;
  ExceptionList = &local_10;
  thunk_FUN_10003df0(local_3c,"string too long",local_40);
  local_8 = 0;
  FUN_10006350(local_2c,local_3c);
  __CxxThrowException_8(local_2c,&DAT_100369e8);
  ExceptionList = local_10;
  return;
}



/* FUN_10006200 @ 10006200 (100 bytes) */

exception * __thiscall FUN_10006200(void *this,exception *param_1)

{
  void *local_10;
  undefined1 *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &LAB_10022b19;
  local_10 = ExceptionList;
  ExceptionList = &local_10;
  exception::exception(this,param_1);
  local_8 = 0;
  thunk_FUN_100058c0((void *)((int)this + 0xc),param_1 + 0xc);
  *(undefined ***)this = &PTR_FUN_10034054;
  ExceptionList = local_10;
  return this;
}



/* FUN_10006270 @ 10006270 (22 bytes) */

void __fastcall FUN_10006270(int param_1)

{
  thunk_FUN_10005cf0(param_1 + 0xc);
  return;
}



/* FUN_10006290 @ 10006290 (39 bytes) */

void __fastcall FUN_10006290(exception *param_1)

{
  undefined1 local_20 [28];
  
  FUN_10006200(local_20,param_1);
  __CxxThrowException_8(local_20,&DAT_10036a58);
  return;
}



/* FID_conflict:~logic_error @ 100062c0 (84 bytes) */

/* Library Function - Multiple Matches With Different Base Names
    public: virtual __thiscall std::logic_error::~logic_error(void)
    public: virtual __thiscall std::runtime_error::~runtime_error(void)
   
   Library: Visual Studio 2003 Debug */

void __thiscall FID_conflict__logic_error(void *this)

{
  void *local_10;
  undefined1 *puStack_c;
  undefined4 local_8;
  
  puStack_c = &LAB_10022b39;
  local_10 = ExceptionList;
  ExceptionList = &local_10;
  *(undefined ***)this = &PTR_FUN_10034054;
  local_8 = 0;
  thunk_FUN_10003e60((void *)((int)this + 0xc));
  local_8 = 0xffffffff;
  exception::~exception(this);
  ExceptionList = local_10;
  return;
}



/* FUN_10006320 @ 10006320 (46 bytes) */

void * __thiscall FUN_10006320(void *this,uint param_1)

{
  FID_conflict__logic_error(this);
  if ((param_1 & 1) != 0) {
    FUN_10006680(this);
  }
  return this;
}



/* FUN_10006350 @ 10006350 (37 bytes) */

undefined4 * __thiscall FUN_10006350(void *this,undefined4 param_1)

{
  FUN_10006380(this,param_1);
  *(undefined ***)this = &PTR_FUN_10034064;
  return this;
}



/* FUN_10006380 @ 10006380 (106 bytes) */

exception * __thiscall FUN_10006380(void *this,undefined1 *param_1)

{
  char *local_14;
  void *local_10;
  undefined1 *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &LAB_10022b59;
  local_10 = ExceptionList;
  local_14 = "";
  ExceptionList = &local_10;
  exception::exception(this,&local_14);
  local_8 = 0;
  thunk_FUN_100058c0((void *)((int)this + 0xc),param_1);
  *(undefined ***)this = &PTR_FUN_10034054;
  ExceptionList = local_10;
  return this;
}



/* FUN_100063f0 @ 100063f0 (28 bytes) */

void __fastcall FUN_100063f0(undefined4 *param_1)

{
  *param_1 = &PTR_FUN_10034064;
  FID_conflict__logic_error(param_1);
  return;
}



/* FUN_10006410 @ 10006410 (39 bytes) */

void __fastcall FUN_10006410(exception *param_1)

{
  undefined1 local_20 [28];
  
  FUN_10006470(local_20,param_1);
  __CxxThrowException_8(local_20,&DAT_100369e8);
  return;
}



/* FUN_10006440 @ 10006440 (46 bytes) */

undefined4 * __thiscall FUN_10006440(void *this,uint param_1)

{
  FUN_100063f0(this);
  if ((param_1 & 1) != 0) {
    FUN_10006680(this);
  }
  return this;
}



/* FUN_10006470 @ 10006470 (37 bytes) */

undefined4 * __thiscall FUN_10006470(void *this,exception *param_1)

{
  FUN_10006200(this,param_1);
  *(undefined ***)this = &PTR_FUN_10034064;
  return this;
}



/* FUN_100064a0 @ 100064a0 (91 bytes) */

void FUN_100064a0(void)

{
  undefined1 local_40 [4];
  undefined1 local_3c [16];
  undefined1 local_2c [28];
  void *local_10;
  undefined1 *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &LAB_10022b79;
  local_10 = ExceptionList;
  ExceptionList = &local_10;
  thunk_FUN_10003df0(local_3c,"invalid string position",local_40);
  local_8 = 0;
  FUN_10006500(local_2c,local_3c);
  __CxxThrowException_8(local_2c,&DAT_10036ae8);
  ExceptionList = local_10;
  return;
}



/* FUN_10006500 @ 10006500 (37 bytes) */

undefined4 * __thiscall FUN_10006500(void *this,undefined4 param_1)

{
  FUN_10006380(this,param_1);
  *(undefined ***)this = &PTR_FUN_1003408c;
  return this;
}



/* FUN_10006530 @ 10006530 (28 bytes) */

void __fastcall FUN_10006530(undefined4 *param_1)

{
  *param_1 = &PTR_FUN_1003408c;
  FID_conflict__logic_error(param_1);
  return;
}



/* FUN_10006550 @ 10006550 (39 bytes) */

void __fastcall FUN_10006550(exception *param_1)

{
  undefined1 local_20 [28];
  
  FUN_100065b0(local_20,param_1);
  __CxxThrowException_8(local_20,&DAT_10036ae8);
  return;
}



/* FUN_10006580 @ 10006580 (46 bytes) */

undefined4 * __thiscall FUN_10006580(void *this,uint param_1)

{
  FUN_10006530(this);
  if ((param_1 & 1) != 0) {
    FUN_10006680(this);
  }
  return this;
}



/* FUN_100065b0 @ 100065b0 (37 bytes) */

undefined4 * __thiscall FUN_100065b0(void *this,exception *param_1)

{
  FUN_10006200(this,param_1);
  *(undefined ***)this = &PTR_FUN_1003408c;
  return this;
}



/* FUN_100065e0 @ 100065e0 (25 bytes) */

void FUN_100065e0(void)

{
  thunk_FUN_10004c80();
  FUN_10006600();
  FUN_10006620();
  FUN_10006650();
  return;
}



/* FUN_10006600 @ 10006600 (18 bytes) */

void FUN_10006600(void)

{
  FUN_10007560(0x100010e1);
  return;
}



/* FUN_10006620 @ 10006620 (34 bytes) */

void FUN_10006620(void)

{
  if ((DAT_1003c309 & 1) == 0) {
    DAT_1003c309 = DAT_1003c309 | 1;
  }
  return;
}



/* FUN_10006650 @ 10006650 (18 bytes) */

void FUN_10006650(void)

{
  FUN_10007560(0x10006670);
  return;
}



/* FUN_10006670 @ 10006670 (5 bytes) */

void FUN_10006670(void)

{
  return;
}



/* FUN_10006680 @ 10006680 (17 bytes) */

void __cdecl FUN_10006680(void *param_1)

{
  FUN_10008a70(param_1);
  return;
}



/* __chkesp @ 100066a0 (56 bytes) */

/* Library Function - Single Match
    __chkesp
   
   Library: Visual Studio */

undefined4 __chkesp(void)

{
  code *pcVar1;
  undefined4 in_EAX;
  int iVar2;
  undefined4 uVar3;
  undefined4 unaff_EDI;
  bool in_ZF;
  
  if (in_ZF) {
    return in_EAX;
  }
  iVar2 = FUN_1000a330(1,0x10034098,0x2a,"",
                       (byte *)
                       "The value of ESP was not properly saved across a function call.  This is usually a result of calling a function declared with one calling convention with a function pointer declared with a different calling convention. "
                       ,unaff_EDI);
  if (iVar2 == 1) {
    pcVar1 = (code *)swi(3);
    uVar3 = (*pcVar1)();
    return uVar3;
  }
  return in_EAX;
}



/* __aullshr @ 100066e0 (31 bytes) */

/* Library Function - Single Match
    __aullshr
   
   Library: Visual Studio */

ulonglong __fastcall __aullshr(byte param_1,uint param_2)

{
  uint in_EAX;
  
  if (0x3f < param_1) {
    return 0;
  }
  if (param_1 < 0x20) {
    return CONCAT44(param_2 >> (param_1 & 0x1f),
                    in_EAX >> (param_1 & 0x1f) | param_2 << 0x20 - (param_1 & 0x1f));
  }
  return (ulonglong)(param_2 >> (param_1 & 0x1f));
}



/* FUN_10006700 @ 10006700 (45 bytes) */

void FUN_10006700(undefined *UNRECOVERED_JUMPTABLE)

{
  ExceptionList = *(void **)ExceptionList;
                    /* WARNING: Could not recover jumptable at 0x1000672b. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*(code *)UNRECOVERED_JUMPTABLE)();
  return;
}



/* _CallMemberFunction0 @ 10006740 (7 bytes) */

/* Library Function - Single Match
    void __stdcall _CallMemberFunction0(void *,void *)
   
   Libraries: Visual Studio 2003 Debug, Visual Studio 2003 Release */

void _CallMemberFunction0(void *param_1,void *param_2)

{
  LOCK();
  UNLOCK();
                    /* WARNING: Could not recover jumptable at 0x10006745. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*param_2)();
  return;
}



/* FUN_10006750 @ 10006750 (7 bytes) */

void FUN_10006750(undefined4 param_1,undefined *UNRECOVERED_JUMPTABLE)

{
  LOCK();
  UNLOCK();
                    /* WARNING: Could not recover jumptable at 0x10006755. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*(code *)UNRECOVERED_JUMPTABLE)();
  return;
}



/* FUN_10006760 @ 10006760 (7 bytes) */

void FUN_10006760(undefined4 param_1,undefined *UNRECOVERED_JUMPTABLE)

{
  LOCK();
  UNLOCK();
                    /* WARNING: Could not recover jumptable at 0x10006765. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*(code *)UNRECOVERED_JUMPTABLE)();
  return;
}



/* FUN_10006770 @ 10006770 (86 bytes) */

void FUN_10006770(PVOID param_1,PEXCEPTION_RECORD param_2)

{
  void *pvVar1;
  
  pvVar1 = ExceptionList;
  RtlUnwind(param_1,(PVOID)0x1000679c,param_2,(PVOID)0x0);
  param_2->ExceptionFlags = param_2->ExceptionFlags & 0xfffffffd;
  *(void **)pvVar1 = ExceptionList;
  ExceptionList = pvVar1;
  return;
}



/* FID_conflict:___CxxFrameHandler3 @ 100067d0 (60 bytes) */

/* Library Function - Multiple Matches With Different Base Names
    ___CxxFrameHandler
    ___CxxFrameHandler2
    ___CxxFrameHandler3
   
   Libraries: Visual Studio 2003, Visual Studio 2005, Visual Studio 2008, Visual Studio 2010 */

undefined4 __cdecl
FID_conflict____CxxFrameHandler3
          (EHExceptionRecord *param_1,EHRegistrationNode *param_2,_CONTEXT *param_3,void *param_4)

{
  _s_FuncInfo *in_EAX;
  undefined4 uVar1;
  
  uVar1 = FUN_1000a9d0(param_1,param_2,param_3,param_4,in_EAX,0,(EHRegistrationNode *)0x0,'\0');
  return uVar1;
}



/* ___CxxLongjmpUnwind@4 @ 10006810 (38 bytes) */

/* Library Function - Single Match
    ___CxxLongjmpUnwind@4
   
   Libraries: Visual Studio 2003, Visual Studio 2005, Visual Studio 2008, Visual Studio 2010 */

void ___CxxLongjmpUnwind_4(int param_1)

{
  FUN_1000af40(*(int *)(param_1 + 0x18),0,*(int *)(param_1 + 0x28),*(int *)(param_1 + 0x1c));
  return;
}



/* FUN_10006840 @ 10006840 (104 bytes) */

undefined4 __cdecl
FUN_10006840(undefined4 param_1,undefined4 param_2,undefined4 param_3,int param_4,int param_5)

{
  undefined4 uVar1;
  void *local_18;
  code *local_14;
  undefined4 local_10;
  undefined4 local_c;
  int local_8;
  
  local_14 = FUN_100068b0;
  local_10 = param_2;
  local_c = param_1;
  local_8 = param_4 + 1;
  local_18 = ExceptionList;
  ExceptionList = &local_18;
  uVar1 = __CallSettingFrame_12(param_3,param_1,param_5);
  ExceptionList = local_18;
  return uVar1;
}



/* FUN_100068b0 @ 100068b0 (57 bytes) */

void __cdecl FUN_100068b0(EHExceptionRecord *param_1,EHRegistrationNode *param_2,_CONTEXT *param_3)

{
  FUN_1000a9d0(param_1,*(EHRegistrationNode **)(param_2 + 0xc),param_3,(void *)0x0,
               *(_s_FuncInfo **)(param_2 + 8),*(int *)(param_2 + 0x10),param_2,'\0');
  return;
}



/* FUN_100068f0 @ 100068f0 (204 bytes) */

undefined4 __cdecl
FUN_100068f0(undefined4 *param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4,
            undefined4 param_5,undefined4 param_6,undefined4 param_7)

{
  DWORD *pDVar1;
  undefined1 auStackY_cc [128];
  undefined4 uVar2;
  undefined4 **ppuVar3;
  undefined4 *local_34;
  undefined4 local_30;
  undefined4 *local_2c;
  code *local_28;
  undefined4 local_24;
  undefined4 local_20;
  undefined4 local_1c;
  undefined4 local_18;
  undefined4 local_14;
  undefined1 *local_10;
  undefined1 *local_c;
  undefined4 local_8;
  
  local_c = auStackY_cc + 200;
  local_10 = auStackY_cc + 0x88;
  local_28 = FUN_100069c0;
  local_24 = param_5;
  local_20 = param_2;
  local_1c = param_6;
  local_18 = param_7;
  local_8 = 0;
  local_14 = 0x1000698c;
  local_2c = ExceptionList;
  ExceptionList = &local_2c;
  local_34 = param_1;
  local_30 = param_3;
  ppuVar3 = &local_34;
  uVar2 = *param_1;
  pDVar1 = FUN_1000b760();
  (*(code *)pDVar1[0x1a])(uVar2,ppuVar3);
  if (local_8 != 0) {
    *local_2c = *(undefined4 *)ExceptionList;
  }
  ExceptionList = local_2c;
  return 0;
}



/* FUN_100069c0 @ 100069c0 (124 bytes) */

undefined4 __cdecl FUN_100069c0(PEXCEPTION_RECORD param_1,PVOID param_2,_CONTEXT *param_3)

{
  undefined4 uVar1;
  
  if ((param_1->ExceptionFlags & 0x66) != 0) {
    *(undefined4 *)((int)param_2 + 0x24) = 1;
    return 1;
  }
  FUN_1000a9d0((EHExceptionRecord *)param_1,*(EHRegistrationNode **)((int)param_2 + 0xc),param_3,
               (void *)0x0,*(_s_FuncInfo **)((int)param_2 + 8),*(int *)((int)param_2 + 0x10),
               *(EHRegistrationNode **)((int)param_2 + 0x14),'\x01');
  if (*(int *)((int)param_2 + 0x24) == 0) {
    FUN_10006770(param_2,param_1);
  }
                    /* WARNING: Could not recover jumptable at 0x10006a34. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (**(code **)((int)param_2 + 0x18))();
  return uVar1;
}



/* FUN_10006a50 @ 10006a50 (130 bytes) */

int __cdecl FUN_10006a50(int param_1,int param_2,int param_3,uint *param_4,uint *param_5)

{
  int iVar1;
  int iVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  uint uVar6;
  
  iVar2 = *(int *)(param_1 + 0x10);
  uVar5 = *(uint *)(param_1 + 0xc);
  uVar3 = uVar5;
  uVar6 = uVar5;
  if (-1 < param_2) {
    do {
      if (uVar5 == 0xffffffff) {
        FUN_1000b9e0();
      }
      uVar5 = uVar5 - 1;
      iVar1 = iVar2 + uVar5 * 0x14;
      if ((*(int *)(iVar1 + 4) < param_3) && (param_3 <= *(int *)(iVar1 + 8))) {
LAB_10006a94:
        param_2 = param_2 + -1;
        uVar4 = uVar5;
        uVar6 = uVar3;
      }
      else {
        uVar4 = uVar3;
        if (uVar5 == 0xffffffff) goto LAB_10006a94;
      }
      uVar3 = uVar4;
    } while (-1 < param_2);
  }
  uVar5 = uVar5 + 1;
  *param_4 = uVar5;
  *param_5 = uVar6;
  if ((*(uint *)(param_1 + 0xc) < uVar6) || (uVar6 < uVar5)) {
    FUN_1000b9e0();
  }
  return iVar2 + uVar5 * 0x14;
}



/* __global_unwind2 @ 10006ae0 (32 bytes) */

/* Library Function - Single Match
    __global_unwind2
   
   Library: Visual Studio */

void __cdecl __global_unwind2(PVOID param_1)

{
  RtlUnwind(param_1,(PVOID)0x10006af8,(PEXCEPTION_RECORD)0x0,(PVOID)0x0);
  return;
}



/* __local_unwind2 @ 10006b22 (104 bytes) */

/* Library Function - Single Match
    __local_unwind2
   
   Libraries: Visual Studio 1998 Debug, Visual Studio 1998 Release, Visual Studio 2003 Debug, Visual
   Studio 2003 Release */

void __cdecl __local_unwind2(int param_1,int param_2)

{
  int iVar1;
  int iVar2;
  void *pvStack_1c;
  undefined1 *puStack_18;
  undefined4 local_14;
  int iStack_10;
  
  iStack_10 = param_1;
  puStack_18 = &LAB_10006b00;
  pvStack_1c = ExceptionList;
  ExceptionList = &pvStack_1c;
  while( true ) {
    iVar1 = *(int *)(param_1 + 8);
    iVar2 = *(int *)(param_1 + 0xc);
    if ((iVar2 == -1) || (iVar2 == param_2)) break;
    local_14 = *(undefined4 *)(iVar1 + iVar2 * 0xc);
    *(undefined4 *)(param_1 + 0xc) = local_14;
    if (*(int *)(iVar1 + 4 + iVar2 * 0xc) == 0) {
      FUN_10006bb6();
      (**(code **)(iVar1 + 8 + iVar2 * 0xc))();
    }
  }
  ExceptionList = pvStack_1c;
  return;
}



/* __abnormal_termination @ 10006b8a (35 bytes) */

/* Library Function - Single Match
    __abnormal_termination
   
   Library: Visual Studio */

int __cdecl __abnormal_termination(void)

{
  int iVar1;
  
  iVar1 = 0;
  if ((*(undefined1 **)((int)ExceptionList + 4) == &LAB_10006b00) &&
     (*(int *)((int)ExceptionList + 8) == *(int *)(*(int *)((int)ExceptionList + 0xc) + 0xc))) {
    iVar1 = 1;
  }
  return iVar1;
}



/* __NLG_Notify1 @ 10006bad (9 bytes) */

/* Library Function - Single Match
    __NLG_Notify1
   
   Libraries: Visual Studio 2017 Debug, Visual Studio 2017 Release, Visual Studio 2019 Debug, Visual
   Studio 2019 Release */

void __fastcall __NLG_Notify1(undefined4 param_1)

{
  undefined4 in_EAX;
  undefined4 unaff_EBP;
  
  DAT_10037f08 = param_1;
  DAT_10037f04 = in_EAX;
  DAT_10037f0c = unaff_EBP;
  return;
}



/* FUN_10006bb6 @ 10006bb6 (24 bytes) */

void FUN_10006bb6(void)

{
  undefined4 in_EAX;
  int unaff_EBP;
  
  DAT_10037f08 = *(undefined4 *)(unaff_EBP + 8);
  DAT_10037f04 = in_EAX;
  DAT_10037f0c = unaff_EBP;
  return;
}



/* __allmul @ 10006bd0 (52 bytes) */

/* Library Function - Single Match
    __allmul
   
   Library: Visual Studio */

longlong __allmul(uint param_1,int param_2,uint param_3,int param_4)

{
  if (param_4 == 0 && param_2 == 0) {
    return (ulonglong)param_1 * (ulonglong)param_3;
  }
  return CONCAT44((int)((ulonglong)param_1 * (ulonglong)param_3 >> 0x20) +
                  param_2 * param_3 + param_1 * param_4,
                  (int)((ulonglong)param_1 * (ulonglong)param_3));
}



/* __aulldiv @ 10006c10 (104 bytes) */

/* Library Function - Single Match
    __aulldiv
   
   Library: Visual Studio 2003 Debug */

undefined8 __aulldiv(uint param_1,uint param_2,uint param_3,uint param_4)

{
  ulonglong uVar1;
  longlong lVar2;
  uint uVar3;
  uint uVar4;
  int iVar5;
  uint uVar6;
  uint uVar7;
  uint uVar8;
  
  if (param_4 == 0) {
    uVar4 = param_2 / param_3;
    iVar5 = (int)(((ulonglong)param_2 % (ulonglong)param_3 << 0x20 | (ulonglong)param_1) /
                 (ulonglong)param_3);
  }
  else {
    uVar8 = param_1;
    uVar6 = param_4;
    uVar7 = param_2;
    uVar4 = param_3;
    do {
      uVar3 = uVar6 & 1;
      uVar6 = uVar6 >> 1;
      uVar4 = (uint)(CONCAT14(uVar3 != 0,uVar4) >> 1);
      uVar3 = uVar7 & 1;
      uVar7 = uVar7 >> 1;
      uVar8 = (uint)(CONCAT14(uVar3 != 0,uVar8) >> 1);
    } while (uVar6 != 0);
    uVar1 = CONCAT44(uVar7,uVar8) / (ulonglong)uVar4;
    iVar5 = (int)uVar1;
    lVar2 = (ulonglong)param_3 * (uVar1 & 0xffffffff);
    uVar4 = (uint)((ulonglong)lVar2 >> 0x20);
    uVar8 = uVar4 + iVar5 * param_4;
    if (((CARRY4(uVar4,iVar5 * param_4)) || (param_2 < uVar8)) ||
       ((param_2 <= uVar8 && (param_1 < (uint)lVar2)))) {
      iVar5 = iVar5 + -1;
    }
    uVar4 = 0;
  }
  return CONCAT44(uVar4,iVar5);
}



/* __allshl @ 10006c80 (31 bytes) */

/* Library Function - Single Match
    __allshl
   
   Library: Visual Studio */

longlong __fastcall __allshl(byte param_1,int param_2)

{
  uint in_EAX;
  
  if (0x3f < param_1) {
    return 0;
  }
  if (param_1 < 0x20) {
    return CONCAT44(param_2 << (param_1 & 0x1f) | in_EAX >> 0x20 - (param_1 & 0x1f),
                    in_EAX << (param_1 & 0x1f));
  }
  return (ulonglong)(in_EAX << (param_1 & 0x1f)) << 0x20;
}



/* __aullrem @ 10006ca0 (117 bytes) */

/* Library Function - Single Match
    __aullrem
   
   Library: Visual Studio 2003 Debug */

undefined8 __aullrem(uint param_1,uint param_2,uint param_3,uint param_4)

{
  ulonglong uVar1;
  longlong lVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  uint uVar6;
  int iVar7;
  int iVar8;
  uint uVar9;
  bool bVar10;
  
  if (param_4 == 0) {
    iVar7 = (int)(((ulonglong)param_2 % (ulonglong)param_3 << 0x20 | (ulonglong)param_1) %
                 (ulonglong)param_3);
    iVar8 = 0;
  }
  else {
    uVar5 = param_1;
    uVar6 = param_4;
    uVar9 = param_2;
    uVar4 = param_3;
    do {
      uVar3 = uVar6 & 1;
      uVar6 = uVar6 >> 1;
      uVar4 = (uint)(CONCAT14(uVar3 != 0,uVar4) >> 1);
      uVar3 = uVar9 & 1;
      uVar9 = uVar9 >> 1;
      uVar5 = (uint)(CONCAT14(uVar3 != 0,uVar5) >> 1);
    } while (uVar6 != 0);
    uVar1 = CONCAT44(uVar9,uVar5) / (ulonglong)uVar4;
    uVar4 = (int)uVar1 * param_4;
    lVar2 = (uVar1 & 0xffffffff) * (ulonglong)param_3;
    uVar6 = (uint)((ulonglong)lVar2 >> 0x20);
    uVar5 = (uint)lVar2;
    uVar9 = uVar6 + uVar4;
    if (((CARRY4(uVar6,uVar4)) || (param_2 < uVar9)) || ((param_2 <= uVar9 && (param_1 < uVar5)))) {
      bVar10 = uVar5 < param_3;
      uVar5 = uVar5 - param_3;
      uVar9 = (uVar9 - param_4) - (uint)bVar10;
    }
    iVar7 = -(uVar5 - param_1);
    iVar8 = -(uint)(uVar5 - param_1 != 0) - ((uVar9 - param_2) - (uint)(uVar5 < param_1));
  }
  return CONCAT44(iVar8,iVar7);
}



/* _strlen @ 10006d20 (123 bytes) */

/* Library Function - Single Match
    _strlen
   
   Libraries: Visual Studio 1998 Debug, Visual Studio 1998 Release */

size_t __cdecl _strlen(char *_Str)

{
  uint uVar1;
  uint *puVar2;
  uint *puVar3;
  
  puVar2 = (uint *)_Str;
  do {
    if (((uint)puVar2 & 3) == 0) goto LAB_10006d40;
    uVar1 = *puVar2;
    puVar2 = (uint *)((int)puVar2 + 1);
  } while ((char)uVar1 != '\0');
LAB_10006d73:
  return (size_t)((int)puVar2 + (-1 - (int)_Str));
LAB_10006d40:
  do {
    do {
      puVar3 = puVar2;
      puVar2 = puVar3 + 1;
    } while (((*puVar3 ^ 0xffffffff ^ *puVar3 + 0x7efefeff) & 0x81010100) == 0);
    uVar1 = *puVar3;
    if ((char)uVar1 == '\0') {
      return (int)puVar3 - (int)_Str;
    }
    if ((char)(uVar1 >> 8) == '\0') {
      return (size_t)((int)puVar3 + (1 - (int)_Str));
    }
    if ((uVar1 & 0xff0000) == 0) {
      return (size_t)((int)puVar3 + (2 - (int)_Str));
    }
  } while ((uVar1 & 0xff000000) != 0);
  goto LAB_10006d73;
}



/* FUN_10006da0 @ 10006da0 (664 bytes) */

undefined4 * __cdecl FUN_10006da0(undefined4 *param_1,undefined4 *param_2,uint param_3)

{
  uint uVar1;
  uint uVar2;
  undefined4 *puVar3;
  undefined4 *puVar4;
  
  if ((param_2 < param_1) && (param_1 < (undefined4 *)(param_3 + (int)param_2))) {
    puVar3 = (undefined4 *)((param_3 - 4) + (int)param_2);
    puVar4 = (undefined4 *)((param_3 - 4) + (int)param_1);
    if (((uint)puVar4 & 3) == 0) {
      uVar1 = param_3 >> 2;
      uVar2 = param_3 & 3;
      if (7 < uVar1) {
        for (; uVar1 != 0; uVar1 = uVar1 - 1) {
          *puVar4 = *puVar3;
          puVar3 = puVar3 + -1;
          puVar4 = puVar4 + -1;
        }
        switch(uVar2) {
        case 0:
          return param_1;
        case 2:
          goto switchD_10006f57_caseD_2;
        case 3:
          goto switchD_10006f57_caseD_3;
        }
        goto switchD_10006f57_caseD_1;
      }
    }
    else {
      switch(param_3) {
      case 0:
        goto switchD_10006f57_caseD_0;
      case 1:
        goto switchD_10006f57_caseD_1;
      case 2:
        goto switchD_10006f57_caseD_2;
      case 3:
        goto switchD_10006f57_caseD_3;
      default:
        uVar1 = param_3 - ((uint)puVar4 & 3);
        switch((uint)puVar4 & 3) {
        case 1:
          uVar2 = uVar1 & 3;
          *(undefined1 *)((int)puVar4 + 3) = *(undefined1 *)((int)puVar3 + 3);
          puVar3 = (undefined4 *)((int)puVar3 + -1);
          uVar1 = uVar1 >> 2;
          puVar4 = (undefined4 *)((int)puVar4 - 1);
          if (7 < uVar1) {
            for (; uVar1 != 0; uVar1 = uVar1 - 1) {
              *puVar4 = *puVar3;
              puVar3 = puVar3 + -1;
              puVar4 = puVar4 + -1;
            }
            switch(uVar2) {
            case 0:
              return param_1;
            case 2:
              goto switchD_10006f57_caseD_2;
            case 3:
              goto switchD_10006f57_caseD_3;
            }
            goto switchD_10006f57_caseD_1;
          }
          break;
        case 2:
          uVar2 = uVar1 & 3;
          *(undefined1 *)((int)puVar4 + 3) = *(undefined1 *)((int)puVar3 + 3);
          uVar1 = uVar1 >> 2;
          *(undefined1 *)((int)puVar4 + 2) = *(undefined1 *)((int)puVar3 + 2);
          puVar3 = (undefined4 *)((int)puVar3 + -2);
          puVar4 = (undefined4 *)((int)puVar4 - 2);
          if (7 < uVar1) {
            for (; uVar1 != 0; uVar1 = uVar1 - 1) {
              *puVar4 = *puVar3;
              puVar3 = puVar3 + -1;
              puVar4 = puVar4 + -1;
            }
            switch(uVar2) {
            case 0:
              return param_1;
            case 2:
              goto switchD_10006f57_caseD_2;
            case 3:
              goto switchD_10006f57_caseD_3;
            }
            goto switchD_10006f57_caseD_1;
          }
          break;
        case 3:
          uVar2 = uVar1 & 3;
          *(undefined1 *)((int)puVar4 + 3) = *(undefined1 *)((int)puVar3 + 3);
          *(undefined1 *)((int)puVar4 + 2) = *(undefined1 *)((int)puVar3 + 2);
          uVar1 = uVar1 >> 2;
          *(undefined1 *)((int)puVar4 + 1) = *(undefined1 *)((int)puVar3 + 1);
          puVar3 = (undefined4 *)((int)puVar3 + -3);
          puVar4 = (undefined4 *)((int)puVar4 - 3);
          if (7 < uVar1) {
            for (; uVar1 != 0; uVar1 = uVar1 - 1) {
              *puVar4 = *puVar3;
              puVar3 = puVar3 + -1;
              puVar4 = puVar4 + -1;
            }
            switch(uVar2) {
            case 0:
              return param_1;
            case 2:
              goto switchD_10006f57_caseD_2;
            case 3:
              goto switchD_10006f57_caseD_3;
            }
            goto switchD_10006f57_caseD_1;
          }
        }
      }
    }
    switch(uVar1) {
    case 7:
      puVar4[7 - uVar1] = puVar3[7 - uVar1];
    case 6:
      puVar4[6 - uVar1] = puVar3[6 - uVar1];
    case 5:
      puVar4[5 - uVar1] = puVar3[5 - uVar1];
    case 4:
      puVar4[4 - uVar1] = puVar3[4 - uVar1];
    case 3:
      puVar4[3 - uVar1] = puVar3[3 - uVar1];
    case 2:
      puVar4[2 - uVar1] = puVar3[2 - uVar1];
    case 1:
      puVar4[1 - uVar1] = puVar3[1 - uVar1];
      puVar3 = puVar3 + -uVar1;
      puVar4 = puVar4 + -uVar1;
    }
    switch(uVar2) {
    case 1:
switchD_10006f57_caseD_1:
      *(undefined1 *)((int)puVar4 + 3) = *(undefined1 *)((int)puVar3 + 3);
      return param_1;
    case 2:
switchD_10006f57_caseD_2:
      *(undefined1 *)((int)puVar4 + 3) = *(undefined1 *)((int)puVar3 + 3);
      *(undefined1 *)((int)puVar4 + 2) = *(undefined1 *)((int)puVar3 + 2);
      return param_1;
    case 3:
switchD_10006f57_caseD_3:
      *(undefined1 *)((int)puVar4 + 3) = *(undefined1 *)((int)puVar3 + 3);
      *(undefined1 *)((int)puVar4 + 2) = *(undefined1 *)((int)puVar3 + 2);
      *(undefined1 *)((int)puVar4 + 1) = *(undefined1 *)((int)puVar3 + 1);
      return param_1;
    }
switchD_10006f57_caseD_0:
    return param_1;
  }
  puVar3 = param_1;
  if (((uint)param_1 & 3) == 0) {
    uVar1 = param_3 >> 2;
    uVar2 = param_3 & 3;
    if (7 < uVar1) {
      for (; uVar1 != 0; uVar1 = uVar1 - 1) {
        *puVar3 = *param_2;
        param_2 = param_2 + 1;
        puVar3 = puVar3 + 1;
      }
      switch(uVar2) {
      case 0:
        return param_1;
      case 2:
        goto switchD_10006dd5_caseD_2;
      case 3:
        goto switchD_10006dd5_caseD_3;
      }
      goto switchD_10006dd5_caseD_1;
    }
  }
  else {
    switch(param_3) {
    case 0:
      goto switchD_10006dd5_caseD_0;
    case 1:
      goto switchD_10006dd5_caseD_1;
    case 2:
      goto switchD_10006dd5_caseD_2;
    case 3:
      goto switchD_10006dd5_caseD_3;
    default:
      uVar1 = (param_3 - 4) + ((uint)param_1 & 3);
      switch((uint)param_1 & 3) {
      case 1:
        uVar2 = uVar1 & 3;
        *(undefined1 *)param_1 = *(undefined1 *)param_2;
        *(undefined1 *)((int)param_1 + 1) = *(undefined1 *)((int)param_2 + 1);
        uVar1 = uVar1 >> 2;
        *(undefined1 *)((int)param_1 + 2) = *(undefined1 *)((int)param_2 + 2);
        param_2 = (undefined4 *)((int)param_2 + 3);
        puVar3 = (undefined4 *)((int)param_1 + 3);
        if (7 < uVar1) {
          for (; uVar1 != 0; uVar1 = uVar1 - 1) {
            *puVar3 = *param_2;
            param_2 = param_2 + 1;
            puVar3 = puVar3 + 1;
          }
          switch(uVar2) {
          case 0:
            return param_1;
          case 2:
            goto switchD_10006dd5_caseD_2;
          case 3:
            goto switchD_10006dd5_caseD_3;
          }
          goto switchD_10006dd5_caseD_1;
        }
        break;
      case 2:
        uVar2 = uVar1 & 3;
        *(undefined1 *)param_1 = *(undefined1 *)param_2;
        uVar1 = uVar1 >> 2;
        *(undefined1 *)((int)param_1 + 1) = *(undefined1 *)((int)param_2 + 1);
        param_2 = (undefined4 *)((int)param_2 + 2);
        puVar3 = (undefined4 *)((int)param_1 + 2);
        if (7 < uVar1) {
          for (; uVar1 != 0; uVar1 = uVar1 - 1) {
            *puVar3 = *param_2;
            param_2 = param_2 + 1;
            puVar3 = puVar3 + 1;
          }
          switch(uVar2) {
          case 0:
            return param_1;
          case 2:
            goto switchD_10006dd5_caseD_2;
          case 3:
            goto switchD_10006dd5_caseD_3;
          }
          goto switchD_10006dd5_caseD_1;
        }
        break;
      case 3:
        uVar2 = uVar1 & 3;
        *(undefined1 *)param_1 = *(undefined1 *)param_2;
        param_2 = (undefined4 *)((int)param_2 + 1);
        uVar1 = uVar1 >> 2;
        puVar3 = (undefined4 *)((int)param_1 + 1);
        if (7 < uVar1) {
          for (; uVar1 != 0; uVar1 = uVar1 - 1) {
            *puVar3 = *param_2;
            param_2 = param_2 + 1;
            puVar3 = puVar3 + 1;
          }
          switch(uVar2) {
          case 0:
            return param_1;
          case 2:
            goto switchD_10006dd5_caseD_2;
          case 3:
            goto switchD_10006dd5_caseD_3;
          }
          goto switchD_10006dd5_caseD_1;
        }
      }
    }
  }
  switch(uVar1) {
  case 7:
    puVar3[uVar1 - 7] = param_2[uVar1 - 7];
  case 6:
    puVar3[uVar1 - 6] = param_2[uVar1 - 6];
  case 5:
    puVar3[uVar1 - 5] = param_2[uVar1 - 5];
  case 4:
    puVar3[uVar1 - 4] = param_2[uVar1 - 4];
  case 3:
    puVar3[uVar1 - 3] = param_2[uVar1 - 3];
  case 2:
    puVar3[uVar1 - 2] = param_2[uVar1 - 2];
  case 1:
    puVar3[uVar1 - 1] = param_2[uVar1 - 1];
    param_2 = param_2 + uVar1;
    puVar3 = puVar3 + uVar1;
  }
  switch(uVar2) {
  case 1:
switchD_10006dd5_caseD_1:
    *(undefined1 *)puVar3 = *(undefined1 *)param_2;
    return param_1;
  case 2:
switchD_10006dd5_caseD_2:
    *(undefined1 *)puVar3 = *(undefined1 *)param_2;
    *(undefined1 *)((int)puVar3 + 1) = *(undefined1 *)((int)param_2 + 1);
    return param_1;
  case 3:
switchD_10006dd5_caseD_3:
    *(undefined1 *)puVar3 = *(undefined1 *)param_2;
    *(undefined1 *)((int)puVar3 + 1) = *(undefined1 *)((int)param_2 + 1);
    *(undefined1 *)((int)puVar3 + 2) = *(undefined1 *)((int)param_2 + 2);
    return param_1;
  }
switchD_10006dd5_caseD_0:
  return param_1;
}



/* _memset @ 100070e0 (88 bytes) */

/* Library Function - Single Match
    _memset
   
   Libraries: Visual Studio 1998 Debug, Visual Studio 1998 Release */

void * __cdecl _memset(void *_Dst,int _Val,size_t _Size)

{
  uint uVar1;
  uint uVar2;
  size_t sVar3;
  uint *puVar4;
  
  if (_Size == 0) {
    return _Dst;
  }
  uVar1 = _Val & 0xff;
  puVar4 = _Dst;
  if (3 < _Size) {
    uVar2 = -(int)_Dst & 3;
    sVar3 = _Size;
    if (uVar2 != 0) {
      sVar3 = _Size - uVar2;
      do {
        *(undefined1 *)puVar4 = (undefined1)_Val;
        puVar4 = (uint *)((int)puVar4 + 1);
        uVar2 = uVar2 - 1;
      } while (uVar2 != 0);
    }
    uVar1 = uVar1 * 0x1010101;
    _Size = sVar3 & 3;
    uVar2 = sVar3 >> 2;
    if (uVar2 != 0) {
      for (; uVar2 != 0; uVar2 = uVar2 - 1) {
        *puVar4 = uVar1;
        puVar4 = puVar4 + 1;
      }
      if (_Size == 0) {
        return _Dst;
      }
    }
  }
  do {
    *(char *)puVar4 = (char)uVar1;
    puVar4 = (uint *)((int)puVar4 + 1);
    _Size = _Size - 1;
  } while (_Size != 0);
  return _Dst;
}



/* FUN_10007140 @ 10007140 (664 bytes) */

undefined4 * __cdecl FUN_10007140(undefined4 *param_1,undefined4 *param_2,uint param_3)

{
  uint uVar1;
  uint uVar2;
  undefined4 *puVar3;
  undefined4 *puVar4;
  
  if ((param_2 < param_1) && (param_1 < (undefined4 *)(param_3 + (int)param_2))) {
    puVar3 = (undefined4 *)((param_3 - 4) + (int)param_2);
    puVar4 = (undefined4 *)((param_3 - 4) + (int)param_1);
    if (((uint)puVar4 & 3) == 0) {
      uVar1 = param_3 >> 2;
      uVar2 = param_3 & 3;
      if (7 < uVar1) {
        for (; uVar1 != 0; uVar1 = uVar1 - 1) {
          *puVar4 = *puVar3;
          puVar3 = puVar3 + -1;
          puVar4 = puVar4 + -1;
        }
        switch(uVar2) {
        case 0:
          return param_1;
        case 2:
          goto switchD_100072f7_caseD_2;
        case 3:
          goto switchD_100072f7_caseD_3;
        }
        goto switchD_100072f7_caseD_1;
      }
    }
    else {
      switch(param_3) {
      case 0:
        goto switchD_100072f7_caseD_0;
      case 1:
        goto switchD_100072f7_caseD_1;
      case 2:
        goto switchD_100072f7_caseD_2;
      case 3:
        goto switchD_100072f7_caseD_3;
      default:
        uVar1 = param_3 - ((uint)puVar4 & 3);
        switch((uint)puVar4 & 3) {
        case 1:
          uVar2 = uVar1 & 3;
          *(undefined1 *)((int)puVar4 + 3) = *(undefined1 *)((int)puVar3 + 3);
          puVar3 = (undefined4 *)((int)puVar3 + -1);
          uVar1 = uVar1 >> 2;
          puVar4 = (undefined4 *)((int)puVar4 - 1);
          if (7 < uVar1) {
            for (; uVar1 != 0; uVar1 = uVar1 - 1) {
              *puVar4 = *puVar3;
              puVar3 = puVar3 + -1;
              puVar4 = puVar4 + -1;
            }
            switch(uVar2) {
            case 0:
              return param_1;
            case 2:
              goto switchD_100072f7_caseD_2;
            case 3:
              goto switchD_100072f7_caseD_3;
            }
            goto switchD_100072f7_caseD_1;
          }
          break;
        case 2:
          uVar2 = uVar1 & 3;
          *(undefined1 *)((int)puVar4 + 3) = *(undefined1 *)((int)puVar3 + 3);
          uVar1 = uVar1 >> 2;
          *(undefined1 *)((int)puVar4 + 2) = *(undefined1 *)((int)puVar3 + 2);
          puVar3 = (undefined4 *)((int)puVar3 + -2);
          puVar4 = (undefined4 *)((int)puVar4 - 2);
          if (7 < uVar1) {
            for (; uVar1 != 0; uVar1 = uVar1 - 1) {
              *puVar4 = *puVar3;
              puVar3 = puVar3 + -1;
              puVar4 = puVar4 + -1;
            }
            switch(uVar2) {
            case 0:
              return param_1;
            case 2:
              goto switchD_100072f7_caseD_2;
            case 3:
              goto switchD_100072f7_caseD_3;
            }
            goto switchD_100072f7_caseD_1;
          }
          break;
        case 3:
          uVar2 = uVar1 & 3;
          *(undefined1 *)((int)puVar4 + 3) = *(undefined1 *)((int)puVar3 + 3);
          *(undefined1 *)((int)puVar4 + 2) = *(undefined1 *)((int)puVar3 + 2);
          uVar1 = uVar1 >> 2;
          *(undefined1 *)((int)puVar4 + 1) = *(undefined1 *)((int)puVar3 + 1);
          puVar3 = (undefined4 *)((int)puVar3 + -3);
          puVar4 = (undefined4 *)((int)puVar4 - 3);
          if (7 < uVar1) {
            for (; uVar1 != 0; uVar1 = uVar1 - 1) {
              *puVar4 = *puVar3;
              puVar3 = puVar3 + -1;
              puVar4 = puVar4 + -1;
            }
            switch(uVar2) {
            case 0:
              return param_1;
            case 2:
              goto switchD_100072f7_caseD_2;
            case 3:
              goto switchD_100072f7_caseD_3;
            }
            goto switchD_100072f7_caseD_1;
          }
        }
      }
    }
    switch(uVar1) {
    case 7:
      puVar4[7 - uVar1] = puVar3[7 - uVar1];
    case 6:
      puVar4[6 - uVar1] = puVar3[6 - uVar1];
    case 5:
      puVar4[5 - uVar1] = puVar3[5 - uVar1];
    case 4:
      puVar4[4 - uVar1] = puVar3[4 - uVar1];
    case 3:
      puVar4[3 - uVar1] = puVar3[3 - uVar1];
    case 2:
      puVar4[2 - uVar1] = puVar3[2 - uVar1];
    case 1:
      puVar4[1 - uVar1] = puVar3[1 - uVar1];
      puVar3 = puVar3 + -uVar1;
      puVar4 = puVar4 + -uVar1;
    }
    switch(uVar2) {
    case 1:
switchD_100072f7_caseD_1:
      *(undefined1 *)((int)puVar4 + 3) = *(undefined1 *)((int)puVar3 + 3);
      return param_1;
    case 2:
switchD_100072f7_caseD_2:
      *(undefined1 *)((int)puVar4 + 3) = *(undefined1 *)((int)puVar3 + 3);
      *(undefined1 *)((int)puVar4 + 2) = *(undefined1 *)((int)puVar3 + 2);
      return param_1;
    case 3:
switchD_100072f7_caseD_3:
      *(undefined1 *)((int)puVar4 + 3) = *(undefined1 *)((int)puVar3 + 3);
      *(undefined1 *)((int)puVar4 + 2) = *(undefined1 *)((int)puVar3 + 2);
      *(undefined1 *)((int)puVar4 + 1) = *(undefined1 *)((int)puVar3 + 1);
      return param_1;
    }
switchD_100072f7_caseD_0:
    return param_1;
  }
  puVar3 = param_1;
  if (((uint)param_1 & 3) == 0) {
    uVar1 = param_3 >> 2;
    uVar2 = param_3 & 3;
    if (7 < uVar1) {
      for (; uVar1 != 0; uVar1 = uVar1 - 1) {
        *puVar3 = *param_2;
        param_2 = param_2 + 1;
        puVar3 = puVar3 + 1;
      }
      switch(uVar2) {
      case 0:
        return param_1;
      case 2:
        goto switchD_10007175_caseD_2;
      case 3:
        goto switchD_10007175_caseD_3;
      }
      goto switchD_10007175_caseD_1;
    }
  }
  else {
    switch(param_3) {
    case 0:
      goto switchD_10007175_caseD_0;
    case 1:
      goto switchD_10007175_caseD_1;
    case 2:
      goto switchD_10007175_caseD_2;
    case 3:
      goto switchD_10007175_caseD_3;
    default:
      uVar1 = (param_3 - 4) + ((uint)param_1 & 3);
      switch((uint)param_1 & 3) {
      case 1:
        uVar2 = uVar1 & 3;
        *(undefined1 *)param_1 = *(undefined1 *)param_2;
        *(undefined1 *)((int)param_1 + 1) = *(undefined1 *)((int)param_2 + 1);
        uVar1 = uVar1 >> 2;
        *(undefined1 *)((int)param_1 + 2) = *(undefined1 *)((int)param_2 + 2);
        param_2 = (undefined4 *)((int)param_2 + 3);
        puVar3 = (undefined4 *)((int)param_1 + 3);
        if (7 < uVar1) {
          for (; uVar1 != 0; uVar1 = uVar1 - 1) {
            *puVar3 = *param_2;
            param_2 = param_2 + 1;
            puVar3 = puVar3 + 1;
          }
          switch(uVar2) {
          case 0:
            return param_1;
          case 2:
            goto switchD_10007175_caseD_2;
          case 3:
            goto switchD_10007175_caseD_3;
          }
          goto switchD_10007175_caseD_1;
        }
        break;
      case 2:
        uVar2 = uVar1 & 3;
        *(undefined1 *)param_1 = *(undefined1 *)param_2;
        uVar1 = uVar1 >> 2;
        *(undefined1 *)((int)param_1 + 1) = *(undefined1 *)((int)param_2 + 1);
        param_2 = (undefined4 *)((int)param_2 + 2);
        puVar3 = (undefined4 *)((int)param_1 + 2);
        if (7 < uVar1) {
          for (; uVar1 != 0; uVar1 = uVar1 - 1) {
            *puVar3 = *param_2;
            param_2 = param_2 + 1;
            puVar3 = puVar3 + 1;
          }
          switch(uVar2) {
          case 0:
            return param_1;
          case 2:
            goto switchD_10007175_caseD_2;
          case 3:
            goto switchD_10007175_caseD_3;
          }
          goto switchD_10007175_caseD_1;
        }
        break;
      case 3:
        uVar2 = uVar1 & 3;
        *(undefined1 *)param_1 = *(undefined1 *)param_2;
        param_2 = (undefined4 *)((int)param_2 + 1);
        uVar1 = uVar1 >> 2;
        puVar3 = (undefined4 *)((int)param_1 + 1);
        if (7 < uVar1) {
          for (; uVar1 != 0; uVar1 = uVar1 - 1) {
            *puVar3 = *param_2;
            param_2 = param_2 + 1;
            puVar3 = puVar3 + 1;
          }
          switch(uVar2) {
          case 0:
            return param_1;
          case 2:
            goto switchD_10007175_caseD_2;
          case 3:
            goto switchD_10007175_caseD_3;
          }
          goto switchD_10007175_caseD_1;
        }
      }
    }
  }
  switch(uVar1) {
  case 7:
    puVar3[uVar1 - 7] = param_2[uVar1 - 7];
  case 6:
    puVar3[uVar1 - 6] = param_2[uVar1 - 6];
  case 5:
    puVar3[uVar1 - 5] = param_2[uVar1 - 5];
  case 4:
    puVar3[uVar1 - 4] = param_2[uVar1 - 4];
  case 3:
    puVar3[uVar1 - 3] = param_2[uVar1 - 3];
  case 2:
    puVar3[uVar1 - 2] = param_2[uVar1 - 2];
  case 1:
    puVar3[uVar1 - 1] = param_2[uVar1 - 1];
    param_2 = param_2 + uVar1;
    puVar3 = puVar3 + uVar1;
  }
  switch(uVar2) {
  case 1:
switchD_10007175_caseD_1:
    *(undefined1 *)puVar3 = *(undefined1 *)param_2;
    return param_1;
  case 2:
switchD_10007175_caseD_2:
    *(undefined1 *)puVar3 = *(undefined1 *)param_2;
    *(undefined1 *)((int)puVar3 + 1) = *(undefined1 *)((int)param_2 + 1);
    return param_1;
  case 3:
switchD_10007175_caseD_3:
    *(undefined1 *)puVar3 = *(undefined1 *)param_2;
    *(undefined1 *)((int)puVar3 + 1) = *(undefined1 *)((int)param_2 + 1);
    *(undefined1 *)((int)puVar3 + 2) = *(undefined1 *)((int)param_2 + 2);
    return param_1;
  }
switchD_10007175_caseD_0:
  return param_1;
}



/* operator_new @ 10007480 (28 bytes) */

/* Library Function - Single Match
    void * __cdecl operator new(unsigned int)
   
   Library: Visual Studio 2003 Debug */

void * __cdecl operator_new(uint param_1)

{
  void *pvVar1;
  
  pvVar1 = __nh_malloc(param_1,1);
  return pvVar1;
}



/* FUN_100074a0 @ 100074a0 (179 bytes) */

int __cdecl FUN_100074a0(int param_1)

{
  void *pvVar1;
  int iVar2;
  void *this;
  void *this_00;
  void *this_01;
  void *unaff_retaddr;
  undefined4 uStack00000018;
  uint uVar3;
  
  FUN_1000bc20();
  pvVar1 = (void *)FUN_10008f30(this,(int)DAT_1003dad8,2);
  this_00 = (void *)((int)DAT_1003dad4 + (4 - (int)DAT_1003dad8));
  if (pvVar1 < this_00) {
    uVar3 = 0x68;
    iVar2 = FUN_10008f30(this_00,(int)DAT_1003dad8,2);
    pvVar1 = (void *)FID_conflict___realloc_dbg
                               (this_01,DAT_1003dad8,iVar2 + 0x10,uVar3,unaff_retaddr,param_1);
    if (pvVar1 == (void *)0x0) {
      uStack00000018 = 0x10007506;
      FUN_1000bc30();
      return 0;
    }
    DAT_1003dad4 = (int *)((int)pvVar1 + ((int)DAT_1003dad4 - (int)DAT_1003dad8 >> 2) * 4);
    DAT_1003dad8 = pvVar1;
  }
  *DAT_1003dad4 = param_1;
  DAT_1003dad4 = DAT_1003dad4 + 1;
  FUN_1000bc30();
  return param_1;
}



/* FUN_10007560 @ 10007560 (24 bytes) */

int __cdecl FUN_10007560(int param_1)

{
  int iVar1;
  
  iVar1 = FUN_100074a0(param_1);
  return (iVar1 != 0) - 1;
}



/* FUN_10007580 @ 10007580 (77 bytes) */

void __fastcall FUN_10007580(void *param_1)

{
  DAT_1003dad8 = (undefined4 *)__malloc_dbg(param_1,0x80,2,"onexit.c",0xb6);
  if (DAT_1003dad8 == (undefined4 *)0x0) {
    __amsg_exit(0x18);
  }
  *DAT_1003dad8 = 0;
  DAT_1003dad4 = DAT_1003dad8;
  return;
}



/* __itoa @ 100075d0 (66 bytes) */

/* Library Function - Single Match
    __itoa
   
   Library: Visual Studio 2003 Debug */

char * __cdecl __itoa(int _Value,char *_Dest,int _Radix)

{
  if ((_Radix == 10) && (_Value < 0)) {
    xtoa(_Value,_Dest,10,1);
  }
  else {
    xtoa(_Value,_Dest,_Radix,0);
  }
  return _Dest;
}



/* xtoa @ 10007620 (194 bytes) */

/* Library Function - Single Match
    _xtoa
   
   Library: Visual Studio 2003 Debug */

void __cdecl xtoa(uint param_1,char *param_2,uint param_3,int param_4)

{
  char cVar1;
  char *pcVar2;
  uint uVar3;
  char *local_c;
  char *local_8;
  
  local_8 = param_2;
  if (param_4 != 0) {
    *param_2 = '-';
    local_8 = param_2 + 1;
    param_1 = -param_1;
  }
  local_c = local_8;
  do {
    pcVar2 = local_8;
    uVar3 = param_1 % param_3;
    param_1 = param_1 / param_3;
    cVar1 = (char)uVar3;
    if (uVar3 < 10) {
      *local_8 = cVar1 + '0';
    }
    else {
      *local_8 = cVar1 + 'W';
    }
    local_8 = local_8 + 1;
  } while (param_1 != 0);
  *local_8 = '\0';
  local_8 = pcVar2;
  do {
    cVar1 = *local_8;
    *local_8 = *local_c;
    *local_c = cVar1;
    local_8 = local_8 + -1;
    local_c = local_c + 1;
  } while (local_c < local_8);
  return;
}



/* __ltoa @ 100076f0 (63 bytes) */

/* Library Function - Single Match
    __ltoa
   
   Library: Visual Studio 2003 Debug */

char * __cdecl __ltoa(long _Value,char *_Dest,int _Radix)

{
  int local_8;
  
  if ((_Radix == 10) && (_Value < 0)) {
    local_8 = 1;
  }
  else {
    local_8 = 0;
  }
  xtoa(_Value,_Dest,_Radix,local_8);
  return _Dest;
}



/* __ultoa @ 10007730 (30 bytes) */

/* Library Function - Single Match
    __ultoa
   
   Library: Visual Studio 2003 Debug */

char * __cdecl __ultoa(ulong _Value,char *_Dest,int _Radix)

{
  xtoa(_Value,_Dest,_Radix,0);
  return _Dest;
}



/* __i64toa @ 10007750 (72 bytes) */

/* Library Function - Single Match
    __i64toa
   
   Library: Visual Studio 2003 Debug */

char * __cdecl __i64toa(longlong _Val,char *_DstBuf,int _Radix)

{
  int local_8;
  
  if (((_Radix == 10) && (_Val < 0x100000000)) && (_Val < 0)) {
    local_8 = 1;
  }
  else {
    local_8 = 0;
  }
  x64toa(_Val,_DstBuf,_Radix,local_8);
  return _DstBuf;
}



/* x64toa @ 100077a0 (242 bytes) */

/* Library Function - Single Match
    _x64toa@20
   
   Library: Visual Studio 2003 Debug
   __stdcall x64toa,20 */

void x64toa(undefined8 param_1,char *param_2,uint param_3,int param_4)

{
  char cVar1;
  char *pcVar2;
  bool bVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  char *local_c;
  char *local_8;
  
  local_8 = param_2;
  if (param_4 != 0) {
    *param_2 = '-';
    local_8 = param_2 + 1;
    param_1 = CONCAT44(-(param_1._4_4_ + ((uint)param_1 != 0)),-(uint)param_1);
  }
  local_c = local_8;
  do {
    pcVar2 = local_8;
    uVar4 = __aullrem((uint)param_1,param_1._4_4_,param_3,0);
    uVar5 = __aulldiv((uint)param_1,param_1._4_4_,param_3,0);
    if ((uint)uVar4 < 10) {
      *local_8 = (char)uVar4 + '0';
    }
    else {
      *local_8 = (char)uVar4 + 'W';
    }
    local_8 = local_8 + 1;
    param_1._4_4_ = (uint)((ulonglong)uVar5 >> 0x20);
    bVar3 = param_1._4_4_ != 0;
    param_1 = uVar5;
  } while ((bVar3) || (param_1._0_4_ = (uint)uVar5, bVar3 = (uint)param_1 != 0, bVar3));
  *local_8 = '\0';
  local_8 = pcVar2;
  do {
    cVar1 = *local_8;
    *local_8 = *local_c;
    *local_c = cVar1;
    local_8 = local_8 + -1;
    local_c = local_c + 1;
  } while (local_c < local_8);
  return;
}



/* __ui64toa @ 100078a0 (31 bytes) */

/* Library Function - Single Match
    __ui64toa
   
   Library: Visual Studio 2003 Debug */

char * __cdecl __ui64toa(ulonglong _Val,char *_DstBuf,int _Radix)

{
  x64toa(_Val,_DstBuf,_Radix,0);
  return _DstBuf;
}



/* FUN_100078c0 @ 100078c0 (313 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined4 FUN_100078c0(undefined4 param_1,int param_2)

{
  int iVar1;
  uint uVar2;
  void *extraout_ECX;
  void *extraout_ECX_00;
  void *extraout_ECX_01;
  
  if (param_2 == 1) {
    DAT_1003bfa8 = GetVersion();
    iVar1 = FUN_1000cb50(1);
    if (iVar1 == 0) {
      return 0;
    }
    _DAT_1003bfb4 = DAT_1003bfa8 >> 8 & 0xff;
    DAT_1003bfb0 = DAT_1003bfa8 & 0xff;
    _DAT_1003bfac = DAT_1003bfb0 * 0x100 + _DAT_1003bfb4;
    DAT_1003bfa8 = DAT_1003bfa8 >> 0x10;
    iVar1 = FUN_1000b680();
    if (iVar1 == 0) {
      FUN_1000cbe0();
      return 0;
    }
    DAT_1003daf8 = GetCommandLineA();
    DAT_1003bf7c = FUN_1000c6a0();
    FUN_1000bc70(extraout_ECX);
    FUN_1000c190(extraout_ECX_00);
    FUN_1000c040(extraout_ECX_01);
    FUN_1000ba70();
    DAT_1003bf78 = DAT_1003bf78 + 1;
  }
  else if (param_2 == 0) {
    if (DAT_1003bf78 < 1) {
      return 0;
    }
    DAT_1003bf78 = DAT_1003bf78 + -1;
    if (DAT_1003bfe0 == 0) {
      FUN_1000baf0();
    }
    uVar2 = FUN_10009620(-1);
    if ((uVar2 & 0x20) != 0) {
      FUN_1000a0d0();
    }
    __ioterm();
    FUN_1000b710();
    FUN_1000cbe0();
  }
  else if (param_2 == 3) {
    FUN_1000b800((LPVOID)0x0);
  }
  return 1;
}



/* entry @ 10007a00 (243 bytes) */

int entry(undefined4 param_1,int param_2,undefined4 param_3)

{
  int iVar1;
  int local_8;
  
  local_8 = 1;
  if ((param_2 == 0) && (DAT_1003bf78 == 0)) {
    local_8 = 0;
  }
  else {
    if ((param_2 == 1) || (param_2 == 2)) {
      if (DAT_1003db08 != (code *)0x0) {
        local_8 = (*DAT_1003db08)(param_1,param_2,param_3);
      }
      if (local_8 != 0) {
        local_8 = FUN_100078c0(param_1,param_2);
      }
      if (local_8 == 0) {
        return 0;
      }
    }
    local_8 = thunk_FUN_10004d50();
    if ((param_2 == 1) && (local_8 == 0)) {
      FUN_100078c0(param_1,0);
    }
    if ((param_2 == 0) || (param_2 == 3)) {
      iVar1 = FUN_100078c0(param_1,param_2);
      if (iVar1 == 0) {
        local_8 = 0;
      }
      if ((local_8 != 0) && (DAT_1003db08 != (code *)0x0)) {
        local_8 = (*DAT_1003db08)(param_1,param_2,param_3);
      }
    }
  }
  return local_8;
}



/* __amsg_exit @ 10007b00 (58 bytes) */

/* Library Function - Single Match
    __amsg_exit
   
   Library: Visual Studio 2003 Debug */

void __cdecl __amsg_exit(int param_1)

{
  if ((DAT_1003bf84 == 1) || ((DAT_1003bf84 == 0 && (DAT_1003bf88 == 1)))) {
    __FF_MSGBANNER();
  }
  FUN_1000cd20(param_1);
  (*(code *)PTR___exit_10037f10)(0xff);
  return;
}



/* FUN_10007b40 @ 10007b40 (43 bytes) */

undefined4 * __fastcall FUN_10007b40(undefined4 *param_1)

{
  *param_1 = &PTR_FUN_10034194;
  param_1[1] = 0;
  param_1[2] = 0;
  return param_1;
}



/* FUN_10007b70 @ 10007b70 (46 bytes) */

exception * __thiscall FUN_10007b70(void *this,uint param_1)

{
  exception::~exception(this);
  if ((param_1 & 1) != 0) {
    FUN_10006680(this);
  }
  return this;
}



/* exception @ 10007ba0 (105 bytes) */

/* Library Function - Single Match
    public: __thiscall exception::exception(char const * const &)
   
   Library: Visual Studio 2003 Release */

exception * __thiscall exception::exception(exception *this,char **param_1)

{
  size_t sVar1;
  void *pvVar2;
  
  *(undefined ***)this = &PTR_FUN_10034194;
  sVar1 = _strlen(*param_1);
  pvVar2 = operator_new(sVar1 + 1);
  *(void **)(this + 4) = pvVar2;
  if (*(int *)(this + 4) != 0) {
    FUN_1000cf30(*(uint **)(this + 4),(uint *)*param_1);
  }
  *(undefined4 *)(this + 8) = 1;
  return this;
}



/* exception @ 10007c10 (132 bytes) */

/* Library Function - Single Match
    public: __thiscall exception::exception(class exception const &)
   
   Library: Visual Studio 2003 Release */

exception * __thiscall exception::exception(exception *this,exception *param_1)

{
  size_t sVar1;
  void *pvVar2;
  
  *(undefined ***)this = &PTR_FUN_10034194;
  *(undefined4 *)(this + 8) = *(undefined4 *)(param_1 + 8);
  if (*(int *)(this + 8) == 0) {
    *(undefined4 *)(this + 4) = *(undefined4 *)(param_1 + 4);
  }
  else {
    sVar1 = _strlen(*(char **)(param_1 + 4));
    pvVar2 = operator_new(sVar1 + 1);
    *(void **)(this + 4) = pvVar2;
    if (*(int *)(this + 4) != 0) {
      FUN_1000cf30(*(uint **)(this + 4),*(uint **)(param_1 + 4));
    }
  }
  return this;
}



/* operator= @ 10007ca0 (44 bytes) */

/* Library Function - Single Match
    public: class exception & __thiscall exception::operator=(class exception const &)
   
   Libraries: Visual Studio 2003 Release, Visual Studio 2005 Release, Visual Studio 2008 Release */

exception * __thiscall exception::operator=(exception *this,exception *param_1)

{
  if (this != param_1) {
    ~exception(this);
    exception(this,param_1);
  }
  return this;
}



/* ~exception @ 10007cd0 (52 bytes) */

/* Library Function - Single Match
    public: virtual __thiscall exception::~exception(void)
   
   Libraries: Visual Studio 2003 Release, Visual Studio 2005 Release, Visual Studio 2008 Release */

void __thiscall exception::~exception(exception *this)

{
  *(undefined ***)this = &PTR_FUN_10034194;
  if (*(int *)(this + 8) != 0) {
    FUN_10006680(*(void **)(this + 4));
  }
  return;
}



/* what @ 10007d10 (33 bytes) */

/* Library Function - Multiple Matches With Same Base Name
    public: virtual char const * __thiscall exception::what(void)const 
    public: virtual char const * __thiscall std::exception::what(void)const 
   
   Libraries: Visual Studio 2003, Visual Studio 2005, Visual Studio 2008 */

char * __fastcall what(int param_1)

{
  char *pcVar1;
  
  if (*(int *)(param_1 + 4) == 0) {
    pcVar1 = "Unknown exception";
  }
  else {
    pcVar1 = *(char **)(param_1 + 4);
  }
  return pcVar1;
}



/* FUN_10007d40 @ 10007d40 (64 bytes) */

void __fastcall FUN_10007d40(undefined4 *param_1)

{
  *param_1 = &type_info::vftable;
  FUN_1000d100(param_1,0x1b);
  if (param_1[1] != 0) {
    FUN_1000d1e0((undefined *)param_1[1]);
  }
  FUN_1000d1a0(0x1b);
  return;
}



/* FUN_10007d80 @ 10007d80 (46 bytes) */

undefined4 * __thiscall FUN_10007d80(void *this,uint param_1)

{
  FUN_10007d40(this);
  if ((param_1 & 1) != 0) {
    FUN_10006680(this);
  }
  return this;
}



/* operator== @ 10007db0 (40 bytes) */

/* Library Function - Single Match
    public: int __thiscall type_info::operator==(class type_info const &)const 
   
   Libraries: Visual Studio 2003 Debug, Visual Studio 2003 Release */

int __thiscall type_info::operator==(type_info *this,type_info *param_1)

{
  int iVar1;
  
  iVar1 = _strcmp((char *)(param_1 + 9),(char *)(this + 9));
  return (uint)(iVar1 == 0);
}



/* type_info::operator!= @ 10007de0 (41 bytes) */

/* Library Function - Multiple Matches With Same Base Name
    public: int __thiscall type_info::operator!=(class type_info const &)const 
    public: bool __thiscall type_info::operator!=(class type_info const &)const 
   
   Libraries: Visual Studio 2003, Visual Studio 2005, Visual Studio 2008, Visual Studio 2010 */

bool __thiscall type_info__operator__(void *this,int param_1)

{
  int iVar1;
  
  iVar1 = _strcmp((char *)(param_1 + 9),(char *)((int)this + 9));
  return iVar1 != 0;
}



/* before @ 10007e10 (44 bytes) */

/* Library Function - Single Match
    public: int __thiscall type_info::before(class type_info const &)const 
   
   Libraries: Visual Studio 2003, Visual Studio 2005, Visual Studio 2008, Visual Studio 2010 */

int __thiscall type_info::before(type_info *this,type_info *param_1)

{
  int iVar1;
  
  iVar1 = _strcmp((char *)(param_1 + 9),(char *)(this + 9));
  return (uint)(0 < iVar1);
}



/* FUN_10007e40 @ 10007e40 (17 bytes) */

int __fastcall FUN_10007e40(int param_1)

{
  return param_1 + 8;
}



/* FUN_10007e60 @ 10007e60 (25 bytes) */

undefined4 * __fastcall FUN_10007e60(undefined4 *param_1)

{
  *param_1 = &type_info::vftable;
  return param_1;
}



/* FUN_10007e80 @ 10007e80 (16 bytes) */

undefined4 __fastcall FUN_10007e80(undefined4 param_1)

{
  return param_1;
}



/* __CxxThrowException@8 @ 10007e90 (65 bytes) */

/* Library Function - Single Match
    __CxxThrowException@8
   
   Libraries: Visual Studio 2003 Debug, Visual Studio 2003 Release */

void __CxxThrowException_8(undefined4 param_1,undefined4 param_2)

{
  int iVar1;
  DWORD *pDVar2;
  DWORD *pDVar3;
  DWORD local_24 [4];
  DWORD local_14;
  ULONG_PTR local_10;
  undefined4 local_c;
  undefined4 local_8;
  
  pDVar2 = &DAT_100341b8;
  pDVar3 = local_24;
  for (iVar1 = 8; iVar1 != 0; iVar1 = iVar1 + -1) {
    *pDVar3 = *pDVar2;
    pDVar2 = pDVar2 + 1;
    pDVar3 = pDVar3 + 1;
  }
  local_c = param_1;
  local_8 = param_2;
  RaiseException(local_24[0],local_24[1],local_14,&local_10);
  return;
}



/* _malloc @ 10007ee0 (38 bytes) */

/* Library Function - Single Match
    _malloc
   
   Library: Visual Studio */

void * __cdecl _malloc(size_t _Size)

{
  void *pvVar1;
  
  pvVar1 = (void *)FUN_10007f60((void *)_Size,_Size,DAT_1003c15c,1,0,0);
  return pvVar1;
}



/* __malloc_dbg @ 10007f10 (44 bytes) */

/* Library Function - Single Match
    __malloc_dbg
   
   Library: Visual Studio */

undefined4 __thiscall
__malloc_dbg(void *this,void *param_1,uint param_2,int param_3,undefined4 param_4)

{
  undefined4 uVar1;
  
  uVar1 = FUN_10007f60(param_1,(uint)param_1,DAT_1003c15c,param_2,param_3,param_4);
  return uVar1;
}



/* __nh_malloc @ 10007f40 (27 bytes) */

/* Library Function - Single Match
    __nh_malloc
   
   Library: Visual Studio 2003 Debug */

void * __cdecl __nh_malloc(size_t _Size,int _NhFlag)

{
  void *pvVar1;
  
  pvVar1 = (void *)FUN_10007f60((void *)_Size,_Size,_NhFlag,1,0,0);
  return pvVar1;
}



/* FUN_10007f60 @ 10007f60 (93 bytes) */

void __thiscall
FUN_10007f60(void *this,uint param_1,undefined4 param_2,uint param_3,int param_4,undefined4 param_5)

{
  void *pvStack_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_10034200;
  puStack_10 = &LAB_1000d4d8;
  pvStack_14 = ExceptionList;
  ExceptionList = &pvStack_14;
  FUN_1000d100(this,9);
  local_8 = 0;
  FUN_10008020(param_1,param_3,param_4,param_5);
  local_8 = 0xffffffff;
  FUN_10007fbd();
  FUN_10007fc8();
  return;
}



/* FUN_10007fbd @ 10007fbd (11 bytes) */

void FUN_10007fbd(void)

{
  FUN_1000d1a0(9);
  return;
}



/* FUN_10007fc8 @ 10007fc8 (56 bytes) */

undefined4 FUN_10007fc8(void)

{
  undefined4 *puVar1;
  int iVar2;
  undefined4 uVar3;
  void *this;
  int unaff_EBP;
  
  if ((*(int *)(unaff_EBP + -0x1c) == 0) && (*(int *)(unaff_EBP + 0xc) != 0)) {
    iVar2 = __callnewh(*(size_t *)(unaff_EBP + 8));
    if (iVar2 != 0) {
      FUN_1000d100(this,9);
      *(undefined4 *)(unaff_EBP + -4) = 0;
      puVar1 = FUN_10008020(*(uint *)(unaff_EBP + 8),*(uint *)(unaff_EBP + 0x10),
                            *(int *)(unaff_EBP + 0x14),*(undefined4 *)(unaff_EBP + 0x18));
      *(undefined4 **)(unaff_EBP + -0x1c) = puVar1;
      *(undefined4 *)(unaff_EBP + -4) = 0xffffffff;
      FUN_10007fbd();
      uVar3 = FUN_10007fc8();
      return uVar3;
    }
    uVar3 = 0;
  }
  else {
    uVar3 = *(undefined4 *)(unaff_EBP + -0x1c);
  }
  ExceptionList = *(void **)(unaff_EBP + -0x10);
  return uVar3;
}



/* FUN_10008000 @ 10008000 (23 bytes) */

void __cdecl FUN_10008000(uint param_1)

{
  FUN_10008020(param_1,1,0,0);
  return;
}



/* FUN_10008020 @ 10008020 (787 bytes) */

undefined4 * __cdecl FUN_10008020(uint param_1,uint param_2,int param_3,undefined4 param_4)

{
  code *pcVar1;
  bool bVar2;
  int iVar3;
  undefined4 *puVar4;
  int iVar5;
  undefined4 unaff_EDI;
  
  bVar2 = false;
  if ((((DAT_10037f34 & 4) != 0) && (iVar3 = FUN_10009270(), iVar3 == 0)) &&
     (iVar3 = FUN_1000a330(2,0x100342c4,0x14c,(char *)0x0,(byte *)"_CrtCheckMemory()",unaff_EDI),
     iVar3 == 1)) {
    pcVar1 = (code *)swi(3);
    puVar4 = (undefined4 *)(*pcVar1)();
    return puVar4;
  }
  iVar3 = DAT_10037f38;
  if (DAT_10037f38 == DAT_10037f3c) {
    pcVar1 = (code *)swi(3);
    puVar4 = (undefined4 *)(*pcVar1)();
    return puVar4;
  }
  iVar5 = (*(code *)PTR_FUN_10038110)(1,0,param_1,param_2,DAT_10037f38,param_3,param_4);
  if (iVar5 == 0) {
    if (param_3 == 0) {
      iVar3 = FUN_1000a330(0,0,0,(char *)0x0,&DAT_10034264,"Client hook allocation failure.\n");
      if (iVar3 == 1) {
        pcVar1 = (code *)swi(3);
        puVar4 = (undefined4 *)(*pcVar1)();
        return puVar4;
      }
    }
    else {
      iVar3 = FUN_1000a330(0,0,0,(char *)0x0,
                           (byte *)"Client hook allocation failure at file %hs line %d.\n",param_3);
      if (iVar3 == 1) {
        pcVar1 = (code *)swi(3);
        puVar4 = (undefined4 *)(*pcVar1)();
        return puVar4;
      }
    }
    puVar4 = (undefined4 *)0x0;
  }
  else {
    if (((param_2 & 0xffff) != 2) && ((DAT_10037f34 & 1) == 0)) {
      bVar2 = true;
    }
    if ((param_1 < 0xffffffe1) && (param_1 + 0x24 < 0xffffffe1)) {
      if (((((param_2 & 0xffff) != 4) && (param_2 != 1)) && ((param_2 & 0xffff) != 2)) &&
         ((param_2 != 3 &&
          (iVar5 = FUN_1000a330(1,0,0,(char *)0x0,&DAT_10034264,
                                "Error: memory allocation: bad memory block type.\n"), iVar5 == 1)))
         ) {
        pcVar1 = (code *)swi(3);
        puVar4 = (undefined4 *)(*pcVar1)();
        return puVar4;
      }
      puVar4 = (undefined4 *)__heap_alloc_base((void *)(param_1 + 0x24),param_1 + 0x24);
      if (puVar4 == (undefined4 *)0x0) {
        puVar4 = (undefined4 *)0x0;
      }
      else {
        DAT_10037f38 = DAT_10037f38 + 1;
        if (bVar2) {
          *puVar4 = 0;
          puVar4[1] = 0;
          puVar4[2] = 0;
          puVar4[3] = 0xfedcbabc;
          puVar4[4] = param_1;
          puVar4[5] = 3;
          puVar4[6] = 0;
        }
        else {
          DAT_1003bf90 = DAT_1003bf90 + param_1;
          DAT_1003bf98 = DAT_1003bf98 + param_1;
          if (DAT_1003bf9c < DAT_1003bf98) {
            DAT_1003bf9c = DAT_1003bf98;
          }
          if (DAT_1003bf94 == (undefined4 *)0x0) {
            DAT_1003bf8c = puVar4;
          }
          else {
            DAT_1003bf94[1] = puVar4;
          }
          *puVar4 = DAT_1003bf94;
          puVar4[1] = 0;
          puVar4[2] = param_3;
          puVar4[3] = param_4;
          puVar4[4] = param_1;
          puVar4[5] = param_2;
          puVar4[6] = iVar3;
          DAT_1003bf94 = puVar4;
        }
        _memset(puVar4 + 7,(uint)DAT_10037f40,4);
        _memset((void *)((int)puVar4 + param_1 + 0x20),(uint)DAT_10037f40,4);
        _memset(puVar4 + 8,(uint)DAT_10037f42,param_1);
        puVar4 = puVar4 + 8;
      }
    }
    else {
      iVar3 = FUN_1000a330(1,0,0,(char *)0x0,(byte *)"Invalid allocation size: %u bytes.\n",param_1)
      ;
      if (iVar3 == 1) {
        pcVar1 = (code *)swi(3);
        puVar4 = (undefined4 *)(*pcVar1)();
        return puVar4;
      }
      puVar4 = (undefined4 *)0x0;
    }
  }
  return puVar4;
}



/* _calloc @ 10008340 (36 bytes) */

/* Library Function - Single Match
    _calloc
   
   Library: Visual Studio 2003 Debug */

void * __cdecl _calloc(size_t _Count,size_t _Size)

{
  undefined1 *puVar1;
  
  puVar1 = __calloc_dbg(_Count,_Size,1,0,0);
  return puVar1;
}



/* __calloc_dbg @ 10008370 (96 bytes) */

/* Library Function - Single Match
    __calloc_dbg
   
   Library: Visual Studio 2003 Debug */

undefined1 * __cdecl
__calloc_dbg(int param_1,int param_2,undefined4 param_3,undefined4 param_4,undefined4 param_5)

{
  void *this;
  undefined1 *puVar1;
  undefined1 *local_10;
  
  this = (void *)(param_2 * param_1);
  puVar1 = (undefined1 *)__malloc_dbg(this,this,param_3,param_4,param_5);
  if (puVar1 != (undefined1 *)0x0) {
    for (local_10 = puVar1; local_10 < puVar1 + (int)this; local_10 = local_10 + 1) {
      *local_10 = 0;
    }
  }
  return puVar1;
}



/* FID_conflict:__expand @ 100083d0 (36 bytes) */

/* Library Function - Multiple Matches With Different Base Names
    __expand
    _realloc
   
   Library: Visual Studio 2003 Debug */

void * __cdecl FID_conflict___expand(void *_Memory,size_t _NewSize)

{
  void *pvVar1;
  
  pvVar1 = (void *)FID_conflict___realloc_dbg(_Memory,_Memory,_NewSize,1,(void *)0x0,0);
  return pvVar1;
}



/* FID_conflict:__realloc_dbg @ 10008400 (99 bytes) */

/* Library Function - Multiple Matches With Different Base Names
    __expand_dbg
    __realloc_dbg
   
   Library: Visual Studio 2003 Debug */

void __thiscall
FID_conflict___realloc_dbg
          (void *this,void *param_1,uint param_2,uint param_3,void *param_4,int param_5)

{
  void *pvStack_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_100342e8;
  puStack_10 = &LAB_1000d4d8;
  pvStack_14 = ExceptionList;
  ExceptionList = &pvStack_14;
  FUN_1000d100(this,9);
  local_8 = 0;
  FUN_10008490(param_1,param_2,param_3,param_4,param_5,1);
  local_8 = 0xffffffff;
  FUN_10008463();
  FUN_1000846e();
  return;
}



/* FUN_10008463 @ 10008463 (11 bytes) */

void FUN_10008463(void)

{
  FUN_1000d1a0(9);
  return;
}



/* FUN_1000846e @ 1000846e (20 bytes) */

undefined4 FUN_1000846e(void)

{
  int unaff_EBP;
  
  ExceptionList = *(void **)(unaff_EBP + -0x10);
  return *(undefined4 *)(unaff_EBP + -0x1c);
}



/* FUN_10008490 @ 10008490 (1297 bytes) */

int * __cdecl
FUN_10008490(void *param_1,uint param_2,uint param_3,void *param_4,int param_5,int param_6)

{
  code *pcVar1;
  int *piVar2;
  int iVar3;
  int *piVar4;
  int iVar5;
  BOOL BVar6;
  void *this;
  void *extraout_ECX;
  undefined4 unaff_EBX;
  undefined4 unaff_EDI;
  bool bVar7;
  int *local_10;
  
  if (param_1 == (void *)0x0) {
    piVar2 = (int *)__malloc_dbg(param_4,param_2,param_3,param_4,param_5);
  }
  else if ((param_6 == 0) || (param_2 != 0)) {
    if (((DAT_10037f34 & 4) != 0) &&
       ((iVar3 = FUN_10009270(), iVar3 == 0 &&
        (iVar3 = FUN_1000a330(2,0x100342c4,0x246,(char *)0x0,(byte *)"_CrtCheckMemory()",unaff_EDI),
        iVar3 == 1)))) {
      pcVar1 = (code *)swi(3);
      piVar4 = (int *)(*pcVar1)();
      return piVar4;
    }
    iVar3 = DAT_10037f38;
    if (DAT_10037f38 == DAT_10037f3c) {
      pcVar1 = (code *)swi(3);
      piVar4 = (int *)(*pcVar1)();
      return piVar4;
    }
    iVar5 = (*(code *)PTR_FUN_10038110)(2,param_1,param_2,param_3,DAT_10037f38,param_4,param_5);
    if (iVar5 == 0) {
      if (param_4 == (void *)0x0) {
        iVar3 = FUN_1000a330(0,0,0,(char *)0x0,&DAT_10034264,"Client hook re-allocation failure.\n")
        ;
        if (iVar3 == 1) {
          pcVar1 = (code *)swi(3);
          piVar4 = (int *)(*pcVar1)();
          return piVar4;
        }
      }
      else {
        iVar3 = FUN_1000a330(0,0,0,(char *)0x0,
                             (byte *)"Client hook re-allocation failure at file %hs line %d.\n",
                             param_4);
        if (iVar3 == 1) {
          pcVar1 = (code *)swi(3);
          piVar4 = (int *)(*pcVar1)();
          return piVar4;
        }
      }
      piVar2 = (int *)0x0;
    }
    else if (param_2 < 0xffffffdc) {
      if ((((param_3 != 1) && ((param_3 & 0xffff) != 4)) && ((param_3 & 0xffff) != 2)) &&
         (iVar5 = FUN_1000a330(1,0,0,(char *)0x0,&DAT_10034264,
                               "Error: memory allocation: bad memory block type.\n"), iVar5 == 1)) {
        pcVar1 = (code *)swi(3);
        piVar4 = (int *)(*pcVar1)();
        return piVar4;
      }
      BVar6 = FUN_10009750((int)param_1);
      if ((BVar6 == 0) &&
         (iVar5 = FUN_1000a330(2,0x100342c4,0x26e,(char *)0x0,
                               (byte *)"_CrtIsValidHeapPointer(pUserData)",unaff_EDI), iVar5 == 1))
      {
        pcVar1 = (code *)swi(3);
        piVar4 = (int *)(*pcVar1)();
        return piVar4;
      }
      piVar4 = (int *)((int)param_1 + -0x20);
      bVar7 = *(int *)((int)param_1 + -0xc) == 3;
      if (bVar7) {
        if (((*(int *)((int)param_1 + -0x14) != -0x1234544) || (*(int *)((int)param_1 + -8) != 0))
           && (iVar5 = FUN_1000a330(2,0x100342c4,0x278,(char *)0x0,
                                    (byte *)
                                    "pOldBlock->nLine == IGNORE_LINE && pOldBlock->lRequest == IGNORE_REQ"
                                    ,unaff_EDI), iVar5 == 1)) {
          pcVar1 = (code *)swi(3);
          piVar4 = (int *)(*pcVar1)();
          return piVar4;
        }
        this = (void *)0x0;
      }
      else {
        if (((*(uint *)((int)param_1 + -0xc) & 0xffff) == 2) && ((param_3 & 0xffff) == 1)) {
          param_3 = 2;
        }
        this = (void *)(param_3 & 0xffff);
        if ((void *)(*(uint *)((int)param_1 + -0xc) & 0xffff) != this) {
          iVar5 = FUN_1000a330(2,0x100342c4,0x27f,(char *)0x0,
                               (byte *)"_BLOCK_TYPE(pOldBlock->nBlockUse)==_BLOCK_TYPE(nBlockUse)",
                               unaff_EDI);
          this = extraout_ECX;
          if (iVar5 == 1) {
            pcVar1 = (code *)swi(3);
            piVar4 = (int *)(*pcVar1)();
            return piVar4;
          }
        }
      }
      if (param_6 == 0) {
        local_10 = (int *)FUN_1000d790(this,(undefined *)piVar4,param_2 + 0x24);
        if (local_10 == (int *)0x0) {
          return (int *)0x0;
        }
      }
      else {
        local_10 = (int *)FUN_1000d9a0(piVar4,piVar4,(void *)(param_2 + 0x24));
        if (local_10 == (int *)0x0) {
          return (int *)0x0;
        }
      }
      DAT_10037f38 = DAT_10037f38 + 1;
      if (!bVar7) {
        DAT_1003bf90 = (DAT_1003bf90 - local_10[4]) + param_2;
        DAT_1003bf98 = (DAT_1003bf98 - local_10[4]) + param_2;
        if (DAT_1003bf9c < DAT_1003bf98) {
          DAT_1003bf9c = DAT_1003bf98;
        }
      }
      piVar2 = local_10 + 8;
      if ((uint)local_10[4] < param_2) {
        _memset((void *)((int)piVar2 + local_10[4]),(uint)DAT_10037f42,param_2 - local_10[4]);
      }
      _memset((void *)((int)piVar2 + param_2),(uint)DAT_10037f40,4);
      if (!bVar7) {
        local_10[2] = (int)param_4;
        local_10[3] = param_5;
        local_10[6] = iVar3;
      }
      local_10[4] = param_2;
      if (((param_6 == 0) && (local_10 != piVar4)) &&
         (iVar3 = FUN_1000a330(2,0x100342c4,0x2b5,(char *)0x0,
                               (byte *)"fRealloc || (!fRealloc && pNewBlock == pOldBlock)",unaff_EBX
                              ), iVar3 == 1)) {
        pcVar1 = (code *)swi(3);
        piVar4 = (int *)(*pcVar1)();
        return piVar4;
      }
      if ((local_10 != piVar4) && (!bVar7)) {
        if (*local_10 == 0) {
          if ((DAT_1003bf8c != piVar4) &&
             (iVar3 = FUN_1000a330(2,0x100342c4,0x2c4,(char *)0x0,(byte *)"_pLastBlock == pOldBlock"
                                   ,unaff_EBX), iVar3 == 1)) {
            pcVar1 = (code *)swi(3);
            piVar4 = (int *)(*pcVar1)();
            return piVar4;
          }
          DAT_1003bf8c = (int *)local_10[1];
        }
        else {
          *(int *)(*local_10 + 4) = local_10[1];
        }
        if (local_10[1] == 0) {
          if ((DAT_1003bf94 != piVar4) &&
             (iVar3 = FUN_1000a330(2,0x100342c4,0x2cf,(char *)0x0,
                                   (byte *)"_pFirstBlock == pOldBlock",unaff_EBX), iVar3 == 1)) {
            pcVar1 = (code *)swi(3);
            piVar4 = (int *)(*pcVar1)();
            return piVar4;
          }
          DAT_1003bf94 = (int *)*local_10;
        }
        else {
          *(int *)local_10[1] = *local_10;
        }
        if (DAT_1003bf94 == (int *)0x0) {
          DAT_1003bf8c = local_10;
        }
        else {
          DAT_1003bf94[1] = (int)local_10;
        }
        *local_10 = (int)DAT_1003bf94;
        local_10[1] = 0;
        DAT_1003bf94 = local_10;
      }
    }
    else {
      iVar3 = FUN_1000a330(1,0,0,(char *)0x0,(byte *)"Allocation too large or negative: %u bytes.\n"
                           ,param_2);
      if (iVar3 == 1) {
        pcVar1 = (code *)swi(3);
        piVar4 = (int *)(*pcVar1)();
        return piVar4;
      }
      piVar2 = (int *)0x0;
    }
  }
  else {
    __free_dbg(param_1,param_3);
    piVar2 = (int *)0x0;
  }
  return piVar2;
}



/* FID_conflict:__expand @ 100089b0 (36 bytes) */

/* Library Function - Multiple Matches With Different Base Names
    __expand
    _realloc
   
   Library: Visual Studio 2003 Debug */

void * __cdecl FID_conflict___expand(void *_Memory,size_t _NewSize)

{
  void *pvVar1;
  
  pvVar1 = (void *)FID_conflict___realloc_dbg(_Memory,_Memory,_NewSize,1,(void *)0x0,0);
  return pvVar1;
}



/* FID_conflict:__realloc_dbg @ 100089e0 (99 bytes) */

/* Library Function - Multiple Matches With Different Base Names
    __expand_dbg
    __realloc_dbg
   
   Library: Visual Studio 2003 Debug */

void __thiscall
FID_conflict___realloc_dbg
          (void *this,void *param_1,uint param_2,uint param_3,void *param_4,int param_5)

{
  void *pvStack_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_10034498;
  puStack_10 = &LAB_1000d4d8;
  pvStack_14 = ExceptionList;
  ExceptionList = &pvStack_14;
  FUN_1000d100(this,9);
  local_8 = 0;
  FUN_10008490(param_1,param_2,param_3,param_4,param_5,0);
  local_8 = 0xffffffff;
  FUN_10008a43();
  FUN_10008a4e();
  return;
}



/* FUN_10008a43 @ 10008a43 (11 bytes) */

void FUN_10008a43(void)

{
  FUN_1000d1a0(9);
  return;
}



/* FUN_10008a4e @ 10008a4e (20 bytes) */

undefined4 FUN_10008a4e(void)

{
  int unaff_EBP;
  
  ExceptionList = *(void **)(unaff_EBP + -0x10);
  return *(undefined4 *)(unaff_EBP + -0x1c);
}



/* FUN_10008a70 @ 10008a70 (19 bytes) */

void __cdecl FUN_10008a70(void *param_1)

{
  __free_dbg(param_1,1);
  return;
}



/* FUN_10008a90 @ 10008a90 (19 bytes) */

void __cdecl FUN_10008a90(void *param_1)

{
  FUN_10008b20(param_1,1);
  return;
}



/* __free_dbg @ 10008ab0 (82 bytes) */

/* Library Function - Single Match
    __free_dbg
   
   Library: Visual Studio 2003 Debug */

void __free_dbg(void *param_1,int param_2)

{
  void *in_ECX;
  void *pvStack_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_100344a8;
  puStack_10 = &LAB_1000d4d8;
  pvStack_14 = ExceptionList;
  ExceptionList = &pvStack_14;
  FUN_1000d100(in_ECX,9);
  local_8 = 0;
  FUN_10008b20(param_1,param_2);
  local_8 = 0xffffffff;
  FUN_10008b02();
  FUN_10008b0d();
  return;
}



/* FUN_10008b02 @ 10008b02 (11 bytes) */

void FUN_10008b02(void)

{
  FUN_1000d1a0(9);
  return;
}



/* FUN_10008b0d @ 10008b0d (17 bytes) */

void FUN_10008b0d(void)

{
  int unaff_EBP;
  
  ExceptionList = *(void **)(unaff_EBP + -0x10);
  return;
}



/* FUN_10008b20 @ 10008b20 (1004 bytes) */

void __cdecl FUN_10008b20(void *param_1,int param_2)

{
  code *pcVar1;
  int iVar2;
  BOOL BVar3;
  int *_Dst;
  undefined4 unaff_EDI;
  
  if ((((DAT_10037f34 & 4) != 0) && (iVar2 = FUN_10009270(), iVar2 == 0)) &&
     (iVar2 = FUN_1000a330(2,0x100342c4,0x402,(char *)0x0,(byte *)"_CrtCheckMemory()",unaff_EDI),
     iVar2 == 1)) {
    pcVar1 = (code *)swi(3);
    (*pcVar1)();
    return;
  }
  if (param_1 != (void *)0x0) {
    iVar2 = (*(code *)PTR_FUN_10038110)(3,param_1,0,param_2,0,0,0);
    if (iVar2 == 0) {
      iVar2 = FUN_1000a330(0,0,0,(char *)0x0,&DAT_10034264,"Client hook free failure.\n");
      if (iVar2 == 1) {
        pcVar1 = (code *)swi(3);
        (*pcVar1)();
        return;
      }
    }
    else {
      BVar3 = FUN_10009750((int)param_1);
      if ((BVar3 == 0) &&
         (iVar2 = FUN_1000a330(2,0x100342c4,0x414,(char *)0x0,
                               (byte *)"_CrtIsValidHeapPointer(pUserData)",unaff_EDI), iVar2 == 1))
      {
        pcVar1 = (code *)swi(3);
        (*pcVar1)();
        return;
      }
      _Dst = (int *)((int)param_1 + -0x20);
      if ((((*(uint *)((int)param_1 + -0xc) & 0xffff) != 4) && (*(int *)((int)param_1 + -0xc) != 1))
         && (((*(uint *)((int)param_1 + -0xc) & 0xffff) != 2 &&
             ((*(int *)((int)param_1 + -0xc) != 3 &&
              (iVar2 = FUN_1000a330(2,0x100342c4,0x41a,(char *)0x0,
                                    (byte *)"_BLOCK_TYPE_IS_VALID(pHead->nBlockUse)",unaff_EDI),
              iVar2 == 1)))))) {
        pcVar1 = (code *)swi(3);
        (*pcVar1)();
        return;
      }
      if ((DAT_10037f34 & 4) == 0) {
        iVar2 = FUN_100091e0((char *)((int)param_1 + -4),DAT_10037f40,4);
        if ((iVar2 == 0) &&
           (iVar2 = FUN_1000a330(1,0,0,(char *)0x0,
                                 (byte *)"DAMAGE: before %hs block (#%d) at 0x%08X.\n",
                                 (&PTR_DAT_10037f44)[*(uint *)((int)param_1 + -0xc) & 0xffff]),
           iVar2 == 1)) {
          pcVar1 = (code *)swi(3);
          (*pcVar1)();
          return;
        }
        iVar2 = FUN_100091e0((char *)((int)param_1 + *(int *)((int)param_1 + -0x10)),DAT_10037f40,4)
        ;
        if ((iVar2 == 0) &&
           (iVar2 = FUN_1000a330(1,0,0,(char *)0x0,
                                 (byte *)"DAMAGE: after %hs block (#%d) at 0x%08X.\n",
                                 (&PTR_DAT_10037f44)[*(uint *)((int)param_1 + -0xc) & 0xffff]),
           iVar2 == 1)) {
          pcVar1 = (code *)swi(3);
          (*pcVar1)();
          return;
        }
      }
      if (*(int *)((int)param_1 + -0xc) == 3) {
        if (((*(int *)((int)param_1 + -0x14) != -0x1234544) || (*(int *)((int)param_1 + -8) != 0))
           && (iVar2 = FUN_1000a330(2,0x100342c4,0x42f,(char *)0x0,
                                    (byte *)
                                    "pHead->nLine == IGNORE_LINE && pHead->lRequest == IGNORE_REQ",
                                    unaff_EDI), iVar2 == 1)) {
          pcVar1 = (code *)swi(3);
          (*pcVar1)();
          return;
        }
        _memset(_Dst,(uint)DAT_10037f41,*(int *)((int)param_1 + -0x10) + 0x24);
        FUN_1000d1e0((undefined *)_Dst);
      }
      else {
        if ((*(int *)((int)param_1 + -0xc) == 2) && (param_2 == 1)) {
          param_2 = 2;
        }
        if ((*(int *)((int)param_1 + -0xc) != param_2) &&
           (iVar2 = FUN_1000a330(2,0x100342c4,0x43c,(char *)0x0,
                                 (byte *)"pHead->nBlockUse == nBlockUse",unaff_EDI), iVar2 == 1)) {
          pcVar1 = (code *)swi(3);
          (*pcVar1)();
          return;
        }
        DAT_1003bf98 = DAT_1003bf98 - *(int *)((int)param_1 + -0x10);
        if ((DAT_10037f34 & 2) == 0) {
          if (*_Dst == 0) {
            if ((DAT_1003bf8c != _Dst) &&
               (iVar2 = FUN_1000a330(2,0x100342c4,1099,(char *)0x0,(byte *)"_pLastBlock == pHead",
                                     unaff_EDI), iVar2 == 1)) {
              pcVar1 = (code *)swi(3);
              (*pcVar1)();
              return;
            }
            DAT_1003bf8c = *(int **)((int)param_1 + -0x1c);
          }
          else {
            *(undefined4 *)(*_Dst + 4) = *(undefined4 *)((int)param_1 + -0x1c);
          }
          if (*(int *)((int)param_1 + -0x1c) == 0) {
            if ((DAT_1003bf94 != _Dst) &&
               (iVar2 = FUN_1000a330(2,0x100342c4,0x455,(char *)0x0,(byte *)"_pFirstBlock == pHead",
                                     unaff_EDI), iVar2 == 1)) {
              pcVar1 = (code *)swi(3);
              (*pcVar1)();
              return;
            }
            DAT_1003bf94 = (int *)*_Dst;
          }
          else {
            **(int **)((int)param_1 + -0x1c) = *_Dst;
          }
          _memset(_Dst,(uint)DAT_10037f41,*(int *)((int)param_1 + -0x10) + 0x24);
          FUN_1000d1e0((undefined *)_Dst);
        }
        else {
          *(undefined4 *)((int)param_1 + -0xc) = 0;
          _memset(param_1,(uint)DAT_10037f41,*(size_t *)((int)param_1 + -0x10));
        }
      }
    }
  }
  return;
}



/* FUN_10008f10 @ 10008f10 (19 bytes) */

void __thiscall FUN_10008f10(void *this,int param_1)

{
  FUN_10008f30(this,param_1,1);
  return;
}



/* FUN_10008f30 @ 10008f30 (369 bytes) */

void __thiscall FUN_10008f30(void *this,int param_1,int param_2)

{
  code *pcVar1;
  int iVar2;
  BOOL BVar3;
  undefined4 unaff_EDI;
  void *pvStack_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_100345e0;
  puStack_10 = &LAB_1000d4d8;
  pvStack_14 = ExceptionList;
  ExceptionList = &pvStack_14;
  if ((DAT_10037f34 & 4) != 0) {
    ExceptionList = &pvStack_14;
    iVar2 = FUN_10009270();
    if ((iVar2 == 0) &&
       (iVar2 = FUN_1000a330(2,0x100342c4,0x49d,(char *)0x0,(byte *)"_CrtCheckMemory()",unaff_EDI),
       iVar2 == 1)) {
      pcVar1 = (code *)swi(3);
      (*pcVar1)();
      return;
    }
    this = (void *)0x0;
  }
  FUN_1000d100(this,9);
  local_8 = 0;
  BVar3 = FUN_10009750(param_1);
  if ((BVar3 == 0) &&
     (iVar2 = FUN_1000a330(2,0x100342c4,0x4a9,(char *)0x0,
                           (byte *)"_CrtIsValidHeapPointer(pUserData)",unaff_EDI), iVar2 == 1)) {
    pcVar1 = (code *)swi(3);
    (*pcVar1)();
    return;
  }
  if (((((*(uint *)(param_1 + -0xc) & 0xffff) != 4) && (*(int *)(param_1 + -0xc) != 1)) &&
      ((*(uint *)(param_1 + -0xc) & 0xffff) != 2)) &&
     ((*(int *)(param_1 + -0xc) != 3 &&
      (iVar2 = FUN_1000a330(2,0x100342c4,0x4af,(char *)0x0,
                            (byte *)"_BLOCK_TYPE_IS_VALID(pHead->nBlockUse)",unaff_EDI), iVar2 == 1)
      ))) {
    pcVar1 = (code *)swi(3);
    (*pcVar1)();
    return;
  }
  if ((*(int *)(param_1 + -0xc) == 2) && (param_2 == 1)) {
    param_2 = 2;
  }
  if (((*(int *)(param_1 + -0xc) == 3) || (*(int *)(param_1 + -0xc) == param_2)) ||
     (iVar2 = FUN_1000a330(2,0x100342c4,0x4b6,(char *)0x0,(byte *)"pHead->nBlockUse == nBlockUse",
                           unaff_EDI), iVar2 != 1)) {
    local_8 = 0xffffffff;
    FUN_100090a1();
    FUN_100090ac();
    return;
  }
  pcVar1 = (code *)swi(3);
  (*pcVar1)();
  return;
}



/* FUN_100090a1 @ 100090a1 (11 bytes) */

void FUN_100090a1(void)

{
  FUN_1000d1a0(9);
  return;
}



/* FUN_100090ac @ 100090ac (20 bytes) */

undefined4 FUN_100090ac(void)

{
  int unaff_EBP;
  
  ExceptionList = *(void **)(unaff_EBP + -0x10);
  return *(undefined4 *)(unaff_EBP + -0x1c);
}



/* FUN_100090c0 @ 100090c0 (28 bytes) */

undefined4 __cdecl FUN_100090c0(undefined4 param_1)

{
  undefined4 uVar1;
  
  uVar1 = DAT_10037f3c;
  DAT_10037f3c = param_1;
  return uVar1;
}



/* FUN_100090e0 @ 100090e0 (189 bytes) */

void __thiscall FUN_100090e0(void *this,int param_1,undefined4 param_2)

{
  code *pcVar1;
  BOOL BVar2;
  int iVar3;
  undefined4 unaff_EDI;
  void *pvStack_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_100345f0;
  puStack_10 = &LAB_1000d4d8;
  pvStack_14 = ExceptionList;
  ExceptionList = &pvStack_14;
  FUN_1000d100(this,9);
  local_8 = 0;
  BVar2 = FUN_10009750(param_1);
  if (BVar2 != 0) {
    if (((((*(uint *)(param_1 + -0xc) & 0xffff) != 4) && (*(int *)(param_1 + -0xc) != 1)) &&
        ((*(uint *)(param_1 + -0xc) & 0xffff) != 2)) &&
       ((*(int *)(param_1 + -0xc) != 3 &&
        (iVar3 = FUN_1000a330(2,0x100342c4,0x4ff,(char *)0x0,
                              (byte *)"_BLOCK_TYPE_IS_VALID(pHead->nBlockUse)",unaff_EDI),
        iVar3 == 1)))) {
      pcVar1 = (code *)swi(3);
      (*pcVar1)();
      return;
    }
    *(undefined4 *)(param_1 + -0xc) = param_2;
  }
  local_8 = 0xffffffff;
  FUN_1000919d();
  FUN_100091a8();
  return;
}



/* FUN_1000919d @ 1000919d (11 bytes) */

void FUN_1000919d(void)

{
  FUN_1000d1a0(9);
  return;
}



/* FUN_100091a8 @ 100091a8 (17 bytes) */

void FUN_100091a8(void)

{
  int unaff_EBP;
  
  ExceptionList = *(void **)(unaff_EBP + -0x10);
  return;
}



/* FUN_100091c0 @ 100091c0 (28 bytes) */

undefined * __cdecl FUN_100091c0(undefined *param_1)

{
  undefined *puVar1;
  
  puVar1 = PTR_FUN_10038110;
  PTR_FUN_10038110 = param_1;
  return puVar1;
}



/* FUN_100091e0 @ 100091e0 (136 bytes) */

undefined4 __cdecl FUN_100091e0(char *param_1,char param_2,int param_3)

{
  code *pcVar1;
  char *pcVar2;
  undefined4 uVar3;
  int iVar4;
  undefined4 local_8;
  
  local_8 = 1;
  pcVar2 = param_1;
  while( true ) {
    do {
      param_1 = pcVar2;
      iVar4 = param_3 + -1;
      if (param_3 == 0) {
        return local_8;
      }
      pcVar2 = param_1 + 1;
      param_3 = iVar4;
    } while (*param_1 == param_2);
    iVar4 = FUN_1000a330(0,0,0,(char *)0x0,
                         (byte *)"memory check error at 0x%08X = 0x%02X, should be 0x%02X.\n",
                         param_1);
    if (iVar4 == 1) break;
    local_8 = 0;
  }
  pcVar1 = (code *)swi(3);
  uVar3 = (*pcVar1)();
  return uVar3;
}



/* FUN_10009270 @ 10009270 (885 bytes) */

undefined4 FUN_10009270(void)

{
  code *pcVar1;
  bool bVar2;
  int iVar3;
  undefined4 uVar4;
  void *in_ECX;
  char *local_30;
  undefined4 *local_24;
  void *pvStack_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_10034778;
  puStack_10 = &LAB_1000d4d8;
  pvStack_14 = ExceptionList;
  if ((DAT_10037f34 & 1) == 0) {
    return 1;
  }
  ExceptionList = &pvStack_14;
  FUN_1000d100(in_ECX,9);
  local_8 = 0;
  iVar3 = __heapchk();
  if ((iVar3 == -1) || (iVar3 == -2)) {
    for (local_24 = DAT_1003bf94; local_24 != (undefined4 *)0x0; local_24 = (undefined4 *)*local_24)
    {
      bVar2 = true;
      if (((((local_24[5] & 0xffff) == 4) || (local_24[5] == 1)) || ((local_24[5] & 0xffff) == 2))
         || (local_24[5] == 3)) {
        local_30 = (&PTR_DAT_10037f44)[local_24[5] & 0xffff];
      }
      else {
        local_30 = "DAMAGED";
      }
      iVar3 = FUN_100091e0((char *)(local_24 + 7),DAT_10037f40,4);
      if (iVar3 == 0) {
        iVar3 = FUN_1000a330(0,0,0,(char *)0x0,(byte *)"DAMAGE: before %hs block (#%d) at 0x%08X.\n"
                             ,local_30);
        if (iVar3 == 1) {
          pcVar1 = (code *)swi(3);
          uVar4 = (*pcVar1)();
          return uVar4;
        }
        bVar2 = false;
      }
      iVar3 = FUN_100091e0((char *)((int)local_24 + local_24[4] + 0x20),DAT_10037f40,4);
      if (iVar3 == 0) {
        iVar3 = FUN_1000a330(0,0,0,(char *)0x0,(byte *)"DAMAGE: after %hs block (#%d) at 0x%08X.\n",
                             local_30);
        if (iVar3 == 1) {
          pcVar1 = (code *)swi(3);
          uVar4 = (*pcVar1)();
          return uVar4;
        }
        bVar2 = false;
      }
      if ((local_24[5] == 0) &&
         (iVar3 = FUN_100091e0((char *)(local_24 + 8),DAT_10037f41,local_24[4]), iVar3 == 0)) {
        iVar3 = FUN_1000a330(0,0,0,(char *)0x0,(byte *)"DAMAGE: on top of Free block at 0x%08X.\n",
                             local_24 + 8);
        if (iVar3 == 1) {
          pcVar1 = (code *)swi(3);
          uVar4 = (*pcVar1)();
          return uVar4;
        }
        bVar2 = false;
      }
      if (!bVar2) {
        if ((local_24[2] != 0) &&
           (iVar3 = FUN_1000a330(0,0,0,(char *)0x0,(byte *)"%hs allocated at file %hs(%d).\n",
                                 local_30), iVar3 == 1)) {
          pcVar1 = (code *)swi(3);
          uVar4 = (*pcVar1)();
          return uVar4;
        }
        iVar3 = FUN_1000a330(0,0,0,(char *)0x0,(byte *)"%hs located at 0x%08X is %u bytes long.\n",
                             local_30);
        if (iVar3 == 1) {
          pcVar1 = (code *)swi(3);
          uVar4 = (*pcVar1)();
          return uVar4;
        }
      }
    }
  }
  else {
    switch(iVar3) {
    case -6:
      iVar3 = FUN_1000a330(0,0,0,(char *)0x0,&DAT_10034264,"_heapchk fails with _HEAPBADPTR.\n");
      if (iVar3 == 1) {
        pcVar1 = (code *)swi(3);
        uVar4 = (*pcVar1)();
        return uVar4;
      }
      break;
    case -5:
      iVar3 = FUN_1000a330(0,0,0,(char *)0x0,&DAT_10034264,"_heapchk fails with _HEAPBADEND.\n");
      if (iVar3 == 1) {
        pcVar1 = (code *)swi(3);
        uVar4 = (*pcVar1)();
        return uVar4;
      }
      break;
    case -4:
      iVar3 = FUN_1000a330(0,0,0,(char *)0x0,&DAT_10034264,"_heapchk fails with _HEAPBADNODE.\n");
      if (iVar3 == 1) {
        pcVar1 = (code *)swi(3);
        uVar4 = (*pcVar1)();
        return uVar4;
      }
      break;
    case -3:
      iVar3 = FUN_1000a330(0,0,0,(char *)0x0,&DAT_10034264,"_heapchk fails with _HEAPBADBEGIN.\n");
      if (iVar3 == 1) {
        pcVar1 = (code *)swi(3);
        uVar4 = (*pcVar1)();
        return uVar4;
      }
      break;
    default:
      iVar3 = FUN_1000a330(0,0,0,(char *)0x0,&DAT_10034264,
                           "_heapchk fails with unknown return value!\n");
      if (iVar3 == 1) {
        pcVar1 = (code *)swi(3);
        uVar4 = (*pcVar1)();
        return uVar4;
      }
    }
  }
  local_8 = 0xffffffff;
  FUN_100095e5();
  uVar4 = FUN_100095f0();
  return uVar4;
}



/* FUN_100095e5 @ 100095e5 (11 bytes) */

void FUN_100095e5(void)

{
  FUN_1000d1a0(9);
  return;
}



/* FUN_100095f0 @ 100095f0 (20 bytes) */

undefined4 FUN_100095f0(void)

{
  int unaff_EBP;
  
  ExceptionList = *(void **)(unaff_EBP + -0x10);
  return *(undefined4 *)(unaff_EBP + -0x1c);
}



/* FUN_10009620 @ 10009620 (34 bytes) */

int __cdecl FUN_10009620(int param_1)

{
  int iVar1;
  
  iVar1 = DAT_10037f34;
  if (param_1 != -1) {
    DAT_10037f34 = param_1;
  }
  return iVar1;
}



/* FUN_10009650 @ 10009650 (141 bytes) */

void __thiscall FUN_10009650(void *this,undefined *param_1,undefined4 param_2)

{
  undefined4 *local_20;
  void *pvStack_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_10034788;
  puStack_10 = &LAB_1000d4d8;
  pvStack_14 = ExceptionList;
  if ((DAT_10037f34 & 1) == 0) {
    ExceptionList = &pvStack_14;
    FUN_100096e8();
    return;
  }
  ExceptionList = &pvStack_14;
  FUN_1000d100(this,9);
  local_8 = 0;
  for (local_20 = DAT_1003bf94; local_20 != (undefined4 *)0x0; local_20 = (undefined4 *)*local_20) {
    if ((local_20[5] & 0xffff) == 4) {
      (*(code *)param_1)(local_20 + 8,param_2);
    }
  }
  local_8 = 0xffffffff;
  FUN_100096dd();
  FUN_100096e8();
  return;
}



/* FUN_100096dd @ 100096dd (11 bytes) */

void FUN_100096dd(void)

{
  FUN_1000d1a0(9);
  return;
}



/* FUN_100096e8 @ 100096e8 (17 bytes) */

void FUN_100096e8(void)

{
  int unaff_EBP;
  
  ExceptionList = *(void **)(unaff_EBP + -0x10);
  return;
}



/* __CrtIsValidPointer @ 10009700 (75 bytes) */

/* Library Function - Single Match
    __CrtIsValidPointer
   
   Library: Visual Studio 2003 Debug */

undefined4 __cdecl __CrtIsValidPointer(void *param_1,UINT_PTR param_2,int param_3)

{
  BOOL BVar1;
  
  if (((param_1 == (void *)0x0) || (BVar1 = IsBadReadPtr(param_1,param_2), BVar1 != 0)) ||
     ((param_3 != 0 && (BVar1 = IsBadWritePtr(param_1,param_2), BVar1 != 0)))) {
    return 0;
  }
  return 1;
}



/* FUN_10009750 @ 10009750 (292 bytes) */

BOOL __cdecl FUN_10009750(int param_1)

{
  BOOL BVar1;
  int iVar2;
  undefined4 local_14;
  char *local_10;
  uint local_c;
  uint local_8;
  
  if (param_1 == 0) {
    BVar1 = 0;
  }
  else {
    iVar2 = __CrtIsValidPointer((void *)(param_1 + -0x20),0x20,1);
    if (iVar2 == 0) {
      BVar1 = 0;
    }
    else if (DAT_1003d968 == 3) {
      local_8 = FUN_1000e110(param_1 + -0x20);
      if (local_8 == 0) {
        if ((DAT_1003bfa8 & 0x8000) == 0) {
          BVar1 = HeapValidate(DAT_1003d958,0,(LPCVOID)(param_1 + -0x20));
        }
        else {
          BVar1 = 1;
        }
      }
      else {
        BVar1 = FUN_1000e170(local_8,param_1 + -0x20);
      }
    }
    else if (DAT_1003d968 == 2) {
      local_10 = (char *)FUN_10010130((undefined *)(param_1 + -0x20),&local_14,&local_c);
      if (local_10 == (char *)0x0) {
        if ((DAT_1003bfa8 & 0x8000) == 0) {
          BVar1 = HeapValidate(DAT_1003d958,0,(LPCVOID)(param_1 + -0x20));
        }
        else {
          BVar1 = 1;
        }
      }
      else if (*local_10 == '\0') {
        BVar1 = 0;
      }
      else {
        BVar1 = 1;
      }
    }
    else {
      BVar1 = HeapValidate(DAT_1003d958,0,(LPCVOID)(param_1 + -0x20));
    }
  }
  return BVar1;
}



/* __CrtIsMemoryBlock @ 10009880 (262 bytes) */

/* Library Function - Single Match
    __CrtIsMemoryBlock
   
   Library: Visual Studio 2003 Debug */

undefined4
__CrtIsMemoryBlock(void *param_1,UINT_PTR param_2,undefined4 *param_3,undefined4 *param_4,
                  undefined4 *param_5)

{
  BOOL BVar1;
  int iVar2;
  undefined4 uVar3;
  void *this;
  void *pvStack_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_10034798;
  puStack_10 = &LAB_1000d4d8;
  pvStack_14 = ExceptionList;
  ExceptionList = &pvStack_14;
  BVar1 = FUN_10009750((int)param_1);
  if (BVar1 == 0) {
    ExceptionList = pvStack_14;
    return 0;
  }
  FUN_1000d100(this,9);
  local_8 = 0;
  if ((((((*(uint *)((int)param_1 + -0xc) & 0xffff) == 4) || (*(int *)((int)param_1 + -0xc) == 1))
       || ((*(uint *)((int)param_1 + -0xc) & 0xffff) == 2)) || (*(int *)((int)param_1 + -0xc) == 3))
     && (((iVar2 = __CrtIsValidPointer(param_1,param_2,1), iVar2 != 0 &&
          (*(UINT_PTR *)((int)param_1 + -0x10) == param_2)) &&
         (*(int *)((int)param_1 + -8) <= DAT_10037f38)))) {
    if (param_3 != (undefined4 *)0x0) {
      *param_3 = *(undefined4 *)((int)param_1 + -8);
    }
    if (param_4 != (undefined4 *)0x0) {
      *param_4 = *(undefined4 *)((int)param_1 + -0x18);
    }
    if (param_5 != (undefined4 *)0x0) {
      *param_5 = *(undefined4 *)((int)param_1 + -0x14);
    }
  }
  local_8 = 0xffffffff;
  FUN_10009986();
  uVar3 = FUN_10009991();
  return uVar3;
}



/* FUN_10009986 @ 10009986 (11 bytes) */

void FUN_10009986(void)

{
  FUN_1000d1a0(9);
  return;
}



/* FUN_10009991 @ 10009991 (20 bytes) */

undefined4 FUN_10009991(void)

{
  int unaff_EBP;
  
  ExceptionList = *(void **)(unaff_EBP + -0x10);
  return *(undefined4 *)(unaff_EBP + -0x20);
}



/* FUN_100099b0 @ 100099b0 (28 bytes) */

undefined4 __cdecl FUN_100099b0(undefined4 param_1)

{
  undefined4 uVar1;
  
  uVar1 = DAT_1003daec;
  DAT_1003daec = param_1;
  return uVar1;
}



/* FUN_100099d0 @ 100099d0 (392 bytes) */

void FUN_100099d0(undefined4 *param_1)

{
  code *pcVar1;
  int iVar2;
  void *in_ECX;
  undefined4 *local_24;
  int local_20;
  void *pvStack_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_100347f0;
  puStack_10 = &LAB_1000d4d8;
  pvStack_14 = ExceptionList;
  if (param_1 != (undefined4 *)0x0) {
    ExceptionList = &pvStack_14;
    FUN_1000d100(in_ECX,9);
    local_8 = 0;
    *param_1 = DAT_1003bf94;
    for (local_20 = 0; local_20 < 5; local_20 = local_20 + 1) {
      param_1[local_20 + 6] = 0;
      param_1[local_20 + 1] = 0;
    }
    local_24 = DAT_1003bf94;
    do {
      if (local_24 == (undefined4 *)0x0) {
        param_1[0xb] = DAT_1003bf9c;
        param_1[0xc] = DAT_1003bf90;
        local_8 = 0xffffffff;
        FUN_10009b58();
        FUN_10009b63();
        return;
      }
      if ((local_24[5] & 0xffff) < 5) {
        param_1[(local_24[5] & 0xffff) + 1] = param_1[(local_24[5] & 0xffff) + 1] + 1;
        param_1[(local_24[5] & 0xffff) + 6] = param_1[(local_24[5] & 0xffff) + 6] + local_24[4];
      }
      else {
        iVar2 = FUN_1000a330(0,0,0,(char *)0x0,(byte *)"Bad memory block found at 0x%08X.\n",
                             local_24);
        if (iVar2 == 1) {
          pcVar1 = (code *)swi(3);
          (*pcVar1)();
          return;
        }
      }
      local_24 = (undefined4 *)*local_24;
    } while( true );
  }
  ExceptionList = &pvStack_14;
  iVar2 = FUN_1000a330(0,0,0,(char *)0x0,&DAT_10034264,"_CrtMemCheckPoint: NULL state pointer.\n");
  if (iVar2 == 1) {
    pcVar1 = (code *)swi(3);
    (*pcVar1)();
    return;
  }
  FUN_10009b63();
  return;
}



/* FUN_10009b58 @ 10009b58 (11 bytes) */

void FUN_10009b58(void)

{
  FUN_1000d1a0(9);
  return;
}



/* FUN_10009b63 @ 10009b63 (17 bytes) */

void FUN_10009b63(void)

{
  int unaff_EBP;
  
  ExceptionList = *(void **)(unaff_EBP + -0x10);
  return;
}



/* FUN_10009b80 @ 10009b80 (291 bytes) */

undefined4 __cdecl FUN_10009b80(undefined4 *param_1,int param_2,int param_3)

{
  code *pcVar1;
  int iVar2;
  undefined4 uVar3;
  undefined4 local_c;
  int local_8;
  
  local_c = 0;
  if (((param_1 == (undefined4 *)0x0) || (param_2 == 0)) || (param_3 == 0)) {
    iVar2 = FUN_1000a330(0,0,0,(char *)0x0,&DAT_10034264,"_CrtMemDifference: NULL state pointer.\n")
    ;
    if (iVar2 == 1) {
      pcVar1 = (code *)swi(3);
      uVar3 = (*pcVar1)();
      return uVar3;
    }
  }
  else {
    for (local_8 = 0; local_8 < 5; local_8 = local_8 + 1) {
      param_1[local_8 + 6] =
           *(int *)(param_3 + 0x18 + local_8 * 4) - *(int *)(param_2 + 0x18 + local_8 * 4);
      param_1[local_8 + 1] =
           *(int *)(param_3 + 4 + local_8 * 4) - *(int *)(param_2 + 4 + local_8 * 4);
      if (((param_1[local_8 + 6] != 0) || (param_1[local_8 + 1] != 0)) &&
         ((local_8 != 0 && ((local_8 != 2 || ((DAT_10037f34 & 0x10) != 0)))))) {
        local_c = 1;
      }
    }
    param_1[0xb] = *(int *)(param_3 + 0x2c) - *(int *)(param_2 + 0x2c);
    param_1[0xc] = *(int *)(param_3 + 0x30) - *(int *)(param_2 + 0x30);
    *param_1 = 0;
  }
  return local_c;
}



/* FUN_10009cb0 @ 10009cb0 (744 bytes) */

void __cdecl FUN_10009cb0(undefined4 *param_1)

{
  code *pcVar1;
  int iVar2;
  void *in_ECX;
  undefined4 *local_24;
  undefined4 *local_20;
  void *local_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_10034908;
  puStack_10 = &LAB_1000d4d8;
  local_14 = ExceptionList;
  local_24 = (undefined4 *)0x0;
  ExceptionList = &local_14;
  FUN_1000d100(in_ECX,9);
  local_8 = 0;
  iVar2 = FUN_1000a330(0,0,0,(char *)0x0,&DAT_10034264,"Dumping objects ->\n");
  if (iVar2 == 1) {
    pcVar1 = (code *)swi(3);
    (*pcVar1)();
    return;
  }
  if (param_1 != (undefined4 *)0x0) {
    local_24 = (undefined4 *)*param_1;
  }
  local_20 = DAT_1003bf94;
  do {
    if ((local_20 == (undefined4 *)0x0) || (local_20 == local_24)) {
      local_8 = 0xffffffff;
      FUN_10009f61();
      iVar2 = FUN_1000a330(0,0,0,(char *)0x0,&DAT_10034264,"Object dump complete.\n");
      if (iVar2 == 1) {
        pcVar1 = (code *)swi(3);
        (*pcVar1)();
        return;
      }
      ExceptionList = local_14;
      return;
    }
    if ((((local_20[5] & 0xffff) != 3) && ((local_20[5] & 0xffff) != 0)) &&
       (((local_20[5] & 0xffff) != 2 || ((DAT_10037f34 & 0x10) != 0)))) {
      if (local_20[2] != 0) {
        iVar2 = __CrtIsValidPointer((void *)local_20[2],1,0);
        if (iVar2 == 0) {
          iVar2 = FUN_1000a330(0,0,0,(char *)0x0,(byte *)"#File Error#(%d) : ",local_20[3]);
          if (iVar2 == 1) {
            pcVar1 = (code *)swi(3);
            (*pcVar1)();
            return;
          }
        }
        else {
          iVar2 = FUN_1000a330(0,0,0,(char *)0x0,(byte *)"%hs(%d) : ",local_20[2]);
          if (iVar2 == 1) {
            pcVar1 = (code *)swi(3);
            (*pcVar1)();
            return;
          }
        }
      }
      iVar2 = FUN_1000a330(0,0,0,(char *)0x0,(byte *)"{%ld} ",local_20[6]);
      if (iVar2 == 1) {
        pcVar1 = (code *)swi(3);
        (*pcVar1)();
        return;
      }
      if ((local_20[5] & 0xffff) == 4) {
        iVar2 = FUN_1000a330(0,0,0,(char *)0x0,
                             (byte *)"client block at 0x%08X, subtype %x, %u bytes long.\n",
                             local_20 + 8);
        if (iVar2 == 1) {
          pcVar1 = (code *)swi(3);
          (*pcVar1)();
          return;
        }
        if (DAT_1003daec == (code *)0x0) {
          FUN_10009fb0((int)local_20);
        }
        else {
          (*DAT_1003daec)(local_20 + 8,local_20[4]);
        }
      }
      else if (local_20[5] == 1) {
        iVar2 = FUN_1000a330(0,0,0,(char *)0x0,(byte *)"normal block at 0x%08X, %u bytes long.\n",
                             local_20 + 8);
        if (iVar2 == 1) {
          pcVar1 = (code *)swi(3);
          (*pcVar1)();
          return;
        }
        FUN_10009fb0((int)local_20);
      }
      else if ((local_20[5] & 0xffff) == 2) {
        iVar2 = FUN_1000a330(0,0,0,(char *)0x0,
                             (byte *)"crt block at 0x%08X, subtype %x, %u bytes long.\n",
                             local_20 + 8);
        if (iVar2 == 1) {
          pcVar1 = (code *)swi(3);
          (*pcVar1)();
          return;
        }
        FUN_10009fb0((int)local_20);
      }
    }
    local_20 = (undefined4 *)*local_20;
  } while( true );
}



/* FUN_10009f61 @ 10009f61 (11 bytes) */

void FUN_10009f61(void)

{
  FUN_1000d1a0(9);
  return;
}



/* FUN_10009fb0 @ 10009fb0 (276 bytes) */

void __cdecl FUN_10009fb0(int param_1)

{
  byte bVar1;
  code *pcVar2;
  byte bVar3;
  int iVar4;
  uint local_5c;
  int local_58;
  int local_50;
  byte local_4c [20];
  undefined1 local_38 [52];
  
  local_50 = 0;
  while( true ) {
    if (*(int *)(param_1 + 0x10) < 0x10) {
      local_58 = *(int *)(param_1 + 0x10);
    }
    else {
      local_58 = 0x10;
    }
    if (local_58 <= local_50) break;
    bVar1 = *(byte *)(param_1 + local_50 + 0x20);
    if (DAT_1003a34c < 2) {
      local_5c = *(ushort *)(PTR_DAT_1003a140 + (uint)bVar1 * 2) & 0x157;
    }
    else {
      local_5c = FUN_10010d50((uint)bVar1,0x157);
    }
    if (local_5c == 0) {
      bVar3 = 0x20;
    }
    else {
      bVar3 = bVar1;
    }
    local_4c[local_50] = bVar3;
    FUN_10010c50(local_38 + local_50 * 3,(byte *)"%.2X ",(uint)bVar1);
    local_50 = local_50 + 1;
  }
  local_4c[local_50] = 0;
  iVar4 = FUN_1000a330(0,0,0,(char *)0x0,(byte *)" Data: <%s> %s\n",local_4c);
  if (iVar4 == 1) {
    pcVar2 = (code *)swi(3);
    (*pcVar2)();
    return;
  }
  return;
}



/* FUN_1000a0d0 @ 1000a0d0 (116 bytes) */

undefined4 FUN_1000a0d0(void)

{
  code *pcVar1;
  int iVar2;
  undefined4 uVar3;
  undefined4 local_38 [2];
  int local_30;
  int local_2c;
  int local_24;
  
  FUN_100099d0(local_38);
  if (((local_24 == 0) && (local_30 == 0)) && (((DAT_10037f34 & 0x10) == 0 || (local_2c == 0)))) {
    uVar3 = 0;
  }
  else {
    iVar2 = FUN_1000a330(0,0,0,(char *)0x0,&DAT_10034264,"Detected memory leaks!\n");
    if (iVar2 == 1) {
      pcVar1 = (code *)swi(3);
      uVar3 = (*pcVar1)();
      return uVar3;
    }
    FUN_10009cb0((undefined4 *)0x0);
    uVar3 = 1;
  }
  return uVar3;
}



/* FUN_1000a150 @ 1000a150 (197 bytes) */

void __cdecl FUN_1000a150(int param_1)

{
  code *pcVar1;
  int iVar2;
  int local_8;
  
  if (param_1 != 0) {
    for (local_8 = 0; local_8 < 5; local_8 = local_8 + 1) {
      iVar2 = FUN_1000a330(0,0,0,(char *)0x0,(byte *)"%ld bytes in %ld %hs Blocks.\n",
                           *(undefined4 *)(param_1 + 0x18 + local_8 * 4));
      if (iVar2 == 1) {
        pcVar1 = (code *)swi(3);
        (*pcVar1)();
        return;
      }
    }
    iVar2 = FUN_1000a330(0,0,0,(char *)0x0,(byte *)"Largest number used: %ld bytes.\n",
                         *(undefined4 *)(param_1 + 0x2c));
    if (iVar2 == 1) {
      pcVar1 = (code *)swi(3);
      (*pcVar1)();
      return;
    }
    iVar2 = FUN_1000a330(0,0,0,(char *)0x0,(byte *)"Total allocations: %ld bytes.\n",
                         *(undefined4 *)(param_1 + 0x30));
    if (iVar2 == 1) {
      pcVar1 = (code *)swi(3);
      (*pcVar1)();
      return;
    }
  }
  return;
}



/* FUN_1000a220 @ 1000a220 (11 bytes) */

void FUN_1000a220(void)

{
  DebugBreak();
  return;
}



/* FUN_1000a230 @ 1000a230 (87 bytes) */

undefined4 __cdecl FUN_1000a230(int param_1,uint param_2)

{
  undefined4 uVar1;
  
  if ((param_1 < 0) || (2 < param_1)) {
    uVar1 = 0xffffffff;
  }
  else if (param_2 == 0xffffffff) {
    uVar1 = *(undefined4 *)(&DAT_10037f5c + param_1 * 4);
  }
  else if ((param_2 & 0xfffffff8) == 0) {
    uVar1 = *(undefined4 *)(&DAT_10037f5c + param_1 * 4);
    *(uint *)(&DAT_10037f5c + param_1 * 4) = param_2;
  }
  else {
    uVar1 = 0xffffffff;
  }
  return uVar1;
}



/* __CrtSetReportFile @ 1000a290 (126 bytes) */

/* Library Function - Single Match
    __CrtSetReportFile
   
   Library: Visual Studio 2003 Debug */

undefined4 __cdecl __CrtSetReportFile(int param_1,int param_2)

{
  undefined4 uVar1;
  HANDLE pvVar2;
  
  if ((param_1 < 0) || (2 < param_1)) {
    uVar1 = 0xfffffffe;
  }
  else if (param_2 == -6) {
    uVar1 = *(undefined4 *)(&DAT_10037f68 + param_1 * 4);
  }
  else {
    uVar1 = *(undefined4 *)(&DAT_10037f68 + param_1 * 4);
    if (param_2 == -4) {
      pvVar2 = GetStdHandle(0xfffffff5);
      *(HANDLE *)(&DAT_10037f68 + param_1 * 4) = pvVar2;
    }
    else if (param_2 == -5) {
      pvVar2 = GetStdHandle(0xfffffff4);
      *(HANDLE *)(&DAT_10037f68 + param_1 * 4) = pvVar2;
    }
    else {
      *(int *)(&DAT_10037f68 + param_1 * 4) = param_2;
    }
  }
  return uVar1;
}



/* FUN_1000a310 @ 1000a310 (28 bytes) */

undefined4 __cdecl FUN_1000a310(undefined4 param_1)

{
  undefined4 uVar1;
  
  uVar1 = DAT_1003dae0;
  DAT_1003dae0 = param_1;
  return uVar1;
}



/* FUN_1000a330 @ 1000a330 (912 bytes) */

undefined4 __cdecl
FUN_1000a330(int param_1,int param_2,int param_3,char *param_4,byte *param_5,undefined4 param_6)

{
  bool bVar1;
  LONG LVar2;
  size_t nNumberOfBytesToWrite;
  undefined3 extraout_var;
  int iVar3;
  undefined1 unaff_BP;
  undefined4 *puVar4;
  char *local_3030;
  uint *local_302c;
  char local_3028 [20];
  DWORD local_3014;
  HMODULE local_3010;
  undefined1 local_300c;
  undefined4 local_300b;
  undefined1 local_200c;
  undefined4 local_200b;
  undefined4 local_100c;
  undefined4 *local_1008;
  undefined1 local_1004;
  undefined4 local_1003;
  undefined4 uStackY_24;
  DWORD *lpNumberOfBytesWritten;
  LPOVERLAPPED lpOverlapped;
  
  FUN_10011010(unaff_BP);
  local_300c = 0;
  puVar4 = &local_300b;
  for (iVar3 = 0x3ff; iVar3 != 0; iVar3 = iVar3 + -1) {
    *puVar4 = 0;
    puVar4 = puVar4 + 1;
  }
  *(undefined2 *)puVar4 = 0;
  *(undefined1 *)((int)puVar4 + 2) = 0;
  local_200c = '\0';
  puVar4 = &local_200b;
  for (iVar3 = 0x3ff; iVar3 != 0; iVar3 = iVar3 + -1) {
    *puVar4 = 0;
    puVar4 = puVar4 + 1;
  }
  *(undefined2 *)puVar4 = 0;
  *(undefined1 *)((int)puVar4 + 2) = 0;
  local_1004 = 0;
  puVar4 = &local_1003;
  for (iVar3 = 0x3ff; iVar3 != 0; iVar3 = iVar3 + -1) {
    *puVar4 = 0;
    puVar4 = puVar4 + 1;
  }
  *(undefined2 *)puVar4 = 0;
  *(undefined1 *)((int)puVar4 + 2) = 0;
  local_1008 = &param_6;
  if ((param_1 < 0) || (2 < param_1)) {
    local_100c = 0xffffffff;
  }
  else if ((param_1 == 2) && (LVar2 = InterlockedIncrement((LONG *)&DAT_10037f58), 0 < LVar2)) {
    if ((DAT_1003bfa0 == (FARPROC)0x0) &&
       ((local_3010 = LoadLibraryA("user32.dll"), local_3010 == (HMODULE)0x0 ||
        (DAT_1003bfa0 = GetProcAddress(local_3010,"wsprintfA"), DAT_1003bfa0 == (FARPROC)0x0)))) {
      local_100c = 0xffffffff;
    }
    else {
      (*DAT_1003bfa0)();
      OutputDebugStringA(&local_200c);
      InterlockedDecrement((LONG *)&DAT_10037f58);
      FUN_1000a220();
      local_100c = 0xffffffff;
    }
  }
  else {
    if ((param_5 != (byte *)0x0) &&
       (iVar3 = FUN_10010f10(&local_1004,0xfed,param_5,local_1008), iVar3 < 0)) {
      FUN_1000cf30((uint *)&local_1004,(uint *)"_CrtDbgReport: String too long or IO Error");
    }
    if (param_1 == 2) {
      if (param_5 == (byte *)0x0) {
        local_302c = (uint *)0x100349e0;
      }
      else {
        local_302c = (uint *)0x100349f4;
      }
      FUN_1000cf30((uint *)&local_300c,local_302c);
    }
    FUN_1000cf40((uint *)&local_300c,(uint *)&local_1004);
    if (param_1 == 2) {
      if ((uRam10037f64 & 1) != 0) {
        FUN_1000cf40((uint *)&local_300c,(uint *)&DAT_100349dc);
      }
      FUN_1000cf40((uint *)&local_300c,(uint *)&DAT_100349d8);
    }
    if (param_2 == 0) {
      FUN_1000cf30((uint *)&local_200c,(uint *)&local_300c);
    }
    else {
      uStackY_24 = 0x1000a545;
      iVar3 = FUN_10010e10(&local_200c,0x1000,(byte *)"%s(%d) : %s",param_2);
      if (iVar3 < 0) {
        FUN_1000cf30((uint *)&local_200c,(uint *)"_CrtDbgReport: String too long or IO Error");
      }
    }
    if ((DAT_1003dae0 == (code *)0x0) || (iVar3 = (*DAT_1003dae0)(), iVar3 == 0)) {
      if (((*(uint *)(&DAT_10037f5c + param_1 * 4) & 1) != 0) &&
         (*(int *)(&DAT_10037f68 + param_1 * 4) != -1)) {
        lpOverlapped = (LPOVERLAPPED)0x0;
        lpNumberOfBytesWritten = &local_3014;
        nNumberOfBytesToWrite = _strlen(&local_200c);
        WriteFile(*(HANDLE *)(&DAT_10037f68 + param_1 * 4),&local_200c,nNumberOfBytesToWrite,
                  lpNumberOfBytesWritten,lpOverlapped);
      }
      if ((*(uint *)(&DAT_10037f5c + param_1 * 4) & 2) != 0) {
        OutputDebugStringA(&local_200c);
      }
      if ((*(uint *)(&DAT_10037f5c + param_1 * 4) & 4) == 0) {
        if (param_1 == 2) {
          InterlockedDecrement((LONG *)&DAT_10037f58);
        }
        local_100c = 0;
      }
      else {
        if (param_3 == 0) {
          local_3030 = (char *)0x0;
        }
        else {
          local_3030 = __itoa(param_3,local_3028,10);
        }
        bVar1 = FUN_1000a6c0(param_1,param_2,local_3030,param_4,(int)&local_1004);
        local_100c = CONCAT31(extraout_var,bVar1);
        if (param_1 == 2) {
          InterlockedDecrement((LONG *)&DAT_10037f58);
        }
      }
    }
    else if (param_1 == 2) {
      InterlockedDecrement((LONG *)&DAT_10037f58);
    }
  }
  return local_100c;
}



/* FUN_1000a6c0 @ 1000a6c0 (780 bytes) */

bool __cdecl FUN_1000a6c0(int param_1,int param_2,int param_3,char *param_4,int param_5)

{
  int iVar1;
  DWORD DVar2;
  size_t sVar3;
  undefined4 unaff_EBP;
  uint local_1110 [1024];
  int local_110;
  uint local_10c [50];
  undefined4 uStackY_44;
  uint *_Str;
  
  FUN_10011010((char)unaff_EBP);
  if ((param_5 == 0) &&
     (iVar1 = FUN_1000a330(2,0x10034bb8,0x1da,(char *)0x0,(byte *)"szUserMessage != NULL",unaff_EBP)
     , iVar1 == 1)) {
    FUN_1000a220();
  }
  DVar2 = GetModuleFileNameA((HMODULE)0x0,(LPSTR)local_10c,0x104);
  if (DVar2 == 0) {
    FUN_1000cf30(local_10c,(uint *)"<program name unknown>");
  }
  _Str = local_10c;
  sVar3 = _strlen((char *)_Str);
  if (0x40 < sVar3) {
    _strlen((char *)_Str);
    _strncpy((char *)0x3,"...",3);
  }
  if ((param_4 != (char *)0x0) && (sVar3 = _strlen(param_4), 0x40 < sVar3)) {
    sVar3 = _strlen(param_4);
    _strncpy(param_4 + (sVar3 - 0x40),"...",3);
  }
  uStackY_44 = 0x1000a962;
  iVar1 = FUN_10010e10((undefined1 *)local_1110,0x1000,
                       (byte *)
                       "Debug %s!\n\nProgram: %s%s%s%s%s%s%s%s%s%s%s\n\n(Press Retry to debug the application)"
                       ,(&PTR_s_Warning_10037f74)[param_1]);
  if (iVar1 < 0) {
    FUN_1000cf30(local_1110,(uint *)"_CrtDbgReport: String too long or IO Error");
  }
  local_110 = FUN_100115d0(local_1110,"Microsoft Visual C++ Debug Library",0x12012);
  if (local_110 == 3) {
    FUN_10011310(0x16);
                    /* WARNING: Subroutine does not return */
    __exit(3);
  }
  return local_110 == 4;
}



/* FUN_1000a9d0 @ 1000a9d0 (239 bytes) */

undefined4 __cdecl
FUN_1000a9d0(EHExceptionRecord *param_1,EHRegistrationNode *param_2,_CONTEXT *param_3,void *param_4,
            _s_FuncInfo *param_5,int param_6,EHRegistrationNode *param_7,char param_8)

{
  undefined4 uVar1;
  
  if (param_5->magicNumber_and_bbtFlags == 0x19930520) {
    uVar1 = 0;
  }
  else {
    uVar1 = FUN_1000b9e0();
  }
  if ((*(uint *)(param_1 + 4) & 0x66) == 0) {
    if (param_5->nTryBlocks != 0) {
      if (((*(int *)param_1 == -0x1f928c9d) && (0x19930520 < *(uint *)(param_1 + 0x14))) &&
         (*(code **)(*(int *)(param_1 + 0x1c) + 8) != (code *)0x0)) {
        uVar1 = (**(code **)(*(int *)(param_1 + 0x1c) + 8))
                          (param_1,param_2,param_3,param_4,param_5,param_6,param_7,param_8,uVar1);
        return uVar1;
      }
      FUN_1000aac0(param_1,param_2,param_3,param_4,param_5,param_8,param_6,param_7);
    }
  }
  else if ((param_5->maxState != 0) && (param_6 == 0)) {
    FUN_1000af40((int)param_2,param_4,(int)param_5,-1);
  }
  return 1;
}



/* FUN_1000aac0 @ 1000aac0 (672 bytes) */

void __cdecl
FUN_1000aac0(EHExceptionRecord *param_1,EHRegistrationNode *param_2,_CONTEXT *param_3,void *param_4,
            _s_FuncInfo *param_5,char param_6,int param_7,EHRegistrationNode *param_8)

{
  bool bVar1;
  DWORD *pDVar2;
  undefined3 extraout_var;
  int iVar3;
  int local_28;
  int local_24;
  _s_HandlerType *local_20;
  undefined4 *local_1c;
  uint local_18;
  _s_TryBlockMapEntry *local_14;
  uint local_10;
  uchar local_c;
  int local_8;
  
  local_c = '\0';
  local_8 = *(int *)(param_2 + 8);
  if ((local_8 < -1) || (param_5->maxState <= local_8)) {
    FUN_1000b9e0();
  }
  if ((((*(int *)param_1 == -0x1f928c9d) && (*(int *)(param_1 + 0x10) == 3)) &&
      (*(int *)(param_1 + 0x14) == 0x19930520)) && (*(int *)(param_1 + 0x1c) == 0)) {
    pDVar2 = FUN_1000b760();
    if (pDVar2[0x1b] == 0) {
      return;
    }
    pDVar2 = FUN_1000b760();
    param_1 = (EHExceptionRecord *)pDVar2[0x1b];
    pDVar2 = FUN_1000b760();
    param_3 = (_CONTEXT *)pDVar2[0x1c];
    local_c = '\x01';
    bVar1 = FUN_10011790(param_1,1);
    if (CONCAT31(extraout_var,bVar1) == 0) {
      FUN_1000b9e0();
    }
    if (((*(int *)param_1 == -0x1f928c9d) && (*(int *)(param_1 + 0x10) == 3)) &&
       ((*(int *)(param_1 + 0x14) == 0x19930520 && (*(int *)(param_1 + 0x1c) == 0)))) {
      FUN_1000b9e0();
    }
  }
  if (((*(int *)param_1 == -0x1f928c9d) && (*(int *)(param_1 + 0x10) == 3)) &&
     (*(int *)(param_1 + 0x14) == 0x19930520)) {
    local_14 = (_s_TryBlockMapEntry *)FUN_10006a50((int)param_5,param_7,local_8,&local_18,&local_10)
    ;
    for (; local_18 < local_10; local_18 = local_18 + 1) {
      if ((local_14->tryLow <= local_8) && (local_8 <= local_14->tryHigh)) {
        local_20 = local_14->pHandlerArray;
        for (local_28 = local_14->nCatches; 0 < local_28; local_28 = local_28 + -1) {
          local_1c = *(undefined4 **)(*(int *)(param_1 + 0x1c) + 0xc);
          for (local_24 = **(int **)(*(int *)(param_1 + 0x1c) + 0xc); local_1c = local_1c + 1,
              0 < local_24; local_24 = local_24 + -1) {
            iVar3 = FUN_1000ae80(&local_20->adjectives,(uint *)*local_1c,*(uint **)(param_1 + 0x1c))
            ;
            if (iVar3 != 0) {
              CatchIt(param_1,param_2,param_3,param_4,param_5,local_20,(_s_CatchableType *)*local_1c
                      ,local_14,param_7,param_8,local_c);
              goto LAB_1000ac02;
            }
          }
          local_20 = local_20 + 1;
        }
      }
LAB_1000ac02:
      local_14 = local_14 + 1;
    }
    if (param_6 != '\0') {
      ___DestructExceptionObject((int)param_1);
    }
  }
  else if (param_6 == '\0') {
    FUN_1000ad60(param_1,param_2,param_3,param_4,param_5,local_8,param_7,param_8);
  }
  else {
    FUN_1000b930();
  }
  return;
}



/* FUN_1000ad60 @ 1000ad60 (277 bytes) */

void __cdecl
FUN_1000ad60(EHExceptionRecord *param_1,EHRegistrationNode *param_2,_CONTEXT *param_3,void *param_4,
            _s_FuncInfo *param_5,int param_6,int param_7,EHRegistrationNode *param_8)

{
  DWORD *pDVar1;
  int iVar2;
  uint local_10;
  _s_TryBlockMapEntry *local_c;
  uint local_8;
  
  pDVar1 = FUN_1000b760();
  if ((pDVar1[0x1a] == 0) ||
     (iVar2 = FUN_100068f0((undefined4 *)param_1,param_2,param_3,param_4,param_5,param_7,param_8),
     iVar2 == 0)) {
    local_c = (_s_TryBlockMapEntry *)FUN_10006a50((int)param_5,param_7,param_6,&local_10,&local_8);
    for (; local_10 < local_8; local_10 = local_10 + 1) {
      if (((local_c->tryLow <= param_6) && (param_6 <= local_c->tryHigh)) &&
         ((local_c->pHandlerArray[local_c->nCatches + -1].pType == (TypeDescriptor *)0x0 ||
          (*(char *)&local_c->pHandlerArray[local_c->nCatches + -1].pType[1].pVFTable == '\0')))) {
        CatchIt(param_1,param_2,param_3,param_4,param_5,
                local_c->pHandlerArray + local_c->nCatches + -1,(_s_CatchableType *)0x0,local_c,
                param_7,param_8,'\x01');
      }
      local_c = local_c + 1;
    }
  }
  return;
}



/* FUN_1000ae80 @ 1000ae80 (182 bytes) */

undefined4 __cdecl FUN_1000ae80(uint *param_1,uint *param_2,uint *param_3)

{
  int iVar1;
  undefined4 local_8;
  
  if ((param_1[1] == 0) || (*(char *)(param_1[1] + 8) == '\0')) {
    local_8 = 1;
  }
  else {
    if ((param_1[1] != param_2[1]) &&
       (iVar1 = _strcmp((char *)(param_1[1] + 8),(char *)(param_2[1] + 8)), iVar1 != 0)) {
      return 0;
    }
    if (((((*param_2 & 2) == 0) || ((*param_1 & 8) != 0)) &&
        (((*param_3 & 1) == 0 || ((*param_1 & 1) != 0)))) &&
       (((*param_3 & 2) == 0 || ((*param_1 & 2) != 0)))) {
      local_8 = 1;
    }
    else {
      local_8 = 0;
    }
  }
  return local_8;
}



/* FUN_1000af40 @ 1000af40 (224 bytes) */

void __cdecl FUN_1000af40(int param_1,undefined4 param_2,int param_3,int param_4)

{
  int local_20;
  void *local_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  puStack_c = &DAT_10034be0;
  puStack_10 = &LAB_1000d4d8;
  local_14 = ExceptionList;
  ExceptionList = &local_14;
  for (local_20 = *(int *)(param_1 + 8); local_8 = 0xffffffff, local_20 != param_4;
      local_20 = *(int *)(*(int *)(param_3 + 8) + local_20 * 8)) {
    if ((local_20 < 0) || (*(int *)(param_3 + 4) <= local_20)) {
      FUN_1000b9e0();
    }
    local_8 = 0;
    if (*(int *)(*(int *)(param_3 + 8) + 4 + local_20 * 8) != 0) {
      __CallSettingFrame_12(*(undefined4 *)(*(int *)(param_3 + 8) + 4 + local_20 * 8),param_1,0x103)
      ;
    }
  }
  if (local_20 != param_4) {
    FUN_1000b9e0();
  }
  *(int *)(param_1 + 8) = local_20;
  ExceptionList = local_14;
  return;
}



/* ArrayUnwindFilter @ 1000b040 (44 bytes) */

/* Library Function - Single Match
    int __cdecl ArrayUnwindFilter(struct _EXCEPTION_POINTERS *)
   
   Library: Visual Studio */

int __cdecl ArrayUnwindFilter(_EXCEPTION_POINTERS *param_1)

{
  if (param_1->ExceptionRecord->ExceptionCode == 0xe06d7363) {
    FUN_1000b930();
  }
  return 0;
}



/* CatchIt @ 1000b070 (183 bytes) */

/* Library Function - Single Match
    void __cdecl CatchIt(struct EHExceptionRecord *,struct EHRegistrationNode *,struct _CONTEXT
   *,void *,struct _s_FuncInfo const *,struct _s_HandlerType const *,struct _s_CatchableType const
   *,struct _s_TryBlockMapEntry const *,int,struct EHRegistrationNode *,unsigned char)
   
   Library: Visual Studio */

void __cdecl
CatchIt(EHExceptionRecord *param_1,EHRegistrationNode *param_2,_CONTEXT *param_3,void *param_4,
       _s_FuncInfo *param_5,_s_HandlerType *param_6,_s_CatchableType *param_7,
       _s_TryBlockMapEntry *param_8,int param_9,EHRegistrationNode *param_10,uchar param_11)

{
  undefined *UNRECOVERED_JUMPTABLE;
  
  if (param_7 != (_s_CatchableType *)0x0) {
    FUN_1000b2d0((int)param_1,(int)param_2,&param_6->adjectives,(uint *)param_7);
  }
  if (param_10 == (EHRegistrationNode *)0x0) {
    FUN_10006770(param_2,(PEXCEPTION_RECORD)param_1);
  }
  else {
    FUN_10006770(param_10,(PEXCEPTION_RECORD)param_1);
  }
  FUN_1000af40((int)param_2,param_4,(int)param_5,param_8->tryLow);
  *(__ehstate_t *)(param_2 + 8) = param_8->tryHigh + 1;
  UNRECOVERED_JUMPTABLE =
       (undefined *)
       FUN_1000b130((DWORD)param_1,param_2,(DWORD)param_3,param_5,param_6->addressOfHandler,param_9,
                    0x100);
  if (UNRECOVERED_JUMPTABLE != (undefined *)0x0) {
    FUN_10006700(UNRECOVERED_JUMPTABLE);
  }
  return;
}



/* FUN_1000b130 @ 1000b130 (172 bytes) */

void FUN_1000b130(DWORD param_1,undefined4 param_2,DWORD param_3,undefined4 param_4,
                 undefined4 param_5,int param_6,int param_7)

{
  DWORD *pDVar1;
  void *pvStack_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_10034bf0;
  puStack_10 = &LAB_1000d4d8;
  pvStack_14 = ExceptionList;
  ExceptionList = &pvStack_14;
  FUN_1000b760();
  FUN_1000b760();
  pDVar1 = FUN_1000b760();
  pDVar1[0x1b] = param_1;
  pDVar1 = FUN_1000b760();
  pDVar1[0x1c] = param_3;
  local_8 = 1;
  FUN_10006840(param_2,param_4,param_5,param_6,param_7);
  local_8 = 0xffffffff;
  FUN_1000b20d();
  FUN_1000b26b();
  return;
}



/* FUN_1000b20d @ 1000b20d (94 bytes) */

void FUN_1000b20d(void)

{
  DWORD *pDVar1;
  int unaff_EBP;
  
  *(undefined4 *)(*(int *)(unaff_EBP + 0xc) + -4) = *(undefined4 *)(unaff_EBP + -0x28);
  pDVar1 = FUN_1000b760();
  pDVar1[0x1b] = *(DWORD *)(unaff_EBP + -0x1c);
  pDVar1 = FUN_1000b760();
  pDVar1[0x1c] = *(DWORD *)(unaff_EBP + -0x20);
  if ((((**(int **)(unaff_EBP + 8) == -0x1f928c9d) &&
       (*(int *)(*(int *)(unaff_EBP + 8) + 0x10) == 3)) &&
      (*(int *)(*(int *)(unaff_EBP + 8) + 0x14) == 0x19930520)) &&
     ((*(int *)(unaff_EBP + -0x24) == 0 && (*(int *)(unaff_EBP + -0x2c) != 0)))) {
    __abnormal_termination();
    ___DestructExceptionObject(*(int *)(unaff_EBP + 8));
  }
  return;
}



/* FUN_1000b26b @ 1000b26b (20 bytes) */

undefined4 FUN_1000b26b(void)

{
  int unaff_EBP;
  
  ExceptionList = *(void **)(unaff_EBP + -0x10);
  return *(undefined4 *)(unaff_EBP + -0x2c);
}



/* FUN_1000b280 @ 1000b280 (66 bytes) */

undefined4 __cdecl FUN_1000b280(int *param_1)

{
  int *piVar1;
  undefined4 uVar2;
  
  piVar1 = (int *)*param_1;
  if ((((*piVar1 == -0x1f928c9d) && (piVar1[4] == 3)) && (piVar1[5] == 0x19930520)) &&
     (piVar1[7] == 0)) {
    uVar2 = 1;
  }
  else {
    uVar2 = 0;
  }
  return uVar2;
}



/* FUN_1000b2d0 @ 1000b2d0 (621 bytes) */

void __cdecl FUN_1000b2d0(int param_1,int param_2,uint *param_3,uint *param_4)

{
  int *piVar1;
  bool bVar2;
  undefined3 extraout_var;
  undefined3 extraout_var_00;
  void *pvVar3;
  undefined3 extraout_var_01;
  undefined3 extraout_var_02;
  undefined3 extraout_var_03;
  undefined3 extraout_var_04;
  undefined4 *puVar4;
  undefined3 extraout_var_05;
  undefined3 extraout_var_06;
  int iVar5;
  uint uVar6;
  void *local_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  puStack_c = &DAT_10034c08;
  puStack_10 = &LAB_1000d4d8;
  local_14 = ExceptionList;
  if (((param_3[1] != 0) && (*(char *)(param_3[1] + 8) != '\0')) && (param_3[2] != 0)) {
    piVar1 = (int *)(param_2 + 0xc + param_3[2]);
    local_8 = 0;
    if ((*param_3 & 8) == 0) {
      if ((*param_4 & 1) == 0) {
        if (param_4[6] == 0) {
          ExceptionList = &local_14;
          bVar2 = FUN_10011790(*(void **)(param_1 + 0x18),1);
          if ((CONCAT31(extraout_var_03,bVar2) == 0) ||
             (bVar2 = FUN_100117c0(piVar1,1), CONCAT31(extraout_var_04,bVar2) == 0)) {
            FUN_1000b9e0();
          }
          else {
            uVar6 = param_4[5];
            puVar4 = FID_conflict____AdjustPointer(*(void **)(param_1 + 0x18),(PMD *)(param_4 + 2));
            FUN_10006da0(piVar1,puVar4,uVar6);
          }
        }
        else {
          ExceptionList = &local_14;
          bVar2 = FUN_10011790(*(void **)(param_1 + 0x18),1);
          if (((CONCAT31(extraout_var_05,bVar2) == 0) ||
              (bVar2 = FUN_100117c0(piVar1,1), CONCAT31(extraout_var_06,bVar2) == 0)) ||
             (iVar5 = _ValidateExecute((_func_int *)param_4[6]), iVar5 == 0)) {
            FUN_1000b9e0();
          }
          else if ((*param_4 & 4) == 0) {
            FID_conflict____AdjustPointer(*(void **)(param_1 + 0x18),(PMD *)(param_4 + 2));
            FUN_10006750(piVar1,(undefined *)param_4[6]);
          }
          else {
            FID_conflict____AdjustPointer(*(void **)(param_1 + 0x18),(PMD *)(param_4 + 2));
            FUN_10006760(piVar1,(undefined *)param_4[6]);
          }
        }
      }
      else {
        ExceptionList = &local_14;
        bVar2 = FUN_10011790(*(void **)(param_1 + 0x18),1);
        if ((CONCAT31(extraout_var_01,bVar2) == 0) ||
           (bVar2 = FUN_100117c0(piVar1,1), CONCAT31(extraout_var_02,bVar2) == 0)) {
          FUN_1000b9e0();
        }
        else {
          FUN_10006da0(piVar1,*(undefined4 **)(param_1 + 0x18),param_4[5]);
          if ((param_4[5] == 4) && (*piVar1 != 0)) {
            pvVar3 = FID_conflict____AdjustPointer((void *)*piVar1,(PMD *)(param_4 + 2));
            *piVar1 = (int)pvVar3;
          }
        }
      }
    }
    else {
      ExceptionList = &local_14;
      bVar2 = FUN_10011790(*(void **)(param_1 + 0x18),1);
      if ((CONCAT31(extraout_var,bVar2) == 0) ||
         (bVar2 = FUN_100117c0(piVar1,1), CONCAT31(extraout_var_00,bVar2) == 0)) {
        FUN_1000b9e0();
      }
      else {
        *piVar1 = *(int *)(param_1 + 0x18);
        pvVar3 = FID_conflict____AdjustPointer((void *)*piVar1,(PMD *)(param_4 + 2));
        *piVar1 = (int)pvVar3;
      }
    }
  }
  ExceptionList = local_14;
  return;
}



/* ___DestructExceptionObject @ 1000b550 (111 bytes) */

/* Library Function - Single Match
    ___DestructExceptionObject
   
   Libraries: Visual Studio 2003 Debug, Visual Studio 2003 Release */

void __cdecl ___DestructExceptionObject(int param_1)

{
  void *local_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  puStack_c = &DAT_10034c18;
  puStack_10 = &LAB_1000d4d8;
  local_14 = ExceptionList;
  if ((param_1 != 0) && (*(int *)(*(int *)(param_1 + 0x1c) + 4) != 0)) {
    local_8 = 0;
    ExceptionList = &local_14;
    _CallMemberFunction0(*(void **)(param_1 + 0x18),*(void **)(*(int *)(param_1 + 0x1c) + 4));
  }
  ExceptionList = local_14;
  return;
}



/* FID_conflict:___AdjustPointer @ 1000b5e0 (70 bytes) */

/* Library Function - Multiple Matches With Different Base Names
    void * __cdecl AdjustPointer(void *,struct PMD const &)
    ___AdjustPointer
   
   Library: Visual Studio */

void * __cdecl FID_conflict____AdjustPointer(void *param_1,PMD *param_2)

{
  void *local_8;
  
  local_8 = (void *)((int)param_1 + *(int *)param_2);
  if (-1 < *(int *)(param_2 + 4)) {
    local_8 = (void *)((int)local_8 +
                      *(int *)(param_2 + 4) +
                      *(int *)(*(int *)((int)param_1 + *(int *)(param_2 + 4)) +
                              *(int *)(param_2 + 8)));
  }
  return local_8;
}



/* __CallSettingFrame@12 @ 1000b630 (76 bytes) */

/* WARNING: Restarted to delay deadcode elimination for space: stack */
/* Library Function - Single Match
    __CallSettingFrame@12
   
   Libraries: Visual Studio 2017 Debug, Visual Studio 2017 Release, Visual Studio 2019 Debug, Visual
   Studio 2019 Release */

void __CallSettingFrame_12(undefined4 param_1,undefined4 param_2,int param_3)

{
  code *pcVar1;
  
  pcVar1 = (code *)__NLG_Notify1(param_3);
  (*pcVar1)();
  if (param_3 == 0x100) {
    param_3 = 2;
  }
  __NLG_Notify1(param_3);
  return;
}



/* FUN_1000b680 @ 1000b680 (130 bytes) */

undefined4 FUN_1000b680(void)

{
  DWORD *lpTlsValue;
  BOOL BVar1;
  DWORD DVar2;
  
  FUN_1000d020();
  DAT_10037f90 = TlsAlloc();
  if (((DAT_10037f90 == 0xffffffff) ||
      (lpTlsValue = (DWORD *)__calloc_dbg(1,0x74,2,"tidtable.c",0x61), lpTlsValue == (DWORD *)0x0))
     || (BVar1 = TlsSetValue(DAT_10037f90,lpTlsValue), BVar1 == 0)) {
    return 0;
  }
  FUN_1000b740((int)lpTlsValue);
  DVar2 = GetCurrentThreadId();
  *lpTlsValue = DVar2;
  lpTlsValue[1] = 0xffffffff;
  return 1;
}



/* FUN_1000b710 @ 1000b710 (41 bytes) */

void FUN_1000b710(void)

{
  FUN_1000d060();
  if (DAT_10037f90 != 0xffffffff) {
    TlsFree(DAT_10037f90);
    DAT_10037f90 = 0xffffffff;
  }
  return;
}



/* FUN_1000b740 @ 1000b740 (25 bytes) */

void __cdecl FUN_1000b740(int param_1)

{
  *(undefined **)(param_1 + 0x50) = &DAT_1003a360;
  *(undefined4 *)(param_1 + 0x14) = 1;
  return;
}



/* FUN_1000b760 @ 1000b760 (152 bytes) */

DWORD * FUN_1000b760(void)

{
  DWORD dwErrCode;
  BOOL BVar1;
  DWORD DVar2;
  DWORD *local_8;
  
  dwErrCode = GetLastError();
  local_8 = TlsGetValue(DAT_10037f90);
  if (local_8 == (DWORD *)0x0) {
    local_8 = (DWORD *)__calloc_dbg(1,0x74,2,"tidtable.c",0xe7);
    if (local_8 != (DWORD *)0x0) {
      BVar1 = TlsSetValue(DAT_10037f90,local_8);
      if (BVar1 != 0) {
        FUN_1000b740((int)local_8);
        DVar2 = GetCurrentThreadId();
        *local_8 = DVar2;
        local_8[1] = 0xffffffff;
        goto LAB_1000b7e7;
      }
    }
    __amsg_exit(0x10);
  }
LAB_1000b7e7:
  SetLastError(dwErrCode);
  return local_8;
}



/* FUN_1000b800 @ 1000b800 (263 bytes) */

void __cdecl FUN_1000b800(LPVOID param_1)

{
  if (DAT_10037f90 != 0xffffffff) {
    if (param_1 == (LPVOID)0x0) {
      param_1 = TlsGetValue(DAT_10037f90);
    }
    if (param_1 != (LPVOID)0x0) {
      if (*(int *)((int)param_1 + 0x24) != 0) {
        __free_dbg(*(void **)((int)param_1 + 0x24),2);
      }
      if (*(int *)((int)param_1 + 0x28) != 0) {
        __free_dbg(*(void **)((int)param_1 + 0x28),2);
      }
      if (*(int *)((int)param_1 + 0x30) != 0) {
        __free_dbg(*(void **)((int)param_1 + 0x30),2);
      }
      if (*(int *)((int)param_1 + 0x38) != 0) {
        __free_dbg(*(void **)((int)param_1 + 0x38),2);
      }
      if (*(int *)((int)param_1 + 0x40) != 0) {
        __free_dbg(*(void **)((int)param_1 + 0x40),2);
      }
      if (*(int *)((int)param_1 + 0x44) != 0) {
        __free_dbg(*(void **)((int)param_1 + 0x44),2);
      }
      if (*(undefined **)((int)param_1 + 0x50) != &DAT_1003a360) {
        __free_dbg(*(void **)((int)param_1 + 0x50),2);
      }
      __free_dbg(param_1,2);
    }
    TlsSetValue(DAT_10037f90,(LPVOID)0x0);
  }
  return;
}



/* FUN_1000b910 @ 1000b910 (11 bytes) */

void FUN_1000b910(void)

{
  GetCurrentThreadId();
  return;
}



/* FUN_1000b920 @ 1000b920 (11 bytes) */

void FUN_1000b920(void)

{
  GetCurrentThread();
  return;
}



/* FUN_1000b930 @ 1000b930 (92 bytes) */

void FUN_1000b930(void)

{
  DWORD *pDVar1;
  void *pvStack_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  puStack_c = &DAT_10034c30;
  puStack_10 = &LAB_1000d4d8;
  pvStack_14 = ExceptionList;
  local_8 = 0;
  ExceptionList = &pvStack_14;
  pDVar1 = FUN_1000b760();
  if (pDVar1[0x18] != 0) {
    local_8 = 1;
    pDVar1 = FUN_1000b760();
    (*(code *)pDVar1[0x18])();
  }
  local_8 = 0xffffffff;
                    /* WARNING: Subroutine does not return */
  _abort();
}



/* FUN_1000b9c0 @ 1000b9c0 (29 bytes) */

void FUN_1000b9c0(void)

{
  DWORD *pDVar1;
  
  pDVar1 = FUN_1000b760();
  if (pDVar1[0x19] != 0) {
    pDVar1 = FUN_1000b760();
    (*(code *)pDVar1[0x19])();
  }
  FUN_1000b930();
  return;
}



/* FUN_1000b9e0 @ 1000b9e0 (90 bytes) */

void FUN_1000b9e0(void)

{
  void *pvStack_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  puStack_c = &DAT_10034c48;
  puStack_10 = &LAB_1000d4d8;
  pvStack_14 = ExceptionList;
  ExceptionList = &pvStack_14;
  if (PTR_FUN_10037f94 != (undefined *)0x0) {
    local_8 = 1;
    ExceptionList = &pvStack_14;
    (*(code *)PTR_FUN_10037f94)();
  }
  local_8 = 0xffffffff;
  FUN_1000ba4a();
  FUN_1000ba50();
  return;
}



/* FUN_1000ba4a @ 1000ba4a (6 bytes) */

void FUN_1000ba4a(void)

{
  FUN_1000b930();
  return;
}



/* FUN_1000ba50 @ 1000ba50 (17 bytes) */

void FUN_1000ba50(void)

{
  int unaff_EBP;
  
  ExceptionList = *(void **)(unaff_EBP + -0x10);
  return;
}



/* FUN_1000ba70 @ 1000ba70 (56 bytes) */

void FUN_1000ba70(void)

{
  if (DAT_1003dadc != (code *)0x0) {
    (*DAT_1003dadc)();
  }
  __initterm((int *)&DAT_1003731c,(int *)&DAT_10037634);
  __initterm((int *)&DAT_10037000,(int *)&DAT_10037218);
  return;
}



/* FUN_1000bab0 @ 1000bab0 (21 bytes) */

void __cdecl FUN_1000bab0(UINT param_1)

{
  FUN_1000bb30(param_1,0,0);
  return;
}



/* __exit @ 1000bad0 (21 bytes) */

/* Library Function - Single Match
    __exit
   
   Library: Visual Studio 2003 Debug */

void __cdecl __exit(int _Code)

{
  FUN_1000bb30(_Code,1,0);
  return;
}



/* FUN_1000baf0 @ 1000baf0 (19 bytes) */

void FUN_1000baf0(void)

{
  FUN_1000bb30(0,0,1);
  return;
}



/* FUN_1000bb10 @ 1000bb10 (19 bytes) */

void FUN_1000bb10(void)

{
  FUN_1000bb30(0,1,1);
  return;
}



/* FUN_1000bb30 @ 1000bb30 (227 bytes) */

void __cdecl FUN_1000bb30(UINT param_1,int param_2,int param_3)

{
  HANDLE hProcess;
  uint uVar1;
  UINT uExitCode;
  int *local_8;
  
  FUN_1000bc20();
  if (DAT_1003bfe4 == 1) {
    uExitCode = param_1;
    hProcess = GetCurrentProcess();
    TerminateProcess(hProcess,uExitCode);
  }
  DAT_1003bfe0 = 1;
  DAT_1003bfdc = (undefined1)param_3;
  if (param_2 == 0) {
    if (DAT_1003dad8 != (int *)0x0) {
      local_8 = DAT_1003dad4;
      while (local_8 = local_8 + -1, DAT_1003dad8 <= local_8) {
        if (*local_8 != 0) {
          (*(code *)*local_8)();
        }
      }
    }
    __initterm((int *)&DAT_10037738,(int *)&DAT_10037940);
  }
  __initterm((int *)&DAT_10037a44,(int *)&DAT_10037c4c);
  if ((DAT_1003bfe8 == 0) && (uVar1 = FUN_10009620(-1), (uVar1 & 0x20) != 0)) {
    DAT_1003bfe8 = 1;
    FUN_1000a0d0();
  }
  if (param_3 == 0) {
    DAT_1003bfe4 = 1;
                    /* WARNING: Subroutine does not return */
    ExitProcess(param_1);
  }
  FUN_1000bc30();
  return;
}



/* FUN_1000bc20 @ 1000bc20 (15 bytes) */

void FUN_1000bc20(void)

{
  void *in_ECX;
  
  FUN_1000d100(in_ECX,0xd);
  return;
}



/* FUN_1000bc30 @ 1000bc30 (15 bytes) */

void FUN_1000bc30(void)

{
  FUN_1000d1a0(0xd);
  return;
}



/* __initterm @ 1000bc40 (37 bytes) */

/* Library Function - Single Match
    __initterm
   
   Library: Visual Studio 2003 Debug */

void __cdecl __initterm(int *param_1,int *param_2)

{
  for (; param_1 < param_2; param_1 = param_1 + 1) {
    if (*param_1 != 0) {
      (*(code *)*param_1)();
    }
  }
  return;
}



/* FUN_1000bc70 @ 1000bc70 (804 bytes) */

void __fastcall FUN_1000bc70(void *param_1)

{
  DWORD DVar1;
  HANDLE hFile;
  undefined4 *puVar2;
  int *piVar3;
  DWORD local_70;
  void *local_6c;
  void *local_68;
  byte *local_64;
  int local_60;
  uint local_5c;
  undefined4 *local_54;
  _STARTUPINFOA local_4c;
  byte *local_8;
  
  local_54 = (undefined4 *)__malloc_dbg(param_1,0x480,2,"ioinit.c",0x81);
  if (local_54 == (undefined4 *)0x0) {
    __amsg_exit(0x1b);
  }
  DAT_1003dabc = (void *)0x20;
  DAT_1003d980 = local_54;
  for (; local_54 < DAT_1003d980 + 0x120; local_54 = local_54 + 9) {
    *(undefined1 *)(local_54 + 1) = 0;
    *local_54 = 0xffffffff;
    *(undefined1 *)((int)local_54 + 5) = 10;
    local_54[2] = 0;
  }
  GetStartupInfoA(&local_4c);
  if ((local_4c.cbReserved2 != 0) &&
     (CONCAT22(local_4c.lpReserved2._2_2_,local_4c.lpReserved2._0_2_) != 0)) {
    local_6c = *(void **)CONCAT22(local_4c.lpReserved2._2_2_,local_4c.lpReserved2._0_2_);
    local_8 = (byte *)(CONCAT22(local_4c.lpReserved2._2_2_,local_4c.lpReserved2._0_2_) + 4);
    local_64 = local_8 + (int)local_6c;
    if (0x7ff < (int)local_6c) {
      local_6c = (void *)0x800;
    }
    local_68 = local_6c;
    local_60 = 1;
    while ((int)DAT_1003dabc < (int)local_6c) {
      local_54 = (undefined4 *)__malloc_dbg(DAT_1003dabc,0x480,2,"ioinit.c",0xb6);
      if (local_54 == (undefined4 *)0x0) {
        local_68 = DAT_1003dabc;
        break;
      }
      (&DAT_1003d980)[local_60] = local_54;
      DAT_1003dabc = (void *)((int)DAT_1003dabc + 0x20);
      for (; local_54 < (undefined4 *)((int)(&DAT_1003d980)[local_60] + 0x480);
          local_54 = local_54 + 9) {
        *(undefined1 *)(local_54 + 1) = 0;
        *local_54 = 0xffffffff;
        *(undefined1 *)((int)local_54 + 5) = 10;
        local_54[2] = 0;
      }
      local_60 = local_60 + 1;
    }
    for (local_5c = 0; (int)local_5c < (int)local_68; local_5c = local_5c + 1) {
      if (((*(int *)local_64 != -1) && ((*local_8 & 1) != 0)) &&
         (((*local_8 & 8) != 0 || (DVar1 = GetFileType(*(HANDLE *)local_64), DVar1 != 0)))) {
        puVar2 = (undefined4 *)((int)(&DAT_1003d980)[(int)local_5c >> 5] + (local_5c & 0x1f) * 0x24)
        ;
        *puVar2 = *(undefined4 *)local_64;
        *(byte *)(puVar2 + 1) = *local_8;
      }
      local_8 = local_8 + 1;
      local_64 = local_64 + 4;
    }
  }
  for (local_5c = 0; (int)local_5c < 3; local_5c = local_5c + 1) {
    piVar3 = DAT_1003d980 + local_5c * 9;
    if (*piVar3 == -1) {
      *(undefined1 *)(piVar3 + 1) = 0x81;
      if (local_5c == 0) {
        local_70 = 0xfffffff6;
      }
      else {
        local_70 = 0xfffffff5 - (local_5c != 1);
      }
      hFile = GetStdHandle(local_70);
      if ((hFile == (HANDLE)0xffffffff) || (DVar1 = GetFileType(hFile), DVar1 == 0)) {
        *(byte *)(piVar3 + 1) = *(byte *)(piVar3 + 1) | 0x40;
      }
      else {
        *piVar3 = (int)hFile;
        if ((DVar1 & 0xff) == 2) {
          *(byte *)(piVar3 + 1) = *(byte *)(piVar3 + 1) | 0x40;
        }
        else if ((DVar1 & 0xff) == 3) {
          *(byte *)(piVar3 + 1) = *(byte *)(piVar3 + 1) | 8;
        }
      }
    }
    else {
      *(byte *)(piVar3 + 1) = *(byte *)(piVar3 + 1) | 0x80;
    }
  }
  SetHandleCount((UINT)DAT_1003dabc);
  return;
}



/* __ioterm @ 1000bfa0 (155 bytes) */

/* Library Function - Single Match
    __ioterm
   
   Library: Visual Studio */

void __cdecl __ioterm(void)

{
  int local_c;
  uint local_8;
  
  for (local_c = 0; local_c < 0x40; local_c = local_c + 1) {
    if ((&DAT_1003d980)[local_c] != 0) {
      for (local_8 = (&DAT_1003d980)[local_c]; local_8 < (&DAT_1003d980)[local_c] + 0x480;
          local_8 = local_8 + 0x24) {
        if (*(int *)(local_8 + 8) != 0) {
          DeleteCriticalSection((LPCRITICAL_SECTION)(local_8 + 0xc));
        }
      }
      __free_dbg((void *)(&DAT_1003d980)[local_c],2);
      (&DAT_1003d980)[local_c] = 0;
    }
  }
  return;
}



/* FUN_1000c040 @ 1000c040 (329 bytes) */

void __fastcall FUN_1000c040(void *param_1)

{
  size_t sVar1;
  void *pvVar2;
  int iVar3;
  int *local_10;
  int local_c;
  uint *local_8;
  
  if (DAT_1003dad0 == 0) {
    FUN_10012240(param_1);
  }
  local_c = 0;
  for (local_8 = DAT_1003bf7c; (char)*local_8 != '\0'; local_8 = (uint *)((int)local_8 + sVar1 + 1))
  {
    if ((char)*local_8 != '=') {
      local_c = local_c + 1;
    }
    sVar1 = _strlen((char *)local_8);
  }
  pvVar2 = (void *)(local_c * 4 + 4);
  local_10 = (int *)__malloc_dbg(pvVar2,pvVar2,2,"stdenvp.c",0x6d);
  DAT_1003bfc4 = local_10;
  if (local_10 == (int *)0x0) {
    __amsg_exit(9);
  }
  for (local_8 = DAT_1003bf7c; (char)*local_8 != '\0';
      local_8 = (uint *)((int)local_8 + (int)pvVar2)) {
    sVar1 = _strlen((char *)local_8);
    pvVar2 = (void *)(sVar1 + 1);
    if ((char)*local_8 != '=') {
      iVar3 = __malloc_dbg(pvVar2,pvVar2,2,"stdenvp.c",0x79);
      *local_10 = iVar3;
      if (*local_10 == 0) {
        __amsg_exit(9);
      }
      FUN_1000cf30((uint *)*local_10,local_8);
      local_10 = local_10 + 1;
    }
  }
  __free_dbg(DAT_1003bf7c,2);
  DAT_1003bf7c = (uint *)0x0;
  *local_10 = 0;
  DAT_1003dac0 = 1;
  return;
}



/* FUN_1000c190 @ 1000c190 (216 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void __fastcall FUN_1000c190(void *param_1)

{
  void *this;
  byte *local_18;
  int local_10;
  undefined4 *local_c;
  int local_8;
  
  if (DAT_1003dad0 == 0) {
    FUN_10012240(param_1);
  }
  GetModuleFileNameA((HMODULE)0x0,&DAT_1003bfec,0x104);
  DAT_1003bfd4 = &DAT_1003bfec;
  if (*DAT_1003daf8 == 0) {
    local_18 = &DAT_1003bfec;
  }
  else {
    local_18 = DAT_1003daf8;
  }
  FUN_1000c270(local_18,(undefined4 *)0x0,(byte *)0x0,&local_10,&local_8);
  this = (void *)(local_8 + local_10 * 4);
  local_c = (undefined4 *)__malloc_dbg(this,this,2,"stdargv.c",0x80);
  if (local_c == (undefined4 *)0x0) {
    __amsg_exit(8);
  }
  FUN_1000c270(local_18,local_c,(byte *)(local_c + local_10),&local_10,&local_8);
  _DAT_1003bfb8 = local_10 + -1;
  _DAT_1003bfbc = local_c;
  return;
}



/* FUN_1000c270 @ 1000c270 (1060 bytes) */

void __cdecl FUN_1000c270(byte *param_1,undefined4 *param_2,byte *param_3,int *param_4,int *param_5)

{
  byte bVar1;
  bool bVar2;
  byte *pbVar3;
  bool bVar4;
  uint local_14;
  byte *local_8;
  
  *param_5 = 0;
  *param_4 = 1;
  local_8 = param_1;
  if (param_2 != (undefined4 *)0x0) {
    *param_2 = param_3;
    param_2 = param_2 + 1;
  }
  if (*param_1 == 0x22) {
    while ((pbVar3 = local_8 + 1, *pbVar3 != 0x22 && (*pbVar3 != 0))) {
      if (((&DAT_1003d821)[*pbVar3] & 4) != 0) {
        *param_5 = *param_5 + 1;
        if (param_3 != (byte *)0x0) {
          *param_3 = *pbVar3;
          param_3 = param_3 + 1;
          pbVar3 = local_8 + 2;
        }
      }
      local_8 = pbVar3;
      *param_5 = *param_5 + 1;
      if (param_3 != (byte *)0x0) {
        *param_3 = *local_8;
        param_3 = param_3 + 1;
      }
    }
    *param_5 = *param_5 + 1;
    if (param_3 != (byte *)0x0) {
      *param_3 = 0;
      param_3 = param_3 + 1;
    }
    if (*pbVar3 == 0x22) {
      pbVar3 = local_8 + 2;
    }
  }
  else {
    do {
      *param_5 = *param_5 + 1;
      if (param_3 != (byte *)0x0) {
        *param_3 = *local_8;
        param_3 = param_3 + 1;
      }
      bVar1 = *local_8;
      pbVar3 = local_8 + 1;
      if (((&DAT_1003d821)[bVar1] & 4) != 0) {
        *param_5 = *param_5 + 1;
        if (param_3 != (byte *)0x0) {
          *param_3 = local_8[1];
          param_3 = param_3 + 1;
        }
        pbVar3 = local_8 + 2;
      }
      local_8 = pbVar3;
    } while (((bVar1 != 0x20) && (bVar1 != 0)) && (bVar1 != 9));
    if (bVar1 == 0) {
      pbVar3 = local_8 + -1;
    }
    else {
      pbVar3 = local_8;
      if (param_3 != (byte *)0x0) {
        param_3[-1] = 0;
      }
    }
  }
  local_8 = pbVar3;
  bVar2 = false;
  while( true ) {
    if (*local_8 != 0) {
      for (; (*local_8 == 0x20 || (*local_8 == 9)); local_8 = local_8 + 1) {
      }
    }
    if (*local_8 == 0) break;
    if (param_2 != (undefined4 *)0x0) {
      *param_2 = param_3;
      param_2 = param_2 + 1;
    }
    *param_4 = *param_4 + 1;
    while( true ) {
      bVar4 = true;
      local_14 = 0;
      for (; *local_8 == 0x5c; local_8 = local_8 + 1) {
        local_14 = local_14 + 1;
      }
      if (*local_8 == 0x22) {
        if (local_14 % 2 == 0) {
          if (bVar2) {
            bVar4 = local_8[1] == 0x22;
            if (bVar4) {
              local_8 = local_8 + 1;
            }
          }
          else {
            bVar4 = false;
          }
          bVar2 = !bVar2;
        }
        local_14 = local_14 >> 1;
      }
      for (; local_14 != 0; local_14 = local_14 - 1) {
        if (param_3 != (byte *)0x0) {
          *param_3 = 0x5c;
          param_3 = param_3 + 1;
        }
        *param_5 = *param_5 + 1;
      }
      if ((*local_8 == 0) || ((!bVar2 && ((*local_8 == 0x20 || (*local_8 == 9)))))) break;
      if (bVar4) {
        if (param_3 == (byte *)0x0) {
          if (((&DAT_1003d821)[*local_8] & 4) != 0) {
            local_8 = local_8 + 1;
            *param_5 = *param_5 + 1;
          }
        }
        else {
          if (((&DAT_1003d821)[*local_8] & 4) != 0) {
            *param_3 = *local_8;
            param_3 = param_3 + 1;
            local_8 = local_8 + 1;
            *param_5 = *param_5 + 1;
          }
          *param_3 = *local_8;
          param_3 = param_3 + 1;
        }
        *param_5 = *param_5 + 1;
      }
      local_8 = local_8 + 1;
    }
    if (param_3 != (byte *)0x0) {
      *param_3 = 0;
      param_3 = param_3 + 1;
    }
    *param_5 = *param_5 + 1;
  }
  if (param_2 != (undefined4 *)0x0) {
    *param_2 = 0;
  }
  *param_4 = *param_4 + 1;
  return;
}



/* FUN_1000c6a0 @ 1000c6a0 (537 bytes) */

LPSTR FUN_1000c6a0(void)

{
  char *pcVar1;
  LPCWSTR pWVar2;
  void *this;
  LPSTR pCVar3;
  int iVar4;
  LPCH local_1c;
  LPWCH local_18;
  char *local_10;
  LPCWSTR local_c;
  
  local_18 = (LPWCH)0x0;
  local_1c = (LPCH)0x0;
  if (DAT_1003c0f0 == 0) {
    local_18 = GetEnvironmentStringsW();
    if (local_18 == (LPWCH)0x0) {
      local_1c = GetEnvironmentStrings();
      if (local_1c == (LPCH)0x0) {
        return (LPSTR)0x0;
      }
      DAT_1003c0f0 = 2;
    }
    else {
      DAT_1003c0f0 = 1;
    }
  }
  if (DAT_1003c0f0 == 1) {
    if ((local_18 == (LPWCH)0x0) && (local_18 = GetEnvironmentStringsW(), local_18 == (LPWCH)0x0)) {
      pCVar3 = (LPSTR)0x0;
    }
    else {
      local_c = local_18;
      pWVar2 = local_c;
      while (local_c = pWVar2, *local_c != L'\0') {
        pWVar2 = local_c + 1;
        if (local_c[1] == L'\0') {
          pWVar2 = local_c + 2;
        }
      }
      iVar4 = ((int)local_c - (int)local_18 >> 1) + 1;
      this = (void *)WideCharToMultiByte(0,0,local_18,iVar4,(LPSTR)0x0,0,(LPCSTR)0x0,(LPBOOL)0x0);
      if ((this == (void *)0x0) ||
         (local_1c = (LPCH)__malloc_dbg(this,this,2,"a_env.c",100), local_1c == (LPSTR)0x0)) {
        FreeEnvironmentStringsW(local_18);
        pCVar3 = (LPSTR)0x0;
      }
      else {
        iVar4 = WideCharToMultiByte(0,0,local_18,iVar4,local_1c,(int)this,(LPCSTR)0x0,(LPBOOL)0x0);
        if (iVar4 == 0) {
          __free_dbg(local_1c,2);
          local_1c = (LPSTR)0x0;
        }
        FreeEnvironmentStringsW(local_18);
        pCVar3 = local_1c;
      }
    }
  }
  else if (DAT_1003c0f0 == 2) {
    if ((local_1c == (LPCH)0x0) && (local_1c = GetEnvironmentStrings(), local_1c == (LPCH)0x0)) {
      pCVar3 = (LPSTR)0x0;
    }
    else {
      local_10 = local_1c;
      pcVar1 = local_10;
      while (local_10 = pcVar1, *local_10 != '\0') {
        pcVar1 = local_10 + 1;
        if (local_10[1] == '\0') {
          pcVar1 = local_10 + 2;
        }
      }
      local_10 = local_10 + (1 - (int)local_1c);
      pCVar3 = (LPSTR)__malloc_dbg(local_10,local_10,2,"a_env.c",0x8f);
      if (pCVar3 == (LPSTR)0x0) {
        FreeEnvironmentStringsA(local_1c);
        pCVar3 = (LPSTR)0x0;
      }
      else {
        FUN_10007140((undefined4 *)pCVar3,(undefined4 *)local_1c,(uint)local_10);
        FreeEnvironmentStringsA(local_1c);
      }
    }
  }
  else {
    pCVar3 = (LPSTR)0x0;
  }
  return pCVar3;
}



/* FUN_1000c8c0 @ 1000c8c0 (92 bytes) */

void __cdecl FUN_1000c8c0(undefined4 *param_1)

{
  int iVar1;
  HMODULE pHVar2;
  
  *param_1 = 0;
  pHVar2 = GetModuleHandleA((LPCSTR)0x0);
  if (((short)pHVar2->unused == 0x5a4d) && (pHVar2[0xf].unused != 0)) {
    iVar1 = pHVar2[0xf].unused;
    *(undefined1 *)param_1 = *(undefined1 *)((int)&pHVar2[6].unused + iVar1 + 2);
    *(undefined1 *)((int)param_1 + 1) = *(undefined1 *)((int)&pHVar2[6].unused + iVar1 + 3);
  }
  return;
}



/* FUN_1000c920 @ 1000c920 (548 bytes) */

int FUN_1000c920(void)

{
  BOOL BVar1;
  int iVar2;
  DWORD DVar3;
  char *pcVar4;
  byte *pbVar5;
  undefined1 unaff_BP;
  char *local_123c;
  uint local_1238;
  int local_1234;
  CHAR local_1230 [260];
  CHAR local_112c [4240];
  DWORD local_9c;
  uint local_98;
  DWORD local_8c;
  CHAR aCStackY_14 [4];
  
  FUN_10011010(unaff_BP);
  local_9c = 0x94;
  BVar1 = GetVersionExA((LPOSVERSIONINFOA)&local_9c);
  if (((BVar1 == 0) || (local_8c != 2)) || (local_98 < 5)) {
    aCStackY_14[0] = -0x7b;
    aCStackY_14[1] = -0x37;
    aCStackY_14[2] = '\0';
    aCStackY_14[3] = '\x10';
    DVar3 = GetEnvironmentVariableA("__MSVCRT_HEAP_SELECT",local_112c,0x1090);
    if (DVar3 != 0) {
      for (pcVar4 = local_112c; *pcVar4 != '\0'; pcVar4 = pcVar4 + 1) {
        if (('`' < *pcVar4) && (*pcVar4 < '{')) {
          *pcVar4 = *pcVar4 + -0x20;
        }
      }
      aCStackY_14[0] = -0x1d;
      aCStackY_14[1] = -0x37;
      aCStackY_14[2] = '\0';
      aCStackY_14[3] = '\x10';
      iVar2 = _strncmp("__GLOBAL_HEAP_SELECTED",local_112c,0x16);
      if (iVar2 == 0) {
        local_123c = local_112c;
      }
      else {
        aCStackY_14[0] = '\f';
        aCStackY_14[1] = -0x36;
        aCStackY_14[2] = '\0';
        aCStackY_14[3] = '\x10';
        GetModuleFileNameA((HMODULE)0x0,local_1230,0x104);
        for (pcVar4 = local_1230; *pcVar4 != '\0'; pcVar4 = pcVar4 + 1) {
          if (('`' < *pcVar4) && (*pcVar4 < '{')) {
            *pcVar4 = *pcVar4 + -0x20;
          }
        }
        local_123c = _strstr(local_112c,local_1230);
      }
      if ((local_123c != (char *)0x0) && (pcVar4 = _strchr(local_123c,0x2c), pcVar4 != (char *)0x0))
      {
        pbVar5 = (byte *)(pcVar4 + 1);
        while (*pbVar5 != 0) {
          if (*pbVar5 == 0x3b) {
            *pbVar5 = 0;
          }
          else {
            pbVar5 = pbVar5 + 1;
          }
        }
        aCStackY_14[0] = -0x18;
        aCStackY_14[1] = -0x36;
        aCStackY_14[2] = '\0';
        aCStackY_14[3] = '\x10';
        local_1234 = FUN_10012270((byte *)(pcVar4 + 1),(undefined4 *)0x0,10);
        if (((local_1234 == 2) || (local_1234 == 3)) || (local_1234 == 1)) {
          return local_1234;
        }
      }
    }
    FUN_1000c8c0(&local_1238);
    if ((local_1238 & 0xff) < 6) {
      iVar2 = 2;
    }
    else {
      iVar2 = 3;
    }
  }
  else {
    iVar2 = 1;
  }
  return iVar2;
}



/* FUN_1000cb50 @ 1000cb50 (141 bytes) */

undefined4 __cdecl FUN_1000cb50(int param_1)

{
  bool bVar1;
  undefined4 uVar2;
  undefined3 extraout_var;
  undefined **ppuVar3;
  
  DAT_1003d958 = HeapCreate((uint)(param_1 == 0),0x1000,0);
  if (DAT_1003d958 == (HANDLE)0x0) {
    uVar2 = 0;
  }
  else {
    DAT_1003d968 = FUN_1000c920();
    if (DAT_1003d968 == 3) {
      bVar1 = ___sbh_heap_init(0x3f8);
      if (CONCAT31(extraout_var,bVar1) == 0) {
        HeapDestroy(DAT_1003d958);
        return 0;
      }
    }
    else if ((DAT_1003d968 == 2) && (ppuVar3 = FUN_1000fd70(), ppuVar3 == (undefined **)0x0)) {
      HeapDestroy(DAT_1003d958);
      return 0;
    }
    uVar2 = 1;
  }
  return uVar2;
}



/* FUN_1000cbe0 @ 1000cbe0 (232 bytes) */

void FUN_1000cbe0(void)

{
  undefined **local_10;
  LPVOID local_c;
  int local_8;
  
  if (DAT_1003d968 == 3) {
    local_c = DAT_1003d950;
    for (local_8 = 0; local_8 < DAT_1003d94c; local_8 = local_8 + 1) {
      VirtualFree(*(LPVOID *)((int)local_c + 0xc),0x100000,0x4000);
      VirtualFree(*(LPVOID *)((int)local_c + 0xc),0,0x8000);
      HeapFree(DAT_1003d958,0,*(LPVOID *)((int)local_c + 0x10));
      local_c = (LPVOID)((int)local_c + 0x14);
    }
    HeapFree(DAT_1003d958,0,DAT_1003d950);
  }
  else if (DAT_1003d968 == 2) {
    local_10 = &PTR_LOOP_10038118;
    do {
      if (local_10[4] != (undefined *)0x0) {
        VirtualFree(local_10[4],0,0x8000);
      }
      local_10 = (undefined **)*local_10;
    } while (local_10 != &PTR_LOOP_10038118);
  }
  HeapDestroy(DAT_1003d958);
  return;
}



/* __FF_MSGBANNER @ 1000ccd0 (73 bytes) */

/* Library Function - Single Match
    __FF_MSGBANNER
   
   Library: Visual Studio 2003 Debug */

void __cdecl __FF_MSGBANNER(void)

{
  if ((DAT_1003bf84 == 1) || ((DAT_1003bf84 == 0 && (DAT_1003bf88 == 1)))) {
    FUN_1000cd20(0xfc);
    if (DAT_1003c0f4 != (code *)0x0) {
      (*DAT_1003c0f4)();
    }
    FUN_1000cd20(0xff);
  }
  return;
}



/* FUN_1000cd20 @ 1000cd20 (447 bytes) */

void __cdecl FUN_1000cd20(int param_1)

{
  code *pcVar1;
  int iVar2;
  size_t sVar3;
  HANDLE hFile;
  DWORD DVar4;
  undefined4 unaff_EDI;
  undefined *lpBuffer;
  DWORD *lpNumberOfBytesWritten;
  LPOVERLAPPED lpOverlapped;
  uint local_1b4 [40];
  uint local_114 [65];
  uint *local_10;
  uint local_c;
  DWORD local_8;
  
  for (local_c = 0; (local_c < 0x12 && (param_1 != *(int *)(&DAT_10037fc0 + local_c * 8)));
      local_c = local_c + 1) {
  }
  if (param_1 == *(int *)(&DAT_10037fc0 + local_c * 8)) {
    if ((param_1 != 0xfc) &&
       (iVar2 = FUN_1000a330(1,0,0,(char *)0x0,
                             (&PTR_s_R6002___floating_point_not_loade_10037fc4)[local_c * 2],
                             unaff_EDI), iVar2 == 1)) {
      pcVar1 = (code *)swi(3);
      (*pcVar1)();
      return;
    }
    if ((DAT_1003bf84 == 1) || ((DAT_1003bf84 == 0 && (DAT_1003bf88 == 1)))) {
      lpOverlapped = (LPOVERLAPPED)0x0;
      lpNumberOfBytesWritten = &local_8;
      sVar3 = _strlen((&PTR_s_R6002___floating_point_not_loade_10037fc4)[local_c * 2]);
      lpBuffer = (&PTR_s_R6002___floating_point_not_loade_10037fc4)[local_c * 2];
      hFile = GetStdHandle(0xfffffff4);
      WriteFile(hFile,lpBuffer,sVar3,lpNumberOfBytesWritten,lpOverlapped);
    }
    else if (param_1 != 0xfc) {
      DVar4 = GetModuleFileNameA((HMODULE)0x0,(LPSTR)local_114,0x104);
      if (DVar4 == 0) {
        FUN_1000cf30(local_114,(uint *)"<program name unknown>");
      }
      local_10 = local_114;
      sVar3 = _strlen((char *)local_10);
      if (0x3c < sVar3 + 1) {
        sVar3 = _strlen((char *)local_114);
        local_10 = (uint *)((int)local_10 + (sVar3 - 0x3b));
        _strncpy((char *)local_10,"...",3);
      }
      FUN_1000cf30(local_1b4,(uint *)"Runtime Error!\n\nProgram: ");
      FUN_1000cf40(local_1b4,local_10);
      FUN_1000cf40(local_1b4,(uint *)&DAT_10034b14);
      FUN_1000cf40(local_1b4,(uint *)(&PTR_s_R6002___floating_point_not_loade_10037fc4)[local_c * 2]
                  );
      FUN_100115d0(local_1b4,"Microsoft Visual C++ Runtime Library",0x12010);
    }
  }
  return;
}



/* __GET_RTERRMSG @ 1000cee0 (80 bytes) */

/* Library Function - Single Match
    __GET_RTERRMSG
   
   Library: Visual Studio 2003 Debug */

wchar_t * __cdecl __GET_RTERRMSG(int param_1)

{
  wchar_t *pwVar1;
  uint local_8;
  
  for (local_8 = 0; (local_8 < 0x12 && (param_1 != *(int *)(&DAT_10037fc0 + local_8 * 8)));
      local_8 = local_8 + 1) {
  }
  if (param_1 == *(int *)(&DAT_10037fc0 + local_8 * 8)) {
    pwVar1 = (wchar_t *)(&PTR_s_R6002___floating_point_not_loade_10037fc4)[local_8 * 2];
  }
  else {
    pwVar1 = (wchar_t *)0x0;
  }
  return pwVar1;
}



/* FUN_1000cf30 @ 1000cf30 (7 bytes) */

uint * __cdecl FUN_1000cf30(uint *param_1,uint *param_2)

{
  byte bVar1;
  uint uVar2;
  uint uVar3;
  uint *puVar4;
  
  puVar4 = param_1;
  while (((uint)param_2 & 3) != 0) {
    bVar1 = (byte)*param_2;
    uVar3 = (uint)bVar1;
    param_2 = (uint *)((int)param_2 + 1);
    if (bVar1 == 0) goto LAB_1000d018;
    *(byte *)puVar4 = bVar1;
    puVar4 = (uint *)((int)puVar4 + 1);
  }
  do {
    uVar2 = *param_2;
    uVar3 = *param_2;
    param_2 = param_2 + 1;
    if (((uVar2 ^ 0xffffffff ^ uVar2 + 0x7efefeff) & 0x81010100) != 0) {
      if ((char)uVar3 == '\0') {
LAB_1000d018:
        *(byte *)puVar4 = (byte)uVar3;
        return param_1;
      }
      if ((char)(uVar3 >> 8) == '\0') {
        *(short *)puVar4 = (short)uVar3;
        return param_1;
      }
      if ((uVar3 & 0xff0000) == 0) {
        *(short *)puVar4 = (short)uVar3;
        *(byte *)((int)puVar4 + 2) = 0;
        return param_1;
      }
      if ((uVar3 & 0xff000000) == 0) {
        *puVar4 = uVar3;
        return param_1;
      }
    }
    *puVar4 = uVar3;
    puVar4 = puVar4 + 1;
  } while( true );
}



/* FUN_1000cf40 @ 1000cf40 (224 bytes) */

uint * __cdecl FUN_1000cf40(uint *param_1,uint *param_2)

{
  byte bVar1;
  uint uVar2;
  uint *puVar3;
  uint uVar4;
  uint *puVar5;
  
  puVar3 = param_1;
  do {
    if (((uint)puVar3 & 3) == 0) goto LAB_1000cf5c;
    uVar4 = *puVar3;
    puVar3 = (uint *)((int)puVar3 + 1);
  } while ((byte)uVar4 != 0);
  goto LAB_1000cf8f;
  while( true ) {
    if ((uVar4 & 0xff0000) == 0) {
      puVar5 = (uint *)((int)puVar5 + 2);
      goto joined_r0x1000cfab;
    }
    if ((uVar4 & 0xff000000) == 0) break;
LAB_1000cf5c:
    do {
      puVar5 = puVar3;
      puVar3 = puVar5 + 1;
    } while (((*puVar5 ^ 0xffffffff ^ *puVar5 + 0x7efefeff) & 0x81010100) == 0);
    uVar4 = *puVar5;
    if ((char)uVar4 == '\0') goto joined_r0x1000cfab;
    if ((char)(uVar4 >> 8) == '\0') {
      puVar5 = (uint *)((int)puVar5 + 1);
      goto joined_r0x1000cfab;
    }
  }
LAB_1000cf8f:
  puVar5 = (uint *)((int)puVar3 + -1);
joined_r0x1000cfab:
  do {
    if (((uint)param_2 & 3) == 0) {
      do {
        uVar2 = *param_2;
        uVar4 = *param_2;
        param_2 = param_2 + 1;
        if (((uVar2 ^ 0xffffffff ^ uVar2 + 0x7efefeff) & 0x81010100) != 0) {
          if ((char)uVar4 == '\0') {
LAB_1000d018:
            *(byte *)puVar5 = (byte)uVar4;
            return param_1;
          }
          if ((char)(uVar4 >> 8) == '\0') {
            *(short *)puVar5 = (short)uVar4;
            return param_1;
          }
          if ((uVar4 & 0xff0000) == 0) {
            *(short *)puVar5 = (short)uVar4;
            *(byte *)((int)puVar5 + 2) = 0;
            return param_1;
          }
          if ((uVar4 & 0xff000000) == 0) {
            *puVar5 = uVar4;
            return param_1;
          }
        }
        *puVar5 = uVar4;
        puVar5 = puVar5 + 1;
      } while( true );
    }
    bVar1 = (byte)*param_2;
    uVar4 = (uint)bVar1;
    param_2 = (uint *)((int)param_2 + 1);
    if (bVar1 == 0) goto LAB_1000d018;
    *(byte *)puVar5 = bVar1;
    puVar5 = (uint *)((int)puVar5 + 1);
  } while( true );
}



/* FUN_1000d020 @ 1000d020 (55 bytes) */

void FUN_1000d020(void)

{
  InitializeCriticalSection((LPCRITICAL_SECTION)PTR_DAT_10038094);
  InitializeCriticalSection((LPCRITICAL_SECTION)PTR_DAT_10038084);
  InitializeCriticalSection((LPCRITICAL_SECTION)PTR_DAT_10038074);
  InitializeCriticalSection((LPCRITICAL_SECTION)PTR_DAT_10038054);
  return;
}



/* FUN_1000d060 @ 1000d060 (159 bytes) */

void FUN_1000d060(void)

{
  int local_8;
  
  for (local_8 = 0; local_8 < 0x30; local_8 = local_8 + 1) {
    if ((((*(int *)(&DAT_10038050 + local_8 * 4) != 0) && (local_8 != 0x11)) && (local_8 != 0xd)) &&
       ((local_8 != 9 && (local_8 != 1)))) {
      DeleteCriticalSection(*(LPCRITICAL_SECTION *)(&DAT_10038050 + local_8 * 4));
      __free_dbg(*(void **)(&DAT_10038050 + local_8 * 4),2);
    }
  }
  DeleteCriticalSection((LPCRITICAL_SECTION)PTR_DAT_10038074);
  DeleteCriticalSection((LPCRITICAL_SECTION)PTR_DAT_10038084);
  DeleteCriticalSection((LPCRITICAL_SECTION)PTR_DAT_10038094);
  DeleteCriticalSection((LPCRITICAL_SECTION)PTR_DAT_10038054);
  return;
}



/* FUN_1000d100 @ 1000d100 (151 bytes) */

void __thiscall FUN_1000d100(void *this,int param_1)

{
  LPCRITICAL_SECTION lpCriticalSection;
  void *extraout_ECX;
  void *extraout_ECX_00;
  void *this_00;
  
  if (*(int *)(&DAT_10038050 + param_1 * 4) == 0) {
    lpCriticalSection = (LPCRITICAL_SECTION)__malloc_dbg(this,0x18,2,"mlock.c",0xe1);
    this_00 = extraout_ECX;
    if (lpCriticalSection == (LPCRITICAL_SECTION)0x0) {
      __amsg_exit(0x11);
      this_00 = extraout_ECX_00;
    }
    FUN_1000d100(this_00,0x11);
    if (*(int *)(&DAT_10038050 + param_1 * 4) == 0) {
      InitializeCriticalSection(lpCriticalSection);
      *(LPCRITICAL_SECTION *)(&DAT_10038050 + param_1 * 4) = lpCriticalSection;
    }
    else {
      __free_dbg(lpCriticalSection,2);
    }
    FUN_1000d1a0(0x11);
  }
  EnterCriticalSection(*(LPCRITICAL_SECTION *)(&DAT_10038050 + param_1 * 4));
  return;
}



/* FUN_1000d1a0 @ 1000d1a0 (22 bytes) */

void __cdecl FUN_1000d1a0(int param_1)

{
  LeaveCriticalSection(*(LPCRITICAL_SECTION *)(&DAT_10038050 + param_1 * 4));
  return;
}



/* FUN_1000d1c0 @ 1000d1c0 (26 bytes) */

void __cdecl FUN_1000d1c0(LPCSTR param_1)

{
  FatalAppExitA(0,param_1);
                    /* WARNING: Subroutine does not return */
  ExitProcess(0xff);
}



/* FUN_1000d1e0 @ 1000d1e0 (123 bytes) */

void FUN_1000d1e0(undefined *param_1)

{
  void *in_ECX;
  int iStack_2c;
  byte *pbStack_28;
  uint uStack_24;
  uint *local_20;
  void *pvStack_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_10034f98;
  puStack_10 = &LAB_1000d4d8;
  pvStack_14 = ExceptionList;
  if (param_1 != (undefined *)0x0) {
    if (DAT_1003d968 == 3) {
      ExceptionList = &pvStack_14;
      FUN_1000d100(in_ECX,9);
      local_8 = 0;
      local_20 = (uint *)FUN_1000e110((int)param_1);
      if (local_20 != (uint *)0x0) {
        FUN_1000e1d0(local_20,(int)param_1);
      }
      local_8 = 0xffffffff;
      FUN_1000d25b();
      FUN_1000d266();
      return;
    }
    if (DAT_1003d968 == 2) {
      ExceptionList = &pvStack_14;
      FUN_1000d100(in_ECX,9);
      local_8 = 1;
      pbStack_28 = (byte *)FUN_10010130(param_1,&iStack_2c,&uStack_24);
      if (pbStack_28 != (byte *)0x0) {
        FUN_100101c0(iStack_2c,uStack_24,pbStack_28);
      }
      local_8 = 0xffffffff;
      FUN_1000d2dd();
      FUN_1000d2e8();
      return;
    }
    ExceptionList = &pvStack_14;
    HeapFree(DAT_1003d958,0,param_1);
  }
  ExceptionList = pvStack_14;
  return;
}



/* FUN_1000d25b @ 1000d25b (11 bytes) */

void FUN_1000d25b(void)

{
  FUN_1000d1a0(9);
  return;
}



/* FUN_1000d266 @ 1000d266 (30 bytes) */

void FUN_1000d266(void)

{
  int unaff_EBP;
  
  if (*(int *)(unaff_EBP + -0x1c) == 0) {
    HeapFree(DAT_1003d958,0,*(LPVOID *)(unaff_EBP + 8));
  }
  ExceptionList = *(void **)(unaff_EBP + -0x10);
  return;
}



/* FUN_1000d2dd @ 1000d2dd (11 bytes) */

void FUN_1000d2dd(void)

{
  FUN_1000d1a0(9);
  return;
}



/* FUN_1000d2e8 @ 1000d2e8 (43 bytes) */

void FUN_1000d2e8(void)

{
  int unaff_EBP;
  
  if (*(int *)(unaff_EBP + -0x24) == 0) {
    HeapFree(DAT_1003d958,0,*(LPVOID *)(unaff_EBP + 8));
  }
  ExceptionList = *(void **)(unaff_EBP + -0x10);
  return;
}



/* _strcmp @ 1000d330 (129 bytes) */

/* Library Function - Single Match
    _strcmp
   
   Libraries: Visual Studio 1998 Debug, Visual Studio 1998 Release */

int __cdecl _strcmp(char *_Str1,char *_Str2)

{
  undefined2 uVar1;
  undefined4 uVar2;
  byte bVar3;
  bool bVar4;
  
  if (((uint)_Str1 & 3) != 0) {
    if (((uint)_Str1 & 1) != 0) {
      bVar3 = *_Str1;
      _Str1 = _Str1 + 1;
      bVar4 = bVar3 < (byte)*_Str2;
      if (bVar3 != *_Str2) goto LAB_1000d374;
      _Str2 = _Str2 + 1;
      if (bVar3 == 0) {
        return 0;
      }
      if (((uint)_Str1 & 2) == 0) goto LAB_1000d340;
    }
    uVar1 = *(undefined2 *)_Str1;
    _Str1 = _Str1 + 2;
    bVar3 = (byte)uVar1;
    bVar4 = bVar3 < (byte)*_Str2;
    if (bVar3 != *_Str2) goto LAB_1000d374;
    if (bVar3 == 0) {
      return 0;
    }
    bVar3 = (byte)((ushort)uVar1 >> 8);
    bVar4 = bVar3 < (byte)_Str2[1];
    if (bVar3 != _Str2[1]) goto LAB_1000d374;
    if (bVar3 == 0) {
      return 0;
    }
    _Str2 = _Str2 + 2;
  }
LAB_1000d340:
  while( true ) {
    uVar2 = *(undefined4 *)_Str1;
    bVar3 = (byte)uVar2;
    bVar4 = bVar3 < (byte)*_Str2;
    if (bVar3 != *_Str2) break;
    if (bVar3 == 0) {
      return 0;
    }
    bVar3 = (byte)((uint)uVar2 >> 8);
    bVar4 = bVar3 < (byte)_Str2[1];
    if (bVar3 != _Str2[1]) break;
    if (bVar3 == 0) {
      return 0;
    }
    bVar3 = (byte)((uint)uVar2 >> 0x10);
    bVar4 = bVar3 < (byte)_Str2[2];
    if (bVar3 != _Str2[2]) break;
    if (bVar3 == 0) {
      return 0;
    }
    bVar3 = (byte)((uint)uVar2 >> 0x18);
    bVar4 = bVar3 < (byte)_Str2[3];
    if (bVar3 != _Str2[3]) break;
    _Str2 = _Str2 + 4;
    _Str1 = _Str1 + 4;
    if (bVar3 == 0) {
      return 0;
    }
  }
LAB_1000d374:
  return (uint)bVar4 * -2 + 1;
}



/* FUN_1000d3c0 @ 1000d3c0 (91 bytes) */

int FUN_1000d3c0(int *param_1)

{
  int iVar1;
  
  if (((*(int *)*param_1 == -0x1f928c9d) && (*(int *)(*param_1 + 0x10) == 3)) &&
     (*(int *)(*param_1 + 0x14) == 0x19930520)) {
    FUN_1000b930();
  }
  if ((DAT_1003c158 == (_func_int *)0x0) || (iVar1 = _ValidateExecute(DAT_1003c158), iVar1 == 0)) {
    return 0;
  }
  iVar1 = (*DAT_1003c158)(param_1);
  return iVar1;
}



/* FUN_1000d420 @ 1000d420 (21 bytes) */

void FUN_1000d420(void)

{
  DAT_1003c158 = SetUnhandledExceptionFilter(FUN_1000d3c0);
  return;
}



/* FUN_1000d440 @ 1000d440 (17 bytes) */

void FUN_1000d440(void)

{
  SetUnhandledExceptionFilter(DAT_1003c158);
  return;
}



/* _set_new_handler @ 1000d460 (48 bytes) */

/* Library Function - Single Match
    int (__cdecl*__cdecl _set_new_handler(int (__cdecl*)(unsigned int)))(unsigned int)
   
   Library: Visual Studio 2003 Debug */

_func_int_uint * __cdecl _set_new_handler(_func_int_uint *param_1)

{
  _func_int_uint *p_Var1;
  void *in_ECX;
  
  FUN_1000d100(in_ECX,9);
  p_Var1 = DAT_1003c160;
  DAT_1003c160 = param_1;
  FUN_1000d1a0(9);
  return p_Var1;
}



/* FUN_1000d490 @ 1000d490 (10 bytes) */

undefined4 FUN_1000d490(void)

{
  return DAT_1003c160;
}



/* __callnewh @ 1000d4a0 (45 bytes) */

/* Library Function - Single Match
    __callnewh
   
   Library: Visual Studio 2003 Debug */

int __cdecl __callnewh(size_t _Size)

{
  int iVar1;
  
  if ((DAT_1003c160 == (code *)0x0) || (iVar1 = (*DAT_1003c160)(_Size), iVar1 == 0)) {
    return 0;
  }
  return 1;
}



/* FUN_1000d595 @ 1000d595 (27 bytes) */

void FUN_1000d595(int param_1)

{
  __local_unwind2(*(int *)(param_1 + 0x18),*(int *)(param_1 + 0x1c));
  return;
}



/* __malloc_base @ 1000d5b0 (32 bytes) */

/* Library Function - Single Match
    __malloc_base
   
   Library: Visual Studio 2003 Debug */

int __cdecl __malloc_base(void *param_1)

{
  int iVar1;
  
  iVar1 = __nh_malloc_base(param_1,(uint)param_1,DAT_1003c15c);
  return iVar1;
}



/* __nh_malloc_base @ 1000d5d0 (87 bytes) */

/* Library Function - Single Match
    __nh_malloc_base
   
   Library: Visual Studio 2003 Debug */

int __thiscall __nh_malloc_base(void *this,uint param_1,int param_2)

{
  int iVar1;
  void *extraout_ECX;
  int local_8;
  
  if (param_1 < 0xffffffe1) {
    do {
      if (param_1 < 0xffffffe1) {
        local_8 = __heap_alloc_base(this,param_1);
      }
      else {
        local_8 = 0;
      }
      if ((local_8 != 0) || (param_2 == 0)) {
        return local_8;
      }
      iVar1 = __callnewh(param_1);
      this = extraout_ECX;
    } while (iVar1 != 0);
  }
  return 0;
}



/* __heap_alloc_base @ 1000d630 (101 bytes) */

/* Library Function - Single Match
    __heap_alloc_base
   
   Library: Visual Studio 2003 Debug */

void __thiscall __heap_alloc_base(void *this,uint param_1)

{
  void *pvStack_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_10034fb0;
  puStack_10 = &LAB_1000d4d8;
  pvStack_14 = ExceptionList;
  if (DAT_1003d968 == 3) {
    if (param_1 <= DAT_1003d954) {
      ExceptionList = &pvStack_14;
      FUN_1000d100(this,9);
      local_8 = 0;
      FUN_1000e7b0(param_1);
      local_8 = 0xffffffff;
      FUN_1000d695();
      FUN_1000d6a0();
      return;
    }
  }
  else if (DAT_1003d968 == 2) {
    if (param_1 == 0) {
      param_1 = 0x10;
    }
    else {
      param_1 = param_1 + 0xf & 0xfffffff0;
    }
    if (DAT_1003a13c < param_1) {
      ExceptionList = &pvStack_14;
      HeapAlloc(DAT_1003d958,0,param_1);
      ExceptionList = pvStack_14;
      return;
    }
    ExceptionList = &pvStack_14;
    FUN_1000d100(this,9);
    local_8 = 1;
    FUN_10010230(param_1 >> 4);
    local_8 = 0xffffffff;
    FUN_1000d717();
    FUN_1000d722();
    return;
  }
  if (param_1 == 0) {
    param_1 = 1;
  }
  ExceptionList = &pvStack_14;
  HeapAlloc(DAT_1003d958,0,param_1 + 0xf & 0xfffffff0);
  ExceptionList = pvStack_14;
  return;
}



/* FUN_1000d695 @ 1000d695 (11 bytes) */

void FUN_1000d695(void)

{
  FUN_1000d1a0(9);
  return;
}



/* FUN_1000d6a0 @ 1000d6a0 (19 bytes) */

LPVOID FUN_1000d6a0(void)

{
  LPVOID pvVar1;
  int unaff_EBP;
  
  if (*(int *)(unaff_EBP + -0x1c) == 0) {
    if (*(int *)(unaff_EBP + 8) == 0) {
      *(undefined4 *)(unaff_EBP + 8) = 1;
    }
    *(uint *)(unaff_EBP + 8) = *(int *)(unaff_EBP + 8) + 0xfU & 0xfffffff0;
    pvVar1 = HeapAlloc(DAT_1003d958,0,*(SIZE_T *)(unaff_EBP + 8));
  }
  else {
    pvVar1 = *(LPVOID *)(unaff_EBP + -0x1c);
  }
  ExceptionList = *(void **)(unaff_EBP + -0x10);
  return pvVar1;
}



/* FUN_1000d717 @ 1000d717 (11 bytes) */

void FUN_1000d717(void)

{
  FUN_1000d1a0(9);
  return;
}



/* FUN_1000d722 @ 1000d722 (48 bytes) */

LPVOID FUN_1000d722(void)

{
  LPVOID pvVar1;
  int unaff_EBP;
  
  if (*(int *)(unaff_EBP + -0x1c) == 0) {
    pvVar1 = HeapAlloc(DAT_1003d958,0,*(SIZE_T *)(unaff_EBP + 8));
  }
  else {
    pvVar1 = *(LPVOID *)(unaff_EBP + -0x1c);
  }
  ExceptionList = *(void **)(unaff_EBP + -0x10);
  return pvVar1;
}



/* FUN_1000d780 @ 1000d780 (10 bytes) */

undefined4 FUN_1000d780(void)

{
  return 1;
}



/* FUN_1000d790 @ 1000d790 (161 bytes) */

undefined * __thiscall FUN_1000d790(void *this,undefined *param_1,uint param_2)

{
  undefined *puVar1;
  int iVar2;
  void *this_00;
  int iStack_30;
  byte *pbStack_2c;
  uint *puStack_28;
  uint *local_24;
  undefined *local_20;
  void *pvStack_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_10034fc8;
  puStack_10 = &LAB_1000d4d8;
  pvStack_14 = ExceptionList;
  if (param_2 < 0xffffffe1) {
    if (DAT_1003d968 == 3) {
      ExceptionList = &pvStack_14;
      FUN_1000d100(this,9);
      local_8 = 0;
      local_24 = (uint *)FUN_1000e110((int)param_1);
      if ((local_24 != (uint *)0x0) && (local_20 = (undefined *)0x0, param_2 <= DAT_1003d954)) {
        iVar2 = FUN_1000eff0(local_24,(int)param_1,param_2);
        if (iVar2 != 0) {
          local_20 = param_1;
        }
      }
      local_8 = 0xffffffff;
      FUN_1000d831();
      puVar1 = (undefined *)FUN_1000d83c();
      return puVar1;
    }
    if (DAT_1003d968 == 2) {
      if (param_2 == 0) {
        param_2 = 1;
      }
      this_00 = (void *)(param_2 + 0xf & 0xfffffff0);
      ExceptionList = &pvStack_14;
      FUN_1000d100(this_00,9);
      local_8 = 1;
      pbStack_2c = (byte *)FUN_10010130(param_1,&iStack_30,(uint *)&puStack_28);
      if (pbStack_2c == (byte *)0x0) {
        local_8 = 0xffffffff;
        FUN_1000d92a();
        puVar1 = (undefined *)FUN_1000d935();
        return puVar1;
      }
      local_20 = (undefined *)0x0;
      if (this_00 <= DAT_1003a13c) {
        iVar2 = FUN_100108a0(iStack_30,puStack_28,pbStack_2c,param_2 + 0xf >> 4);
        if (iVar2 != 0) {
          local_20 = param_1;
        }
      }
      puVar1 = local_20;
      __local_unwind2((int)&pvStack_14,-1);
    }
    else {
      if (param_2 == 0) {
        param_2 = 1;
      }
      ExceptionList = &pvStack_14;
      puVar1 = HeapReAlloc(DAT_1003d958,0x10,param_1,param_2 + 0xf & 0xfffffff0);
    }
  }
  else {
    puVar1 = (undefined *)0x0;
  }
  ExceptionList = pvStack_14;
  return puVar1;
}



/* FUN_1000d831 @ 1000d831 (11 bytes) */

void FUN_1000d831(void)

{
  FUN_1000d1a0(9);
  return;
}



/* FUN_1000d83c @ 1000d83c (60 bytes) */

undefined4 FUN_1000d83c(void)

{
  LPVOID pvVar1;
  int unaff_EBP;
  
  if (*(int *)(unaff_EBP + -0x20) == 0) {
    if (*(int *)(unaff_EBP + 0xc) == 0) {
      *(undefined4 *)(unaff_EBP + 0xc) = 1;
    }
    *(uint *)(unaff_EBP + 0xc) = *(int *)(unaff_EBP + 0xc) + 0xfU & 0xfffffff0;
    pvVar1 = HeapReAlloc(DAT_1003d958,0x10,*(LPVOID *)(unaff_EBP + 8),*(SIZE_T *)(unaff_EBP + 0xc));
    *(LPVOID *)(unaff_EBP + -0x1c) = pvVar1;
  }
  ExceptionList = *(void **)(unaff_EBP + -0x10);
  return *(undefined4 *)(unaff_EBP + -0x1c);
}



/* FUN_1000d92a @ 1000d92a (11 bytes) */

void FUN_1000d92a(void)

{
  FUN_1000d1a0(9);
  return;
}



/* FUN_1000d935 @ 1000d935 (53 bytes) */

undefined4 FUN_1000d935(void)

{
  LPVOID pvVar1;
  int unaff_EBP;
  
  if (*(int *)(unaff_EBP + -0x28) == 0) {
    pvVar1 = HeapReAlloc(DAT_1003d958,0x10,*(LPVOID *)(unaff_EBP + 8),*(SIZE_T *)(unaff_EBP + 0xc));
    *(LPVOID *)(unaff_EBP + -0x1c) = pvVar1;
  }
  ExceptionList = *(void **)(unaff_EBP + -0x10);
  return *(undefined4 *)(unaff_EBP + -0x1c);
}



/* FUN_1000d9a0 @ 1000d9a0 (1024 bytes) */

void __thiscall FUN_1000d9a0(void *this,int *param_1,void *param_2)

{
  int iVar1;
  void *extraout_ECX;
  void *extraout_ECX_00;
  void *local_4c;
  void *local_48;
  void *local_44;
  void *local_40;
  int local_3c;
  void *local_38;
  byte *local_34;
  uint *local_30;
  uint *local_2c;
  int *local_28;
  void *local_24;
  void *local_20;
  void *pvStack_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_10034fe0;
  puStack_10 = &LAB_1000d4d8;
  pvStack_14 = ExceptionList;
  local_20 = param_2;
  if (param_1 == (int *)0x0) {
    ExceptionList = &pvStack_14;
    __malloc_base(param_2);
    FUN_1000de22();
    return;
  }
  if (param_2 == (void *)0x0) {
    ExceptionList = &pvStack_14;
    FUN_1000d1e0((undefined *)param_1);
    FUN_1000de22();
    return;
  }
  ExceptionList = &pvStack_14;
  if (DAT_1003d968 != 3) {
    ExceptionList = &pvStack_14;
    if (DAT_1003d968 != 2) {
      while( true ) {
        local_28 = (LPVOID)0x0;
        if (param_2 < (void *)0xffffffe1) {
          if (param_2 == (void *)0x0) {
            param_2 = (void *)0x1;
          }
          param_2 = (void *)((int)param_2 + 0xfU & 0xfffffff0);
          local_28 = HeapReAlloc(DAT_1003d958,0,param_1,(SIZE_T)param_2);
        }
        if ((local_28 != (LPVOID)0x0) || (DAT_1003c15c == 0)) break;
        iVar1 = __callnewh((size_t)param_2);
        if (iVar1 == 0) {
          FUN_1000de22();
          return;
        }
      }
      FUN_1000de22();
      return;
    }
    ExceptionList = &pvStack_14;
    if (param_2 < (void *)0xffffffe1) {
      if (param_2 == (void *)0x0) {
        param_2 = (void *)0x10;
        ExceptionList = &pvStack_14;
      }
      else {
        param_2 = (void *)((int)param_2 + 0xfU & 0xfffffff0);
        ExceptionList = &pvStack_14;
      }
    }
    while( true ) {
      local_28 = (int *)0x0;
      if (param_2 < (void *)0xffffffe1) {
        FUN_1000d100(this,9);
        local_8 = 1;
        local_34 = (byte *)FUN_10010130((undefined *)param_1,&local_3c,(uint *)&local_30);
        if (local_34 == (byte *)0x0) {
          local_28 = HeapReAlloc(DAT_1003d958,0,param_1,(SIZE_T)param_2);
        }
        else {
          if (param_2 < DAT_1003a13c) {
            iVar1 = FUN_100108a0(local_3c,local_30,local_34,(uint)param_2 >> 4);
            if (iVar1 == 0) {
              local_28 = FUN_10010230((uint)param_2 >> 4);
              if (local_28 != (int *)0x0) {
                local_38 = (void *)((uint)*local_34 << 4);
                if (local_38 < param_2) {
                  local_48 = local_38;
                }
                else {
                  local_48 = param_2;
                }
                FUN_10007140(local_28,param_1,(uint)local_48);
                FUN_100101c0(local_3c,(int)local_30,local_34);
              }
            }
            else {
              local_28 = param_1;
            }
          }
          if ((local_28 == (int *)0x0) &&
             (local_28 = HeapAlloc(DAT_1003d958,0,(SIZE_T)param_2), local_28 != (int *)0x0)) {
            local_38 = (void *)((uint)*local_34 << 4);
            if (local_38 < param_2) {
              local_4c = local_38;
            }
            else {
              local_4c = param_2;
            }
            FUN_10007140(local_28,param_1,(uint)local_4c);
            FUN_100101c0(local_3c,(int)local_30,local_34);
          }
        }
        local_8 = 0xffffffff;
        FUN_1000dd7f();
      }
      if ((local_28 != (int *)0x0) || (DAT_1003c15c == 0)) break;
      iVar1 = __callnewh((size_t)param_2);
      this = extraout_ECX_00;
      if (iVar1 == 0) {
        FUN_1000de22();
        return;
      }
    }
    FUN_1000de22();
    return;
  }
  while( true ) {
    local_28 = (int *)0x0;
    if (param_2 < (void *)0xffffffe1) {
      FUN_1000d100(this,9);
      local_8 = 0;
      local_2c = (uint *)FUN_1000e110((int)param_1);
      if (local_2c != (uint *)0x0) {
        if (param_2 <= DAT_1003d954) {
          iVar1 = FUN_1000eff0(local_2c,(int)param_1,(int)param_2);
          if (iVar1 == 0) {
            local_28 = FUN_1000e7b0((int)param_2);
            if (local_28 != (int *)0x0) {
              local_24 = (void *)(param_1[-1] - 1);
              if (local_24 < param_2) {
                local_40 = local_24;
              }
              else {
                local_40 = param_2;
              }
              FUN_10007140(local_28,param_1,(uint)local_40);
              local_2c = (uint *)FUN_1000e110((int)param_1);
              FUN_1000e1d0(local_2c,(int)param_1);
            }
          }
          else {
            local_28 = param_1;
          }
        }
        if (local_28 == (int *)0x0) {
          if (param_2 == (void *)0x0) {
            param_2 = (void *)0x1;
          }
          local_44 = (void *)((int)param_2 + 0xfU & 0xfffffff0);
          local_28 = HeapAlloc(DAT_1003d958,0,(SIZE_T)local_44);
          if (local_28 != (int *)0x0) {
            local_24 = (void *)(param_1[-1] - 1);
            if (local_24 < local_44) {
              local_44 = local_24;
            }
            FUN_10007140(local_28,param_1,(uint)local_44);
            FUN_1000e1d0(local_2c,(int)param_1);
          }
        }
      }
      local_8 = 0xffffffff;
      FUN_1000db68();
      FUN_1000db73();
      return;
    }
    if (DAT_1003c15c == 0) break;
    iVar1 = __callnewh((size_t)param_2);
    this = extraout_ECX;
    if (iVar1 == 0) {
      FUN_1000de22();
      return;
    }
  }
  FUN_1000de22();
  return;
}



/* FUN_1000db68 @ 1000db68 (11 bytes) */

void FUN_1000db68(void)

{
  FUN_1000d1a0(9);
  return;
}



/* FUN_1000db73 @ 1000db73 (108 bytes) */

void FUN_1000db73(void)

{
  uint uVar1;
  int *piVar2;
  LPVOID pvVar3;
  int iVar4;
  void *this;
  int unaff_EBP;
  
  if (*(int *)(unaff_EBP + -0x28) == 0) {
    if (*(int *)(unaff_EBP + 0xc) == 0) {
      *(undefined4 *)(unaff_EBP + 0xc) = 1;
    }
    *(uint *)(unaff_EBP + 0xc) = *(int *)(unaff_EBP + 0xc) + 0xfU & 0xfffffff0;
    pvVar3 = HeapReAlloc(DAT_1003d958,0,*(LPVOID *)(unaff_EBP + 8),*(SIZE_T *)(unaff_EBP + 0xc));
    *(LPVOID *)(unaff_EBP + -0x24) = pvVar3;
  }
  do {
    if ((*(int *)(unaff_EBP + -0x24) != 0) || (DAT_1003c15c == 0)) {
      FUN_1000de22();
      return;
    }
    iVar4 = __callnewh(*(size_t *)(unaff_EBP + 0xc));
    if (iVar4 == 0) {
      FUN_1000de22();
      return;
    }
    *(undefined4 *)(unaff_EBP + -0x24) = 0;
  } while (0xffffffe0 < *(uint *)(unaff_EBP + 0xc));
  FUN_1000d100(this,9);
  *(undefined4 *)(unaff_EBP + -4) = 0;
  uVar1 = FUN_1000e110(*(int *)(unaff_EBP + 8));
  *(uint *)(unaff_EBP + -0x28) = uVar1;
  if (*(int *)(unaff_EBP + -0x28) != 0) {
    if (*(uint *)(unaff_EBP + 0xc) <= DAT_1003d954) {
      iVar4 = FUN_1000eff0(*(uint **)(unaff_EBP + -0x28),*(int *)(unaff_EBP + 8),
                           *(int *)(unaff_EBP + 0xc));
      if (iVar4 == 0) {
        piVar2 = FUN_1000e7b0(*(int *)(unaff_EBP + 0xc));
        *(int **)(unaff_EBP + -0x24) = piVar2;
        if (*(int *)(unaff_EBP + -0x24) != 0) {
          *(int *)(unaff_EBP + -0x20) = *(int *)(*(int *)(unaff_EBP + 8) + -4) + -1;
          if (*(uint *)(unaff_EBP + -0x20) < *(uint *)(unaff_EBP + 0xc)) {
            *(undefined4 *)(unaff_EBP + -0x3c) = *(undefined4 *)(unaff_EBP + -0x20);
          }
          else {
            *(undefined4 *)(unaff_EBP + -0x3c) = *(undefined4 *)(unaff_EBP + 0xc);
          }
          FUN_10007140(*(undefined4 **)(unaff_EBP + -0x24),*(undefined4 **)(unaff_EBP + 8),
                       *(uint *)(unaff_EBP + -0x3c));
          uVar1 = FUN_1000e110(*(int *)(unaff_EBP + 8));
          *(uint *)(unaff_EBP + -0x28) = uVar1;
          FUN_1000e1d0(*(uint **)(unaff_EBP + -0x28),*(int *)(unaff_EBP + 8));
        }
      }
      else {
        *(undefined4 *)(unaff_EBP + -0x24) = *(undefined4 *)(unaff_EBP + 8);
      }
    }
    if (*(int *)(unaff_EBP + -0x24) == 0) {
      if (*(int *)(unaff_EBP + 0xc) == 0) {
        *(undefined4 *)(unaff_EBP + 0xc) = 1;
      }
      *(uint *)(unaff_EBP + 0xc) = *(int *)(unaff_EBP + 0xc) + 0xfU & 0xfffffff0;
      pvVar3 = HeapAlloc(DAT_1003d958,0,*(SIZE_T *)(unaff_EBP + 0xc));
      *(LPVOID *)(unaff_EBP + -0x24) = pvVar3;
      if (*(int *)(unaff_EBP + -0x24) != 0) {
        *(int *)(unaff_EBP + -0x20) = *(int *)(*(int *)(unaff_EBP + 8) + -4) + -1;
        if (*(uint *)(unaff_EBP + -0x20) < *(uint *)(unaff_EBP + 0xc)) {
          *(undefined4 *)(unaff_EBP + -0x40) = *(undefined4 *)(unaff_EBP + -0x20);
        }
        else {
          *(undefined4 *)(unaff_EBP + -0x40) = *(undefined4 *)(unaff_EBP + 0xc);
        }
        FUN_10007140(*(undefined4 **)(unaff_EBP + -0x24),*(undefined4 **)(unaff_EBP + 8),
                     *(uint *)(unaff_EBP + -0x40));
        FUN_1000e1d0(*(uint **)(unaff_EBP + -0x28),*(int *)(unaff_EBP + 8));
      }
    }
  }
  *(undefined4 *)(unaff_EBP + -4) = 0xffffffff;
  FUN_1000db68();
  FUN_1000db73();
  return;
}



/* FUN_1000dd7f @ 1000dd7f (11 bytes) */

void FUN_1000dd7f(void)

{
  FUN_1000d1a0(9);
  return;
}



/* FUN_1000de22 @ 1000de22 (17 bytes) */

void FUN_1000de22(void)

{
  int unaff_EBP;
  
  ExceptionList = *(void **)(unaff_EBP + -0x10);
  return;
}



/* __heapchk @ 1000de40 (98 bytes) */

/* Library Function - Single Match
    __heapchk
   
   Library: Visual Studio 2003 Debug */

int __cdecl __heapchk(void)

{
  int iVar1;
  BOOL BVar2;
  DWORD DVar3;
  DWORD *pDVar4;
  void *in_ECX;
  int local_20;
  void *pvStack_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_10034ff8;
  puStack_10 = &LAB_1000d4d8;
  pvStack_14 = ExceptionList;
  local_20 = -2;
  if (DAT_1003d968 == 3) {
    ExceptionList = &pvStack_14;
    FUN_1000d100(in_ECX,9);
    local_8 = 0;
    FUN_1000f710();
    local_8 = 0xffffffff;
    FUN_1000dea2();
    iVar1 = thunk_FUN_1000def2();
    return iVar1;
  }
  if (DAT_1003d968 == 2) {
    ExceptionList = &pvStack_14;
    FUN_1000d100(in_ECX,9);
    local_8 = 1;
    FUN_10010a10();
    local_8 = 0xffffffff;
    FUN_1000dee7();
    iVar1 = FUN_1000def2();
    return iVar1;
  }
  ExceptionList = &pvStack_14;
  BVar2 = HeapValidate(DAT_1003d958,0,(LPCVOID)0x0);
  if (BVar2 == 0) {
    DVar3 = GetLastError();
    if (DVar3 == 0x78) {
      pDVar4 = FUN_10012830();
      *pDVar4 = 0x78;
      pDVar4 = FUN_10012820();
      *pDVar4 = 0x28;
    }
    else {
      local_20 = -4;
    }
  }
  ExceptionList = pvStack_14;
  return local_20;
}



/* FUN_1000dea2 @ 1000dea2 (11 bytes) */

void FUN_1000dea2(void)

{
  FUN_1000d1a0(9);
  return;
}



/* FUN_1000dee7 @ 1000dee7 (11 bytes) */

void FUN_1000dee7(void)

{
  FUN_1000d1a0(9);
  return;
}



/* FUN_1000def2 @ 1000def2 (82 bytes) */

undefined4 FUN_1000def2(void)

{
  BOOL BVar1;
  DWORD DVar2;
  DWORD *pDVar3;
  int unaff_EBP;
  
  BVar1 = HeapValidate(DAT_1003d958,0,(LPCVOID)0x0);
  if (BVar1 == 0) {
    DVar2 = GetLastError();
    if (DVar2 == 0x78) {
      pDVar3 = FUN_10012830();
      *pDVar3 = 0x78;
      pDVar3 = FUN_10012820();
      *pDVar3 = 0x28;
    }
    else {
      *(undefined4 *)(unaff_EBP + -0x1c) = 0xfffffffc;
    }
  }
  ExceptionList = *(void **)(unaff_EBP + -0x10);
  return *(undefined4 *)(unaff_EBP + -0x1c);
}



/* __heapset @ 1000df50 (10 bytes) */

/* Library Function - Single Match
    __heapset
   
   Library: Visual Studio 2003 Debug */

int __cdecl __heapset(uint _Fill)

{
  int iVar1;
  
  iVar1 = __heapchk();
  return iVar1;
}



/* FUN_1000df60 @ 1000df60 (39 bytes) */

undefined4 FUN_1000df60(void)

{
  undefined4 uVar1;
  
  if (DAT_1003d968 == 3) {
    uVar1 = DAT_1003d954;
  }
  else if (DAT_1003d968 == 2) {
    uVar1 = DAT_1003a13c;
  }
  else {
    uVar1 = 0;
  }
  return uVar1;
}



/* FUN_1000df90 @ 1000df90 (266 bytes) */

undefined4 __cdecl FUN_1000df90(uint param_1)

{
  bool bVar1;
  undefined4 uVar2;
  undefined3 extraout_var;
  undefined **ppuVar3;
  uint uVar4;
  uint local_8;
  
  if (DAT_1003d968 == 3) {
    if (param_1 < 0x3f9) {
      DAT_1003d954 = param_1;
      uVar2 = 1;
    }
    else {
      uVar2 = 0;
    }
  }
  else if (DAT_1003d968 == 2) {
    uVar4 = param_1 + 0xf & 0xfffffff0;
    if (uVar4 < 0x781) {
      uVar2 = 1;
      DAT_1003a13c = uVar4;
    }
    else {
      uVar2 = 0;
    }
  }
  else {
    if ((DAT_1003d968 == 1) && (param_1 != 0)) {
      FUN_1000c8c0(&local_8);
      if ((local_8 & 0xff) < 6) {
        uVar4 = param_1 + 0xf & 0xfffffff0;
        if ((uVar4 < 0x781) && (ppuVar3 = FUN_1000fd70(), ppuVar3 != (undefined **)0x0)) {
          DAT_1003a13c = uVar4;
          DAT_1003d968 = 2;
          return 1;
        }
      }
      else if ((param_1 < 0x3f9) &&
              (bVar1 = ___sbh_heap_init(param_1), CONCAT31(extraout_var,bVar1) != 0)) {
        DAT_1003d954 = param_1;
        DAT_1003d968 = 3;
        return 1;
      }
    }
    uVar2 = 0;
  }
  return uVar2;
}



/* ___sbh_heap_init @ 1000e0a0 (98 bytes) */

/* Library Function - Single Match
    ___sbh_heap_init
   
   Libraries: Visual Studio 2003 Debug, Visual Studio 2005 Debug, Visual Studio 2008 Debug */

bool __cdecl ___sbh_heap_init(undefined4 param_1)

{
  DAT_1003d950 = HeapAlloc(DAT_1003d958,0,0x140);
  if (DAT_1003d950 != (LPVOID)0x0) {
    DAT_1003d954 = param_1;
    DAT_1003d948 = 0;
    DAT_1003d94c = 0;
    DAT_1003d928 = 0x10;
    DAT_1003d940 = DAT_1003d950;
  }
  return DAT_1003d950 != (LPVOID)0x0;
}



/* FUN_1000e110 @ 1000e110 (85 bytes) */

uint __cdecl FUN_1000e110(int param_1)

{
  uint local_c;
  
  local_c = DAT_1003d950;
  while( true ) {
    if (DAT_1003d950 + DAT_1003d94c * 0x14 <= local_c) {
      return 0;
    }
    if ((uint)(param_1 - *(int *)(local_c + 0xc)) < 0x100000) break;
    local_c = local_c + 0x14;
  }
  return local_c;
}



/* FUN_1000e170 @ 1000e170 (95 bytes) */

undefined4 __cdecl FUN_1000e170(int param_1,int param_2)

{
  uint uVar1;
  undefined4 local_10;
  
  uVar1 = param_2 - *(int *)(param_1 + 0xc);
  if ((((*(uint *)(param_1 + 8) & 0x80000000U >> ((byte)(uVar1 >> 0xf) & 0x1f)) == 0) &&
      ((uVar1 & 0xf) == 0)) && ((uVar1 & 0xfff) != 0)) {
    local_10 = 1;
  }
  else {
    local_10 = 0;
  }
  return local_10;
}



/* FUN_1000e1d0 @ 1000e1d0 (1500 bytes) */

void __cdecl FUN_1000e1d0(uint *param_1,int param_2)

{
  int *piVar1;
  int *piVar2;
  char cVar3;
  uint uVar4;
  uint uVar5;
  uint uVar6;
  uint *puVar7;
  byte bVar8;
  uint uVar9;
  uint local_34;
  uint local_30;
  uint local_2c;
  uint local_28;
  uint *local_20;
  
  uVar4 = param_1[4];
  uVar9 = param_2 - param_1[3] >> 0xf;
  piVar2 = (int *)(uVar4 + 0x144 + uVar9 * 0x204);
  local_20 = (uint *)(param_2 + -4);
  local_34 = *local_20 - 1;
  if ((local_34 & 1) == 0) {
    puVar7 = (uint *)((int)local_20 + local_34);
    uVar5 = *puVar7;
    uVar6 = *(uint *)(param_2 + -8);
    if ((uVar5 & 1) == 0) {
      local_28 = ((int)uVar5 >> 4) - 1;
      if (0x3f < local_28) {
        local_28 = 0x3f;
      }
      if (puVar7[1] == puVar7[2]) {
        bVar8 = (byte)local_28;
        if (local_28 < 0x20) {
          *(uint *)(uVar4 + 0x44 + uVar9 * 4) =
               *(uint *)(uVar4 + 0x44 + uVar9 * 4) & ~(0x80000000U >> (bVar8 & 0x1f));
          *(char *)(uVar4 + local_28 + 4) = *(char *)(uVar4 + local_28 + 4) + -1;
          if (*(char *)(uVar4 + local_28 + 4) == '\0') {
            *param_1 = *param_1 & ~(0x80000000U >> (bVar8 & 0x1f));
          }
        }
        else {
          *(uint *)(uVar4 + 0xc4 + uVar9 * 4) =
               *(uint *)(uVar4 + 0xc4 + uVar9 * 4) & ~(0x80000000U >> (bVar8 - 0x20 & 0x1f));
          *(char *)(uVar4 + local_28 + 4) = *(char *)(uVar4 + local_28 + 4) + -1;
          if (*(char *)(uVar4 + local_28 + 4) == '\0') {
            param_1[1] = param_1[1] & ~(0x80000000U >> (bVar8 - 0x20 & 0x1f));
          }
        }
      }
      *(uint *)(puVar7[2] + 4) = puVar7[1];
      *(uint *)(puVar7[1] + 8) = puVar7[2];
      local_34 = local_34 + uVar5;
    }
    local_2c = ((int)local_34 >> 4) - 1;
    if (0x3f < local_2c) {
      local_2c = 0x3f;
    }
    if ((uVar6 & 1) == 0) {
      local_20 = (uint *)((int)local_20 - uVar6);
      local_30 = ((int)uVar6 >> 4) - 1;
      if (0x3f < local_30) {
        local_30 = 0x3f;
      }
      local_34 = local_34 + uVar6;
      local_2c = ((int)local_34 >> 4) - 1;
      if (0x3f < local_2c) {
        local_2c = 0x3f;
      }
      if (local_30 != local_2c) {
        if (local_20[1] == local_20[2]) {
          bVar8 = (byte)local_30;
          if (local_30 < 0x20) {
            *(uint *)(uVar4 + 0x44 + uVar9 * 4) =
                 *(uint *)(uVar4 + 0x44 + uVar9 * 4) & ~(0x80000000U >> (bVar8 & 0x1f));
            *(char *)(uVar4 + local_30 + 4) = *(char *)(uVar4 + local_30 + 4) + -1;
            if (*(char *)(uVar4 + local_30 + 4) == '\0') {
              *param_1 = *param_1 & ~(0x80000000U >> (bVar8 & 0x1f));
            }
          }
          else {
            *(uint *)(uVar4 + 0xc4 + uVar9 * 4) =
                 *(uint *)(uVar4 + 0xc4 + uVar9 * 4) & ~(0x80000000U >> (bVar8 - 0x20 & 0x1f));
            *(char *)(uVar4 + local_30 + 4) = *(char *)(uVar4 + local_30 + 4) + -1;
            if (*(char *)(uVar4 + local_30 + 4) == '\0') {
              param_1[1] = param_1[1] & ~(0x80000000U >> (bVar8 - 0x20 & 0x1f));
            }
          }
        }
        *(uint *)(local_20[2] + 4) = local_20[1];
        *(uint *)(local_20[1] + 8) = local_20[2];
      }
    }
    if (((uVar6 & 1) != 0) || (local_30 != local_2c)) {
      piVar1 = piVar2 + local_2c * 2;
      local_20[1] = piVar1[1];
      local_20[2] = (uint)piVar1;
      piVar1[1] = (int)local_20;
      *(uint **)(local_20[1] + 8) = local_20;
      if (local_20[1] == local_20[2]) {
        bVar8 = (byte)local_2c;
        if (local_2c < 0x20) {
          cVar3 = *(char *)(uVar4 + local_2c + 4);
          *(char *)(uVar4 + local_2c + 4) = *(char *)(uVar4 + local_2c + 4) + '\x01';
          if (cVar3 == '\0') {
            *param_1 = *param_1 | 0x80000000U >> (bVar8 & 0x1f);
          }
          *(uint *)(uVar4 + 0x44 + uVar9 * 4) =
               *(uint *)(uVar4 + 0x44 + uVar9 * 4) | 0x80000000U >> (bVar8 & 0x1f);
        }
        else {
          cVar3 = *(char *)(uVar4 + local_2c + 4);
          *(char *)(uVar4 + local_2c + 4) = *(char *)(uVar4 + local_2c + 4) + '\x01';
          if (cVar3 == '\0') {
            param_1[1] = param_1[1] | 0x80000000U >> (bVar8 - 0x20 & 0x1f);
          }
          *(uint *)(uVar4 + 0xc4 + uVar9 * 4) =
               *(uint *)(uVar4 + 0xc4 + uVar9 * 4) | 0x80000000U >> (bVar8 - 0x20 & 0x1f);
        }
      }
    }
    *local_20 = local_34;
    *(uint *)((int)local_20 + (local_34 - 4)) = local_34;
    *piVar2 = *piVar2 + -1;
    if (*piVar2 == 0) {
      if (DAT_1003d948 != (uint *)0x0) {
        VirtualFree((LPVOID)(DAT_1003d948[3] + DAT_1003d93c * 0x8000),0x8000,0x4000);
        DAT_1003d948[2] = DAT_1003d948[2] | 0x80000000U >> ((byte)DAT_1003d93c & 0x1f);
        *(undefined4 *)(DAT_1003d948[4] + 0xc4 + DAT_1003d93c * 4) = 0;
        *(char *)(DAT_1003d948[4] + 0x43) = *(char *)(DAT_1003d948[4] + 0x43) + -1;
        if (*(char *)(DAT_1003d948[4] + 0x43) == '\0') {
          DAT_1003d948[1] = DAT_1003d948[1] & 0xfffffffe;
        }
        if (DAT_1003d948[2] == 0xffffffff) {
          VirtualFree((LPVOID)DAT_1003d948[3],0,0x8000);
          HeapFree(DAT_1003d958,0,(LPVOID)DAT_1003d948[4]);
          FUN_10006da0(DAT_1003d948,DAT_1003d948 + 5,
                       (DAT_1003d950 + DAT_1003d94c * 0x14) - (int)(DAT_1003d948 + 5));
          DAT_1003d94c = DAT_1003d94c + -1;
          if (DAT_1003d948 < param_1) {
            param_1 = param_1 + -5;
          }
          DAT_1003d940 = DAT_1003d950;
        }
      }
      DAT_1003d948 = param_1;
      DAT_1003d93c = uVar9;
    }
  }
  return;
}



/* FUN_1000e7b0 @ 1000e7b0 (1334 bytes) */

int * __cdecl FUN_1000e7b0(int param_1)

{
  int *piVar1;
  int *piVar2;
  char cVar3;
  int *piVar4;
  int iVar5;
  byte bVar6;
  uint *puVar7;
  int *piVar8;
  uint uVar9;
  uint local_38;
  int local_34;
  uint local_28;
  int local_24;
  uint local_20;
  uint *local_1c;
  int local_18;
  
  puVar7 = DAT_1003d950 + DAT_1003d94c * 5;
  uVar9 = param_1 + 0x17U & 0xfffffff0;
  iVar5 = ((int)(param_1 + 0x17U) >> 4) + -1;
  bVar6 = (byte)iVar5;
  if (iVar5 < 0x20) {
    local_28 = 0xffffffff >> (bVar6 & 0x1f);
    local_38 = 0xffffffff;
  }
  else {
    local_28 = 0;
    local_38 = 0xffffffff >> (bVar6 - 0x20 & 0x1f);
  }
  for (local_1c = DAT_1003d940;
      (local_1c < puVar7 && ((local_28 & *local_1c) == 0 && (local_38 & local_1c[1]) == 0));
      local_1c = local_1c + 5) {
  }
  if (local_1c == puVar7) {
    for (local_1c = DAT_1003d950;
        (local_1c < DAT_1003d940 && ((local_28 & *local_1c) == 0 && (local_38 & local_1c[1]) == 0));
        local_1c = local_1c + 5) {
    }
    if (local_1c == DAT_1003d940) {
      for (; (local_1c < puVar7 && (local_1c[2] == 0)); local_1c = local_1c + 5) {
      }
      if (local_1c == puVar7) {
        for (local_1c = DAT_1003d950; (local_1c < DAT_1003d940 && (local_1c[2] == 0));
            local_1c = local_1c + 5) {
        }
        if ((local_1c == DAT_1003d940) && (local_1c = FUN_1000ecf0(), local_1c == (uint *)0x0)) {
          return (int *)0x0;
        }
      }
      iVar5 = FUN_1000ee00((int)local_1c);
      *(int *)local_1c[4] = iVar5;
      if (*(int *)local_1c[4] == -1) {
        return (int *)0x0;
      }
    }
  }
  DAT_1003d940 = local_1c;
  piVar4 = (int *)local_1c[4];
  local_34 = *piVar4;
  if ((local_34 == -1) ||
     ((local_28 & piVar4[local_34 + 0x11]) == 0 && (local_38 & piVar4[local_34 + 0x31]) == 0)) {
    local_34 = 0;
    while ((local_28 & piVar4[local_34 + 0x11]) == 0 && (local_38 & piVar4[local_34 + 0x31]) == 0) {
      local_34 = local_34 + 1;
    }
  }
  piVar2 = piVar4 + local_34 * 0x81 + 0x51;
  local_24 = 0;
  local_20 = local_28 & piVar4[local_34 + 0x11];
  if (local_20 == 0) {
    local_24 = 0x20;
    local_20 = local_38 & piVar4[local_34 + 0x31];
  }
  for (; -1 < (int)local_20; local_20 = local_20 << 1) {
    local_24 = local_24 + 1;
  }
  piVar8 = (int *)piVar2[local_24 * 2 + 1];
  iVar5 = *piVar8 - uVar9;
  local_18 = (iVar5 >> 4) + -1;
  if (0x3f < local_18) {
    local_18 = 0x3f;
  }
  if (local_18 != local_24) {
    if (piVar8[1] == piVar8[2]) {
      bVar6 = (byte)local_24;
      if (local_24 < 0x20) {
        piVar4[local_34 + 0x11] = piVar4[local_34 + 0x11] & ~(0x80000000U >> (bVar6 & 0x1f));
        *(char *)((int)piVar4 + local_24 + 4) = *(char *)((int)piVar4 + local_24 + 4) + -1;
        if (*(char *)((int)piVar4 + local_24 + 4) == '\0') {
          *local_1c = *local_1c & ~(0x80000000U >> (bVar6 & 0x1f));
        }
      }
      else {
        piVar4[local_34 + 0x31] = piVar4[local_34 + 0x31] & ~(0x80000000U >> (bVar6 - 0x20 & 0x1f));
        *(char *)((int)piVar4 + local_24 + 4) = *(char *)((int)piVar4 + local_24 + 4) + -1;
        if (*(char *)((int)piVar4 + local_24 + 4) == '\0') {
          local_1c[1] = local_1c[1] & ~(0x80000000U >> (bVar6 - 0x20 & 0x1f));
        }
      }
    }
    *(int *)(piVar8[2] + 4) = piVar8[1];
    *(int *)(piVar8[1] + 8) = piVar8[2];
    if (iVar5 != 0) {
      piVar1 = piVar2 + local_18 * 2;
      piVar8[1] = piVar1[1];
      piVar8[2] = (int)piVar1;
      piVar1[1] = (int)piVar8;
      *(int **)(piVar8[1] + 8) = piVar8;
      if (piVar8[1] == piVar8[2]) {
        bVar6 = (byte)local_18;
        if (local_18 < 0x20) {
          cVar3 = *(char *)((int)piVar4 + local_18 + 4);
          *(char *)((int)piVar4 + local_18 + 4) = *(char *)((int)piVar4 + local_18 + 4) + '\x01';
          if (cVar3 == '\0') {
            *local_1c = *local_1c | 0x80000000U >> (bVar6 & 0x1f);
          }
          piVar4[local_34 + 0x11] = piVar4[local_34 + 0x11] | 0x80000000U >> (bVar6 & 0x1f);
        }
        else {
          cVar3 = *(char *)((int)piVar4 + local_18 + 4);
          *(char *)((int)piVar4 + local_18 + 4) = *(char *)((int)piVar4 + local_18 + 4) + '\x01';
          if (cVar3 == '\0') {
            local_1c[1] = local_1c[1] | 0x80000000U >> (bVar6 - 0x20 & 0x1f);
          }
          piVar4[local_34 + 0x31] = piVar4[local_34 + 0x31] | 0x80000000U >> (bVar6 - 0x20 & 0x1f);
        }
      }
    }
  }
  if (iVar5 != 0) {
    *piVar8 = iVar5;
    *(int *)((int)piVar8 + iVar5 + -4) = iVar5;
  }
  piVar8 = (int *)((int)piVar8 + iVar5);
  *piVar8 = uVar9 + 1;
  *(uint *)((int)piVar8 + (uVar9 - 4)) = uVar9 + 1;
  iVar5 = *piVar2;
  *piVar2 = *piVar2 + 1;
  if (((iVar5 == 0) && (local_1c == DAT_1003d948)) && (local_34 == DAT_1003d93c)) {
    DAT_1003d948 = (uint *)0x0;
  }
  *piVar4 = local_34;
  return piVar8 + 1;
}



/* FUN_1000ecf0 @ 1000ecf0 (271 bytes) */

undefined4 * FUN_1000ecf0(void)

{
  LPVOID pvVar1;
  undefined4 *puVar2;
  
  if (DAT_1003d94c == DAT_1003d928) {
    pvVar1 = HeapReAlloc(DAT_1003d958,0,DAT_1003d950,(DAT_1003d928 + 0x10) * 0x14);
    if (pvVar1 == (LPVOID)0x0) {
      return (undefined4 *)0x0;
    }
    DAT_1003d928 = DAT_1003d928 + 0x10;
    DAT_1003d950 = pvVar1;
  }
  puVar2 = (undefined4 *)((int)DAT_1003d950 + DAT_1003d94c * 0x14);
  pvVar1 = HeapAlloc(DAT_1003d958,8,0x41c4);
  puVar2[4] = pvVar1;
  if (puVar2[4] == 0) {
    puVar2 = (undefined4 *)0x0;
  }
  else {
    pvVar1 = VirtualAlloc((LPVOID)0x0,0x100000,0x2000,4);
    puVar2[3] = pvVar1;
    if (puVar2[3] == 0) {
      HeapFree(DAT_1003d958,0,(LPVOID)puVar2[4]);
      puVar2 = (undefined4 *)0x0;
    }
    else {
      *puVar2 = 0;
      puVar2[1] = 0;
      puVar2[2] = 0xffffffff;
      DAT_1003d94c = DAT_1003d94c + 1;
      *(undefined4 *)puVar2[4] = 0xffffffff;
    }
  }
  return puVar2;
}



/* FUN_1000ee00 @ 1000ee00 (494 bytes) */

int __cdecl FUN_1000ee00(int param_1)

{
  int iVar1;
  int iVar2;
  char cVar3;
  int iVar4;
  LPVOID pvVar5;
  LPVOID lpAddress;
  int local_2c;
  int local_24;
  int local_c;
  LPVOID local_8;
  
  iVar4 = *(int *)(param_1 + 0x10);
  local_c = *(int *)(param_1 + 8);
  local_2c = 0;
  for (; -1 < local_c; local_c = local_c << 1) {
    local_2c = local_2c + 1;
  }
  iVar2 = iVar4 + 0x144 + local_2c * 0x204;
  for (local_24 = 0; local_24 < 0x3f; local_24 = local_24 + 1) {
    iVar1 = iVar2 + local_24 * 8;
    *(int *)(iVar1 + 8) = iVar1;
    *(int *)(iVar1 + 4) = iVar1;
  }
  lpAddress = (LPVOID)(*(int *)(param_1 + 0xc) + local_2c * 0x8000);
  pvVar5 = VirtualAlloc(lpAddress,0x8000,0x1000,4);
  if (pvVar5 == (LPVOID)0x0) {
    local_2c = -1;
  }
  else {
    for (local_8 = lpAddress; local_8 <= (LPVOID)((int)lpAddress + 0x7000U);
        local_8 = (LPVOID)((int)local_8 + 0x1000)) {
      *(undefined4 *)((int)local_8 + 8) = 0xffffffff;
      *(undefined4 *)((int)local_8 + 0xffc) = 0xffffffff;
      *(undefined4 *)((int)local_8 + 0xc) = 0xff0;
      *(int *)((int)local_8 + 0x10) = (int)local_8 + 0x100c;
      *(int *)((int)local_8 + 0x14) = (int)local_8 + -0xff4;
      *(undefined4 *)((int)local_8 + 0xff8) = 0xff0;
    }
    *(int *)(iVar2 + 0x1fc) = (int)lpAddress + 0xc;
    *(int *)(*(int *)(iVar2 + 0x1fc) + 8) = iVar2 + 0x1f8;
    *(int *)(iVar2 + 0x200) = (int)lpAddress + 0x700c;
    *(int *)(*(int *)(iVar2 + 0x200) + 4) = iVar2 + 0x1f8;
    *(undefined4 *)(iVar4 + 0x44 + local_2c * 4) = 0;
    *(undefined4 *)(iVar4 + 0xc4 + local_2c * 4) = 1;
    cVar3 = *(char *)(iVar4 + 0x43);
    *(char *)(iVar4 + 0x43) = *(char *)(iVar4 + 0x43) + '\x01';
    if (cVar3 == '\0') {
      *(uint *)(param_1 + 4) = *(uint *)(param_1 + 4) | 1;
    }
    *(uint *)(param_1 + 8) = *(uint *)(param_1 + 8) & ~(0x80000000U >> ((byte)local_2c & 0x1f));
  }
  return local_2c;
}



/* FUN_1000eff0 @ 1000eff0 (1515 bytes) */

undefined4 __cdecl FUN_1000eff0(uint *param_1,int param_2,int param_3)

{
  int iVar1;
  char cVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  int *piVar6;
  uint *puVar7;
  int iVar8;
  byte bVar9;
  int *piVar10;
  uint uVar11;
  int local_2c;
  uint local_28;
  uint local_24;
  
  uVar5 = param_3 + 0x17U & 0xfffffff0;
  uVar3 = param_1[4];
  uVar11 = param_2 - param_1[3] >> 0xf;
  iVar1 = uVar3 + 0x144 + uVar11 * 0x204;
  piVar6 = (int *)(param_2 + -4);
  local_2c = *piVar6 + -1;
  puVar7 = (uint *)((int)piVar6 + local_2c);
  uVar4 = *puVar7;
  if (local_2c < (int)uVar5) {
    if (((uVar4 & 1) != 0) || ((int)(local_2c + uVar4) < (int)uVar5)) {
      return 0;
    }
    local_24 = ((int)uVar4 >> 4) - 1;
    if (0x3f < local_24) {
      local_24 = 0x3f;
    }
    if (puVar7[1] == puVar7[2]) {
      bVar9 = (byte)local_24;
      if (local_24 < 0x20) {
        *(uint *)(uVar3 + 0x44 + uVar11 * 4) =
             *(uint *)(uVar3 + 0x44 + uVar11 * 4) & ~(0x80000000U >> (bVar9 & 0x1f));
        *(char *)(uVar3 + local_24 + 4) = *(char *)(uVar3 + local_24 + 4) + -1;
        if (*(char *)(uVar3 + local_24 + 4) == '\0') {
          *param_1 = *param_1 & ~(0x80000000U >> (bVar9 & 0x1f));
        }
      }
      else {
        *(uint *)(uVar3 + 0xc4 + uVar11 * 4) =
             *(uint *)(uVar3 + 0xc4 + uVar11 * 4) & ~(0x80000000U >> (bVar9 - 0x20 & 0x1f));
        *(char *)(uVar3 + local_24 + 4) = *(char *)(uVar3 + local_24 + 4) + -1;
        if (*(char *)(uVar3 + local_24 + 4) == '\0') {
          param_1[1] = param_1[1] & ~(0x80000000U >> (bVar9 - 0x20 & 0x1f));
        }
      }
    }
    *(uint *)(puVar7[2] + 4) = puVar7[1];
    *(uint *)(puVar7[1] + 8) = puVar7[2];
    iVar8 = (local_2c + uVar4) - uVar5;
    if (0 < iVar8) {
      piVar10 = (int *)((int)piVar6 + uVar5);
      local_24 = (iVar8 >> 4) - 1;
      if (0x3f < local_24) {
        local_24 = 0x3f;
      }
      iVar1 = iVar1 + local_24 * 8;
      piVar10[1] = *(int *)(iVar1 + 4);
      piVar10[2] = iVar1;
      *(int **)(iVar1 + 4) = piVar10;
      *(int **)(piVar10[1] + 8) = piVar10;
      if (piVar10[1] == piVar10[2]) {
        bVar9 = (byte)local_24;
        if (local_24 < 0x20) {
          cVar2 = *(char *)(uVar3 + local_24 + 4);
          *(char *)(uVar3 + local_24 + 4) = *(char *)(uVar3 + local_24 + 4) + '\x01';
          if (cVar2 == '\0') {
            *param_1 = *param_1 | 0x80000000U >> (bVar9 & 0x1f);
          }
          *(uint *)(uVar3 + 0x44 + uVar11 * 4) =
               *(uint *)(uVar3 + 0x44 + uVar11 * 4) | 0x80000000U >> (bVar9 & 0x1f);
        }
        else {
          cVar2 = *(char *)(uVar3 + local_24 + 4);
          *(char *)(uVar3 + local_24 + 4) = *(char *)(uVar3 + local_24 + 4) + '\x01';
          if (cVar2 == '\0') {
            param_1[1] = param_1[1] | 0x80000000U >> (bVar9 - 0x20 & 0x1f);
          }
          *(uint *)(uVar3 + 0xc4 + uVar11 * 4) =
               *(uint *)(uVar3 + 0xc4 + uVar11 * 4) | 0x80000000U >> (bVar9 - 0x20 & 0x1f);
        }
      }
      *piVar10 = iVar8;
      *(int *)((int)piVar10 + iVar8 + -4) = iVar8;
    }
    *piVar6 = uVar5 + 1;
    *(uint *)((int)piVar6 + (uVar5 - 4)) = uVar5 + 1;
  }
  else if ((int)uVar5 < local_2c) {
    *piVar6 = uVar5 + 1;
    *(uint *)((int)piVar6 + (uVar5 - 4)) = uVar5 + 1;
    piVar6 = (int *)((int)piVar6 + uVar5);
    local_2c = local_2c - uVar5;
    local_28 = (local_2c >> 4) - 1;
    if (0x3f < local_28) {
      local_28 = 0x3f;
    }
    if ((uVar4 & 1) == 0) {
      local_24 = ((int)uVar4 >> 4) - 1;
      if (0x3f < local_24) {
        local_24 = 0x3f;
      }
      if (puVar7[1] == puVar7[2]) {
        bVar9 = (byte)local_24;
        if (local_24 < 0x20) {
          *(uint *)(uVar3 + 0x44 + uVar11 * 4) =
               *(uint *)(uVar3 + 0x44 + uVar11 * 4) & ~(0x80000000U >> (bVar9 & 0x1f));
          *(char *)(uVar3 + local_24 + 4) = *(char *)(uVar3 + local_24 + 4) + -1;
          if (*(char *)(uVar3 + local_24 + 4) == '\0') {
            *param_1 = *param_1 & ~(0x80000000U >> (bVar9 & 0x1f));
          }
        }
        else {
          *(uint *)(uVar3 + 0xc4 + uVar11 * 4) =
               *(uint *)(uVar3 + 0xc4 + uVar11 * 4) & ~(0x80000000U >> (bVar9 - 0x20 & 0x1f));
          *(char *)(uVar3 + local_24 + 4) = *(char *)(uVar3 + local_24 + 4) + -1;
          if (*(char *)(uVar3 + local_24 + 4) == '\0') {
            param_1[1] = param_1[1] & ~(0x80000000U >> (bVar9 - 0x20 & 0x1f));
          }
        }
      }
      *(uint *)(puVar7[2] + 4) = puVar7[1];
      *(uint *)(puVar7[1] + 8) = puVar7[2];
      local_2c = local_2c + uVar4;
      local_28 = (local_2c >> 4) - 1;
      if (0x3f < local_28) {
        local_28 = 0x3f;
      }
    }
    iVar1 = iVar1 + local_28 * 8;
    piVar6[1] = *(int *)(iVar1 + 4);
    piVar6[2] = iVar1;
    *(int **)(iVar1 + 4) = piVar6;
    *(int **)(piVar6[1] + 8) = piVar6;
    if (piVar6[1] == piVar6[2]) {
      bVar9 = (byte)local_28;
      if (local_28 < 0x20) {
        cVar2 = *(char *)(uVar3 + local_28 + 4);
        *(char *)(uVar3 + local_28 + 4) = *(char *)(uVar3 + local_28 + 4) + '\x01';
        if (cVar2 == '\0') {
          *param_1 = *param_1 | 0x80000000U >> (bVar9 & 0x1f);
        }
        *(uint *)(uVar3 + 0x44 + uVar11 * 4) =
             *(uint *)(uVar3 + 0x44 + uVar11 * 4) | 0x80000000U >> (bVar9 & 0x1f);
      }
      else {
        cVar2 = *(char *)(uVar3 + local_28 + 4);
        *(char *)(uVar3 + local_28 + 4) = *(char *)(uVar3 + local_28 + 4) + '\x01';
        if (cVar2 == '\0') {
          param_1[1] = param_1[1] | 0x80000000U >> (bVar9 - 0x20 & 0x1f);
        }
        *(uint *)(uVar3 + 0xc4 + uVar11 * 4) =
             *(uint *)(uVar3 + 0xc4 + uVar11 * 4) | 0x80000000U >> (bVar9 - 0x20 & 0x1f);
      }
    }
    *piVar6 = local_2c;
    *(int *)((int)piVar6 + local_2c + -4) = local_2c;
  }
  return 1;
}



/* FUN_1000f5e0 @ 1000f5e0 (304 bytes) */

void FUN_1000f5e0(void)

{
  if (DAT_1003d948 != (undefined4 *)0x0) {
    VirtualFree((LPVOID)(DAT_1003d948[3] + DAT_1003d93c * 0x8000),0x8000,0x4000);
    DAT_1003d948[2] = DAT_1003d948[2] | 0x80000000U >> ((byte)DAT_1003d93c & 0x1f);
    *(undefined4 *)(DAT_1003d948[4] + 0xc4 + DAT_1003d93c * 4) = 0;
    *(char *)(DAT_1003d948[4] + 0x43) = *(char *)(DAT_1003d948[4] + 0x43) + -1;
    if (*(char *)(DAT_1003d948[4] + 0x43) == '\0') {
      DAT_1003d948[1] = DAT_1003d948[1] & 0xfffffffe;
    }
    if ((DAT_1003d948[2] == -1) && (1 < DAT_1003d94c)) {
      HeapFree(DAT_1003d958,0,(LPVOID)DAT_1003d948[4]);
      FUN_10006da0(DAT_1003d948,DAT_1003d948 + 5,
                   (DAT_1003d950 + DAT_1003d94c * 0x14) - (int)(DAT_1003d948 + 5));
      DAT_1003d94c = DAT_1003d94c + -1;
    }
    DAT_1003d948 = (undefined4 *)0x0;
  }
  return;
}



/* FUN_1000f710 @ 1000f710 (1565 bytes) */

undefined4 FUN_1000f710(void)

{
  LPVOID lp;
  uint uVar1;
  BOOL BVar2;
  undefined4 uVar3;
  uint *puVar4;
  byte bVar5;
  uint *puVar6;
  int local_16c;
  uint local_15c;
  uint local_154;
  int local_150;
  uint local_14c;
  uint local_148;
  int local_144;
  uint *local_140;
  uint *local_138;
  uint *local_134;
  uint local_130;
  uint *local_12c;
  int local_124;
  uint local_120;
  int aiStack_11c [64];
  uint *local_1c;
  int local_18;
  uint *local_14;
  int local_10;
  uint *local_c;
  uint local_8;
  
  BVar2 = IsBadWritePtr(DAT_1003d950,DAT_1003d94c * 0x14);
  if (BVar2 == 0) {
    local_140 = DAT_1003d950;
    for (local_124 = 0; local_124 < DAT_1003d94c; local_124 = local_124 + 1) {
      lp = (LPVOID)local_140[4];
      BVar2 = IsBadWritePtr(lp,0x41c4);
      if (BVar2 != 0) {
        return 0xfffffffe;
      }
      local_12c = (uint *)local_140[3];
      local_1c = (uint *)((int)lp + 0x144);
      local_8 = local_140[2];
      local_148 = 0;
      local_15c = 0;
      for (local_10 = 0; local_10 < 0x20; local_10 = local_10 + 1) {
        local_120 = 0;
        local_154 = 0;
        local_130 = 0;
        for (local_150 = 0; local_150 < 0x40; local_150 = local_150 + 1) {
          aiStack_11c[local_150] = 0;
        }
        if (-1 < (int)local_8) {
          BVar2 = IsBadWritePtr(local_12c,0x8000);
          if (BVar2 != 0) {
            return 0xfffffffc;
          }
          local_c = local_12c;
          for (local_144 = 0; local_144 < 8; local_144 = local_144 + 1) {
            local_134 = local_c + 3;
            puVar6 = local_c + 0x3ff;
            if ((local_c[2] != 0xffffffff) || (*puVar6 != 0xffffffff)) {
              return 0xfffffffb;
            }
            do {
              uVar1 = *local_134;
              if ((uVar1 & 1) == 0) {
                local_150 = ((int)uVar1 >> 4) + -1;
                if (0x3f < local_150) {
                  local_150 = 0x3f;
                }
                aiStack_11c[local_150] = aiStack_11c[local_150] + 1;
                local_14c = uVar1;
              }
              else {
                if (0x400 < (int)(uVar1 - 1)) {
                  return 0xfffffffa;
                }
                local_130 = local_130 + 1;
                local_14c = uVar1 - 1;
              }
              if ((((int)local_14c < 0x10) || ((local_14c & 0xf) != 0)) || (0xff0 < (int)local_14c))
              {
                return 0xfffffff9;
              }
              if (*(uint *)((int)local_134 + (local_14c - 4)) != uVar1) {
                return 0xfffffff8;
              }
              local_134 = (uint *)((int)local_134 + local_14c);
            } while (local_134 < puVar6);
            if (local_134 != puVar6) {
              return 0xfffffff8;
            }
            local_c = local_c + 0x400;
          }
          if (*local_1c != local_130) {
            return 0xfffffff7;
          }
          local_138 = local_1c;
          for (local_18 = 0; local_18 < 0x40; local_18 = local_18 + 1) {
            local_134 = local_138;
            for (local_16c = 0;
                (puVar6 = (uint *)local_134[1], puVar6 != local_138 &&
                (local_16c != aiStack_11c[local_18])); local_16c = local_16c + 1) {
              if ((puVar6 < local_12c) || (local_12c + 0x2000 <= puVar6)) {
                return 0xfffffff6;
              }
              puVar4 = (uint *)(((uint)puVar6 & 0xfffff000) + 0xffc);
              for (local_14 = (uint *)(((uint)puVar6 & 0xfffff000) + 0xc);
                  (local_14 != puVar4 && (local_14 != puVar6));
                  local_14 = (uint *)((int)local_14 + (*local_14 & 0xfffffffe))) {
              }
              if (local_14 == puVar4) {
                return 0xfffffff5;
              }
              local_150 = ((int)*puVar6 >> 4) + -1;
              if (0x3f < local_150) {
                local_150 = 0x3f;
              }
              if (local_150 != local_18) {
                return 0xfffffff4;
              }
              if ((uint *)puVar6[2] != local_134) {
                return 0xfffffff3;
              }
              local_134 = puVar6;
            }
            if (local_16c != 0) {
              bVar5 = (byte)local_18;
              if (local_18 < 0x20) {
                local_120 = local_120 | 0x80000000U >> (bVar5 & 0x1f);
                local_148 = local_148 | 0x80000000U >> (bVar5 & 0x1f);
              }
              else {
                local_154 = local_154 | 0x80000000U >> (bVar5 - 0x20 & 0x1f);
                local_15c = local_15c | 0x80000000U >> (bVar5 - 0x20 & 0x1f);
              }
            }
            if (((uint *)local_134[1] != local_138) || (local_16c != aiStack_11c[local_18])) {
              return 0xfffffff2;
            }
            if ((uint *)local_138[2] != local_134) {
              return 0xfffffff1;
            }
            local_138 = local_138 + 2;
          }
        }
        if ((local_120 != *(uint *)((int)lp + local_10 * 4 + 0x44)) ||
           (local_154 != *(uint *)((int)lp + local_10 * 4 + 0xc4))) {
          return 0xfffffff0;
        }
        local_12c = local_12c + 0x2000;
        local_1c = local_1c + 0x81;
        local_8 = local_8 << 1;
      }
      if ((local_148 != *local_140) || (local_15c != local_140[1])) {
        return 0xffffffef;
      }
      local_140 = local_140 + 5;
    }
    uVar3 = 0;
  }
  else {
    uVar3 = 0xffffffff;
  }
  return uVar3;
}



/* FUN_1000fd30 @ 1000fd30 (10 bytes) */

undefined4 FUN_1000fd30(void)

{
  return DAT_1003a13c;
}



/* FUN_1000fd40 @ 1000fd40 (43 bytes) */

bool __cdecl FUN_1000fd40(int param_1)

{
  uint uVar1;
  
  uVar1 = param_1 + 0xfU & 0xfffffff0;
  if (uVar1 < 0x781) {
    DAT_1003a13c = uVar1;
  }
  return uVar1 < 0x781;
}



/* FUN_1000fd70 @ 1000fd70 (478 bytes) */

undefined ** FUN_1000fd70(void)

{
  LPVOID pvVar1;
  undefined **local_10;
  int local_c;
  undefined4 *local_8;
  
  if (DAT_10038128 == -1) {
    local_10 = &PTR_LOOP_10038118;
  }
  else {
    local_10 = HeapAlloc(DAT_1003d958,0,0x2020);
    if (local_10 == (undefined **)0x0) {
      return (undefined **)0x0;
    }
  }
  local_8 = VirtualAlloc((LPVOID)0x0,0x400000,0x2000,4);
  if (local_8 != (undefined4 *)0x0) {
    pvVar1 = VirtualAlloc(local_8,0x10000,0x1000,4);
    if (pvVar1 != (LPVOID)0x0) {
      if (local_10 == &PTR_LOOP_10038118) {
        if (PTR_LOOP_10038118 == (undefined *)0x0) {
          PTR_LOOP_10038118 = (undefined *)&PTR_LOOP_10038118;
        }
        if (PTR_LOOP_1003811c == (undefined *)0x0) {
          PTR_LOOP_1003811c = (undefined *)&PTR_LOOP_10038118;
        }
      }
      else {
        *local_10 = (undefined *)&PTR_LOOP_10038118;
        local_10[1] = PTR_LOOP_1003811c;
        PTR_LOOP_1003811c = (undefined *)local_10;
        *(undefined ***)local_10[1] = local_10;
      }
      local_10[4] = (undefined *)local_8;
      local_10[5] = (undefined *)(local_8 + 0x100000);
      local_10[2] = (undefined *)(local_10 + 6);
      local_10[3] = (undefined *)(local_10 + 0x26);
      for (local_c = 0; local_c < 0x400; local_c = local_c + 1) {
        if (local_c < 0x10) {
          local_10[local_c * 2 + 6] = (undefined *)0xf0;
        }
        else {
          local_10[local_c * 2 + 6] = (undefined *)0xffffffff;
        }
        local_10[local_c * 2 + 7] = (undefined *)0xf1;
      }
      _memset(local_8,0,0x10000);
      for (; local_8 < local_10[4] + 0x10000; local_8 = local_8 + 0x400) {
        *local_8 = local_8 + 2;
        local_8[1] = 0xf0;
        *(undefined1 *)(local_8 + 0x3e) = 0xff;
      }
      return local_10;
    }
    VirtualFree(local_8,0,0x8000);
  }
  if (local_10 != &PTR_LOOP_10038118) {
    HeapFree(DAT_1003d958,0,local_10);
  }
  return (undefined **)0x0;
}



/* FUN_1000ff50 @ 1000ff50 (115 bytes) */

void __cdecl FUN_1000ff50(undefined **param_1)

{
  VirtualFree(param_1[4],0,0x8000);
  if ((undefined **)PTR_LOOP_1003a138 == param_1) {
    PTR_LOOP_1003a138 = param_1[1];
  }
  if (param_1 == &PTR_LOOP_10038118) {
    DAT_10038128 = 0xffffffff;
  }
  else {
    *(undefined **)param_1[1] = *param_1;
    *(undefined **)(*param_1 + 4) = param_1[1];
    HeapFree(DAT_1003d958,0,param_1);
  }
  return;
}



/* FUN_1000ffd0 @ 1000ffd0 (343 bytes) */

void __cdecl FUN_1000ffd0(int param_1)

{
  undefined **ppuVar1;
  BOOL BVar2;
  undefined **local_18;
  int local_14;
  int local_10;
  undefined **local_8;
  
  local_18 = (undefined **)PTR_LOOP_1003811c;
  do {
    ppuVar1 = local_18;
    if (local_18[4] != (undefined *)0xffffffff) {
      local_14 = 0;
      local_8 = local_18 + 0x804;
      for (local_10 = 0x3ff; -1 < local_10; local_10 = local_10 + -1) {
        if ((*local_8 == (undefined *)0xf0) &&
           (BVar2 = VirtualFree(local_18[4] + local_10 * 0x1000,0x1000,0x4000), BVar2 != 0)) {
          *local_8 = (undefined *)0xffffffff;
          DAT_1003c164 = DAT_1003c164 + -1;
          if ((local_18[3] == (undefined *)0x0) || (local_8 < local_18[3])) {
            local_18[3] = (undefined *)local_8;
          }
          local_14 = local_14 + 1;
          param_1 = param_1 + -1;
          if (param_1 == 0) break;
        }
        local_8 = local_8 + -2;
      }
      ppuVar1 = (undefined **)local_18[1];
      if ((local_14 != 0) && (local_18[6] == (undefined *)0xffffffff)) {
        local_10 = 1;
        for (local_8 = local_18 + 8; (local_10 < 0x400 && (*local_8 == (undefined *)0xffffffff));
            local_8 = local_8 + 2) {
          local_10 = local_10 + 1;
        }
        if (local_10 == 0x400) {
          FUN_1000ff50(local_18);
        }
      }
    }
    local_18 = ppuVar1;
    if ((local_18 == (undefined **)PTR_LOOP_1003811c) || (param_1 < 1)) {
      return;
    }
  } while( true );
}



/* FUN_10010130 @ 10010130 (144 bytes) */

int __cdecl FUN_10010130(undefined *param_1,undefined4 *param_2,uint *param_3)

{
  uint uVar1;
  undefined **local_c;
  
  local_c = &PTR_LOOP_10038118;
  while ((param_1 <= local_c[4] || (local_c[5] <= param_1))) {
    local_c = (undefined **)*local_c;
    if (local_c == &PTR_LOOP_10038118) {
      return 0;
    }
  }
  if ((((uint)param_1 & 0xf) == 0) && (0xff < ((uint)param_1 & 0xfff))) {
    *param_2 = local_c;
    uVar1 = (uint)param_1 & 0xfffff000;
    *param_3 = uVar1;
    return uVar1 + 8 + ((int)((int)param_1 - (uVar1 + 0x100)) >> 4);
  }
  return 0;
}



/* FUN_100101c0 @ 100101c0 (108 bytes) */

void __cdecl FUN_100101c0(int param_1,int param_2,byte *param_3)

{
  int *piVar1;
  
  piVar1 = (int *)(param_1 + 0x18 + (param_2 - *(int *)(param_1 + 0x10) >> 0xc) * 8);
  *piVar1 = *piVar1 + (uint)*param_3;
  *param_3 = 0;
  piVar1[1] = 0xf1;
  if ((*piVar1 == 0xf0) && (DAT_1003c164 = DAT_1003c164 + 1, DAT_1003c164 == 0x20)) {
    FUN_1000ffd0(0x10);
  }
  return;
}



/* FUN_10010230 @ 10010230 (952 bytes) */

int * __cdecl FUN_10010230(uint param_1)

{
  uint *puVar1;
  int *piVar2;
  int *piVar3;
  undefined **ppuVar4;
  undefined **local_24;
  int *local_20;
  int local_1c;
  int local_18;
  undefined **local_14;
  int *local_c;
  uint *local_8;
  
  local_24 = (undefined **)PTR_LOOP_1003a138;
  do {
    if (local_24[4] != (undefined *)0xffffffff) {
      local_8 = (uint *)local_24[2];
      local_c = (int *)((int)local_24[4] + ((int)local_8 - (int)(local_24 + 6) >> 3) * 0x1000);
      for (; local_8 < local_24 + 0x806; local_8 = local_8 + 2) {
        if (((int)param_1 <= (int)*local_8) && (param_1 < local_8[1])) {
          piVar2 = (int *)FUN_100105f0(local_c,*local_8,param_1);
          if (piVar2 != (int *)0x0) {
            PTR_LOOP_1003a138 = (undefined *)local_24;
            *local_8 = *local_8 - param_1;
            local_24[2] = (undefined *)local_8;
            return piVar2;
          }
          local_8[1] = param_1;
        }
        local_c = local_c + 0x400;
      }
      puVar1 = (uint *)local_24[2];
      local_c = (int *)local_24[4];
      for (local_8 = (uint *)(local_24 + 6); local_8 < puVar1; local_8 = local_8 + 2) {
        if (((int)param_1 <= (int)*local_8) && (param_1 < local_8[1])) {
          piVar2 = (int *)FUN_100105f0(local_c,*local_8,param_1);
          if (piVar2 != (int *)0x0) {
            PTR_LOOP_1003a138 = (undefined *)local_24;
            *local_8 = *local_8 - param_1;
            local_24[2] = (undefined *)local_8;
            return piVar2;
          }
          local_8[1] = param_1;
        }
        local_c = local_c + 0x400;
      }
    }
    local_24 = (undefined **)*local_24;
  } while (local_24 != (undefined **)PTR_LOOP_1003a138);
  local_24 = &PTR_LOOP_10038118;
  while ((local_24[4] == (undefined *)0xffffffff || (local_24[3] == (undefined *)0x0))) {
    local_24 = (undefined **)*local_24;
    if (local_24 == &PTR_LOOP_10038118) {
      ppuVar4 = FUN_1000fd70();
      if (ppuVar4 == (undefined **)0x0) {
        piVar2 = (int *)0x0;
      }
      else {
        piVar2 = (int *)ppuVar4[4];
        *(undefined1 *)(piVar2 + 2) = (undefined1)param_1;
        PTR_LOOP_1003a138 = (undefined *)ppuVar4;
        *piVar2 = (int)piVar2 + param_1 + 8;
        piVar2[1] = 0xf0 - param_1;
        ppuVar4[6] = ppuVar4[6] + -(param_1 & 0xff);
        piVar2 = piVar2 + 0x40;
      }
      return piVar2;
    }
  }
  ppuVar4 = (undefined **)local_24[3];
  piVar2 = (int *)(local_24[4] + ((int)ppuVar4 - (int)(local_24 + 6) >> 3) * 0x1000);
  local_14 = ppuVar4;
  for (local_18 = 0; (*local_14 == (undefined *)0xffffffff && (local_18 < 0x10));
      local_18 = local_18 + 1) {
    local_14 = local_14 + 2;
  }
  piVar3 = VirtualAlloc(piVar2,local_18 << 0xc,0x1000,4);
  if (piVar3 != piVar2) {
    return (int *)0x0;
  }
  _memset(piVar2,local_18 << 0xc,0);
  local_20 = piVar2;
  local_14 = ppuVar4;
  for (local_1c = 0; local_1c < local_18; local_1c = local_1c + 1) {
    *local_20 = (int)(local_20 + 2);
    local_20[1] = 0xf0;
    *(undefined1 *)(local_20 + 0x3e) = 0xff;
    *local_14 = (undefined *)0xf0;
    local_14[1] = (undefined *)0xf1;
    local_20 = local_20 + 0x400;
    local_14 = local_14 + 2;
  }
  PTR_LOOP_1003a138 = (undefined *)local_24;
  for (; (local_14 < local_24 + 0x806 && (*local_14 != (undefined *)0xffffffff));
      local_14 = local_14 + 2) {
  }
  local_24[3] = (undefined *)(-(uint)(local_14 < local_24 + 0x806) & (uint)local_14);
  *(undefined1 *)(piVar2 + 2) = (undefined1)param_1;
  local_24[2] = (undefined *)ppuVar4;
  *ppuVar4 = *ppuVar4 + -param_1;
  *piVar2 = (int)piVar2 + param_1 + 8;
  piVar2[1] = piVar2[1] - param_1;
  return piVar2 + 0x40;
}



/* FUN_100105f0 @ 100105f0 (681 bytes) */

int __cdecl FUN_100105f0(int *param_1,uint param_2,uint param_3)

{
  byte *pbVar1;
  byte *pbVar2;
  int iVar3;
  uint local_14;
  byte *local_10;
  byte *local_c;
  
  pbVar1 = (byte *)*param_1;
  pbVar2 = (byte *)(param_1 + 0x3e);
  if ((uint)param_1[1] < param_3) {
    local_c = pbVar1;
    if (pbVar1[param_1[1]] != 0) {
      local_c = pbVar1 + param_1[1];
    }
    while (local_c + param_3 < pbVar2) {
      if (*local_c == 0) {
        local_14 = 1;
        local_10 = local_c;
        while (local_10 = local_10 + 1, *local_10 == 0) {
          local_14 = local_14 + 1;
        }
        if (param_3 <= local_14) {
          if (local_c + param_3 < pbVar2) {
            *param_1 = (int)(local_c + param_3);
            param_1[1] = local_14 - param_3;
          }
          else {
            *param_1 = (int)(param_1 + 2);
            param_1[1] = 0;
          }
          *local_c = (byte)param_3;
          return (int)param_1 * -0xf + (int)local_c * 0x10 + 0x80;
        }
        if (local_c == pbVar1) {
          param_1[1] = local_14;
        }
        else {
          param_2 = param_2 - local_14;
          if (param_2 < param_3) {
            return 0;
          }
        }
        local_c = local_10;
      }
      else {
        local_c = local_c + *local_c;
      }
    }
    local_c = (byte *)(param_1 + 2);
    while ((local_c < pbVar1 && (local_c + param_3 < pbVar2))) {
      if (*local_c == 0) {
        local_14 = 1;
        local_10 = local_c;
        while (local_10 = local_10 + 1, *local_10 == 0) {
          local_14 = local_14 + 1;
        }
        if (param_3 <= local_14) {
          if (local_c + param_3 < pbVar2) {
            *param_1 = (int)(local_c + param_3);
            param_1[1] = local_14 - param_3;
          }
          else {
            *param_1 = (int)(param_1 + 2);
            param_1[1] = 0;
          }
          *local_c = (byte)param_3;
          return (int)param_1 * -0xf + (int)local_c * 0x10 + 0x80;
        }
        param_2 = param_2 - local_14;
        if (param_2 < param_3) {
          return 0;
        }
        local_c = local_10;
      }
      else {
        local_c = local_c + *local_c;
      }
    }
    iVar3 = 0;
  }
  else {
    *pbVar1 = (byte)param_3;
    if (pbVar1 + param_3 < pbVar2) {
      *param_1 = *param_1 + param_3;
      param_1[1] = param_1[1] - param_3;
    }
    else {
      *param_1 = (int)(param_1 + 2);
      param_1[1] = 0;
    }
    iVar3 = (int)param_1 * -0xf + (int)pbVar1 * 0x10 + 0x80;
  }
  return iVar3;
}



/* FUN_100108a0 @ 100108a0 (356 bytes) */

undefined4 __cdecl FUN_100108a0(int param_1,uint *param_2,byte *param_3,uint param_4)

{
  int *piVar1;
  uint uVar2;
  uint *local_1c;
  undefined4 local_18;
  uint *local_14;
  uint local_c;
  
  local_18 = 0;
  piVar1 = (int *)(param_1 + 0x18 + ((int)param_2 - *(int *)(param_1 + 0x10) >> 0xc) * 8);
  uVar2 = (uint)*param_3;
  if (param_4 < uVar2) {
    *param_3 = (byte)param_4;
    *piVar1 = *piVar1 + (uVar2 - param_4);
    piVar1[1] = 0xf1;
    local_18 = 1;
  }
  else if ((uVar2 < param_4) && (param_3 + param_4 <= param_2 + 0x3e)) {
    local_1c = (uint *)(param_3 + param_4);
    for (local_14 = (uint *)(param_3 + uVar2); (local_14 < local_1c && ((char)*local_14 == '\0'));
        local_14 = (uint *)((int)local_14 + 1)) {
    }
    if (local_14 == local_1c) {
      *param_3 = (byte)param_4;
      if ((param_3 <= (byte *)*param_2) && ((uint *)*param_2 < local_1c)) {
        if (local_1c < param_2 + 0x3e) {
          *param_2 = (uint)local_1c;
          local_c = 0;
          for (; (char)*local_1c == '\0'; local_1c = (uint *)((int)local_1c + 1)) {
            local_c = local_c + 1;
          }
          param_2[1] = local_c;
        }
        else {
          *param_2 = (uint)(param_2 + 2);
          param_2[1] = 0;
        }
      }
      *piVar1 = *piVar1 + (uVar2 - param_4);
      local_18 = 1;
    }
  }
  return local_18;
}



/* FUN_10010a10 @ 10010a10 (567 bytes) */

undefined4 FUN_10010a10(void)

{
  int iVar1;
  int iVar2;
  undefined4 uVar3;
  int local_2c;
  undefined *local_28;
  int local_24;
  undefined **local_20;
  int local_1c;
  int local_18;
  int local_14;
  int local_10;
  int local_c;
  int *local_8;
  
  local_c = 0;
  local_20 = &PTR_LOOP_10038118;
  do {
    if ((undefined **)PTR_LOOP_1003a138 == local_20) {
      local_c = local_c + 1;
    }
    if (local_20[4] != (undefined *)0xffffffff) {
      local_10 = 0;
      local_2c = 0;
      local_8 = (int *)local_20[4];
      for (; local_10 < 0x400; local_10 = local_10 + 1) {
        if (local_20[local_10 * 2 + 6] == (undefined *)0xffffffff) {
          if ((local_2c == 0) && ((undefined **)local_20[3] != local_20 + local_10 * 2 + 6)) {
            return 0xffffffff;
          }
          local_2c = local_2c + 1;
        }
        else {
          if (local_8 + 0x3e <= (int *)*local_8) {
            return 0xfffffffe;
          }
          if ((char)local_8[0x3e] != -1) {
            return 0xfffffffd;
          }
          local_14 = 0;
          local_1c = 0;
          local_28 = (undefined *)0x0;
          local_24 = 0;
          while (local_14 < 0xf0) {
            if ((int)local_8 + local_14 + 8 == *local_8) {
              local_1c = local_1c + 1;
            }
            if (*(char *)((int)local_8 + local_14 + 8) == '\0') {
              local_28 = local_28 + 1;
              local_24 = local_24 + 1;
              local_14 = local_14 + 1;
            }
            else {
              if ((int)local_20[local_10 * 2 + 7] <= local_24) {
                return 0xfffffffc;
              }
              if (local_1c == 1) {
                if (local_24 < local_8[1]) {
                  return 0xfffffffb;
                }
                local_1c = 2;
              }
              local_24 = 0;
              iVar1 = local_14;
              while (local_18 = iVar1 + 1,
                    local_18 < (int)(local_14 + (uint)*(byte *)((int)local_8 + local_14 + 8))) {
                iVar2 = iVar1 + 9;
                iVar1 = local_18;
                if (*(char *)((int)local_8 + iVar2) != '\0') {
                  return 0xfffffffa;
                }
              }
              local_14 = local_18;
            }
          }
          if (local_28 != local_20[local_10 * 2 + 6]) {
            return 0xfffffff9;
          }
          if (local_1c == 0) {
            return 0xfffffff8;
          }
        }
        local_8 = local_8 + 0x400;
      }
    }
    local_20 = (undefined **)*local_20;
    if (local_20 == &PTR_LOOP_10038118) {
      if (local_c == 0) {
        uVar3 = 0xfffffff7;
      }
      else {
        uVar3 = 0;
      }
      return uVar3;
    }
  } while( true );
}



/* FUN_10010c50 @ 10010c50 (250 bytes) */

int __cdecl FUN_10010c50(undefined1 *param_1,byte *param_2,undefined4 param_3)

{
  code *pcVar1;
  int iVar2;
  undefined4 unaff_EDI;
  undefined1 *local_24;
  int local_20;
  undefined1 *local_1c;
  undefined4 local_18;
  
  if ((param_1 == (undefined1 *)0x0) &&
     (iVar2 = FUN_1000a330(2,0x10035020,0x5d,(char *)0x0,(byte *)"string != NULL",unaff_EDI),
     iVar2 == 1)) {
    pcVar1 = (code *)swi(3);
    iVar2 = (*pcVar1)();
    return iVar2;
  }
  if ((param_2 == (byte *)0x0) &&
     (iVar2 = FUN_1000a330(2,0x10035020,0x5e,(char *)0x0,(byte *)"format != NULL",unaff_EDI),
     iVar2 == 1)) {
    pcVar1 = (code *)swi(3);
    iVar2 = (*pcVar1)();
    return iVar2;
  }
  local_18 = 0x42;
  local_1c = param_1;
  local_24 = param_1;
  local_20 = 0x7fffffff;
  iVar2 = FUN_10012ac0((int *)&local_24,param_2,&param_3);
  local_20 = local_20 + -1;
  if (local_20 < 0) {
    FUN_10012840(0,(int *)&local_24);
  }
  else {
    *local_24 = 0;
  }
  return iVar2;
}



/* FUN_10010d50 @ 10010d50 (183 bytes) */

uint __cdecl FUN_10010d50(int param_1,uint param_2)

{
  uint uVar1;
  BOOL BVar2;
  CHAR local_10;
  CHAR local_f;
  undefined1 local_e;
  int local_c;
  uint local_8;
  
  if (param_1 + 1U < 0x101) {
    uVar1 = *(ushort *)(PTR_DAT_1003a140 + param_1 * 2) & param_2;
  }
  else {
    if ((*(ushort *)(PTR_DAT_1003a140 + (param_1 >> 8 & 0xffU) * 2) & 0x8000) == 0) {
      local_10 = (CHAR)param_1;
      local_f = '\0';
      local_c = 1;
    }
    else {
      local_10 = (CHAR)((uint)param_1 >> 8);
      local_f = (CHAR)param_1;
      local_e = 0;
      local_c = 2;
    }
    BVar2 = FUN_100139f0(1,&local_10,local_c,(LPWORD)&local_8,0,0,1);
    if (BVar2 == 0) {
      uVar1 = 0;
    }
    else {
      uVar1 = local_8 & 0xffff & param_2;
    }
  }
  return uVar1;
}



/* FUN_10010e10 @ 10010e10 (249 bytes) */

int __cdecl FUN_10010e10(undefined1 *param_1,int param_2,byte *param_3,undefined4 param_4)

{
  code *pcVar1;
  int iVar2;
  undefined4 unaff_EDI;
  undefined1 *local_24;
  int local_20;
  undefined1 *local_1c;
  undefined4 local_18;
  
  if ((param_1 == (undefined1 *)0x0) &&
     (iVar2 = FUN_1000a330(2,0x10035020,0x5d,(char *)0x0,(byte *)"string != NULL",unaff_EDI),
     iVar2 == 1)) {
    pcVar1 = (code *)swi(3);
    iVar2 = (*pcVar1)();
    return iVar2;
  }
  if ((param_3 == (byte *)0x0) &&
     (iVar2 = FUN_1000a330(2,0x10035020,0x5e,(char *)0x0,(byte *)"format != NULL",unaff_EDI),
     iVar2 == 1)) {
    pcVar1 = (code *)swi(3);
    iVar2 = (*pcVar1)();
    return iVar2;
  }
  local_18 = 0x42;
  local_1c = param_1;
  local_24 = param_1;
  local_20 = param_2;
  iVar2 = FUN_10012ac0((int *)&local_24,param_3,&param_4);
  local_20 = local_20 + -1;
  if (local_20 < 0) {
    FUN_10012840(0,(int *)&local_24);
  }
  else {
    *local_24 = 0;
  }
  return iVar2;
}



/* FUN_10010f10 @ 10010f10 (243 bytes) */

int __cdecl FUN_10010f10(undefined1 *param_1,int param_2,byte *param_3,undefined4 *param_4)

{
  code *pcVar1;
  int iVar2;
  undefined4 unaff_EDI;
  undefined1 *local_24;
  int local_20;
  undefined1 *local_1c;
  undefined4 local_18;
  
  if ((param_1 == (undefined1 *)0x0) &&
     (iVar2 = FUN_1000a330(2,0x1003503c,0x5a,(char *)0x0,(byte *)"string != NULL",unaff_EDI),
     iVar2 == 1)) {
    pcVar1 = (code *)swi(3);
    iVar2 = (*pcVar1)();
    return iVar2;
  }
  if ((param_3 == (byte *)0x0) &&
     (iVar2 = FUN_1000a330(2,0x1003503c,0x5b,(char *)0x0,(byte *)"format != NULL",unaff_EDI),
     iVar2 == 1)) {
    pcVar1 = (code *)swi(3);
    iVar2 = (*pcVar1)();
    return iVar2;
  }
  local_18 = 0x42;
  local_1c = param_1;
  local_24 = param_1;
  local_20 = param_2;
  iVar2 = FUN_10012ac0((int *)&local_24,param_3,param_4);
  local_20 = local_20 + -1;
  if (local_20 < 0) {
    FUN_10012840(0,(int *)&local_24);
  }
  else {
    *local_24 = 0;
  }
  return iVar2;
}



/* FUN_10011010 @ 10011010 (47 bytes) */

/* WARNING: Unable to track spacebase fully for stack */

void __cdecl FUN_10011010(undefined1 param_1)

{
  uint in_EAX;
  undefined1 *puVar1;
  undefined4 unaff_retaddr;
  
  puVar1 = &param_1;
  for (; 0xfff < in_EAX; in_EAX = in_EAX - 0x1000) {
    puVar1 = puVar1 + -0x1000;
  }
  *(undefined4 *)(puVar1 + (-4 - in_EAX)) = unaff_retaddr;
  return;
}



/* FUN_10011040 @ 10011040 (507 bytes) */

int __thiscall FUN_10011040(void *this,int param_1,int param_2)

{
  int iVar1;
  BOOL BVar2;
  DWORD DVar3;
  DWORD *pDVar4;
  int local_10;
  uint local_c;
  
  if ((param_2 != 4) && (param_2 != 3)) {
    if ((param_1 == 2) || (((param_1 == 0x15 || (param_1 == 0x16)) || (param_1 == 0xf)))) {
      FUN_1000d100(this,1);
      if (((param_1 == 2) || (param_1 == 0x15)) && (DAT_1003c178 == 0)) {
        BVar2 = SetConsoleCtrlHandler(FUN_10011270,1);
        if (BVar2 != 1) {
          DVar3 = GetLastError();
          pDVar4 = FUN_10012830();
          *pDVar4 = DVar3;
          FUN_1000d1a0(1);
          goto LAB_10011228;
        }
        DAT_1003c178 = 1;
      }
      switch(param_1) {
      case 2:
        local_10 = DAT_1003c168;
        DAT_1003c168 = param_2;
        break;
      case 0xf:
        local_10 = DAT_1003c174;
        DAT_1003c174 = param_2;
        break;
      case 0x15:
        local_10 = DAT_1003c16c;
        DAT_1003c16c = param_2;
        break;
      case 0x16:
        local_10 = DAT_1003c170;
        DAT_1003c170 = param_2;
      }
      FUN_1000d1a0(1);
      return local_10;
    }
    if (((param_1 == 8) || (param_1 == 4)) || (param_1 == 0xb)) {
      pDVar4 = FUN_1000b760();
      if ((undefined *)pDVar4[0x14] == &DAT_1003a360) {
        DVar3 = __malloc_dbg(DAT_1003a3e0,DAT_1003a3e0,2,"winsig.c",0x133);
        pDVar4[0x14] = DVar3;
        if (pDVar4[0x14] == 0) goto LAB_10011228;
        FUN_10007140((undefined4 *)pDVar4[0x14],(undefined4 *)&DAT_1003a360,(uint)DAT_1003a3e0);
      }
      local_c = FUN_10011550(param_1,pDVar4[0x14]);
      if (local_c != 0) {
        iVar1 = *(int *)(local_c + 8);
        do {
          if (*(int *)(local_c + 4) != param_1) {
            return iVar1;
          }
          *(int *)(local_c + 8) = param_2;
          local_c = local_c + 0xc;
        } while (local_c < pDVar4[0x14] + DAT_1003a3e4 * 0xc);
        return iVar1;
      }
    }
  }
LAB_10011228:
  pDVar4 = FUN_10012820();
  *pDVar4 = 0x16;
  return -1;
}



/* FUN_10011270 @ 10011270 (146 bytes) */

undefined4 __thiscall FUN_10011270(void *this,int param_1)

{
  undefined4 uVar1;
  code *local_10;
  undefined4 *local_c;
  undefined4 local_8;
  
  FUN_1000d100(this,1);
  if (param_1 == 0) {
    local_c = &DAT_1003c168;
    local_10 = DAT_1003c168;
    local_8 = 2;
  }
  else {
    local_c = &DAT_1003c16c;
    local_10 = DAT_1003c16c;
    local_8 = 0x15;
  }
  if (local_10 == (code *)0x0) {
    FUN_1000d1a0(1);
    uVar1 = 0;
  }
  else {
    if (local_10 == (code *)0x1) {
      FUN_1000d1a0(1);
    }
    else {
      *local_c = 0;
      FUN_1000d1a0(1);
      (*local_10)(local_8);
    }
    uVar1 = 1;
  }
  return uVar1;
}



/* FUN_10011310 @ 10011310 (522 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined4 __cdecl FUN_10011310(int param_1)

{
  bool bVar1;
  uint uVar2;
  code *local_20;
  undefined4 *local_1c;
  DWORD local_18;
  int local_14;
  DWORD local_c;
  DWORD *local_8;
  
  bVar1 = false;
  switch(param_1) {
  case 2:
    local_1c = &DAT_1003c168;
    local_20 = DAT_1003c168;
    bVar1 = true;
    break;
  default:
    return 0xffffffff;
  case 4:
  case 8:
  case 0xb:
    local_8 = FUN_1000b760();
    uVar2 = FUN_10011550(param_1,local_8[0x14]);
    local_1c = (undefined4 *)(uVar2 + 8);
    local_20 = (code *)*local_1c;
    break;
  case 0xf:
    local_1c = &DAT_1003c174;
    local_20 = DAT_1003c174;
    bVar1 = true;
    break;
  case 0x15:
    local_1c = &DAT_1003c16c;
    local_20 = DAT_1003c16c;
    bVar1 = true;
    break;
  case 0x16:
    local_1c = &DAT_1003c170;
    local_20 = DAT_1003c170;
    bVar1 = true;
  }
  if (bVar1) {
    FUN_1000d100(local_1c,1);
  }
  if (local_20 == (code *)0x1) {
    if (bVar1) {
      FUN_1000d1a0(1);
    }
    return 0;
  }
  if (local_20 == (code *)0x0) {
    if (bVar1) {
      FUN_1000d1a0(1);
    }
                    /* WARNING: Subroutine does not return */
    __exit(3);
  }
  if (((param_1 == 8) || (param_1 == 0xb)) || (param_1 == 4)) {
    local_18 = local_8[0x15];
    local_8[0x15] = 0;
    if (param_1 == 8) {
      local_c = local_8[0x16];
      local_8[0x16] = 0x8c;
    }
  }
  if (param_1 == 8) {
    for (local_14 = DAT_1003a3d8; local_14 < DAT_1003a3d8 + _DAT_1003a3dc; local_14 = local_14 + 1)
    {
      *(undefined4 *)(local_8[0x14] + 8 + local_14 * 0xc) = 0;
    }
  }
  else {
    *local_1c = 0;
  }
  if (bVar1) {
    FUN_1000d1a0(1);
  }
  if (param_1 == 8) {
    (*local_20)(8,local_8[0x16]);
  }
  else {
    (*local_20)(param_1);
    if ((param_1 != 0xb) && (param_1 != 4)) {
      return 0;
    }
  }
  local_8[0x15] = local_18;
  if (param_1 == 8) {
    local_8[0x16] = local_c;
  }
  return 0;
}



/* FUN_10011550 @ 10011550 (91 bytes) */

uint __cdecl FUN_10011550(int param_1,uint param_2)

{
  uint local_8;
  
  local_8 = param_2;
  do {
    if (*(int *)(local_8 + 4) == param_1) break;
    local_8 = local_8 + 0xc;
  } while (local_8 < param_2 + DAT_1003a3e4 * 0xc);
  if ((param_2 + DAT_1003a3e4 * 0xc <= local_8) || (*(int *)(local_8 + 4) != param_1)) {
    local_8 = 0;
  }
  return local_8;
}



/* FUN_100115b0 @ 100115b0 (13 bytes) */

DWORD * FUN_100115b0(void)

{
  DWORD *pDVar1;
  
  pDVar1 = FUN_1000b760();
  return pDVar1 + 0x16;
}



/* FUN_100115c0 @ 100115c0 (13 bytes) */

DWORD * FUN_100115c0(void)

{
  DWORD *pDVar1;
  
  pDVar1 = FUN_1000b760();
  return pDVar1 + 0x15;
}



/* FUN_100115d0 @ 100115d0 (187 bytes) */

int __cdecl FUN_100115d0(undefined4 param_1,undefined4 param_2,undefined4 param_3)

{
  HMODULE hModule;
  int iVar1;
  int local_8;
  
  local_8 = 0;
  if (DAT_1003c17c == (FARPROC)0x0) {
    hModule = LoadLibraryA("user32.dll");
    if (hModule != (HMODULE)0x0) {
      DAT_1003c17c = GetProcAddress(hModule,"MessageBoxA");
      if (DAT_1003c17c != (FARPROC)0x0) {
        DAT_1003c180 = GetProcAddress(hModule,"GetActiveWindow");
        DAT_1003c184 = GetProcAddress(hModule,"GetLastActivePopup");
        goto LAB_10011643;
      }
    }
    iVar1 = 0;
  }
  else {
LAB_10011643:
    if (DAT_1003c180 != (FARPROC)0x0) {
      local_8 = (*DAT_1003c180)();
    }
    if ((local_8 != 0) && (DAT_1003c184 != (FARPROC)0x0)) {
      local_8 = (*DAT_1003c184)(local_8);
    }
    iVar1 = (*DAT_1003c17c)(local_8,param_1,param_2,param_3);
  }
  return iVar1;
}



/* _strncpy @ 10011690 (254 bytes) */

/* Library Function - Single Match
    _strncpy
   
   Libraries: Visual Studio 1998 Debug, Visual Studio 1998 Release */

char * __cdecl _strncpy(char *_Dest,char *_Source,size_t _Count)

{
  uint uVar1;
  uint uVar2;
  char cVar3;
  uint uVar4;
  uint *puVar5;
  
  if (_Count == 0) {
    return _Dest;
  }
  puVar5 = (uint *)_Dest;
  if (((uint)_Source & 3) != 0) {
    while( true ) {
      uVar4 = *(uint *)_Source;
      _Source = (char *)((int)_Source + 1);
      *(char *)puVar5 = (char)uVar4;
      puVar5 = (uint *)((int)puVar5 + 1);
      _Count = _Count - 1;
      if (_Count == 0) {
        return _Dest;
      }
      if ((char)uVar4 == '\0') break;
      if (((uint)_Source & 3) == 0) {
        uVar4 = _Count >> 2;
        goto joined_r0x100116ce;
      }
    }
    do {
      if (((uint)puVar5 & 3) == 0) {
        uVar4 = _Count >> 2;
        cVar3 = '\0';
        if (uVar4 == 0) goto LAB_1001170b;
        goto LAB_10011779;
      }
      *(char *)puVar5 = '\0';
      puVar5 = (uint *)((int)puVar5 + 1);
      _Count = _Count - 1;
    } while (_Count != 0);
    return _Dest;
  }
  uVar4 = _Count >> 2;
  if (uVar4 != 0) {
    do {
      uVar1 = *(uint *)_Source;
      uVar2 = *(uint *)_Source;
      _Source = (char *)((int)_Source + 4);
      if (((uVar1 ^ 0xffffffff ^ uVar1 + 0x7efefeff) & 0x81010100) != 0) {
        if ((char)uVar2 == '\0') {
          *puVar5 = 0;
joined_r0x10011775:
          while( true ) {
            uVar4 = uVar4 - 1;
            puVar5 = puVar5 + 1;
            if (uVar4 == 0) break;
LAB_10011779:
            *puVar5 = 0;
          }
          cVar3 = '\0';
          _Count = _Count & 3;
          if (_Count != 0) goto LAB_1001170b;
          return _Dest;
        }
        if ((char)(uVar2 >> 8) == '\0') {
          *puVar5 = uVar2 & 0xff;
          goto joined_r0x10011775;
        }
        if ((uVar2 & 0xff0000) == 0) {
          *puVar5 = uVar2 & 0xffff;
          goto joined_r0x10011775;
        }
        if ((uVar2 & 0xff000000) == 0) {
          *puVar5 = uVar2;
          goto joined_r0x10011775;
        }
      }
      *puVar5 = uVar2;
      puVar5 = puVar5 + 1;
      uVar4 = uVar4 - 1;
joined_r0x100116ce:
    } while (uVar4 != 0);
    _Count = _Count & 3;
    if (_Count == 0) {
      return _Dest;
    }
  }
  do {
    cVar3 = (char)*(uint *)_Source;
    _Source = (char *)((int)_Source + 1);
    *(char *)puVar5 = cVar3;
    puVar5 = (uint *)((int)puVar5 + 1);
    if (cVar3 == '\0') {
      while (_Count = _Count - 1, _Count != 0) {
LAB_1001170b:
        *(char *)puVar5 = cVar3;
        puVar5 = (uint *)((int)puVar5 + 1);
      }
      return _Dest;
    }
    _Count = _Count - 1;
  } while (_Count != 0);
  return _Dest;
}



/* FUN_10011790 @ 10011790 (43 bytes) */

bool __cdecl FUN_10011790(void *param_1,UINT_PTR param_2)

{
  BOOL BVar1;
  
  BVar1 = IsBadReadPtr(param_1,param_2);
  return BVar1 == 0;
}



/* FUN_100117c0 @ 100117c0 (43 bytes) */

bool __cdecl FUN_100117c0(LPVOID param_1,UINT_PTR param_2)

{
  BOOL BVar1;
  
  BVar1 = IsBadWritePtr(param_1,param_2);
  return BVar1 == 0;
}



/* _ValidateExecute @ 100117f0 (39 bytes) */

/* Library Function - Single Match
    int __cdecl _ValidateExecute(int (__stdcall*)(void))
   
   Libraries: Visual Studio 2003 Debug, Visual Studio 2003 Release */

int __cdecl _ValidateExecute(_func_int *param_1)

{
  BOOL BVar1;
  uint local_8;
  
  BVar1 = IsBadCodePtr((FARPROC)param_1);
  local_8 = (uint)(BVar1 == 0);
  return local_8;
}



/* __XcptFilter @ 10011820 (446 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */
/* Library Function - Single Match
    __XcptFilter
   
   Library: Visual Studio 2003 Debug */

int __cdecl __XcptFilter(ulong _ExceptionNum,_EXCEPTION_POINTERS *_ExceptionPtr)

{
  code *pcVar1;
  DWORD DVar2;
  DWORD DVar3;
  DWORD *pDVar4;
  int *piVar5;
  int iVar6;
  int local_18;
  
  pDVar4 = FUN_1000b760();
  piVar5 = FUN_100119e0(_ExceptionNum,(int *)pDVar4[0x14]);
  if ((piVar5 == (int *)0x0) || (piVar5[2] == 0)) {
    iVar6 = UnhandledExceptionFilter(_ExceptionPtr);
  }
  else if (piVar5[2] == 5) {
    piVar5[2] = 0;
    iVar6 = 1;
  }
  else if (piVar5[2] == 1) {
    iVar6 = -1;
  }
  else {
    pcVar1 = (code *)piVar5[2];
    DVar2 = pDVar4[0x15];
    pDVar4[0x15] = (DWORD)_ExceptionPtr;
    if (piVar5[1] == 8) {
      for (local_18 = DAT_1003a3d8; local_18 < DAT_1003a3d8 + _DAT_1003a3dc; local_18 = local_18 + 1
          ) {
        *(undefined4 *)(pDVar4[0x14] + 8 + local_18 * 0xc) = 0;
      }
      DVar3 = pDVar4[0x16];
      if (*piVar5 == -0x3fffff72) {
        pDVar4[0x16] = 0x83;
      }
      else if (*piVar5 == -0x3fffff70) {
        pDVar4[0x16] = 0x81;
      }
      else if (*piVar5 == -0x3fffff6f) {
        pDVar4[0x16] = 0x84;
      }
      else if (*piVar5 == -0x3fffff6d) {
        pDVar4[0x16] = 0x85;
      }
      else if (*piVar5 == -0x3fffff73) {
        pDVar4[0x16] = 0x82;
      }
      else if (*piVar5 == -0x3fffff71) {
        pDVar4[0x16] = 0x86;
      }
      else if (*piVar5 == -0x3fffff6e) {
        pDVar4[0x16] = 0x8a;
      }
      (*pcVar1)(8,pDVar4[0x16]);
      pDVar4[0x16] = DVar3;
    }
    else {
      piVar5[2] = 0;
      (*pcVar1)(piVar5[1]);
    }
    pDVar4[0x15] = DVar2;
    iVar6 = -1;
  }
  return iVar6;
}



/* FUN_100119e0 @ 100119e0 (89 bytes) */

int * __cdecl FUN_100119e0(int param_1,int *param_2)

{
  int *local_8;
  
  local_8 = param_2;
  do {
    if (*local_8 == param_1) break;
    local_8 = local_8 + 3;
  } while (local_8 < param_2 + DAT_1003a3e4 * 3);
  if ((param_2 + DAT_1003a3e4 * 3 <= local_8) || (*local_8 != param_1)) {
    local_8 = (int *)0x0;
  }
  return local_8;
}



/* _abort @ 10011a40 (30 bytes) */

/* Library Function - Single Match
    _abort
   
   Library: Visual Studio 2003 Debug */

void __cdecl _abort(void)

{
  FUN_1000cd20(10);
  FUN_10011310(0x16);
                    /* WARNING: Subroutine does not return */
  __exit(3);
}



/* FUN_10011a60 @ 10011a60 (836 bytes) */

undefined4 __thiscall FUN_10011a60(void *this,UINT param_1)

{
  UINT CodePage;
  undefined4 uVar1;
  BOOL BVar2;
  BYTE *local_2c;
  uint local_28;
  _cpinfo local_24;
  uint local_10;
  byte *local_c;
  uint local_8;
  
  FUN_1000d100(this,0x19);
  CodePage = getSystemCP(param_1);
  if (CodePage == DAT_1003d684) {
    FUN_1000d1a0(0x19);
    uVar1 = 0;
  }
  else if (CodePage == 0) {
    setSBCS();
    FUN_10011f10();
    FUN_1000d1a0(0x19);
    uVar1 = 0;
  }
  else {
    for (local_8 = 0; local_8 < 5; local_8 = local_8 + 1) {
      if (*(UINT *)(&DAT_1003a3f0 + local_8 * 0x30) == CodePage) {
        for (local_28 = 0; local_28 < 0x101; local_28 = local_28 + 1) {
          (&DAT_1003d820)[local_28] = 0;
        }
        for (local_10 = 0; local_10 < 4; local_10 = local_10 + 1) {
          for (local_c = &DAT_1003a400 + local_10 * 8 + local_8 * 0x30;
              (*local_c != 0 && (local_c[1] != 0)); local_c = local_c + 2) {
            for (local_28 = (uint)*local_c; local_28 <= local_c[1]; local_28 = local_28 + 1) {
              (&DAT_1003d821)[local_28] = (&DAT_1003d821)[local_28] | (&DAT_1003a3e8)[local_10];
            }
          }
        }
        DAT_1003d70c = 1;
        DAT_1003d684 = CodePage;
        DAT_1003d924 = FUN_10011e10(CodePage);
        for (local_10 = 0; local_10 < 6; local_10 = local_10 + 1) {
          *(undefined2 *)(&DAT_1003d700 + local_10 * 2) =
               *(undefined2 *)(&DAT_1003a3f4 + local_10 * 2 + local_8 * 0x30);
        }
        FUN_10011f10();
        FUN_1000d1a0(0x19);
        return 0;
      }
    }
    BVar2 = GetCPInfo(CodePage,&local_24);
    if (BVar2 == 1) {
      for (local_28 = 0; local_28 < 0x101; local_28 = local_28 + 1) {
        (&DAT_1003d820)[local_28] = 0;
      }
      DAT_1003d924 = 0;
      if (local_24.MaxCharSize < 2) {
        DAT_1003d70c = 0;
        DAT_1003d684 = CodePage;
      }
      else {
        DAT_1003d684 = CodePage;
        for (local_2c = local_24.LeadByte; (*local_2c != 0 && (local_2c[1] != 0));
            local_2c = local_2c + 2) {
          for (local_28 = (uint)*local_2c; local_28 <= local_2c[1]; local_28 = local_28 + 1) {
            (&DAT_1003d821)[local_28] = (&DAT_1003d821)[local_28] | 4;
          }
        }
        for (local_28 = 1; local_28 < 0xff; local_28 = local_28 + 1) {
          (&DAT_1003d821)[local_28] = (&DAT_1003d821)[local_28] | 8;
        }
        DAT_1003d924 = FUN_10011e10(DAT_1003d684);
        DAT_1003d70c = 1;
      }
      for (local_10 = 0; local_10 < 6; local_10 = local_10 + 1) {
        *(undefined2 *)(&DAT_1003d700 + local_10 * 2) = 0;
      }
      FUN_10011f10();
      FUN_1000d1a0(0x19);
      uVar1 = 0;
    }
    else if (DAT_1003c188 == 0) {
      FUN_1000d1a0(0x19);
      uVar1 = 0xffffffff;
    }
    else {
      setSBCS();
      FUN_10011f10();
      FUN_1000d1a0(0x19);
      uVar1 = 0;
    }
  }
  return uVar1;
}



/* getSystemCP @ 10011db0 (89 bytes) */

/* Library Function - Single Match
    _getSystemCP
   
   Library: Visual Studio 2003 Debug */

UINT __cdecl getSystemCP(UINT param_1)

{
  DAT_1003c188 = 0;
  if (param_1 == 0xfffffffe) {
    DAT_1003c188 = 1;
    param_1 = GetOEMCP();
  }
  else if (param_1 == 0xfffffffd) {
    DAT_1003c188 = 1;
    param_1 = GetACP();
  }
  else if (param_1 == 0xfffffffc) {
    DAT_1003c188 = 1;
    param_1 = DAT_1003c1a8;
  }
  else {
  }
  return param_1;
}



/* FUN_10011e10 @ 10011e10 (80 bytes) */

undefined4 __cdecl FUN_10011e10(undefined4 param_1)

{
  undefined4 uVar1;
  
  switch(param_1) {
  case 0x3a4:
    uVar1 = 0x411;
    break;
  default:
    uVar1 = 0;
    break;
  case 0x3a8:
    uVar1 = 0x804;
    break;
  case 0x3b5:
    uVar1 = 0x412;
    break;
  case 0x3b6:
    uVar1 = 0x404;
  }
  return uVar1;
}



/* setSBCS @ 10011e90 (116 bytes) */

/* Library Function - Single Match
    _setSBCS
   
   Library: Visual Studio 2003 Debug */

void __cdecl setSBCS(void)

{
  int local_8;
  
  for (local_8 = 0; local_8 < 0x101; local_8 = local_8 + 1) {
    (&DAT_1003d820)[local_8] = 0;
  }
  DAT_1003d684 = 0;
  DAT_1003d70c = 0;
  DAT_1003d924 = 0;
  for (local_8 = 0; local_8 < 6; local_8 = local_8 + 1) {
    *(undefined2 *)(&DAT_1003d700 + local_8 * 2) = 0;
  }
  return;
}



/* FUN_10011f10 @ 10011f10 (770 bytes) */

void FUN_10011f10(void)

{
  BOOL BVar1;
  uint local_520;
  WCHAR local_51c [128];
  WCHAR local_41c [128];
  _cpinfo local_31c;
  CHAR local_308 [256];
  WORD local_208 [256];
  BYTE *local_8;
  
  BVar1 = GetCPInfo(DAT_1003d684,&local_31c);
  if (BVar1 == 1) {
    for (local_520 = 0; local_520 < 0x100; local_520 = local_520 + 1) {
      local_308[local_520] = (CHAR)local_520;
    }
    local_308[0] = ' ';
    for (local_8 = local_31c.LeadByte; *local_8 != 0; local_8 = local_8 + 2) {
      for (local_520 = (uint)*local_8; local_520 <= local_8[1]; local_520 = local_520 + 1) {
        local_308[local_520] = ' ';
      }
    }
    FUN_100139f0(1,local_308,0x100,local_208,DAT_1003d684,DAT_1003d924,0);
    FUN_10013bb0(DAT_1003d924,0x100,local_308,0x100,local_41c,0x100,DAT_1003d684,0);
    FUN_10013bb0(DAT_1003d924,0x200,local_308,0x100,local_51c,0x100,DAT_1003d684,0);
    for (local_520 = 0; local_520 < 0x100; local_520 = local_520 + 1) {
      if ((local_208[local_520] & 1) == 0) {
        if ((local_208[local_520] & 2) == 0) {
          (&DAT_1003d720)[local_520] = 0;
        }
        else {
          (&DAT_1003d821)[local_520] = (&DAT_1003d821)[local_520] | 0x20;
          (&DAT_1003d720)[local_520] = *(undefined1 *)((int)local_51c + local_520);
        }
      }
      else {
        (&DAT_1003d821)[local_520] = (&DAT_1003d821)[local_520] | 0x10;
        (&DAT_1003d720)[local_520] = *(undefined1 *)((int)local_41c + local_520);
      }
    }
  }
  else {
    for (local_520 = 0; local_520 < 0x100; local_520 = local_520 + 1) {
      if ((local_520 < 0x41) || (0x5a < local_520)) {
        if ((local_520 < 0x61) || (0x7a < local_520)) {
          (&DAT_1003d720)[local_520] = 0;
        }
        else {
          (&DAT_1003d821)[local_520] = (&DAT_1003d821)[local_520] | 0x20;
          (&DAT_1003d720)[local_520] = (char)local_520 + -0x20;
        }
      }
      else {
        (&DAT_1003d821)[local_520] = (&DAT_1003d821)[local_520] | 0x10;
        (&DAT_1003d720)[local_520] = (char)local_520 + ' ';
      }
    }
  }
  return;
}



/* FUN_10012220 @ 10012220 (23 bytes) */

undefined4 FUN_10012220(void)

{
  undefined4 uVar1;
  
  if (DAT_1003d70c == 0) {
    uVar1 = 0;
  }
  else {
    uVar1 = DAT_1003d684;
  }
  return uVar1;
}



/* FUN_10012240 @ 10012240 (34 bytes) */

void __fastcall FUN_10012240(void *param_1)

{
  if (DAT_1003dad0 == 0) {
    FUN_10011a60(param_1,0xfffffffd);
    DAT_1003dad0 = 1;
  }
  return;
}



/* FUN_10012270 @ 10012270 (27 bytes) */

void __cdecl FUN_10012270(byte *param_1,undefined4 *param_2,uint param_3)

{
  FUN_10012290(param_1,param_2,param_3,0);
  return;
}



/* FUN_10012290 @ 10012290 (817 bytes) */

uint __cdecl FUN_10012290(byte *param_1,undefined4 *param_2,uint param_3,uint param_4)

{
  byte bVar1;
  byte *pbVar2;
  uint uVar3;
  DWORD *pDVar4;
  uint local_24;
  uint local_20;
  uint local_1c;
  uint local_18;
  uint local_10;
  byte *local_8;
  
  local_10 = 0;
  bVar1 = *param_1;
  pbVar2 = param_1;
  while( true ) {
    local_8 = pbVar2 + 1;
    if (DAT_1003a34c < 2) {
      local_1c = *(ushort *)(PTR_DAT_1003a140 + (uint)bVar1 * 2) & 8;
    }
    else {
      local_1c = FUN_10010d50((uint)bVar1,8);
    }
    if (local_1c == 0) break;
    bVar1 = *local_8;
    pbVar2 = local_8;
  }
  if (bVar1 == 0x2d) {
    param_4 = param_4 | 2;
    bVar1 = *local_8;
    local_8 = pbVar2 + 2;
  }
  else if (bVar1 == 0x2b) {
    bVar1 = *local_8;
    local_8 = pbVar2 + 2;
  }
  if ((((int)param_3 < 0) || (param_3 == 1)) || (0x24 < (int)param_3)) {
    if (param_2 != (undefined4 *)0x0) {
      *param_2 = param_1;
    }
    return 0;
  }
  if (param_3 == 0) {
    if (bVar1 == 0x30) {
      if ((*local_8 == 0x78) || (*local_8 == 0x58)) {
        param_3 = 0x10;
      }
      else {
        param_3 = 8;
      }
    }
    else {
      param_3 = 10;
    }
  }
  if (((param_3 == 0x10) && (bVar1 == 0x30)) && ((*local_8 == 0x78 || (*local_8 == 0x58)))) {
    bVar1 = local_8[1];
    local_8 = local_8 + 2;
  }
  uVar3 = (uint)(0xffffffff / (ulonglong)param_3);
  do {
    if (DAT_1003a34c < 2) {
      local_20 = *(ushort *)(PTR_DAT_1003a140 + (uint)bVar1 * 2) & 4;
    }
    else {
      local_20 = FUN_10010d50((uint)bVar1,4);
    }
    if (local_20 == 0) {
      if (DAT_1003a34c < 2) {
        local_24 = *(ushort *)(PTR_DAT_1003a140 + (uint)bVar1 * 2) & 0x103;
      }
      else {
        local_24 = FUN_10010d50((uint)bVar1,0x103);
      }
      if (local_24 == 0) {
LAB_10012500:
        local_8 = local_8 + -1;
        if ((param_4 & 8) == 0) {
          if (param_2 != (undefined4 *)0x0) {
            local_8 = param_1;
          }
          local_10 = 0;
        }
        else if (((param_4 & 4) != 0) ||
                (((param_4 & 1) == 0 &&
                 ((((param_4 & 2) != 0 && (0x80000000 < local_10)) ||
                  (((param_4 & 2) == 0 && (0x7fffffff < local_10)))))))) {
          pDVar4 = FUN_10012820();
          *pDVar4 = 0x22;
          if ((param_4 & 1) == 0) {
            if ((param_4 & 2) == 0) {
              local_10 = 0x7fffffff;
            }
            else {
              local_10 = 0x80000000;
            }
          }
          else {
            local_10 = 0xffffffff;
          }
        }
        if (param_2 != (undefined4 *)0x0) {
          *param_2 = local_8;
        }
        if ((param_4 & 2) != 0) {
          local_10 = -local_10;
        }
        return local_10;
      }
      local_18 = FUN_10013f20((int)(char)bVar1);
      local_18 = local_18 - 0x37;
    }
    else {
      local_18 = (int)(char)bVar1 - 0x30;
    }
    if (param_3 <= local_18) goto LAB_10012500;
    if ((local_10 < uVar3) ||
       ((local_10 == uVar3 && (local_18 <= (uint)(0xffffffff % (ulonglong)param_3))))) {
      local_10 = local_10 * param_3 + local_18;
      param_4 = param_4 | 8;
    }
    else {
      param_4 = param_4 | 0xc;
    }
    bVar1 = *local_8;
    local_8 = local_8 + 1;
  } while( true );
}



/* FUN_100125d0 @ 100125d0 (27 bytes) */

void __cdecl FUN_100125d0(byte *param_1,undefined4 *param_2,uint param_3)

{
  FUN_10012290(param_1,param_2,param_3,1);
  return;
}



/* _strchr @ 10012600 (193 bytes) */

/* Library Function - Single Match
    _strchr
   
   Libraries: Visual Studio 1998 Debug, Visual Studio 1998 Release */

char * __cdecl _strchr(char *_Str,int _Val)

{
  uint uVar1;
  char cVar2;
  uint uVar3;
  uint uVar4;
  uint *puVar5;
  
  while (((uint)_Str & 3) != 0) {
    uVar1 = *(uint *)_Str;
    if ((char)uVar1 == (char)_Val) {
      return (char *)(uint *)_Str;
    }
    _Str = (char *)((int)_Str + 1);
    if ((char)uVar1 == '\0') {
      return (char *)0x0;
    }
  }
  while( true ) {
    while( true ) {
      uVar1 = *(uint *)_Str;
      uVar4 = uVar1 ^ CONCAT22(CONCAT11((char)_Val,(char)_Val),CONCAT11((char)_Val,(char)_Val));
      uVar3 = uVar1 ^ 0xffffffff ^ uVar1 + 0x7efefeff;
      puVar5 = (uint *)((int)_Str + 4);
      if (((uVar4 ^ 0xffffffff ^ uVar4 + 0x7efefeff) & 0x81010100) != 0) break;
      _Str = (char *)puVar5;
      if ((uVar3 & 0x81010100) != 0) {
        if ((uVar3 & 0x1010100) != 0) {
          return (char *)0x0;
        }
        if ((uVar1 + 0x7efefeff & 0x80000000) == 0) {
          return (char *)0x0;
        }
      }
    }
    uVar1 = *(uint *)_Str;
    if ((char)uVar1 == (char)_Val) {
      return (char *)(uint *)_Str;
    }
    if ((char)uVar1 == '\0') {
      return (char *)0x0;
    }
    cVar2 = (char)(uVar1 >> 8);
    if (cVar2 == (char)_Val) {
      return (char *)((int)_Str + 1);
    }
    if (cVar2 == '\0') {
      return (char *)0x0;
    }
    cVar2 = (char)(uVar1 >> 0x10);
    if (cVar2 == (char)_Val) {
      return (char *)((int)_Str + 2);
    }
    if (cVar2 == '\0') break;
    cVar2 = (char)(uVar1 >> 0x18);
    if (cVar2 == (char)_Val) {
      return (char *)((int)_Str + 3);
    }
    _Str = (char *)puVar5;
    if (cVar2 == '\0') {
      return (char *)0x0;
    }
  }
  return (char *)0x0;
}



/* _strstr @ 100126c0 (128 bytes) */

/* Library Function - Single Match
    _strstr
   
   Libraries: Visual Studio 1998 Debug, Visual Studio 1998 Release */

char * __cdecl _strstr(char *_Str,char *_SubStr)

{
  char *pcVar1;
  char *pcVar2;
  char cVar3;
  uint uVar4;
  char cVar5;
  uint uVar6;
  uint uVar7;
  char *pcVar8;
  uint *puVar9;
  char *pcVar10;
  
  cVar3 = *_SubStr;
  if (cVar3 == '\0') {
    return _Str;
  }
  if (_SubStr[1] == '\0') {
    while (((uint)_Str & 3) != 0) {
      uVar4 = *(uint *)_Str;
      if ((char)uVar4 == cVar3) {
        return (char *)(uint *)_Str;
      }
      _Str = (char *)((int)_Str + 1);
      if ((char)uVar4 == '\0') {
        return (char *)0x0;
      }
    }
    while( true ) {
      while( true ) {
        uVar4 = *(uint *)_Str;
        uVar7 = uVar4 ^ CONCAT22(CONCAT11(cVar3,cVar3),CONCAT11(cVar3,cVar3));
        uVar6 = uVar4 ^ 0xffffffff ^ uVar4 + 0x7efefeff;
        puVar9 = (uint *)((int)_Str + 4);
        if (((uVar7 ^ 0xffffffff ^ uVar7 + 0x7efefeff) & 0x81010100) != 0) break;
        _Str = (char *)puVar9;
        if ((uVar6 & 0x81010100) != 0) {
          if ((uVar6 & 0x1010100) != 0) {
            return (char *)0x0;
          }
          if ((uVar4 + 0x7efefeff & 0x80000000) == 0) {
            return (char *)0x0;
          }
        }
      }
      uVar4 = *(uint *)_Str;
      if ((char)uVar4 == cVar3) {
        return (char *)(uint *)_Str;
      }
      if ((char)uVar4 == '\0') {
        return (char *)0x0;
      }
      cVar5 = (char)(uVar4 >> 8);
      if (cVar5 == cVar3) {
        return (char *)((int)_Str + 1);
      }
      if (cVar5 == '\0') {
        return (char *)0x0;
      }
      cVar5 = (char)(uVar4 >> 0x10);
      if (cVar5 == cVar3) {
        return (char *)((int)_Str + 2);
      }
      if (cVar5 == '\0') break;
      cVar5 = (char)(uVar4 >> 0x18);
      if (cVar5 == cVar3) {
        return (char *)((int)_Str + 3);
      }
      _Str = (char *)puVar9;
      if (cVar5 == '\0') {
        return (char *)0x0;
      }
    }
    return (char *)0x0;
  }
  do {
    cVar5 = *_Str;
    do {
      while (_Str = _Str + 1, cVar5 != cVar3) {
        if (cVar5 == '\0') {
          return (char *)0x0;
        }
        cVar5 = *_Str;
      }
      cVar5 = *_Str;
      pcVar10 = _Str + 1;
      pcVar8 = _SubStr;
    } while (cVar5 != _SubStr[1]);
    do {
      if (pcVar8[2] == '\0') {
LAB_10012733:
        return _Str + -1;
      }
      if (*pcVar10 != pcVar8[2]) break;
      pcVar1 = pcVar8 + 3;
      if (*pcVar1 == '\0') goto LAB_10012733;
      pcVar2 = pcVar10 + 1;
      pcVar8 = pcVar8 + 2;
      pcVar10 = pcVar10 + 2;
    } while (*pcVar1 == *pcVar2);
  } while( true );
}



/* _strncmp @ 10012740 (56 bytes) */

/* Library Function - Single Match
    _strncmp
   
   Libraries: Visual Studio 1998 Debug, Visual Studio 1998 Release */

int __cdecl _strncmp(char *_Str1,char *_Str2,size_t _MaxCount)

{
  char cVar1;
  char cVar2;
  size_t sVar3;
  int iVar4;
  uint uVar5;
  char *pcVar6;
  char *pcVar7;
  
  uVar5 = 0;
  if (_MaxCount != 0) {
    sVar3 = _MaxCount;
    pcVar6 = _Str1;
    do {
      if (sVar3 == 0) break;
      sVar3 = sVar3 - 1;
      cVar1 = *pcVar6;
      pcVar6 = pcVar6 + 1;
    } while (cVar1 != '\0');
    iVar4 = _MaxCount - sVar3;
    do {
      pcVar6 = _Str2;
      pcVar7 = _Str1;
      if (iVar4 == 0) break;
      iVar4 = iVar4 + -1;
      pcVar7 = _Str1 + 1;
      pcVar6 = _Str2 + 1;
      cVar2 = *_Str1;
      cVar1 = *_Str2;
      _Str2 = pcVar6;
      _Str1 = pcVar7;
    } while (cVar1 == cVar2);
    uVar5 = 0;
    if ((byte)pcVar6[-1] <= (byte)pcVar7[-1]) {
      if (pcVar6[-1] == pcVar7[-1]) {
        return 0;
      }
      uVar5 = 0xfffffffe;
    }
    uVar5 = ~uVar5;
  }
  return uVar5;
}



/* __dosmaperr @ 10012780 (145 bytes) */

/* Library Function - Single Match
    __dosmaperr
   
   Library: Visual Studio 2003 Debug */

void __cdecl __dosmaperr(ulong param_1)

{
  DWORD *pDVar1;
  uint local_8;
  
  pDVar1 = FUN_10012830();
  *pDVar1 = param_1;
  local_8 = 0;
  while( true ) {
    if (0x2c < local_8) {
      if ((param_1 < 0x13) || (0x24 < param_1)) {
        if ((param_1 < 0xbc) || (0xca < param_1)) {
          pDVar1 = FUN_10012820();
          *pDVar1 = 0x16;
        }
        else {
          pDVar1 = FUN_10012820();
          *pDVar1 = 8;
        }
      }
      else {
        pDVar1 = FUN_10012820();
        *pDVar1 = 0xd;
      }
      return;
    }
    if (param_1 == *(ulong *)(&DAT_1003a4e0 + local_8 * 8)) break;
    local_8 = local_8 + 1;
  }
  pDVar1 = FUN_10012820();
  *pDVar1 = *(DWORD *)(&DAT_1003a4e4 + local_8 * 8);
  return;
}



/* FUN_10012820 @ 10012820 (13 bytes) */

DWORD * FUN_10012820(void)

{
  DWORD *pDVar1;
  
  pDVar1 = FUN_1000b760();
  return pDVar1 + 2;
}



/* FUN_10012830 @ 10012830 (13 bytes) */

DWORD * FUN_10012830(void)

{
  DWORD *pDVar1;
  
  pDVar1 = FUN_1000b760();
  return pDVar1 + 3;
}



/* FUN_10012840 @ 10012840 (628 bytes) */

uint __cdecl FUN_10012840(uint param_1,int *param_2)

{
  code *pcVar1;
  int *piVar2;
  int iVar3;
  uint uVar4;
  undefined4 unaff_EDI;
  undefined *local_18;
  DWORD local_10;
  DWORD local_8;
  
  if ((param_2 == (int *)0x0) &&
     (iVar3 = FUN_1000a330(2,0x100350c4,0x69,(char *)0x0,(byte *)"str != NULL",unaff_EDI),
     iVar3 == 1)) {
    pcVar1 = (code *)swi(3);
    uVar4 = (*pcVar1)();
    return uVar4;
  }
  piVar2 = param_2;
  uVar4 = param_2[4];
  if (((param_2[3] & 0x82U) == 0) || ((param_2[3] & 0x40U) != 0)) {
    param_2[3] = param_2[3] | 0x20;
    uVar4 = 0xffffffff;
  }
  else {
    if ((param_2[3] & 1U) != 0) {
      param_2[1] = 0;
      if ((param_2[3] & 0x10U) == 0) {
        param_2[3] = param_2[3] | 0x20;
        return 0xffffffff;
      }
      *param_2 = param_2[2];
      param_2[3] = param_2[3] & 0xfffffffe;
    }
    param_2[3] = param_2[3] | 2;
    param_2[3] = param_2[3] & 0xffffffef;
    param_2[1] = 0;
    local_10 = 0;
    if (((param_2[3] & 0x10cU) == 0) &&
       (((param_2 != (int *)&DAT_1003a670 && (param_2 != (int *)&DAT_1003a690)) ||
        (iVar3 = __isatty(uVar4), iVar3 == 0)))) {
      FUN_10014550(piVar2);
    }
    if ((piVar2[3] & 0x108U) == 0) {
      local_8 = 1;
      local_10 = FUN_10014240(uVar4,(char *)&param_1,1);
    }
    else {
      if ((*piVar2 - piVar2[2] < 0) &&
         (iVar3 = FUN_1000a330(2,0x100350c4,0xa0,(char *)0x0,
                               (byte *)
                               "(\"inconsistent IOB fields\", stream->_ptr - stream->_base >= 0)",
                               unaff_EDI), iVar3 == 1)) {
        pcVar1 = (code *)swi(3);
        uVar4 = (*pcVar1)();
        return uVar4;
      }
      local_8 = *piVar2 - piVar2[2];
      *piVar2 = piVar2[2] + 1;
      piVar2[1] = piVar2[6] + -1;
      if ((int)local_8 < 1) {
        if (uVar4 == 0xffffffff) {
          local_18 = &DAT_10037f98;
        }
        else {
          local_18 = (undefined *)((&DAT_1003d980)[(int)uVar4 >> 5] + (uVar4 & 0x1f) * 0x24);
        }
        if ((local_18[4] & 0x20) != 0) {
          FUN_100140f0(uVar4,0,2);
        }
      }
      else {
        local_10 = FUN_10014240(uVar4,(char *)piVar2[2],local_8);
      }
      *(undefined1 *)piVar2[2] = (undefined1)param_1;
    }
    if (local_10 == local_8) {
      uVar4 = param_1 & 0xff;
    }
    else {
      piVar2[3] = piVar2[3] | 0x20;
      uVar4 = 0xffffffff;
    }
  }
  return uVar4;
}



/* FUN_10012ac0 @ 10012ac0 (3259 bytes) */

/* WARNING: Type propagation algorithm not settling */

int __cdecl FUN_10012ac0(int *param_1,byte *param_2,undefined4 *param_3)

{
  byte bVar1;
  short sVar2;
  code *pcVar3;
  byte *pbVar4;
  byte *pbVar5;
  undefined4 uVar6;
  uint uVar7;
  short *psVar8;
  int iVar9;
  undefined1 *puVar10;
  undefined4 unaff_EDI;
  bool bVar11;
  undefined8 uVar12;
  int local_2ac;
  uint local_298;
  CHAR local_290 [4];
  undefined1 *local_28c;
  short *local_288;
  int local_284;
  undefined8 local_280;
  int local_278;
  undefined8 local_274;
  undefined4 local_26c;
  undefined4 local_268;
  int *local_264;
  int local_260;
  short *local_25c;
  short *local_258;
  short *local_254;
  undefined2 local_250;
  int local_24c;
  char local_248;
  char local_247;
  int local_244;
  uint local_240;
  int local_23c;
  int local_238;
  int local_234;
  short local_230 [255];
  undefined2 uStack_31;
  undefined3 uStack_2f;
  undefined1 *local_2c;
  short *local_28;
  int local_24;
  int local_20;
  undefined2 local_1c;
  int local_18;
  uint local_14;
  short *local_10;
  undefined4 local_c;
  uint local_8;
  
  local_2c = (undefined1 *)0x0;
  local_234 = 0;
  local_20 = 0;
  local_10 = (short *)0x0;
  pbVar5 = param_2;
  do {
    param_2 = pbVar5;
    bVar1 = *param_2;
    stack0xffffffd0 = CONCAT31(uStack_2f,bVar1);
    pbVar5 = param_2 + 1;
    if ((bVar1 == 0) || (local_234 < 0)) {
      return local_234;
    }
    if (((char)bVar1 < ' ') || ('x' < (char)bVar1)) {
      local_298 = 0;
    }
    else {
      local_298 = (int)"(\"inconsistent IOB fields\", stream->_ptr - stream->_base >= 0)"
                       [(char)bVar1 + 0x38] & 0xf;
    }
    local_14 = local_298;
    local_20 = (int)(char)(&DAT_100350dc)[local_298 * 8 + local_20] >> 4;
    switch(local_20) {
    case 0:
switchD_10012b80_caseD_0:
      local_24 = 0;
      pbVar4 = pbVar5;
      if ((*(ushort *)(PTR_DAT_1003a140 + (uint)bVar1 * 2) & 0x8000) != 0) {
        FUN_10013880((int)(char)bVar1,param_1,&local_234);
        stack0xffffffd0 = CONCAT31(uStack_2f,*pbVar5);
        pbVar4 = param_2 + 2;
        if ((*pbVar5 == 0) &&
           (iVar9 = FUN_1000a330(2,0x10035150,0x18e,(char *)0x0,(byte *)"ch != _T(\'\\0\')",
                                 unaff_EDI), iVar9 == 1)) {
          pcVar3 = (code *)swi(3);
          iVar9 = (*pcVar3)();
          return iVar9;
        }
      }
      param_2 = pbVar4;
      FUN_10013880((int)uStack_31._1_1_,param_1,&local_234);
      pbVar5 = param_2;
      break;
    case 1:
      local_c = 0;
      local_244 = 0;
      local_24c = 0;
      local_18 = 0;
      local_8 = 0;
      local_23c = -1;
      local_24 = 0;
      break;
    case 2:
      switch(bVar1) {
      case 0x20:
        local_8 = local_8 | 2;
        break;
      case 0x23:
        local_8 = local_8 | 0x80;
        break;
      case 0x2b:
        local_8 = local_8 | 1;
        break;
      case 0x2d:
        local_8 = local_8 | 4;
        break;
      case 0x30:
        local_8 = local_8 | 8;
      }
      break;
    case 3:
      if (bVar1 == 0x2a) {
        local_24c = FUN_10013990((int *)&param_3);
        if (local_24c < 0) {
          local_8 = local_8 | 4;
          local_24c = -local_24c;
        }
      }
      else {
        local_24c = local_24c * 10 + -0x30 + (int)(char)bVar1;
      }
      break;
    case 4:
      local_23c = 0;
      break;
    case 5:
      if (bVar1 == 0x2a) {
        local_23c = FUN_10013990((int *)&param_3);
        if (local_23c < 0) {
          local_23c = -1;
        }
      }
      else {
        local_23c = local_23c * 10 + -0x30 + (int)(char)bVar1;
      }
      break;
    case 6:
      switch(bVar1) {
      case 0x49:
        if ((*pbVar5 != 0x36) || (param_2[2] != 0x34)) {
          local_20 = 0;
          goto switchD_10012b80_caseD_0;
        }
        local_8 = local_8 | 0x8000;
        pbVar5 = param_2 + 3;
        break;
      case 0x68:
        local_8 = local_8 | 0x20;
        break;
      case 0x6c:
        local_8 = local_8 | 0x10;
        break;
      case 0x77:
        local_8 = local_8 | 0x800;
      }
      param_2 = pbVar5;
      pbVar5 = param_2;
      break;
    case 7:
      psVar8 = local_28;
      switch(bVar1) {
      case 0x43:
        if ((local_8 & 0x830) == 0) {
          local_8 = local_8 | 0x800;
        }
      case 99:
        if ((local_8 & 0x810) == 0) {
          uVar6 = FUN_10013990((int *)&param_3);
          local_250._0_1_ = (CHAR)uVar6;
          local_230[0]._0_1_ = (CHAR)local_250;
          local_2c = (undefined1 *)0x1;
          local_250 = (short)uVar6;
        }
        else {
          local_1c = FUN_100139d0((int *)&param_3);
          local_2c = (undefined1 *)FUN_10014890((LPSTR)local_230,local_1c);
          if ((int)local_2c < 0) {
            local_244 = 1;
          }
        }
        psVar8 = local_230;
        break;
      case 0x45:
      case 0x47:
        local_c = 1;
        stack0xffffffd0 = CONCAT31(uStack_2f,bVar1 + 0x20);
      case 0x65:
      case 0x66:
      case 0x67:
        local_8 = local_8 | 0x40;
        local_28 = local_230;
        if (local_23c < 0) {
          local_23c = 6;
        }
        else if ((local_23c == 0) && (uStack_31._1_1_ == 'g')) {
          local_23c = 1;
        }
        else if (0x200 < local_23c) {
          local_23c = 0x200;
        }
        if (0xa3 < local_23c) {
          local_10 = (short *)__malloc_dbg(local_28,local_23c + 0x15d,2,"output.c",0x2ea);
          if (local_10 == (short *)0x0) {
            local_23c = 0xa3;
          }
          else {
            local_28 = local_10;
          }
        }
        local_26c = *param_3;
        local_268 = param_3[1];
        param_3 = param_3 + 2;
        (*(code *)PTR___fptrap_1003a8d0)(&local_26c,local_28,(int)uStack_31._1_1_,local_23c,local_c)
        ;
        if (((local_8 & 0x80) != 0) && (local_23c == 0)) {
          (*(code *)PTR___fptrap_1003a8dc)(local_28);
        }
        if ((uStack_31._1_1_ == 'g') && ((local_8 & 0x80) == 0)) {
          (*(code *)PTR___fptrap_1003a8d4)(local_28);
        }
        if ((char)*local_28 == '-') {
          local_8 = local_8 | 0x100;
          local_28 = (short *)((int)local_28 + 1);
        }
        local_2c = (undefined1 *)_strlen((char *)local_28);
        psVar8 = local_28;
        break;
      case 0x53:
        if ((local_8 & 0x830) == 0) {
          local_8 = local_8 | 0x800;
        }
      case 0x73:
        if (local_23c == -1) {
          local_2ac = 0x7fffffff;
        }
        else {
          local_2ac = local_23c;
        }
        local_260 = local_2ac;
        local_28 = (short *)FUN_10013990((int *)&param_3);
        if ((local_8 & 0x810) == 0) {
          if (local_28 == (short *)0x0) {
            local_28 = (short *)PTR_DAT_1003a648;
          }
          for (local_258 = local_28; (local_260 != 0 && ((char)*local_258 != '\0'));
              local_258 = (short *)((int)local_258 + 1)) {
            local_260 = local_260 + -1;
          }
          local_2c = (undefined1 *)((int)local_258 - (int)local_28);
          local_260 = local_260 + -1;
          psVar8 = local_28;
        }
        else {
          if (local_28 == (short *)0x0) {
            local_28 = (short *)PTR_DAT_1003a64c;
          }
          local_24 = 1;
          for (local_25c = local_28; (local_260 != 0 && (*local_25c != 0));
              local_25c = local_25c + 1) {
            local_260 = local_260 + -1;
          }
          local_2c = (undefined1 *)((int)local_25c - (int)local_28 >> 1);
          local_260 = local_260 + -1;
          psVar8 = local_28;
        }
        break;
      case 0x5a:
        local_254 = (short *)FUN_10013990((int *)&param_3);
        if ((local_254 == (short *)0x0) || (*(int *)(local_254 + 2) == 0)) {
          local_28 = (short *)PTR_DAT_1003a648;
          local_2c = (undefined1 *)_strlen(PTR_DAT_1003a648);
        }
        else if ((local_8 & 0x800) == 0) {
          local_24 = 0;
          local_28 = *(short **)(local_254 + 2);
          local_2c = (undefined1 *)(int)*local_254;
        }
        else {
          local_28 = *(short **)(local_254 + 2);
          local_2c = (undefined1 *)((uint)(int)*local_254 >> 1);
          local_24 = 1;
        }
        psVar8 = local_28;
        break;
      case 100:
      case 0x69:
        local_8 = local_8 | 0x40;
        local_240 = 10;
        goto LAB_100132eb;
      case 0x6e:
        local_264 = (int *)FUN_10013990((int *)&param_3);
        if ((local_8 & 0x20) == 0) {
          *local_264 = local_234;
        }
        else {
          *(undefined2 *)local_264 = (undefined2)local_234;
        }
        local_244 = 1;
        psVar8 = local_28;
        break;
      case 0x6f:
        local_240 = 8;
        if ((local_8 & 0x80) != 0) {
          local_8 = local_8 | 0x200;
        }
        goto LAB_100132eb;
      case 0x70:
        local_23c = 8;
      case 0x58:
        local_238 = 7;
        goto LAB_10013296;
      case 0x75:
        local_240 = 10;
        goto LAB_100132eb;
      case 0x78:
        local_238 = 0x27;
LAB_10013296:
        local_240 = 0x10;
        if ((local_8 & 0x80) != 0) {
          local_248 = '0';
          local_247 = (char)local_238 + 'Q';
          local_18 = 2;
        }
LAB_100132eb:
        if ((local_8 & 0x8000) == 0) {
          if ((local_8 & 0x20) == 0) {
            if ((local_8 & 0x40) == 0) {
              uVar7 = FUN_10013990((int *)&param_3);
              local_280 = (ulonglong)uVar7;
            }
            else {
              iVar9 = FUN_10013990((int *)&param_3);
              local_280 = (ulonglong)iVar9;
            }
          }
          else if ((local_8 & 0x40) == 0) {
            uVar7 = FUN_10013990((int *)&param_3);
            local_280 = (ulonglong)(uVar7 & 0xffff);
          }
          else {
            uVar6 = FUN_10013990((int *)&param_3);
            local_280 = (ulonglong)(int)(short)uVar6;
          }
        }
        else {
          local_280 = FUN_100139b0((int *)&param_3);
        }
        if ((((local_8 & 0x40) == 0) || (0 < local_280._4_4_)) || (-1 < (longlong)local_280)) {
          local_274 = local_280;
        }
        else {
          local_274 = CONCAT44(-(local_280._4_4_ + (uint)((int)local_280 != 0)),-(int)local_280);
          local_8 = local_8 | 0x100;
        }
        if ((local_8 & 0x8000) == 0) {
          local_274 = local_274 & 0xffffffff;
        }
        if (local_23c < 0) {
          local_23c = 1;
        }
        else {
          local_8 = local_8 & 0xfffffff7;
          if (0x200 < local_23c) {
            local_23c = 0x200;
          }
        }
        if ((uint)local_274 == 0 && local_274._4_4_ == 0) {
          local_18 = 0;
        }
        local_28 = &uStack_31;
        while( true ) {
          iVar9 = local_23c + -1;
          if ((local_23c < 1) && ((uint)local_274 == 0 && local_274._4_4_ == 0)) break;
          local_23c = iVar9;
          uVar12 = __aullrem((uint)local_274,local_274._4_4_,local_240,(int)local_240 >> 0x1f);
          local_278 = (int)uVar12 + 0x30;
          local_274 = __aulldiv((uint)local_274,local_274._4_4_,local_240,(int)local_240 >> 0x1f);
          if (0x39 < local_278) {
            local_278 = local_278 + local_238;
          }
          *(char *)local_28 = (char)local_278;
          local_28 = (short *)((int)local_28 + -1);
        }
        local_2c = (undefined1 *)((int)local_230 + (0x1ff - (int)local_28));
        psVar8 = (short *)((int)local_28 + 1);
        local_23c = iVar9;
        if ((local_8 & 0x200) != 0) {
          if (*(char *)psVar8 == '0') {
            if (local_2c != (undefined1 *)0x0) break;
          }
          *(char *)local_28 = '0';
          local_2c = local_2c + 1;
          psVar8 = local_28;
        }
      }
      local_28 = psVar8;
      if (local_244 == 0) {
        if ((local_8 & 0x40) != 0) {
          if ((local_8 & 0x100) == 0) {
            if ((local_8 & 1) == 0) {
              if ((local_8 & 2) != 0) {
                local_248 = ' ';
                local_18 = 1;
              }
            }
            else {
              local_248 = '+';
              local_18 = 1;
            }
          }
          else {
            local_248 = '-';
            local_18 = 1;
          }
        }
        local_284 = (local_24c - (int)local_2c) - local_18;
        if ((local_8 & 0xc) == 0) {
          FUN_10013900(0x20,local_284,param_1,&local_234);
        }
        FUN_10013940(&local_248,local_18,param_1,&local_234);
        if (((local_8 & 8) != 0) && ((local_8 & 4) == 0)) {
          FUN_10013900(0x30,local_284,param_1,&local_234);
        }
        if ((local_24 == 0) || ((int)local_2c < 1)) {
          FUN_10013940((char *)local_28,(int)local_2c,param_1,&local_234);
        }
        else {
          local_288 = local_28;
          local_28c = local_2c;
          while (puVar10 = local_28c + 0xffffffff, bVar11 = local_28c != (undefined1 *)0x0,
                local_28c = puVar10, bVar11) {
            sVar2 = *local_288;
            local_288 = local_288 + 1;
            iVar9 = FUN_10014890(local_290,sVar2);
            if (iVar9 < 1) break;
            FUN_10013940(local_290,iVar9,param_1,&local_234);
          }
        }
        if ((local_8 & 4) != 0) {
          FUN_10013900(0x20,local_284,param_1,&local_234);
        }
      }
      if (local_10 != (short *)0x0) {
        __free_dbg(local_10,2);
        local_10 = (short *)0x0;
      }
    }
  } while( true );
}



/* FUN_10013880 @ 10013880 (119 bytes) */

void __cdecl FUN_10013880(uint param_1,int *param_2,int *param_3)

{
  uint local_8;
  
  param_2[1] = param_2[1] + -1;
  if (param_2[1] < 0) {
    local_8 = FUN_10012840(param_1,param_2);
  }
  else {
    *(undefined1 *)*param_2 = (undefined1)param_1;
    local_8 = param_1 & 0xff;
    *param_2 = *param_2 + 1;
  }
  if (local_8 == 0xffffffff) {
    *param_3 = -1;
  }
  else {
    *param_3 = *param_3 + 1;
  }
  return;
}



/* FUN_10013900 @ 10013900 (53 bytes) */

void __cdecl FUN_10013900(uint param_1,int param_2,int *param_3,int *param_4)

{
  do {
    if (param_2 < 1) {
      return;
    }
    FUN_10013880(param_1,param_3,param_4);
    param_2 = param_2 + -1;
  } while (*param_4 != -1);
  return;
}



/* FUN_10013940 @ 10013940 (74 bytes) */

void __cdecl FUN_10013940(char *param_1,int param_2,int *param_3,int *param_4)

{
  char cVar1;
  
  do {
    if (param_2 < 1) {
      return;
    }
    cVar1 = *param_1;
    param_1 = param_1 + 1;
    FUN_10013880((int)cVar1,param_3,param_4);
    param_2 = param_2 + -1;
  } while (*param_4 != -1);
  return;
}



/* FUN_10013990 @ 10013990 (26 bytes) */

undefined4 __cdecl FUN_10013990(int *param_1)

{
  *param_1 = *param_1 + 4;
  return *(undefined4 *)(*param_1 + -4);
}



/* FUN_100139b0 @ 100139b0 (31 bytes) */

undefined8 __cdecl FUN_100139b0(int *param_1)

{
  *param_1 = *param_1 + 8;
  return *(undefined8 *)(*param_1 + -8);
}



/* FUN_100139d0 @ 100139d0 (27 bytes) */

undefined2 __cdecl FUN_100139d0(int *param_1)

{
  *param_1 = *param_1 + 4;
  return *(undefined2 *)(*param_1 + -4);
}



/* FUN_100139f0 @ 100139f0 (421 bytes) */

BOOL __cdecl
FUN_100139f0(DWORD param_1,LPCSTR param_2,int param_3,LPWORD param_4,UINT param_5,LCID param_6,
            int param_7)

{
  WCHAR *pWVar1;
  BOOL BVar2;
  int iVar3;
  undefined1 unaff_DI;
  undefined1 uStack00000000;
  WCHAR aWStack_2e [7];
  WORD local_20 [2];
  undefined1 *local_1c;
  void *local_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_10035178;
  puStack_10 = &LAB_1000d4d8;
  local_14 = ExceptionList;
  local_1c = (undefined1 *)(aWStack_2e + -7);
  ExceptionList = &local_14;
  pWVar1 = aWStack_2e + -7;
  if (DAT_1003c18c == 0) {
    ExceptionList = &local_14;
    BVar2 = GetStringTypeW(1,L"",1,local_20);
    if (BVar2 == 0) {
      BVar2 = GetStringTypeA(0,1,"",1,local_20);
      if (BVar2 == 0) {
        ExceptionList = local_14;
        return 0;
      }
      DAT_1003c18c = 2;
      pWVar1 = (WCHAR *)local_1c;
    }
    else {
      DAT_1003c18c = 1;
      pWVar1 = (WCHAR *)local_1c;
    }
  }
  local_1c = (undefined1 *)pWVar1;
  if (DAT_1003c18c == 2) {
    if (param_6 == 0) {
      param_6 = DAT_1003c198;
    }
    BVar2 = GetStringTypeA(param_6,param_1,param_2,param_3,param_4);
  }
  else if (DAT_1003c18c == 1) {
    if (param_5 == 0) {
      param_5 = DAT_1003c1a8;
    }
    iVar3 = MultiByteToWideChar(param_5,(-(uint)(param_7 != 0) & 8) + 1,param_2,param_3,(LPWSTR)0x0,
                                0);
    if (iVar3 == 0) {
      BVar2 = 0;
    }
    else {
      local_8 = 0;
      FUN_10011010(unaff_DI);
      local_1c = (undefined1 *)(aWStack_2e + -7);
      _memset(aWStack_2e + -7,0,iVar3 << 1);
      local_8 = 0xffffffff;
      if (&uStack00000000 == (undefined1 *)0x3c) {
        BVar2 = 0;
      }
      else {
        iVar3 = MultiByteToWideChar(param_5,1,param_2,param_3,aWStack_2e + -7,iVar3);
        if (iVar3 == 0) {
          BVar2 = 0;
        }
        else {
          BVar2 = GetStringTypeW(param_1,aWStack_2e + -7,iVar3,param_4);
        }
      }
    }
  }
  else {
    BVar2 = 0;
  }
  ExceptionList = local_14;
  return BVar2;
}



/* FUN_10013bb0 @ 10013bb0 (727 bytes) */

int __cdecl
FUN_10013bb0(LCID param_1,DWORD param_2,char *param_3,int param_4,LPWSTR param_5,int param_6,
            UINT param_7,int param_8)

{
  int iVar1;
  int cchDest;
  int iVar2;
  undefined1 unaff_DI;
  undefined1 uStack00000000;
  WCHAR aWStack_36 [5];
  int local_2c;
  void *local_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_10035188;
  puStack_10 = &LAB_1000d4d8;
  local_14 = ExceptionList;
  ExceptionList = &local_14;
  if (DAT_1003c1b0 == 0) {
    ExceptionList = &local_14;
    iVar1 = LCMapStringW(0,0x100,L"",1,(LPWSTR)0x0,0);
    if (iVar1 == 0) {
      iVar1 = LCMapStringA(0,0x100,"",1,(LPSTR)0x0,0);
      if (iVar1 == 0) {
        ExceptionList = local_14;
        return 0;
      }
      DAT_1003c1b0 = 2;
    }
    else {
      DAT_1003c1b0 = 1;
    }
  }
  if (0 < param_4) {
    param_4 = FUN_10013ec0(param_3,param_4);
  }
  if (DAT_1003c1b0 == 2) {
    cchDest = LCMapStringA(param_1,param_2,param_3,param_4,(LPSTR)param_5,param_6);
  }
  else if (DAT_1003c1b0 == 1) {
    if (param_7 == 0) {
      param_7 = DAT_1003c1a8;
    }
    iVar1 = MultiByteToWideChar(param_7,(-(uint)(param_8 != 0) & 8) + 1,param_3,param_4,(LPWSTR)0x0,
                                0);
    if (iVar1 == 0) {
      cchDest = 0;
    }
    else {
      local_8 = 0;
      FUN_10011010(unaff_DI);
      local_8 = 0xffffffff;
      if (&uStack00000000 == (undefined1 *)0x44) {
        cchDest = 0;
      }
      else {
        iVar2 = MultiByteToWideChar(param_7,1,param_3,param_4,aWStack_36 + -7,iVar1);
        if (iVar2 == 0) {
          cchDest = 0;
        }
        else {
          cchDest = LCMapStringW(param_1,param_2,aWStack_36 + -7,iVar1,(LPWSTR)0x0,0);
          if (cchDest == 0) {
            cchDest = 0;
          }
          else if ((param_2 & 0x400) == 0) {
            local_8 = 1;
            FUN_10011010(unaff_DI);
            local_8 = 0xffffffff;
            if (&uStack00000000 == (undefined1 *)0x44) {
              ExceptionList = local_14;
              return 0;
            }
            iVar1 = LCMapStringW(param_1,param_2,aWStack_36 + -7,iVar1,aWStack_36 + -7,cchDest);
            if (iVar1 == 0) {
              ExceptionList = local_14;
              return 0;
            }
            if (param_6 == 0) {
              cchDest = WideCharToMultiByte(param_7,0x220,aWStack_36 + -7,cchDest,(LPSTR)0x0,0,
                                            (LPCSTR)0x0,(LPBOOL)0x0);
              if (cchDest == 0) {
                ExceptionList = local_14;
                return 0;
              }
            }
            else {
              cchDest = WideCharToMultiByte(param_7,0x220,aWStack_36 + -7,cchDest,(LPSTR)param_5,
                                            param_6,(LPCSTR)0x0,(LPBOOL)0x0);
              if (cchDest == 0) {
                ExceptionList = local_14;
                return 0;
              }
            }
          }
          else if (param_6 != 0) {
            if (param_6 < cchDest) {
              ExceptionList = local_14;
              return 0;
            }
            iVar1 = LCMapStringW(param_1,param_2,aWStack_36 + -7,iVar1,param_5,param_6);
            if (iVar1 == 0) {
              ExceptionList = local_14;
              return 0;
            }
          }
        }
      }
    }
  }
  else {
    cchDest = 0;
  }
  ExceptionList = local_14;
  return cchDest;
}



/* FUN_10013ec0 @ 10013ec0 (80 bytes) */

int __cdecl FUN_10013ec0(char *param_1,int param_2)

{
  int local_c;
  char *local_8;
  
  local_c = param_2;
  for (local_8 = param_1; (local_c != 0 && (*local_8 != '\0')); local_8 = local_8 + 1) {
    local_c = local_c + -1;
  }
  if (*local_8 == '\0') {
    param_2 = (int)local_8 - (int)param_1;
  }
  return param_2;
}



/* FUN_10013f10 @ 10013f10 (11 bytes) */

int __cdecl FUN_10013f10(int param_1)

{
  return param_1 + -0x20;
}



/* FUN_10013f20 @ 10013f20 (147 bytes) */

uint __cdecl FUN_10013f20(uint param_1)

{
  void *this;
  bool bVar1;
  
  if (DAT_1003c198 == 0) {
    if ((0x60 < (int)param_1) && ((int)param_1 < 0x7b)) {
      param_1 = param_1 - 0x20;
    }
  }
  else {
    InterlockedIncrement(&DAT_1003c338);
    bVar1 = DAT_1003c328 == 0;
    if (!bVar1) {
      InterlockedDecrement(&DAT_1003c338);
      FUN_1000d100(this,0x13);
    }
    param_1 = FUN_10013fc0(param_1);
    if (bVar1) {
      InterlockedDecrement(&DAT_1003c338);
    }
    else {
      FUN_1000d1a0(0x13);
    }
  }
  return param_1;
}



/* FUN_10013fc0 @ 10013fc0 (299 bytes) */

uint __cdecl FUN_10013fc0(uint param_1)

{
  int iVar1;
  uint local_14;
  uint local_10;
  char local_c;
  char local_b;
  undefined1 local_a;
  int local_8;
  
  if (DAT_1003c198 == 0) {
    if ((0x60 < (int)param_1) && ((int)param_1 < 0x7b)) {
      param_1 = param_1 - 0x20;
    }
  }
  else {
    if ((int)param_1 < 0x100) {
      if (DAT_1003a34c < 2) {
        local_14 = *(ushort *)(PTR_DAT_1003a140 + param_1 * 2) & 2;
      }
      else {
        local_14 = FUN_10010d50(param_1,2);
      }
      if (local_14 == 0) {
        return param_1;
      }
    }
    if ((*(ushort *)(PTR_DAT_1003a140 + ((int)param_1 >> 8 & 0xffU) * 2) & 0x8000) == 0) {
      local_c = (char)param_1;
      local_b = '\0';
      local_8 = 1;
    }
    else {
      local_c = (char)(param_1 >> 8);
      local_b = (char)param_1;
      local_a = 0;
      local_8 = 2;
    }
    iVar1 = FUN_10013bb0(DAT_1003c198,0x200,&local_c,local_8,(LPWSTR)&local_10,3,0,1);
    if (iVar1 != 0) {
      if (iVar1 == 1) {
        param_1 = local_10 & 0xff;
      }
      else {
        param_1 = local_10 & 0xff | (local_10 >> 8 & 0xff) << 8;
      }
    }
  }
  return param_1;
}



/* FUN_100140f0 @ 100140f0 (130 bytes) */

DWORD __cdecl FUN_100140f0(uint param_1,LONG param_2,DWORD param_3)

{
  DWORD *pDVar1;
  DWORD DVar2;
  
  if ((param_1 < DAT_1003dabc) &&
     ((*(byte *)((&DAT_1003d980)[(int)param_1 >> 5] + 4 + (param_1 & 0x1f) * 0x24) & 1) != 0)) {
    FUN_10015910(param_1);
    DVar2 = FUN_10014180(param_1,param_2,param_3);
    __unlock_fhandle(param_1);
  }
  else {
    pDVar1 = FUN_10012820();
    *pDVar1 = 9;
    pDVar1 = FUN_10012830();
    *pDVar1 = 0;
    DVar2 = 0xffffffff;
  }
  return DVar2;
}



/* FUN_10014180 @ 10014180 (178 bytes) */

DWORD __cdecl FUN_10014180(uint param_1,LONG param_2,DWORD param_3)

{
  HANDLE hFile;
  DWORD *pDVar1;
  DWORD DVar2;
  ulong local_8;
  
  hFile = (HANDLE)FUN_10015790(param_1);
  if (hFile == (HANDLE)0xffffffff) {
    pDVar1 = FUN_10012820();
    *pDVar1 = 9;
    DVar2 = 0xffffffff;
  }
  else {
    DVar2 = SetFilePointer(hFile,param_2,(PLONG)0x0,param_3);
    if (DVar2 == 0xffffffff) {
      local_8 = GetLastError();
    }
    else {
      local_8 = 0;
    }
    if (local_8 == 0) {
      *(byte *)((&DAT_1003d980)[(int)param_1 >> 5] + 4 + (param_1 & 0x1f) * 0x24) =
           *(byte *)((&DAT_1003d980)[(int)param_1 >> 5] + 4 + (param_1 & 0x1f) * 0x24) & 0xfd;
    }
    else {
      __dosmaperr(local_8);
      DVar2 = 0xffffffff;
    }
  }
  return DVar2;
}



/* FUN_10014240 @ 10014240 (130 bytes) */

int __cdecl FUN_10014240(uint param_1,char *param_2,DWORD param_3)

{
  DWORD *pDVar1;
  int iVar2;
  
  if ((param_1 < DAT_1003dabc) &&
     ((*(byte *)((&DAT_1003d980)[(int)param_1 >> 5] + 4 + (param_1 & 0x1f) * 0x24) & 1) != 0)) {
    FUN_10015910(param_1);
    iVar2 = FUN_100142d0(param_1,param_2,param_3);
    __unlock_fhandle(param_1);
  }
  else {
    pDVar1 = FUN_10012820();
    *pDVar1 = 9;
    pDVar1 = FUN_10012830();
    *pDVar1 = 0;
    iVar2 = -1;
  }
  return iVar2;
}



/* FUN_100142d0 @ 100142d0 (627 bytes) */

int __cdecl FUN_100142d0(uint param_1,char *param_2,DWORD param_3)

{
  char cVar1;
  BOOL BVar2;
  DWORD *pDVar3;
  int iVar4;
  int local_424;
  DWORD local_41c;
  char local_418 [1028];
  DWORD local_14;
  ulong local_10;
  char *local_c;
  char *local_8;
  
  local_14 = 0;
  local_424 = 0;
  if (param_3 == 0) {
    local_424 = 0;
  }
  else {
    iVar4 = (int)param_1 >> 5;
    if ((*(byte *)((&DAT_1003d980)[iVar4] + 4 + (param_1 & 0x1f) * 0x24) & 0x20) != 0) {
      FUN_10014180(param_1,0,2);
    }
    if (((int)*(char *)((&DAT_1003d980)[iVar4] + 4 + (param_1 & 0x1f) * 0x24) & 0x80U) == 0) {
      BVar2 = WriteFile(*(HANDLE *)((&DAT_1003d980)[iVar4] + (param_1 & 0x1f) * 0x24),param_2,
                        param_3,&local_41c,(LPOVERLAPPED)0x0);
      if (BVar2 == 0) {
        local_10 = GetLastError();
      }
      else {
        local_10 = 0;
        local_14 = local_41c;
      }
    }
    else {
      local_8 = param_2;
      local_10 = 0;
      do {
        if (param_3 <= (uint)((int)local_8 - (int)param_2)) break;
        local_c = local_418;
        while (((int)local_c - (int)local_418 < 0x400 &&
               ((uint)((int)local_8 - (int)param_2) < param_3))) {
          cVar1 = *local_8;
          local_8 = local_8 + 1;
          if (cVar1 == '\n') {
            local_424 = local_424 + 1;
            *local_c = '\r';
            local_c = local_c + 1;
          }
          *local_c = cVar1;
          local_c = local_c + 1;
        }
        BVar2 = WriteFile(*(HANDLE *)((&DAT_1003d980)[iVar4] + (param_1 & 0x1f) * 0x24),local_418,
                          (int)local_c - (int)local_418,&local_41c,(LPOVERLAPPED)0x0);
        if (BVar2 == 0) {
          local_10 = GetLastError();
          break;
        }
        local_14 = local_14 + local_41c;
      } while ((int)local_c - (int)local_418 <= (int)local_41c);
    }
    if (local_14 == 0) {
      if (local_10 == 0) {
        if (((*(byte *)((&DAT_1003d980)[iVar4] + 4 + (param_1 & 0x1f) * 0x24) & 0x40) == 0) ||
           (*param_2 != '\x1a')) {
          pDVar3 = FUN_10012820();
          *pDVar3 = 0x1c;
          pDVar3 = FUN_10012830();
          *pDVar3 = 0;
          local_424 = -1;
        }
        else {
          local_424 = 0;
        }
      }
      else {
        if (local_10 == 5) {
          pDVar3 = FUN_10012820();
          *pDVar3 = 9;
          pDVar3 = FUN_10012830();
          *pDVar3 = local_10;
        }
        else {
          __dosmaperr(local_10);
        }
        local_424 = -1;
      }
    }
    else {
      local_424 = local_14 - local_424;
    }
  }
  return local_424;
}



/* FUN_10014550 @ 10014550 (199 bytes) */

void __cdecl FUN_10014550(undefined4 *param_1)

{
  code *pcVar1;
  int iVar2;
  undefined4 uVar3;
  undefined4 unaff_EDI;
  
  if ((param_1 == (undefined4 *)0x0) &&
     (iVar2 = FUN_1000a330(2,0x100351a0,0x2e,(char *)0x0,(byte *)"str != NULL",unaff_EDI),
     iVar2 == 1)) {
    pcVar1 = (code *)swi(3);
    (*pcVar1)();
    return;
  }
  DAT_1003c1b4 = (void *)((int)DAT_1003c1b4 + 1);
  uVar3 = __malloc_dbg(DAT_1003c1b4,0x1000,2,"_getbuf.c",0x3b);
  param_1[2] = uVar3;
  if (param_1[2] == 0) {
    param_1[3] = param_1[3] | 4;
    param_1[2] = param_1 + 5;
    param_1[6] = 2;
  }
  else {
    param_1[3] = param_1[3] | 8;
    param_1[6] = 0x1000;
  }
  *param_1 = param_1[2];
  param_1[1] = 0;
  return;
}



/* __isatty @ 10014620 (50 bytes) */

/* Library Function - Single Match
    __isatty
   
   Library: Visual Studio 2003 Debug */

int __cdecl __isatty(int _FileHandle)

{
  uint uVar1;
  
  if ((uint)_FileHandle < DAT_1003dabc) {
    uVar1 = (int)*(char *)((&DAT_1003d980)[_FileHandle >> 5] + 4 + (_FileHandle & 0x1fU) * 0x24) &
            0x40;
  }
  else {
    uVar1 = 0;
  }
  return uVar1;
}



/* FUN_10014660 @ 10014660 (300 bytes) */

void FUN_10014660(void)

{
  uint local_8;
  
  if (DAT_1003d680 == 0) {
    DAT_1003d680 = 0x200;
  }
  else if (DAT_1003d680 < 0x14) {
    DAT_1003d680 = 0x14;
  }
  DAT_1003c33c = __calloc_dbg(DAT_1003d680,4,2,"_file.c",0x83);
  if (DAT_1003c33c == (undefined1 *)0x0) {
    DAT_1003d680 = 0x14;
    DAT_1003c33c = __calloc_dbg(0x14,4,2,"_file.c",0x86);
    if (DAT_1003c33c == (undefined1 *)0x0) {
      __amsg_exit(0x1a);
    }
  }
  for (local_8 = 0; (int)local_8 < 0x14; local_8 = local_8 + 1) {
    *(undefined ***)(DAT_1003c33c + local_8 * 4) = &PTR_DAT_1003a650 + local_8 * 8;
  }
  for (local_8 = 0; (int)local_8 < 3; local_8 = local_8 + 1) {
    if ((*(int *)((&DAT_1003d980)[(int)local_8 >> 5] + (local_8 & 0x1f) * 0x24) == -1) ||
       (*(int *)((&DAT_1003d980)[(int)local_8 >> 5] + (local_8 & 0x1f) * 0x24) == 0)) {
      *(undefined4 *)(&DAT_1003a660 + local_8 * 0x20) = 0xffffffff;
    }
  }
  return;
}



/* FUN_10014790 @ 10014790 (26 bytes) */

void __fastcall FUN_10014790(void *param_1)

{
  void *extraout_ECX;
  
  FUN_10015c10(param_1);
  if (DAT_1003bfdc != '\0') {
    FUN_100159d0(extraout_ECX);
  }
  return;
}



/* FUN_100147b0 @ 100147b0 (61 bytes) */

void __thiscall FUN_100147b0(void *this,undefined **param_1)

{
  if ((param_1 < &PTR_DAT_1003a650) || (&DAT_1003a8b0 < param_1)) {
    EnterCriticalSection((LPCRITICAL_SECTION)(param_1 + 8));
  }
  else {
    FUN_1000d100(this,((int)(param_1 + -0x400e994) >> 5) + 0x1c);
  }
  return;
}



/* FUN_100147f0 @ 100147f0 (41 bytes) */

void __thiscall FUN_100147f0(void *this,int param_1,int param_2)

{
  if (param_1 < 0x14) {
    FUN_1000d100(this,param_1 + 0x1c);
  }
  else {
    EnterCriticalSection((LPCRITICAL_SECTION)(param_2 + 0x20));
  }
  return;
}



/* FUN_10014820 @ 10014820 (61 bytes) */

void __cdecl FUN_10014820(undefined **param_1)

{
  if ((param_1 < &PTR_DAT_1003a650) || (&DAT_1003a8b0 < param_1)) {
    LeaveCriticalSection((LPCRITICAL_SECTION)(param_1 + 8));
  }
  else {
    FUN_1000d1a0(((int)(param_1 + -0x400e994) >> 5) + 0x1c);
  }
  return;
}



/* FUN_10014860 @ 10014860 (41 bytes) */

void __cdecl FUN_10014860(int param_1,int param_2)

{
  if (param_1 < 0x14) {
    FUN_1000d1a0(param_1 + 0x1c);
  }
  else {
    LeaveCriticalSection((LPCRITICAL_SECTION)(param_2 + 0x20));
  }
  return;
}



/* FUN_10014890 @ 10014890 (119 bytes) */

int __cdecl FUN_10014890(LPSTR param_1,undefined2 param_2)

{
  LONG LVar1;
  undefined2 extraout_var;
  undefined2 uVar3;
  int iVar2;
  void *this;
  bool bVar4;
  
  LVar1 = InterlockedIncrement(&DAT_1003c338);
  bVar4 = DAT_1003c328 == 0;
  uVar3 = (short)((uint)LVar1 >> 0x10);
  if (!bVar4) {
    InterlockedDecrement(&DAT_1003c338);
    FUN_1000d100(this,0x13);
    uVar3 = extraout_var;
  }
  iVar2 = FUN_10014910(param_1,CONCAT22(uVar3,param_2));
  if (bVar4) {
    InterlockedDecrement(&DAT_1003c338);
  }
  else {
    FUN_1000d1a0(0x13);
  }
  return iVar2;
}



/* FUN_10014910 @ 10014910 (160 bytes) */

int __cdecl FUN_10014910(LPSTR param_1,uint param_2)

{
  DWORD *pDVar1;
  BOOL local_c;
  int local_8;
  
  if (param_1 == (LPSTR)0x0) {
    local_8 = 0;
  }
  else if (DAT_1003c198 == 0) {
    if ((param_2 & 0xffff) < 0x100) {
      *param_1 = (CHAR)param_2;
      local_8 = 1;
    }
    else {
      pDVar1 = FUN_10012820();
      *pDVar1 = 0x2a;
      local_8 = -1;
    }
  }
  else {
    local_c = 0;
    local_8 = WideCharToMultiByte(DAT_1003c1a8,0x220,(LPCWSTR)&param_2,1,param_1,DAT_1003a34c,
                                  (LPCSTR)0x0,&local_c);
    if ((local_8 == 0) || (local_c != 0)) {
      pDVar1 = FUN_10012820();
      *pDVar1 = 0x2a;
      local_8 = -1;
    }
  }
  return local_8;
}



/* FUN_100149b0 @ 100149b0 (1007 bytes) */

uint * __thiscall FUN_100149b0(void *this,int param_1,uint *param_2)

{
  byte *pbVar1;
  int iVar2;
  size_t sVar3;
  void *extraout_ECX;
  void *extraout_ECX_00;
  void *extraout_ECX_01;
  void *extraout_ECX_02;
  void *extraout_ECX_03;
  void *pvVar4;
  size_t sVar5;
  uint *local_b4;
  uint *local_b0;
  uint *local_ac;
  uint *local_a0;
  uint local_9c [33];
  int local_18;
  int local_14;
  int local_10;
  uint *local_c;
  int local_8;
  
  if ((param_1 < 0) || (5 < param_1)) {
    local_c = (uint *)0x0;
  }
  else {
    FUN_1000d100(this,0x13);
    local_8 = 1;
    DAT_1003c328 = DAT_1003c328 + 1;
    pvVar4 = extraout_ECX;
    while (DAT_1003c338 != 0) {
      Sleep(1);
      pvVar4 = extraout_ECX_00;
    }
    if (param_1 == 0) {
      local_18 = 1;
      local_10 = 0;
      if (param_2 == (uint *)0x0) {
        local_c = FUN_10014f40(pvVar4);
      }
      else if ((((char)*param_2 == 'L') && (*(char *)((int)param_2 + 1) == 'C')) &&
              (*(char *)((int)param_2 + 2) == '_')) {
        local_a0 = param_2;
        do {
          pbVar1 = FUN_10017270((byte *)local_a0,&DAT_100351f8);
          if (((pbVar1 == (byte *)0x0) || (sVar5 = (int)pbVar1 - (int)local_a0, sVar5 == 0)) ||
             (*pbVar1 == 0x3b)) {
            if (local_8 != 0) {
              FUN_1000d1a0(0x13);
              DAT_1003c328 = DAT_1003c328 + -1;
            }
            return (uint *)0x0;
          }
          local_14 = 1;
          while ((local_14 < 6 &&
                 ((iVar2 = _strncmp(*(char **)(local_14 * 0xc + 0x1003a9f8),(char *)local_a0,sVar5),
                  iVar2 != 0 ||
                  (sVar3 = _strlen(*(char **)(local_14 * 0xc + 0x1003a9f8)), sVar5 != sVar3))))) {
            local_14 = local_14 + 1;
          }
          pbVar1 = pbVar1 + 1;
          sVar5 = FUN_10017230(pbVar1,&DAT_100351f4);
          if ((sVar5 == 0) && (*pbVar1 != 0x3b)) {
            if (local_8 != 0) {
              FUN_1000d1a0(0x13);
              DAT_1003c328 = DAT_1003c328 + -1;
            }
            return (uint *)0x0;
          }
          if (local_14 < 6) {
            _strncpy((char *)local_9c,(char *)pbVar1,sVar5);
            *(undefined1 *)((int)local_9c + sVar5) = 0;
            iVar2 = FUN_10014da0(local_14,local_9c);
            if (iVar2 != 0) {
              local_10 = local_10 + 1;
            }
          }
          local_a0 = (uint *)(pbVar1 + sVar5);
          if ((byte)*local_a0 != 0) {
            local_a0 = (uint *)((int)local_a0 + 1);
          }
        } while ((byte)*local_a0 != 0);
        if (local_10 == 0) {
          local_b0 = (uint *)0x0;
        }
        else {
          local_b0 = FUN_10014f40(local_a0);
        }
        local_c = local_b0;
      }
      else {
        local_c = FUN_10015040(param_2,local_9c,(undefined4 *)0x0,(undefined4 *)0x0);
        if (local_c != (uint *)0x0) {
          pvVar4 = extraout_ECX_01;
          for (local_14 = 0; local_14 < 6; local_14 = local_14 + 1) {
            if (local_14 != 0) {
              iVar2 = _strcmp((char *)local_9c,(&DAT_1003a9fc)[local_14 * 3]);
              if (iVar2 == 0) {
                local_10 = local_10 + 1;
                pvVar4 = extraout_ECX_02;
              }
              else {
                iVar2 = FUN_10014da0(local_14,local_9c);
                pvVar4 = extraout_ECX_03;
                if (iVar2 == 0) {
                  local_18 = 0;
                }
                else {
                  local_10 = local_10 + 1;
                }
              }
            }
          }
          if (local_18 == 0) {
            if (local_10 == 0) {
              local_b4 = (uint *)0x0;
            }
            else {
              local_b4 = FUN_10014f40(pvVar4);
            }
            local_c = local_b4;
          }
          else {
            local_c = FUN_10014f40(pvVar4);
            __free_dbg(DAT_1003a9fc,2);
            DAT_1003a9fc = (void *)0x0;
          }
        }
      }
    }
    else {
      if (param_2 == (uint *)0x0) {
        local_ac = (&DAT_1003a9fc)[param_1 * 3];
      }
      else {
        local_ac = (uint *)FUN_10014da0(param_1,param_2);
      }
      local_c = local_ac;
    }
    if (local_8 != 0) {
      FUN_1000d1a0(0x13);
      DAT_1003c328 = DAT_1003c328 + -1;
    }
  }
  return local_c;
}



/* FUN_10014da0 @ 10014da0 (403 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined4 __cdecl FUN_10014da0(int param_1,uint *param_2)

{
  uint *puVar1;
  undefined4 uVar2;
  size_t sVar3;
  int iVar4;
  void *this;
  char *pcVar5;
  undefined4 uVar6;
  uint local_ac [2];
  undefined4 local_a4;
  uint local_a0 [33];
  undefined4 local_1c;
  undefined4 local_18 [2];
  undefined *local_10;
  uint *local_c;
  undefined4 local_8;
  
  puVar1 = FUN_10015040(param_2,local_a0,local_ac,&local_a4);
  if (puVar1 == (uint *)0x0) {
    uVar2 = 0;
  }
  else {
    uVar6 = 0x132;
    pcVar5 = "setlocal.c";
    uVar2 = 2;
    sVar3 = _strlen((char *)local_a0);
    local_c = (uint *)__malloc_dbg(this,sVar3 + 1,uVar2,pcVar5,uVar6);
    if (local_c == (uint *)0x0) {
      uVar2 = 0;
    }
    else {
      local_10 = (undefined *)(&DAT_1003a9fc)[param_1 * 3];
      local_8 = *(undefined4 *)(&DAT_1003c190 + param_1 * 4);
      FUN_10007140(local_18,(undefined4 *)(&DAT_1003c1e0 + param_1 * 6),6);
      local_1c = DAT_1003c1a8;
      puVar1 = FUN_1000cf30(local_c,local_a0);
      (&DAT_1003a9fc)[param_1 * 3] = puVar1;
      *(uint *)(&DAT_1003c190 + param_1 * 4) = local_ac[0] & 0xffff;
      FUN_10007140((undefined4 *)(&DAT_1003c1e0 + param_1 * 6),local_ac,6);
      if (param_1 == 2) {
        DAT_1003c1a8 = local_a4;
      }
      if (param_1 == 1) {
        _DAT_1003c1ac = local_a4;
      }
      iVar4 = (**(code **)(&DAT_1003aa00 + param_1 * 0xc))();
      if (iVar4 == 0) {
        if (local_10 != &DAT_1003a8e8) {
          __free_dbg(local_10,2);
        }
        uVar2 = (&DAT_1003a9fc)[param_1 * 3];
      }
      else {
        (&DAT_1003a9fc)[param_1 * 3] = local_10;
        __free_dbg(local_c,2);
        *(undefined4 *)(&DAT_1003c190 + param_1 * 4) = local_8;
        DAT_1003c1a8 = local_1c;
        uVar2 = 0;
      }
    }
  }
  return uVar2;
}



/* FUN_10014f40 @ 10014f40 (256 bytes) */

uint * __fastcall FUN_10014f40(void *param_1)

{
  bool bVar1;
  int iVar2;
  uint *puVar3;
  int local_8;
  
  bVar1 = true;
  if (DAT_1003a9fc == (uint *)0x0) {
    DAT_1003a9fc = (uint *)__malloc_dbg(param_1,0x351,2,"setlocal.c",0x167);
  }
  *(undefined1 *)DAT_1003a9fc = 0;
  local_8 = 1;
  while( true ) {
    __strcats(DAT_1003a9fc,3,*(undefined4 *)(local_8 * 0xc + 0x1003a9f8));
    if (4 < local_8) break;
    FUN_1000cf40(DAT_1003a9fc,(uint *)&DAT_100351f4);
    iVar2 = _strcmp((char *)(&DAT_1003a9fc)[local_8 * 3],(char *)(&DAT_1003a9fc)[(local_8 + 1) * 3])
    ;
    if (iVar2 != 0) {
      bVar1 = false;
    }
    local_8 = local_8 + 1;
  }
  if (bVar1) {
    __free_dbg(DAT_1003a9fc,2);
    DAT_1003a9fc = (uint *)0x0;
    puVar3 = (uint *)PTR_DAT_1003aa14;
  }
  else {
    puVar3 = DAT_1003a9fc;
  }
  return puVar3;
}



/* FUN_10015040 @ 10015040 (388 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

uint * __cdecl FUN_10015040(uint *param_1,uint *param_2,undefined4 *param_3,undefined4 *param_4)

{
  int iVar1;
  uint local_8c [34];
  
  if (param_1 == (uint *)0x0) {
    param_2 = (uint *)0x0;
  }
  else if (((char)*param_1 == 'C') && (*(char *)((int)param_1 + 1) == '\0')) {
    *(undefined1 *)param_2 = 0x43;
    *(undefined1 *)((int)param_2 + 1) = 0;
    if (param_3 != (undefined4 *)0x0) {
      *(undefined2 *)param_3 = 0;
      *(undefined2 *)((int)param_3 + 2) = 0;
      *(undefined2 *)(param_3 + 1) = 0;
    }
    if (param_4 != (undefined4 *)0x0) {
      *param_4 = 0;
    }
  }
  else {
    iVar1 = _strcmp(&DAT_1003a970,(char *)param_1);
    if ((iVar1 != 0) && (iVar1 = _strcmp(&DAT_1003a8ec,(char *)param_1), iVar1 != 0)) {
      iVar1 = FUN_10015230((char *)local_8c,(byte *)param_1);
      if (iVar1 != 0) {
        return (uint *)0x0;
      }
      iVar1 = FUN_100172b0((char *)local_8c,(undefined2 *)&DAT_1003c1b8,(int)local_8c);
      if (iVar1 == 0) {
        return (uint *)0x0;
      }
      _DAT_1003c1c0 = (uint)DAT_1003c1bc;
      ___lc_lctostr((uint *)&DAT_1003a970,local_8c);
      if ((char)*param_1 == '\0') {
        FUN_1000cf30((uint *)&DAT_1003a8ec,(uint *)&DAT_1003a970);
      }
      else {
        FUN_1000cf30((uint *)&DAT_1003a8ec,param_1);
      }
    }
    if (param_3 != (undefined4 *)0x0) {
      FUN_10007140(param_3,(undefined4 *)&DAT_1003c1b8,6);
    }
    if (param_4 != (undefined4 *)0x0) {
      FUN_10007140(param_4,(undefined4 *)&DAT_1003c1c0,4);
    }
    FUN_1000cf30(param_2,(uint *)&DAT_1003a970);
    param_2 = (uint *)&DAT_1003a970;
  }
  return param_2;
}



/* FUN_100151d0 @ 100151d0 (7 bytes) */

undefined4 FUN_100151d0(void)

{
  return 0;
}



/* __strcats @ 100151e0 (79 bytes) */

/* Library Function - Single Match
    __strcats
   
   Library: Visual Studio 2003 Debug */

void __cdecl __strcats(uint *param_1,int param_2,undefined4 param_3)

{
  int local_c;
  undefined4 *local_8;
  
  local_8 = &param_3;
  for (local_c = 0; local_c < param_2; local_c = local_c + 1) {
    FUN_1000cf40(param_1,(uint *)*local_8);
    local_8 = local_8 + 1;
  }
  return;
}



/* FUN_10015230 @ 10015230 (349 bytes) */

undefined4 __cdecl FUN_10015230(char *param_1,byte *param_2)

{
  byte bVar1;
  undefined4 uVar2;
  size_t _Count;
  int local_8;
  
  _memset(param_1,0,0x88);
  if (*param_2 == 0) {
    uVar2 = 0;
  }
  else if ((*param_2 == 0x2e) && (param_2[1] != 0)) {
    FUN_1000cf30((uint *)(param_1 + 0x80),(uint *)(param_2 + 1));
    uVar2 = 0;
  }
  else {
    local_8 = 0;
    while (_Count = FUN_10017230(param_2,&DAT_1003520c), _Count != 0) {
      bVar1 = param_2[_Count];
      if (((local_8 == 0) && ((int)_Count < 0x40)) && (bVar1 != 0x2e)) {
        _strncpy(param_1,(char *)param_2,_Count);
      }
      else if (((local_8 == 1) && ((int)_Count < 0x40)) && (bVar1 != 0x5f)) {
        _strncpy(param_1 + 0x40,(char *)param_2,_Count);
      }
      else {
        if ((local_8 != 2) || ((bVar1 != 0 && (bVar1 != 0x2c)))) {
          return 0xffffffff;
        }
        _strncpy(param_1 + 0x80,(char *)param_2,_Count);
      }
      if ((bVar1 == 0x2c) || (bVar1 == 0)) {
        return 0;
      }
      param_2 = param_2 + _Count + 1;
      local_8 = local_8 + 1;
    }
    uVar2 = 0xffffffff;
  }
  return uVar2;
}



/* ___lc_lctostr @ 10015390 (101 bytes) */

/* Library Function - Single Match
    ___lc_lctostr
   
   Library: Visual Studio 2003 Debug */

void __cdecl ___lc_lctostr(uint *param_1,uint *param_2)

{
  FUN_1000cf30(param_1,param_2);
  if ((char)param_2[0x10] != '\0') {
    __strcats(param_1,2,&DAT_10035214);
  }
  if ((char)param_2[0x20] != '\0') {
    __strcats(param_1,2,&DAT_10035210);
  }
  return;
}



/* FUN_10015400 @ 10015400 (482 bytes) */

uint __fastcall FUN_10015400(void *param_1)

{
  void *local_10;
  uint local_c;
  undefined4 *local_8;
  
  local_c = 0xffffffff;
  FUN_1000d100(param_1,0x12);
  local_10 = (void *)0x0;
  do {
    if (0x3f < (int)local_10) {
LAB_100155d0:
      FUN_1000d1a0(0x12);
      return local_c;
    }
    if ((&DAT_1003d980)[(int)local_10] == 0) {
      local_8 = (undefined4 *)__malloc_dbg(local_10,0x480,2,"osfinfo.c",0x79);
      if (local_8 != (undefined4 *)0x0) {
        (&DAT_1003d980)[(int)local_10] = local_8;
        DAT_1003dabc = DAT_1003dabc + 0x20;
        for (; local_8 < (undefined4 *)((&DAT_1003d980)[(int)local_10] + 0x480);
            local_8 = local_8 + 9) {
          *(undefined1 *)(local_8 + 1) = 0;
          *local_8 = 0xffffffff;
          *(undefined1 *)((int)local_8 + 5) = 10;
          local_8[2] = 0;
        }
        local_c = (int)local_10 << 5;
        FUN_10015910(local_c);
      }
      goto LAB_100155d0;
    }
    for (local_8 = (undefined4 *)(&DAT_1003d980)[(int)local_10];
        local_8 < (undefined4 *)((&DAT_1003d980)[(int)local_10] + 0x480); local_8 = local_8 + 9) {
      if ((*(byte *)(local_8 + 1) & 1) == 0) {
        if (local_8[2] == 0) {
          FUN_1000d100(local_8,0x11);
          if (local_8[2] == 0) {
            InitializeCriticalSection((LPCRITICAL_SECTION)(local_8 + 3));
            local_8[2] = local_8[2] + 1;
          }
          FUN_1000d1a0(0x11);
        }
        EnterCriticalSection((LPCRITICAL_SECTION)(local_8 + 3));
        if ((*(byte *)(local_8 + 1) & 1) == 0) {
          *local_8 = 0xffffffff;
          local_c = (int)local_10 * 0x20 + ((int)local_8 - (&DAT_1003d980)[(int)local_10]) / 0x24;
          break;
        }
        LeaveCriticalSection((LPCRITICAL_SECTION)(local_8 + 3));
      }
    }
    if (local_c != 0xffffffff) goto LAB_100155d0;
    local_10 = (void *)((int)local_10 + 1);
  } while( true );
}



/* __set_osfhnd @ 100155f0 (183 bytes) */

/* Library Function - Single Match
    __set_osfhnd
   
   Library: Visual Studio 2003 Debug */

int __cdecl __set_osfhnd(int param_1,intptr_t param_2)

{
  int iVar1;
  DWORD *pDVar2;
  
  if (((uint)param_1 < DAT_1003dabc) &&
     (*(int *)((&DAT_1003d980)[param_1 >> 5] + (param_1 & 0x1fU) * 0x24) == -1)) {
    if (DAT_1003bf88 == 1) {
      if (param_1 == 0) {
        SetStdHandle(0xfffffff6,(HANDLE)param_2);
      }
      else if (param_1 == 1) {
        SetStdHandle(0xfffffff5,(HANDLE)param_2);
      }
      else if (param_1 == 2) {
        SetStdHandle(0xfffffff4,(HANDLE)param_2);
      }
    }
    *(intptr_t *)((&DAT_1003d980)[param_1 >> 5] + (param_1 & 0x1fU) * 0x24) = param_2;
    iVar1 = 0;
  }
  else {
    pDVar2 = FUN_10012820();
    *pDVar2 = 9;
    pDVar2 = FUN_10012830();
    *pDVar2 = 0;
    iVar1 = -1;
  }
  return iVar1;
}



/* FUN_100156b0 @ 100156b0 (216 bytes) */

undefined4 __cdecl FUN_100156b0(uint param_1)

{
  undefined4 uVar1;
  DWORD *pDVar2;
  int iVar3;
  
  if (((param_1 < DAT_1003dabc) &&
      (iVar3 = (int)param_1 >> 5,
      (*(byte *)((&DAT_1003d980)[iVar3] + 4 + (param_1 & 0x1f) * 0x24) & 1) != 0)) &&
     (*(int *)((&DAT_1003d980)[iVar3] + (param_1 & 0x1f) * 0x24) != -1)) {
    if (DAT_1003bf88 == 1) {
      if (param_1 == 0) {
        SetStdHandle(0xfffffff6,(HANDLE)0x0);
      }
      else if (param_1 == 1) {
        SetStdHandle(0xfffffff5,(HANDLE)0x0);
      }
      else if (param_1 == 2) {
        SetStdHandle(0xfffffff4,(HANDLE)0x0);
      }
    }
    *(undefined4 *)((&DAT_1003d980)[iVar3] + (param_1 & 0x1f) * 0x24) = 0xffffffff;
    uVar1 = 0;
  }
  else {
    pDVar2 = FUN_10012820();
    *pDVar2 = 9;
    pDVar2 = FUN_10012830();
    *pDVar2 = 0;
    uVar1 = 0xffffffff;
  }
  return uVar1;
}



/* FUN_10015790 @ 10015790 (102 bytes) */

undefined4 __cdecl FUN_10015790(uint param_1)

{
  DWORD *pDVar1;
  undefined4 uVar2;
  
  if ((param_1 < DAT_1003dabc) &&
     ((*(byte *)((&DAT_1003d980)[(int)param_1 >> 5] + 4 + (param_1 & 0x1f) * 0x24) & 1) != 0)) {
    uVar2 = *(undefined4 *)((&DAT_1003d980)[(int)param_1 >> 5] + (param_1 & 0x1f) * 0x24);
  }
  else {
    pDVar1 = FUN_10012820();
    *pDVar1 = 9;
    pDVar1 = FUN_10012830();
    *pDVar1 = 0;
    uVar2 = 0xffffffff;
  }
  return uVar2;
}



/* FUN_10015800 @ 10015800 (260 bytes) */

uint __cdecl FUN_10015800(HANDLE param_1,uint param_2)

{
  DWORD DVar1;
  uint _Filehandle;
  DWORD *pDVar2;
  void *extraout_ECX;
  void *pvVar3;
  byte local_10;
  
  local_10 = 0;
  if ((param_2 & 8) != 0) {
    local_10 = 0x20;
  }
  if ((param_2 & 0x4000) != 0) {
    local_10 = local_10 | 0x80;
  }
  if ((param_2 & 0x80) != 0) {
    local_10 = local_10 | 0x10;
  }
  DVar1 = GetFileType(param_1);
  if (DVar1 == 0) {
    DVar1 = GetLastError();
    __dosmaperr(DVar1);
    _Filehandle = 0xffffffff;
  }
  else {
    if (DVar1 == 2) {
      pvVar3 = (void *)(CONCAT31((int3)((uint)extraout_ECX >> 8),local_10) | 0x40);
      local_10 = (byte)pvVar3;
    }
    else {
      pvVar3 = extraout_ECX;
      if (DVar1 == 3) {
        local_10 = local_10 | 8;
      }
    }
    _Filehandle = FUN_10015400(pvVar3);
    if (_Filehandle == 0xffffffff) {
      pDVar2 = FUN_10012820();
      *pDVar2 = 0x18;
      pDVar2 = FUN_10012830();
      *pDVar2 = 0;
      _Filehandle = 0xffffffff;
    }
    else {
      __set_osfhnd(_Filehandle,(intptr_t)param_1);
      *(byte *)((&DAT_1003d980)[(int)_Filehandle >> 5] + 4 + (_Filehandle & 0x1f) * 0x24) =
           local_10 | 1;
      __unlock_fhandle(_Filehandle);
    }
  }
  return _Filehandle;
}



/* FUN_10015910 @ 10015910 (134 bytes) */

void __cdecl FUN_10015910(uint param_1)

{
  int iVar1;
  void *this;
  
  this = (void *)((param_1 & 0x1f) * 0x24);
  iVar1 = (&DAT_1003d980)[(int)param_1 >> 5];
  if (*(int *)((int)this + iVar1 + 8) == 0) {
    FUN_1000d100(this,0x11);
    if (*(int *)((int)this + iVar1 + 8) == 0) {
      InitializeCriticalSection((LPCRITICAL_SECTION)((int)this + iVar1 + 0xc));
      *(int *)((int)this + iVar1 + 8) = *(int *)((int)this + iVar1 + 8) + 1;
    }
    FUN_1000d1a0(0x11);
  }
  EnterCriticalSection
            ((LPCRITICAL_SECTION)
             ((&DAT_1003d980)[(int)param_1 >> 5] + 0xc + (param_1 & 0x1f) * 0x24));
  return;
}



/* __unlock_fhandle @ 100159a0 (38 bytes) */

/* Library Function - Single Match
    __unlock_fhandle
   
   Library: Visual Studio 2003 Debug */

void __cdecl __unlock_fhandle(int _Filehandle)

{
  LeaveCriticalSection
            ((LPCRITICAL_SECTION)
             ((&DAT_1003d980)[_Filehandle >> 5] + 0xc + (_Filehandle & 0x1fU) * 0x24));
  return;
}



/* FUN_100159d0 @ 100159d0 (218 bytes) */

int __fastcall FUN_100159d0(void *param_1)

{
  int iVar1;
  int local_c;
  int local_8;
  
  local_8 = 0;
  FUN_1000d100(param_1,2);
  for (local_c = 3; local_c < DAT_1003d680; local_c = local_c + 1) {
    if (*(int *)(DAT_1003c33c + local_c * 4) != 0) {
      if ((*(uint *)(*(int *)(DAT_1003c33c + local_c * 4) + 0xc) & 0x83) != 0) {
        iVar1 = FUN_10018050(*(undefined ***)(DAT_1003c33c + local_c * 4));
        if (iVar1 != -1) {
          local_8 = local_8 + 1;
        }
      }
      if (0x13 < local_c) {
        DeleteCriticalSection((LPCRITICAL_SECTION)(*(int *)(DAT_1003c33c + local_c * 4) + 0x20));
        __free_dbg(*(void **)(DAT_1003c33c + local_c * 4),2);
        *(undefined4 *)(DAT_1003c33c + local_c * 4) = 0;
      }
    }
  }
  FUN_1000d1a0(2);
  return local_8;
}



/* FUN_10015ab0 @ 10015ab0 (68 bytes) */

int __thiscall FUN_10015ab0(void *this,undefined **param_1)

{
  int iVar1;
  
  if (param_1 == (undefined **)0x0) {
    iVar1 = FUN_10015c20(this,0);
  }
  else {
    FUN_100147b0(this,param_1);
    iVar1 = FUN_10015b00((int *)param_1);
    FUN_10014820(param_1);
  }
  return iVar1;
}



/* FUN_10015b00 @ 10015b00 (65 bytes) */

int __cdecl FUN_10015b00(int *param_1)

{
  int iVar1;
  DWORD DVar2;
  
  iVar1 = FUN_10015b50(param_1);
  if (iVar1 == 0) {
    if ((param_1[3] & 0x4000U) == 0) {
      iVar1 = 0;
    }
    else {
      DVar2 = FUN_100181a0(param_1[4]);
      iVar1 = -(uint)(DVar2 != 0);
    }
  }
  else {
    iVar1 = -1;
  }
  return iVar1;
}



/* FUN_10015b50 @ 10015b50 (183 bytes) */

undefined4 __cdecl FUN_10015b50(int *param_1)

{
  DWORD DVar1;
  DWORD DVar2;
  undefined4 local_8;
  
  local_8 = 0;
  if ((((param_1[3] & 3U) == 2) && ((param_1[3] & 0x108U) != 0)) &&
     (DVar2 = *param_1 - param_1[2], 0 < (int)DVar2)) {
    DVar1 = FUN_10014240(param_1[4],(char *)param_1[2],DVar2);
    if (DVar1 == DVar2) {
      if ((param_1[3] & 0x80U) != 0) {
        param_1[3] = param_1[3] & 0xfffffffd;
      }
    }
    else {
      param_1[3] = param_1[3] | 0x20;
      local_8 = 0xffffffff;
    }
  }
  *param_1 = param_1[2];
  param_1[1] = 0;
  return local_8;
}



/* FUN_10015c10 @ 10015c10 (15 bytes) */

void __fastcall FUN_10015c10(void *param_1)

{
  FUN_10015c20(param_1,1);
  return;
}



/* FUN_10015c20 @ 10015c20 (319 bytes) */

int __thiscall FUN_10015c20(void *this,int param_1)

{
  void *this_00;
  int iVar1;
  int local_10;
  int local_c;
  int local_8;
  
  local_8 = 0;
  local_c = 0;
  FUN_1000d100(this,2);
  for (local_10 = 0; local_10 < DAT_1003d680; local_10 = local_10 + 1) {
    if ((*(int *)(DAT_1003c33c + local_10 * 4) != 0) &&
       ((*(uint *)(*(int *)(DAT_1003c33c + local_10 * 4) + 0xc) & 0x83) != 0)) {
      this_00 = *(void **)(DAT_1003c33c + local_10 * 4);
      FUN_100147f0(this_00,local_10,(int)this_00);
      if ((*(uint *)(*(int *)(DAT_1003c33c + local_10 * 4) + 0xc) & 0x83) != 0) {
        if (param_1 == 1) {
          iVar1 = FUN_10015b00(*(int **)(DAT_1003c33c + local_10 * 4));
          if (iVar1 != -1) {
            local_8 = local_8 + 1;
          }
        }
        else if (((param_1 == 0) &&
                 ((*(uint *)(*(int *)(DAT_1003c33c + local_10 * 4) + 0xc) & 2) != 0)) &&
                (iVar1 = FUN_10015b00(*(int **)(DAT_1003c33c + local_10 * 4)), iVar1 == -1)) {
          local_c = -1;
        }
      }
      FUN_10014860(local_10,*(int *)(DAT_1003c33c + local_10 * 4));
    }
  }
  FUN_1000d1a0(2);
  if (param_1 != 1) {
    local_8 = local_c;
  }
  return local_8;
}



/* __fptrap @ 10015d60 (15 bytes) */

/* Library Function - Single Match
    __fptrap
   
   Library: Visual Studio 2003 Debug */

void __cdecl __fptrap(void)

{
  __amsg_exit(2);
  return;
}



/* ___init_time @ 10015d70 (219 bytes) */

/* Library Function - Single Match
    ___init_time
   
   Library: Visual Studio 2003 Debug */

int __cdecl ___init_time(threadlocinfo *_LocInfo)

{
  int *piVar1;
  int iVar2;
  uint uVar3;
  
  if (DAT_1003c1a4 == 0) {
    PTR_PTR_1003b1b8 = (undefined *)&PTR_DAT_1003b1c0;
    ___free_lc_time((int)DAT_1003c1c4);
    __free_dbg(DAT_1003c1c4,2);
    DAT_1003c1c4 = (int *)0x0;
    iVar2 = 0;
  }
  else {
    piVar1 = (int *)__calloc_dbg(1,0xac,2,"inittime.c",0x48);
    if (piVar1 == (int *)0x0) {
      iVar2 = 1;
    }
    else {
      uVar3 = FUN_10015e50(piVar1);
      if (uVar3 == 0) {
        PTR_PTR_1003b1b8 = (undefined *)piVar1;
        ___free_lc_time((int)DAT_1003c1c4);
        __free_dbg(DAT_1003c1c4,2);
        iVar2 = 0;
        DAT_1003c1c4 = piVar1;
      }
      else {
        ___free_lc_time((int)piVar1);
        __free_dbg(piVar1,2);
        iVar2 = 1;
      }
    }
  }
  return iVar2;
}



/* FUN_10015e50 @ 10015e50 (1423 bytes) */

uint __cdecl FUN_10015e50(int *param_1)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  uint uVar6;
  uint uVar7;
  uint uVar8;
  uint uVar9;
  uint uVar10;
  uint uVar11;
  uint uVar12;
  uint uVar13;
  uint uVar14;
  uint uVar15;
  uint uVar16;
  uint uVar17;
  uint uVar18;
  uint uVar19;
  uint uVar20;
  uint uVar21;
  uint uVar22;
  uint uVar23;
  uint uVar24;
  uint uVar25;
  uint uVar26;
  uint uVar27;
  uint uVar28;
  uint uVar29;
  uint uVar30;
  uint uVar31;
  uint uVar32;
  uint uVar33;
  uint uVar34;
  uint uVar35;
  uint uVar36;
  uint uVar37;
  uint uVar38;
  uint uVar39;
  uint uVar40;
  uint uVar41;
  uint uVar42;
  uint uVar43;
  
  uVar41 = (uint)DAT_1003c1fe;
  uVar1 = (uint)DAT_1003c200;
  if (param_1 == (int *)0x0) {
    uVar1 = 0xffffffff;
  }
  else {
    uVar2 = FUN_10019790(1,uVar41,0x31,param_1 + 1);
    uVar3 = FUN_10019790(1,uVar41,0x32,param_1 + 2);
    uVar4 = FUN_10019790(1,uVar41,0x33,param_1 + 3);
    uVar5 = FUN_10019790(1,uVar41,0x34,param_1 + 4);
    uVar6 = FUN_10019790(1,uVar41,0x35,param_1 + 5);
    uVar7 = FUN_10019790(1,uVar41,0x36,param_1 + 6);
    uVar8 = FUN_10019790(1,uVar41,0x37,param_1);
    uVar9 = FUN_10019790(1,uVar41,0x2a,param_1 + 8);
    uVar10 = FUN_10019790(1,uVar41,0x2b,param_1 + 9);
    uVar11 = FUN_10019790(1,uVar41,0x2c,param_1 + 10);
    uVar12 = FUN_10019790(1,uVar41,0x2d,param_1 + 0xb);
    uVar13 = FUN_10019790(1,uVar41,0x2e,param_1 + 0xc);
    uVar14 = FUN_10019790(1,uVar41,0x2f,param_1 + 0xd);
    uVar15 = FUN_10019790(1,uVar41,0x30,param_1 + 7);
    uVar16 = FUN_10019790(1,uVar41,0x44,param_1 + 0xe);
    uVar17 = FUN_10019790(1,uVar41,0x45,param_1 + 0xf);
    uVar18 = FUN_10019790(1,uVar41,0x46,param_1 + 0x10);
    uVar19 = FUN_10019790(1,uVar41,0x47,param_1 + 0x11);
    uVar20 = FUN_10019790(1,uVar41,0x48,param_1 + 0x12);
    uVar21 = FUN_10019790(1,uVar41,0x49,param_1 + 0x13);
    uVar22 = FUN_10019790(1,uVar41,0x4a,param_1 + 0x14);
    uVar23 = FUN_10019790(1,uVar41,0x4b,param_1 + 0x15);
    uVar24 = FUN_10019790(1,uVar41,0x4c,param_1 + 0x16);
    uVar25 = FUN_10019790(1,uVar41,0x4d,param_1 + 0x17);
    uVar26 = FUN_10019790(1,uVar41,0x4e,param_1 + 0x18);
    uVar27 = FUN_10019790(1,uVar41,0x4f,param_1 + 0x19);
    uVar28 = FUN_10019790(1,uVar41,0x38,param_1 + 0x1a);
    uVar29 = FUN_10019790(1,uVar41,0x39,param_1 + 0x1b);
    uVar30 = FUN_10019790(1,uVar41,0x3a,param_1 + 0x1c);
    uVar31 = FUN_10019790(1,uVar41,0x3b,param_1 + 0x1d);
    uVar32 = FUN_10019790(1,uVar41,0x3c,param_1 + 0x1e);
    uVar33 = FUN_10019790(1,uVar41,0x3d,param_1 + 0x1f);
    uVar34 = FUN_10019790(1,uVar41,0x3e,param_1 + 0x20);
    uVar35 = FUN_10019790(1,uVar41,0x3f,param_1 + 0x21);
    uVar36 = FUN_10019790(1,uVar41,0x40,param_1 + 0x22);
    uVar37 = FUN_10019790(1,uVar41,0x41,param_1 + 0x23);
    uVar38 = FUN_10019790(1,uVar41,0x42,param_1 + 0x24);
    uVar39 = FUN_10019790(1,uVar41,0x43,param_1 + 0x25);
    uVar40 = FUN_10019790(1,uVar41,0x28,param_1 + 0x26);
    uVar41 = FUN_10019790(1,uVar41,0x29,param_1 + 0x27);
    uVar42 = FUN_10019790(1,uVar1,0x1f,param_1 + 0x28);
    uVar43 = FUN_10019790(1,uVar1,0x20,param_1 + 0x29);
    uVar1 = FUN_10019790(1,uVar1,0x1003,param_1 + 0x2a);
    uVar1 = uVar2 | uVar3 | uVar4 | uVar5 | uVar6 | uVar7 | uVar8 | uVar9 | uVar10 | uVar11 | uVar12
            | uVar13 | uVar14 | uVar15 | uVar16 | uVar17 | uVar18 | uVar19 | uVar20 | uVar21 |
            uVar22 | uVar23 | uVar24 | uVar25 | uVar26 | uVar27 | uVar28 | uVar29 | uVar30 | uVar31
            | uVar32 | uVar33 | uVar34 | uVar35 | uVar36 | uVar37 | uVar38 | uVar39 | uVar40 |
            uVar41 | uVar42 | uVar43 | uVar1;
  }
  return uVar1;
}



/* ___free_lc_time @ 100163e0 (779 bytes) */

/* Library Function - Single Match
    ___free_lc_time
   
   Library: Visual Studio 2003 Debug */

void __cdecl ___free_lc_time(int param_1)

{
  undefined4 *puVar1;
  
  if (param_1 != 0) {
    __free_dbg(*(void **)(param_1 + 4),2);
    __free_dbg(*(void **)(param_1 + 8),2);
    puVar1 = *(undefined4 **)(param_1 + 0xc);
    __free_dbg(puVar1,2);
    __free_dbg((void *)puVar1[4],2);
    __free_dbg((void *)puVar1[5],2);
    __free_dbg((void *)puVar1[6],2);
    __free_dbg((void *)*puVar1,2);
    __free_dbg((void *)puVar1[8],2);
    __free_dbg((void *)puVar1[9],2);
    __free_dbg((void *)puVar1[10],2);
    __free_dbg((void *)puVar1[0xb],2);
    __free_dbg((void *)puVar1[0xc],2);
    __free_dbg((void *)puVar1[0xd],2);
    __free_dbg((void *)puVar1[7],2);
    __free_dbg((void *)puVar1[0xe],2);
    __free_dbg((void *)puVar1[0xf],2);
    __free_dbg((void *)puVar1[0x10],2);
    __free_dbg((void *)puVar1[0x11],2);
    __free_dbg((void *)puVar1[0x12],2);
    __free_dbg((void *)puVar1[0x13],2);
    __free_dbg((void *)puVar1[0x14],2);
    __free_dbg((void *)puVar1[0x15],2);
    __free_dbg((void *)puVar1[0x16],2);
    __free_dbg((void *)puVar1[0x17],2);
    __free_dbg((void *)puVar1[0x18],2);
    __free_dbg((void *)puVar1[0x19],2);
    __free_dbg((void *)puVar1[0x1a],2);
    __free_dbg((void *)puVar1[0x1b],2);
    __free_dbg((void *)puVar1[0x1c],2);
    __free_dbg((void *)puVar1[0x1d],2);
    __free_dbg((void *)puVar1[0x1e],2);
    __free_dbg((void *)puVar1[0x1f],2);
    __free_dbg((void *)puVar1[0x20],2);
    __free_dbg((void *)puVar1[0x21],2);
    __free_dbg((void *)puVar1[0x22],2);
    __free_dbg((void *)puVar1[0x23],2);
    __free_dbg((void *)puVar1[0x24],2);
    __free_dbg((void *)puVar1[0x25],2);
    __free_dbg((void *)puVar1[0x26],2);
    __free_dbg((void *)puVar1[0x27],2);
    __free_dbg((void *)puVar1[0x28],2);
    __free_dbg((void *)puVar1[0x29],2);
    __free_dbg((void *)puVar1[0x2a],2);
  }
  return;
}



/* FUN_100166f0 @ 100166f0 (678 bytes) */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined4 FUN_100166f0(void)

{
  undefined *this;
  uint uVar1;
  uint uVar2;
  undefined4 uVar3;
  void *this_00;
  void *this_01;
  uint uVar4;
  
  uVar4 = 0;
  uVar2 = (uint)DAT_1003c1fa;
  if (DAT_1003c1a0 == 0) {
    __free_dbg(DAT_1003c1c8,2);
    __free_dbg(DAT_1003c1cc,2);
    __free_dbg(DAT_1003c1d0,2);
    DAT_1003c1c8 = (void *)0x0;
    DAT_1003c1cc = (void *)0x0;
    DAT_1003c1d0 = (char *)0x0;
    uVar3 = __malloc_dbg(this_00,2,2,"initnum.c",0x88);
    *(undefined4 *)PTR_PTR_1003b2a8 = uVar3;
    if (*(int *)PTR_PTR_1003b2a8 == 0) {
      uVar3 = 0xffffffff;
    }
    else {
      FUN_1000cf30(*(uint **)PTR_PTR_1003b2a8,(uint *)&DAT_10035210);
      uVar3 = __malloc_dbg(this_01,2,2,"initnum.c",0x8d);
      *(undefined4 *)(PTR_PTR_1003b2a8 + 4) = uVar3;
      this = PTR_PTR_1003b2a8;
      if (*(int *)(PTR_PTR_1003b2a8 + 4) == 0) {
        uVar3 = 0xffffffff;
      }
      else {
        **(undefined1 **)(PTR_PTR_1003b2a8 + 4) = 0;
        uVar3 = __malloc_dbg(this,2,2,"initnum.c",0x92);
        *(undefined4 *)(PTR_PTR_1003b2a8 + 8) = uVar3;
        if (*(int *)(PTR_PTR_1003b2a8 + 8) == 0) {
          uVar3 = 0xffffffff;
        }
        else {
          **(undefined1 **)(PTR_PTR_1003b2a8 + 8) = 0;
          DAT_1003a350 = **(undefined1 **)PTR_PTR_1003b2a8;
          _DAT_1003a354 = 1;
          uVar3 = 0;
        }
      }
    }
  }
  else {
    uVar1 = FUN_10019790(1,uVar2,0xe,(int *)&DAT_1003c1c8);
    uVar4 = uVar4 | uVar1;
    uVar1 = FUN_10019790(1,uVar2,0xf,(int *)&DAT_1003c1cc);
    uVar4 = uVar4 | uVar1;
    uVar2 = FUN_10019790(1,uVar2,0x10,(int *)&DAT_1003c1d0);
    uVar4 = uVar4 | uVar2;
    fix_grouping(DAT_1003c1d0);
    if (uVar4 == 0) {
      if (*(undefined **)PTR_PTR_1003b2a8 != &DAT_1003b270) {
        __free_dbg(*(void **)PTR_PTR_1003b2a8,2);
        __free_dbg(*(void **)(PTR_PTR_1003b2a8 + 4),2);
        __free_dbg(*(void **)(PTR_PTR_1003b2a8 + 8),2);
      }
      *(void **)PTR_PTR_1003b2a8 = DAT_1003c1c8;
      *(void **)(PTR_PTR_1003b2a8 + 4) = DAT_1003c1cc;
      *(char **)(PTR_PTR_1003b2a8 + 8) = DAT_1003c1d0;
      DAT_1003a350 = **(undefined1 **)PTR_PTR_1003b2a8;
      _DAT_1003a354 = 1;
      uVar3 = 0;
    }
    else {
      __free_dbg(DAT_1003c1c8,2);
      __free_dbg(DAT_1003c1cc,2);
      __free_dbg(DAT_1003c1d0,2);
      DAT_1003c1c8 = (void *)0x0;
      DAT_1003c1cc = (void *)0x0;
      DAT_1003c1d0 = (char *)0x0;
      uVar3 = 0xffffffff;
    }
  }
  return uVar3;
}



/* fix_grouping @ 100169a0 (125 bytes) */

/* Library Function - Single Match
    _fix_grouping
   
   Library: Visual Studio */

void __cdecl fix_grouping(char *param_1)

{
  char *local_8;
  
  while (*param_1 != '\0') {
    if ((*param_1 < '0') || ('9' < *param_1)) {
      if (*param_1 == ';') {
        local_8 = param_1;
        do {
          *local_8 = local_8[1];
          local_8 = local_8 + 1;
        } while (*local_8 != '\0');
      }
      else {
        param_1 = param_1 + 1;
      }
    }
    else {
      *param_1 = *param_1 + -0x30;
      param_1 = param_1 + 1;
    }
  }
  return;
}



/* FUN_10016a20 @ 10016a20 (304 bytes) */

undefined4 FUN_10016a20(void)

{
  undefined4 *puVar1;
  undefined4 uVar2;
  uint uVar3;
  
  if (DAT_1003c19c == 0) {
    PTR_DAT_1003b278 = *(undefined **)PTR_PTR_1003b2a8;
    PTR_DAT_1003b27c = *(undefined **)(PTR_PTR_1003b2a8 + 4);
    PTR_DAT_1003b280 = *(undefined **)(PTR_PTR_1003b2a8 + 8);
    PTR_PTR_1003b2a8 = (undefined *)&PTR_DAT_1003b278;
    FUN_10016de0((int)DAT_1003c1d4);
    __free_dbg(DAT_1003c1d4,2);
    DAT_1003c1d4 = (undefined4 *)0x0;
    uVar2 = 0;
  }
  else {
    puVar1 = (undefined4 *)__calloc_dbg(1,0x30,2,"initmon.c",0x4a);
    if (puVar1 == (undefined4 *)0x0) {
      uVar2 = 1;
    }
    else {
      uVar3 = FUN_10016b50((int)puVar1);
      if (uVar3 == 0) {
        *puVar1 = *(undefined4 *)PTR_PTR_1003b2a8;
        puVar1[1] = *(undefined4 *)(PTR_PTR_1003b2a8 + 4);
        puVar1[2] = *(undefined4 *)(PTR_PTR_1003b2a8 + 8);
        PTR_PTR_1003b2a8 = (undefined *)puVar1;
        FUN_10016de0((int)DAT_1003c1d4);
        __free_dbg(DAT_1003c1d4,2);
        uVar2 = 0;
        DAT_1003c1d4 = puVar1;
      }
      else {
        FUN_10016de0((int)puVar1);
        __free_dbg(puVar1,2);
        uVar2 = 1;
      }
    }
  }
  return uVar2;
}



/* FUN_10016b50 @ 10016b50 (525 bytes) */

uint __cdecl FUN_10016b50(int param_1)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  uint uVar6;
  uint uVar7;
  uint uVar8;
  uint uVar9;
  uint uVar10;
  uint uVar11;
  uint uVar12;
  uint uVar13;
  uint uVar14;
  uint uVar15;
  
  uVar1 = (uint)DAT_1003c1f4;
  if (param_1 == 0) {
    uVar1 = 0xffffffff;
  }
  else {
    uVar2 = FUN_10019790(1,uVar1,0x15,(int *)(param_1 + 0xc));
    uVar3 = FUN_10019790(1,uVar1,0x14,(int *)(param_1 + 0x10));
    uVar4 = FUN_10019790(1,uVar1,0x16,(int *)(param_1 + 0x14));
    uVar5 = FUN_10019790(1,uVar1,0x17,(int *)(param_1 + 0x18));
    uVar6 = FUN_10019790(1,uVar1,0x18,(int *)(param_1 + 0x1c));
    fix_grouping(*(char **)(param_1 + 0x1c));
    uVar7 = FUN_10019790(1,uVar1,0x50,(int *)(param_1 + 0x20));
    uVar8 = FUN_10019790(1,uVar1,0x51,(int *)(param_1 + 0x24));
    uVar9 = FUN_10019790(0,uVar1,0x1a,(int *)(param_1 + 0x28));
    uVar10 = FUN_10019790(0,uVar1,0x19,(int *)(param_1 + 0x29));
    uVar11 = FUN_10019790(0,uVar1,0x54,(int *)(param_1 + 0x2a));
    uVar12 = FUN_10019790(0,uVar1,0x55,(int *)(param_1 + 0x2b));
    uVar13 = FUN_10019790(0,uVar1,0x56,(int *)(param_1 + 0x2c));
    uVar14 = FUN_10019790(0,uVar1,0x57,(int *)(param_1 + 0x2d));
    uVar15 = FUN_10019790(0,uVar1,0x52,(int *)(param_1 + 0x2e));
    uVar1 = FUN_10019790(0,uVar1,0x53,(int *)(param_1 + 0x2f));
    uVar1 = uVar2 | uVar3 | uVar4 | uVar5 | uVar6 | uVar7 | uVar8 | uVar9 | uVar10 | uVar11 | uVar12
            | uVar13 | uVar14 | uVar15 | uVar1;
  }
  return uVar1;
}



/* fix_grouping @ 10016d60 (125 bytes) */

/* Library Function - Single Match
    _fix_grouping
   
   Library: Visual Studio */

void __cdecl fix_grouping(char *param_1)

{
  char *local_8;
  
  while (*param_1 != '\0') {
    if ((*param_1 < '0') || ('9' < *param_1)) {
      if (*param_1 == ';') {
        local_8 = param_1;
        do {
          *local_8 = local_8[1];
          local_8 = local_8 + 1;
        } while (*local_8 != '\0');
      }
      else {
        param_1 = param_1 + 1;
      }
    }
    else {
      *param_1 = *param_1 + -0x30;
      param_1 = param_1 + 1;
    }
  }
  return;
}



/* FUN_10016de0 @ 10016de0 (147 bytes) */

void __cdecl FUN_10016de0(int param_1)

{
  void *pvVar1;
  
  if ((param_1 != 0) && (*(undefined **)(param_1 + 0xc) != &DAT_1003c230)) {
    __free_dbg(*(void **)(param_1 + 0xc),2);
    __free_dbg(*(void **)(param_1 + 0x10),2);
    pvVar1 = *(void **)(param_1 + 0x14);
    __free_dbg(pvVar1,2);
    __free_dbg(*(void **)((int)pvVar1 + 0x18),2);
    __free_dbg(*(void **)((int)pvVar1 + 0x1c),2);
    __free_dbg(*(void **)((int)pvVar1 + 0x20),2);
    __free_dbg(*(void **)((int)pvVar1 + 0x24),2);
  }
  return;
}



/* FUN_10016e80 @ 10016e80 (928 bytes) */

undefined4 __fastcall FUN_10016e80(void *param_1)

{
  int iVar1;
  LPCSTR pCVar2;
  LPCWSTR pWVar3;
  BOOL BVar4;
  undefined4 uVar5;
  void *extraout_ECX;
  void *this;
  void *this_00;
  void *this_01;
  uint uVar6;
  undefined2 *in_stack_ffffffcc;
  void *pvVar7;
  LPCWSTR pWVar8;
  undefined2 *in_stack_ffffffe0;
  BYTE *local_1c;
  _cpinfo local_18;
  
  if (DAT_1003c198 == 0) {
    PTR_DAT_1003a140 = &DAT_1003a14a;
    PTR_DAT_1003a144 = &DAT_1003a14a;
    __free_dbg(DAT_1003c1d8,2);
    __free_dbg(DAT_1003c1dc,2);
    DAT_1003c1d8 = (void *)0x0;
    DAT_1003c1dc = (void *)0x0;
    uVar5 = 0;
  }
  else {
    if ((DAT_1003c1a8 != 0) ||
       (iVar1 = FUN_10019790(0,(uint)DAT_1003c1ec,0x1004,(int *)&DAT_1003c1a8),
       param_1 = extraout_ECX, iVar1 == 0)) {
      in_stack_ffffffcc = (undefined2 *)__malloc_dbg(param_1,0x202,2,"initctyp.c",0x5c);
      in_stack_ffffffe0 = (undefined2 *)__malloc_dbg(this,0x202,2,"initctyp.c",0x5e);
      pCVar2 = (LPCSTR)__malloc_dbg(this_00,0x101,2,"initctyp.c",0x60);
      pWVar3 = (LPCWSTR)__malloc_dbg(this_01,0x202,2,"initctyp.c",0x62);
      if ((in_stack_ffffffcc != (undefined2 *)0x0) &&
         (((in_stack_ffffffe0 != (undefined2 *)0x0 && (pCVar2 != (LPCSTR)0x0)) &&
          (pWVar3 != (LPCWSTR)0x0)))) {
        local_1c = (BYTE *)pCVar2;
        for (iVar1 = 0; iVar1 < 0x100; iVar1 = iVar1 + 1) {
          *local_1c = (CHAR)iVar1;
          local_1c = local_1c + 1;
        }
        BVar4 = GetCPInfo(DAT_1003c1a8,&local_18);
        if ((BVar4 != 0) && (local_18.MaxCharSize < 3)) {
          DAT_1003a34c = local_18.MaxCharSize & 0xffff;
          if (1 < DAT_1003a34c) {
            for (local_1c = local_18.LeadByte; (*local_1c != 0 && (local_1c[1] != 0));
                local_1c = local_1c + 2) {
              for (uVar6 = (uint)*local_1c; (int)uVar6 <= (int)(uint)local_1c[1]; uVar6 = uVar6 + 1)
              {
                pCVar2[uVar6] = '\0';
              }
            }
          }
          BVar4 = FUN_100139f0(1,pCVar2,0x100,in_stack_ffffffcc + 1,0,0,0);
          if (BVar4 != 0) {
            *in_stack_ffffffcc = 0;
            pWVar8 = pWVar3;
            for (iVar1 = 0; iVar1 < 0x100; iVar1 = iVar1 + 1) {
              *pWVar8 = (WCHAR)iVar1;
              pWVar8 = pWVar8 + 1;
            }
            BVar4 = FUN_10019a30(1,pWVar3,0x100,in_stack_ffffffe0 + 1,0,0);
            if (BVar4 != 0) {
              *in_stack_ffffffe0 = 0;
              if (1 < (int)DAT_1003a34c) {
                for (local_1c = local_18.LeadByte; (*local_1c != 0 && (local_1c[1] != 0));
                    local_1c = local_1c + 2) {
                  for (uVar6 = (uint)*local_1c; (int)uVar6 <= (int)(uint)local_1c[1];
                      uVar6 = uVar6 + 1) {
                    in_stack_ffffffcc[uVar6 + 1] = 0x8000;
                  }
                }
              }
              PTR_DAT_1003a140 = (undefined *)(in_stack_ffffffcc + 1);
              PTR_DAT_1003a144 = (undefined *)(in_stack_ffffffe0 + 1);
              if (DAT_1003c1d8 != (void *)0x0) {
                __free_dbg(DAT_1003c1d8,2);
              }
              DAT_1003c1d8 = in_stack_ffffffcc;
              if (DAT_1003c1dc != (void *)0x0) {
                __free_dbg(DAT_1003c1dc,2);
              }
              DAT_1003c1dc = in_stack_ffffffe0;
              __free_dbg(pCVar2,2);
              __free_dbg(pWVar3,2);
              return 0;
            }
          }
        }
      }
    }
    __free_dbg(in_stack_ffffffcc,2);
    pvVar7 = (void *)0x2;
    __free_dbg(in_stack_ffffffe0,2);
    __free_dbg(pvVar7,2);
    __free_dbg(pvVar7,2);
    uVar5 = 1;
  }
  return uVar5;
}



/* FUN_10017220 @ 10017220 (7 bytes) */

undefined4 FUN_10017220(void)

{
  return 0;
}



/* FUN_10017230 @ 10017230 (62 bytes) */

int __cdecl FUN_10017230(byte *param_1,byte *param_2)

{
  byte bVar1;
  int iVar2;
  byte abStack_28 [32];
  
  abStack_28[0x1c] = 0;
  abStack_28[0x1d] = 0;
  abStack_28[0x1e] = 0;
  abStack_28[0x1f] = 0;
  abStack_28[0x18] = 0;
  abStack_28[0x19] = 0;
  abStack_28[0x1a] = 0;
  abStack_28[0x1b] = 0;
  abStack_28[0x14] = 0;
  abStack_28[0x15] = 0;
  abStack_28[0x16] = 0;
  abStack_28[0x17] = 0;
  abStack_28[0x10] = 0;
  abStack_28[0x11] = 0;
  abStack_28[0x12] = 0;
  abStack_28[0x13] = 0;
  abStack_28[0xc] = 0;
  abStack_28[0xd] = 0;
  abStack_28[0xe] = 0;
  abStack_28[0xf] = 0;
  abStack_28[8] = 0;
  abStack_28[9] = 0;
  abStack_28[10] = 0;
  abStack_28[0xb] = 0;
  abStack_28[4] = 0;
  abStack_28[5] = 0;
  abStack_28[6] = 0;
  abStack_28[7] = 0;
  abStack_28[0] = 0;
  abStack_28[1] = 0;
  abStack_28[2] = 0;
  abStack_28[3] = 0;
  while( true ) {
    bVar1 = *param_2;
    if (bVar1 == 0) break;
    param_2 = param_2 + 1;
    abStack_28[(int)(uint)bVar1 >> 3] = abStack_28[(int)(uint)bVar1 >> 3] | '\x01' << (bVar1 & 7);
  }
  iVar2 = -1;
  do {
    iVar2 = iVar2 + 1;
    bVar1 = *param_1;
    if (bVar1 == 0) {
      return iVar2;
    }
    param_1 = param_1 + 1;
  } while ((abStack_28[(int)(uint)bVar1 >> 3] >> (bVar1 & 7) & 1) == 0);
  return iVar2;
}



/* FUN_10017270 @ 10017270 (58 bytes) */

byte * __cdecl FUN_10017270(byte *param_1,byte *param_2)

{
  byte bVar1;
  byte *pbVar2;
  byte abStack_28 [32];
  
  abStack_28[0x1c] = 0;
  abStack_28[0x1d] = 0;
  abStack_28[0x1e] = 0;
  abStack_28[0x1f] = 0;
  abStack_28[0x18] = 0;
  abStack_28[0x19] = 0;
  abStack_28[0x1a] = 0;
  abStack_28[0x1b] = 0;
  abStack_28[0x14] = 0;
  abStack_28[0x15] = 0;
  abStack_28[0x16] = 0;
  abStack_28[0x17] = 0;
  abStack_28[0x10] = 0;
  abStack_28[0x11] = 0;
  abStack_28[0x12] = 0;
  abStack_28[0x13] = 0;
  abStack_28[0xc] = 0;
  abStack_28[0xd] = 0;
  abStack_28[0xe] = 0;
  abStack_28[0xf] = 0;
  abStack_28[8] = 0;
  abStack_28[9] = 0;
  abStack_28[10] = 0;
  abStack_28[0xb] = 0;
  abStack_28[4] = 0;
  abStack_28[5] = 0;
  abStack_28[6] = 0;
  abStack_28[7] = 0;
  abStack_28[0] = 0;
  abStack_28[1] = 0;
  abStack_28[2] = 0;
  abStack_28[3] = 0;
  while( true ) {
    bVar1 = *param_2;
    if (bVar1 == 0) break;
    param_2 = param_2 + 1;
    abStack_28[(int)(uint)bVar1 >> 3] = abStack_28[(int)(uint)bVar1 >> 3] | '\x01' << (bVar1 & 7);
  }
  do {
    pbVar2 = param_1;
    bVar1 = *pbVar2;
    if (bVar1 == 0) {
      return (byte *)0x0;
    }
    param_1 = pbVar2 + 1;
  } while ((abStack_28[(int)(uint)bVar1 >> 3] >> (bVar1 & 7) & 1) == 0);
  return pbVar2;
}



/* FUN_100172b0 @ 100172b0 (512 bytes) */

undefined4 __cdecl FUN_100172b0(char *param_1,undefined2 *param_2,int param_3)

{
  int iVar1;
  undefined4 uVar2;
  uint _Value;
  BOOL BVar3;
  code *local_c;
  undefined2 local_8;
  
  if (DAT_1003c224 == (code *)0x0) {
    iVar1 = FUN_10017d80();
    if (iVar1 == 0) {
      local_c = crtGetLocaleInfoA;
    }
    else {
      local_c = GetLocaleInfoA_exref;
    }
    DAT_1003c224 = local_c;
  }
  if (param_1 == (char *)0x0) {
    FUN_10017bd0();
  }
  else {
    DAT_1003c214 = param_1;
    if ((param_1 != (char *)0x0) && (*param_1 != '\0')) {
      FUN_100174b0(0x1003afb0,0x40,(int *)&DAT_1003c214);
    }
    DAT_1003c218 = param_1 + 0x40;
    if ((DAT_1003c218 != (char *)0x0) && (*DAT_1003c218 != '\0')) {
      FUN_100174b0(0x1003aef8,0x16,(int *)&DAT_1003c218);
    }
    DAT_1003c21c = 0;
    if ((DAT_1003c214 == (char *)0x0) || (*DAT_1003c214 == '\0')) {
      if ((DAT_1003c218 == (char *)0x0) || (*DAT_1003c218 == '\0')) {
        FUN_10017bd0();
      }
      else {
        FUN_10017ad0();
      }
    }
    else if ((DAT_1003c218 == (char *)0x0) || (*DAT_1003c218 == '\0')) {
      FUN_10017930();
    }
    else {
      FUN_10017540();
    }
  }
  if (DAT_1003c21c == 0) {
    uVar2 = 0;
  }
  else {
    _Value = FUN_10017c00((byte *)(param_1 + 0x80));
    if ((_Value == 0) || (BVar3 = IsValidCodePage(_Value & 0xffff), BVar3 == 0)) {
      uVar2 = 0;
    }
    else {
      BVar3 = IsValidLocale(DAT_1003c204,1);
      if (BVar3 == 0) {
        uVar2 = 0;
      }
      else {
        if (param_2 != (undefined2 *)0x0) {
          *param_2 = (undefined2)DAT_1003c204;
          param_2[1] = (undefined2)DAT_1003c220;
          local_8 = (undefined2)_Value;
          param_2[2] = local_8;
        }
        if (param_3 != 0) {
          iVar1 = (*DAT_1003c224)(DAT_1003c204,0x1001,param_3,0x40);
          if (iVar1 == 0) {
            return 0;
          }
          iVar1 = (*DAT_1003c224)(DAT_1003c220,0x1002,param_3 + 0x40,0x40);
          if (iVar1 == 0) {
            return 0;
          }
          __itoa(_Value,(char *)(param_3 + 0x80),10);
        }
        uVar2 = 1;
      }
    }
  }
  return uVar2;
}



/* FUN_100174b0 @ 100174b0 (130 bytes) */

void __cdecl FUN_100174b0(int param_1,int param_2,int *param_3)

{
  int iVar1;
  int local_10;
  uint local_c;
  
  local_c = 1;
  local_10 = 0;
  while ((local_10 <= param_2 && (local_c != 0))) {
    iVar1 = (local_10 + param_2) / 2;
    local_c = FUN_10019ca0(param_3,(byte *)*param_3,*(byte **)(param_1 + iVar1 * 8));
    if (local_c == 0) {
      *param_3 = param_1 + 4 + iVar1 * 8;
    }
    else if ((int)local_c < 0) {
      param_2 = iVar1 + -1;
    }
    else {
      local_10 = iVar1 + 1;
    }
  }
  return;
}



/* FUN_10017540 @ 10017540 (186 bytes) */

void FUN_10017540(void)

{
  size_t sVar1;
  int local_8;
  
  sVar1 = _strlen(DAT_1003c214);
  DAT_1003c210 = (uint)(sVar1 == 3);
  sVar1 = _strlen(DAT_1003c218);
  DAT_1003c208 = (uint)(sVar1 == 3);
  DAT_1003c204 = 0;
  if (DAT_1003c210 == 0) {
    local_8 = _GetPrimaryLen(DAT_1003c214);
  }
  else {
    local_8 = 2;
  }
  DAT_1003c20c = local_8;
  EnumSystemLocalesA(FUN_10017600,1);
  if ((((DAT_1003c21c & 0x100) == 0) || ((DAT_1003c21c & 0x200) == 0)) || ((DAT_1003c21c & 7) == 0))
  {
    DAT_1003c21c = 0;
  }
  return;
}



/* FUN_10017600 @ 10017600 (804 bytes) */

bool FUN_10017600(char *param_1)

{
  char cVar1;
  int iVar2;
  int iVar3;
  uint uVar4;
  void *pvVar5;
  byte local_7c [120];
  
  iVar2 = FUN_10017f60(param_1);
  iVar3 = (*DAT_1003c224)(iVar2,(-(uint)(DAT_1003c208 != 0) & 0xfffff005) + 0x1002,local_7c,0x78);
  if (iVar3 == 0) {
    DAT_1003c21c = 0;
    cVar1 = '\x01';
  }
  else {
    uVar4 = FUN_10019ca0(local_7c,DAT_1003c218,local_7c);
    if (uVar4 == 0) {
      iVar3 = (*DAT_1003c224)(iVar2,(-(uint)(DAT_1003c210 != 0) & 0xfffff002) + 0x1001,local_7c,0x78
                             );
      if (iVar3 == 0) {
        DAT_1003c21c = 0;
        return true;
      }
      uVar4 = FUN_10019ca0(DAT_1003c214,DAT_1003c214,local_7c);
      if (uVar4 == 0) {
        DAT_1003c21c = DAT_1003c21c | 0x304;
        DAT_1003c204 = iVar2;
        DAT_1003c220 = iVar2;
      }
      else if ((DAT_1003c21c & 2) == 0) {
        if ((DAT_1003c20c == (void *)0x0) ||
           (iVar3 = FUN_10019d70(DAT_1003c214,(char *)local_7c,DAT_1003c20c), iVar3 != 0)) {
          if (((DAT_1003c21c & 1) == 0) && (iVar3 = FUN_10017ca0((short)iVar2), iVar3 != 0)) {
            DAT_1003c21c = DAT_1003c21c | 1;
            DAT_1003c220 = iVar2;
          }
        }
        else {
          DAT_1003c21c = DAT_1003c21c | 2;
          DAT_1003c220 = iVar2;
          pvVar5 = (void *)_strlen((char *)DAT_1003c214);
          if (pvVar5 == DAT_1003c20c) {
            DAT_1003c204 = iVar2;
          }
        }
      }
    }
    if ((DAT_1003c21c & 0x300) != 0x300) {
      iVar3 = (*DAT_1003c224)(iVar2,(-(uint)(DAT_1003c210 != 0) & 0xfffff002) + 0x1001,local_7c,0x78
                             );
      if (iVar3 == 0) {
        DAT_1003c21c = 0;
        return true;
      }
      uVar4 = FUN_10019ca0(DAT_1003c214,DAT_1003c214,local_7c);
      if (uVar4 == 0) {
        uVar4 = DAT_1003c21c | 0x200;
        if (DAT_1003c210 == 0) {
          DAT_1003c21c = uVar4;
          if ((DAT_1003c20c == (void *)0x0) ||
             (pvVar5 = (void *)_strlen((char *)DAT_1003c214), pvVar5 != DAT_1003c20c)) {
            DAT_1003c21c = DAT_1003c21c | 0x100;
            if (DAT_1003c204 == 0) {
              DAT_1003c204 = iVar2;
            }
          }
          else {
            iVar3 = FUN_10017cf0(iVar2,1);
            if ((iVar3 != 0) && (DAT_1003c21c = DAT_1003c21c | 0x100, DAT_1003c204 == 0)) {
              DAT_1003c204 = iVar2;
            }
          }
        }
        else {
          DAT_1003c21c = DAT_1003c21c | 0x300;
          if (DAT_1003c204 == 0) {
            DAT_1003c204 = iVar2;
          }
        }
      }
      else if ((((DAT_1003c210 == 0) && (DAT_1003c20c != (void *)0x0)) &&
               (iVar3 = FUN_10019d70(DAT_1003c214,(char *)local_7c,DAT_1003c20c), iVar3 == 0)) &&
              ((iVar3 = FUN_10017cf0(iVar2,0), iVar3 != 0 &&
               (DAT_1003c21c = DAT_1003c21c | 0x100, DAT_1003c204 == 0)))) {
        DAT_1003c204 = iVar2;
      }
    }
    cVar1 = '\x01' - ((DAT_1003c21c & 4) != 0);
  }
  return (bool)cVar1;
}



/* FUN_10017930 @ 10017930 (116 bytes) */

void FUN_10017930(void)

{
  size_t sVar1;
  int local_8;
  
  sVar1 = _strlen(DAT_1003c214);
  DAT_1003c210 = (uint)(sVar1 == 3);
  if (DAT_1003c210 == 0) {
    local_8 = _GetPrimaryLen(DAT_1003c214);
  }
  else {
    local_8 = 2;
  }
  DAT_1003c20c = local_8;
  EnumSystemLocalesA(FUN_100179b0,1);
  if ((DAT_1003c21c & 4) == 0) {
    DAT_1003c21c = 0;
  }
  return;
}



/* FUN_100179b0 @ 100179b0 (287 bytes) */

bool FUN_100179b0(char *param_1)

{
  char cVar1;
  int iVar2;
  int iVar3;
  uint uVar4;
  char local_7c [120];
  
  iVar2 = FUN_10017f60(param_1);
  iVar3 = (*DAT_1003c224)(iVar2,(-(uint)(DAT_1003c210 != 0) & 0xfffff002) + 0x1001,local_7c,0x78);
  if (iVar3 == 0) {
    DAT_1003c21c = 0;
    cVar1 = '\x01';
  }
  else {
    uVar4 = FUN_10019ca0(local_7c,DAT_1003c214,(byte *)local_7c);
    if (uVar4 == 0) {
      if ((DAT_1003c210 != 0) || (iVar3 = FUN_10017cf0(iVar2,1), iVar3 != 0)) {
        DAT_1003c21c = DAT_1003c21c | 4;
        DAT_1003c204 = iVar2;
        DAT_1003c220 = iVar2;
      }
    }
    else if ((((DAT_1003c210 == 0) && (DAT_1003c20c != (void *)0x0)) &&
             (iVar3 = FUN_10019d70(DAT_1003c214,local_7c,DAT_1003c20c), iVar3 == 0)) &&
            (iVar3 = FUN_10017cf0(iVar2,0), iVar3 != 0)) {
      DAT_1003c21c = DAT_1003c21c | 4;
      DAT_1003c204 = iVar2;
      DAT_1003c220 = iVar2;
    }
    cVar1 = '\x01' - ((DAT_1003c21c & 4) != 0);
  }
  return (bool)cVar1;
}



/* FUN_10017ad0 @ 10017ad0 (69 bytes) */

void FUN_10017ad0(void)

{
  size_t sVar1;
  
  sVar1 = _strlen(DAT_1003c218);
  DAT_1003c208 = (uint)(sVar1 == 3);
  EnumSystemLocalesA(FUN_10017b20,1);
  if ((DAT_1003c21c & 4) == 0) {
    DAT_1003c21c = 0;
  }
  return;
}



/* FUN_10017b20 @ 10017b20 (172 bytes) */

bool FUN_10017b20(char *param_1)

{
  char cVar1;
  int iVar2;
  int iVar3;
  uint uVar4;
  undefined1 local_7c [120];
  
  iVar2 = FUN_10017f60(param_1);
  iVar3 = (*DAT_1003c224)(iVar2,(-(uint)(DAT_1003c208 != 0) & 0xfffff005) + 0x1002,local_7c,0x78);
  if (iVar3 == 0) {
    DAT_1003c21c = 0;
    cVar1 = '\x01';
  }
  else {
    uVar4 = FUN_10019ca0(local_7c,DAT_1003c218,local_7c);
    if (uVar4 == 0) {
      iVar3 = FUN_10017ca0((short)iVar2);
      if (iVar3 != 0) {
        DAT_1003c21c = DAT_1003c21c | 4;
        DAT_1003c204 = iVar2;
        DAT_1003c220 = iVar2;
      }
    }
    cVar1 = '\x01' - ((DAT_1003c21c & 4) != 0);
  }
  return (bool)cVar1;
}



/* FUN_10017bd0 @ 10017bd0 (43 bytes) */

void FUN_10017bd0(void)

{
  DAT_1003c21c = DAT_1003c21c | 0x104;
  DAT_1003c220 = GetUserDefaultLCID();
  DAT_1003c204 = DAT_1003c220;
  return;
}



/* FUN_10017c00 @ 10017c00 (155 bytes) */

int __cdecl FUN_10017c00(byte *param_1)

{
  int iVar1;
  byte local_c [8];
  
  if (((param_1 == (byte *)0x0) || (*param_1 == 0)) ||
     (iVar1 = _strcmp((char *)param_1,"ACP"), iVar1 == 0)) {
    iVar1 = (*DAT_1003c224)(DAT_1003c220,0x1004,local_c,8);
    if (iVar1 == 0) {
      return 0;
    }
    param_1 = local_c;
  }
  else {
    iVar1 = _strcmp((char *)param_1,"OCP");
    if (iVar1 == 0) {
      iVar1 = (*DAT_1003c224)(DAT_1003c220,0xb,local_c,8);
      if (iVar1 == 0) {
        return 0;
      }
      param_1 = local_c;
    }
  }
  iVar1 = FUN_10019e80(param_1);
  return iVar1;
}



/* FUN_10017ca0 @ 10017ca0 (79 bytes) */

undefined4 __cdecl FUN_10017ca0(short param_1)

{
  uint local_c;
  
  local_c = 0;
  while( true ) {
    if (9 < local_c) {
      return 1;
    }
    if (param_1 == *(short *)(&DAT_1003aee4 + local_c * 2)) break;
    local_c = local_c + 1;
  }
  return 0;
}



/* FUN_10017cf0 @ 10017cf0 (135 bytes) */

undefined4 __cdecl FUN_10017cf0(int param_1,int param_2)

{
  int iVar1;
  undefined4 uVar2;
  size_t sVar3;
  size_t sVar4;
  char local_80 [120];
  uint local_8;
  
  local_8 = (uint)((ushort)param_1 & 0x3ff | 0x400);
  iVar1 = (*DAT_1003c224)(local_8,1,local_80,0x78);
  if (iVar1 == 0) {
    uVar2 = 0;
  }
  else {
    iVar1 = FUN_10017f60(local_80);
    if ((param_1 != iVar1) && (param_2 != 0)) {
      sVar3 = _GetPrimaryLen(DAT_1003c214);
      sVar4 = _strlen(DAT_1003c214);
      if (sVar3 == sVar4) {
        return 0;
      }
    }
    uVar2 = 1;
  }
  return uVar2;
}



/* FUN_10017d80 @ 10017d80 (77 bytes) */

undefined4 FUN_10017d80(void)

{
  BOOL BVar1;
  undefined4 local_9c;
  _OSVERSIONINFOA local_98;
  
  local_98.dwOSVersionInfoSize = 0x94;
  BVar1 = GetVersionExA(&local_98);
  if ((BVar1 == 0) || (local_98.dwPlatformId != 2)) {
    local_9c = 0;
  }
  else {
    local_9c = 1;
  }
  return local_9c;
}



/* crtGetLocaleInfoA @ 10017dd0 (388 bytes) */

/* Library Function - Single Match
    _crtGetLocaleInfoA@16
   
   Library: Visual Studio 2003 Debug
   __stdcall crtGetLocaleInfoA,16 */

int crtGetLocaleInfoA(uint param_1,uint param_2,char *param_3,int param_4)

{
  int iVar1;
  int local_14;
  char *local_c;
  int local_8;
  
  local_14 = 0;
  local_8 = 0x1a;
  local_c = (char *)0x0;
  do {
    if (local_8 < local_14) {
LAB_10017f38:
      iVar1 = GetLocaleInfoA(param_1,param_2,param_3,param_4);
      return iVar1;
    }
    iVar1 = (local_14 + local_8) / 2;
    if (param_1 == *(uint *)(&DAT_1003aa40 + iVar1 * 0x2c)) {
      if (param_2 < 0xc) {
        if (param_2 == 0xb) {
          local_c = &DAT_1003aa5c + iVar1 * 0x2c;
        }
        else if (param_2 == 1) {
          local_c = &DAT_1003aa44 + iVar1 * 0x2c;
        }
        else if (param_2 == 3) {
          local_c = &DAT_1003aa50 + iVar1 * 0x2c;
        }
        else if (param_2 == 7) {
          local_c = &DAT_1003aa58 + iVar1 * 0x2c;
        }
      }
      else if (param_2 == 0x1001) {
        local_c = (&PTR_s_Spanish___Traditional_Sort_1003aa4c)[iVar1 * 0xb];
      }
      else if (param_2 == 0x1002) {
        local_c = (&PTR_s_Spain_1003aa54)[iVar1 * 0xb];
      }
      else if (param_2 == 0x1004) {
        local_c = &DAT_1003aa64 + iVar1 * 0x2c;
      }
      if ((local_c != (char *)0x0) && (0 < param_4)) {
        _strncpy(param_3,local_c,param_4 - 1);
        param_3[param_4 + -1] = '\0';
        return 1;
      }
      goto LAB_10017f38;
    }
    if (param_1 < *(uint *)(&DAT_1003aa40 + iVar1 * 0x2c)) {
      local_8 = iVar1 + -1;
    }
    else {
      local_14 = iVar1 + 1;
    }
  } while( true );
}



/* FUN_10017f60 @ 10017f60 (118 bytes) */

int __cdecl FUN_10017f60(char *param_1)

{
  char local_c;
  int local_8;
  
  local_8 = 0;
  while( true ) {
    local_c = *param_1;
    param_1 = param_1 + 1;
    if (local_c == '\0') break;
    if ((local_c < 'a') || ('f' < local_c)) {
      if (('@' < local_c) && (local_c < 'G')) {
        local_c = local_c + -7;
      }
    }
    else {
      local_c = local_c + -0x27;
    }
    local_8 = local_8 * 0x10 + -0x30 + (int)local_c;
  }
  return local_8;
}



/* _GetPrimaryLen @ 10017fe0 (101 bytes) */

/* Library Function - Single Match
    _GetPrimaryLen
   
   Libraries: Visual Studio 2003 Debug, Visual Studio 2005 Debug, Visual Studio 2008 Debug, Visual
   Studio 2010 Debug */

int __cdecl _GetPrimaryLen(char *param_1)

{
  int local_c;
  char local_8;
  
  local_c = 0;
  local_8 = *param_1;
  while (((param_1 = param_1 + 1, '@' < local_8 && (local_8 < '[')) ||
         (('`' < local_8 && (local_8 < '{'))))) {
    local_c = local_c + 1;
    local_8 = *param_1;
  }
  return local_c;
}



/* FUN_10018050 @ 10018050 (130 bytes) */

undefined4 __cdecl FUN_10018050(undefined **param_1)

{
  code *pcVar1;
  int iVar2;
  undefined4 uVar3;
  undefined4 unaff_EDI;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  if ((param_1 == (undefined **)0x0) &&
     (iVar2 = FUN_1000a330(2,0x100358dc,0x3a,(char *)0x0,(byte *)"stream != NULL",unaff_EDI),
     iVar2 == 1)) {
    pcVar1 = (code *)swi(3);
    uVar3 = (*pcVar1)();
    return uVar3;
  }
  if (((uint)param_1[3] & 0x40) == 0) {
    FUN_100147b0(param_1,param_1);
    local_8 = FUN_100180e0((int *)param_1);
    FUN_10014820(param_1);
  }
  else {
    param_1[3] = (undefined *)0x0;
  }
  return local_8;
}



/* FUN_100180e0 @ 100180e0 (190 bytes) */

undefined4 __cdecl FUN_100180e0(int *param_1)

{
  code *pcVar1;
  int iVar2;
  undefined4 uVar3;
  undefined4 unaff_EDI;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  if ((param_1 == (int *)0x0) &&
     (iVar2 = FUN_1000a330(2,0x100358dc,0x77,(char *)0x0,(byte *)"str != NULL",unaff_EDI),
     iVar2 == 1)) {
    pcVar1 = (code *)swi(3);
    uVar3 = (*pcVar1)();
    return uVar3;
  }
  if ((param_1[3] & 0x83U) != 0) {
    local_8 = FUN_10015b50(param_1);
    FUN_1001a200(param_1);
    iVar2 = FUN_1001a0d0(param_1[4]);
    if (iVar2 < 0) {
      local_8 = 0xffffffff;
    }
    else if (param_1[7] != 0) {
      __free_dbg((void *)param_1[7],2);
      param_1[7] = 0;
    }
  }
  param_1[3] = 0;
  return local_8;
}



/* FUN_100181a0 @ 100181a0 (210 bytes) */

DWORD __cdecl FUN_100181a0(uint param_1)

{
  DWORD *pDVar1;
  HANDLE hFile;
  BOOL BVar2;
  DWORD local_8;
  
  if ((DAT_1003dabc <= param_1) ||
     ((*(byte *)((&DAT_1003d980)[(int)param_1 >> 5] + 4 + (param_1 & 0x1f) * 0x24) & 1) == 0)) {
    pDVar1 = FUN_10012820();
    *pDVar1 = 9;
    return 0xffffffff;
  }
  FUN_10015910(param_1);
  if ((*(byte *)((&DAT_1003d980)[(int)param_1 >> 5] + 4 + (param_1 & 0x1f) * 0x24) & 1) != 0) {
    hFile = (HANDLE)FUN_10015790(param_1);
    BVar2 = FlushFileBuffers(hFile);
    if (BVar2 == 0) {
      local_8 = GetLastError();
    }
    else {
      local_8 = 0;
    }
    if (local_8 == 0) goto LAB_1001825f;
    pDVar1 = FUN_10012830();
    *pDVar1 = local_8;
  }
  pDVar1 = FUN_10012820();
  *pDVar1 = 9;
  local_8 = 0xffffffff;
LAB_1001825f:
  __unlock_fhandle(param_1);
  return local_8;
}



/* FUN_10018280 @ 10018280 (289 bytes) */

undefined1 * FUN_10018280(void)

{
  undefined *puVar1;
  size_t sVar2;
  size_t sVar3;
  undefined1 *puVar4;
  uint *puVar5;
  uint *_Str;
  undefined1 *puVar6;
  undefined1 *local_18;
  uint local_14;
  int local_c;
  
  puVar1 = PTR_PTR_1003b1b8;
  local_c = 0;
  for (local_14 = 0; local_14 < 7; local_14 = local_14 + 1) {
    sVar2 = _strlen(*(char **)(puVar1 + local_14 * 4));
    sVar3 = _strlen(*(char **)(puVar1 + local_14 * 4 + 0x1c));
    local_c = sVar3 + local_c + 2 + sVar2;
  }
  puVar4 = _malloc(local_c + 1);
  if (puVar4 != (undefined1 *)0x0) {
    local_18 = puVar4;
    for (local_14 = 0; local_14 < 7; local_14 = local_14 + 1) {
      *local_18 = 0x3a;
      puVar5 = FUN_1000cf30((uint *)(local_18 + 1),*(uint **)(puVar1 + local_14 * 4));
      sVar2 = _strlen((char *)puVar5);
      puVar6 = (undefined1 *)((int)(local_18 + 1) + sVar2);
      *puVar6 = 0x3a;
      puVar5 = (uint *)(puVar6 + 1);
      _Str = FUN_1000cf30(puVar5,*(uint **)(puVar1 + local_14 * 4 + 0x1c));
      sVar2 = _strlen((char *)_Str);
      local_18 = (undefined1 *)((int)puVar5 + sVar2);
    }
    *local_18 = 0;
  }
  return puVar4;
}



/* FUN_100183b0 @ 100183b0 (291 bytes) */

undefined1 * FUN_100183b0(void)

{
  undefined *puVar1;
  size_t sVar2;
  size_t sVar3;
  undefined1 *puVar4;
  uint *puVar5;
  uint *_Str;
  undefined1 *puVar6;
  undefined1 *local_18;
  uint local_14;
  int local_c;
  
  puVar1 = PTR_PTR_1003b1b8;
  local_c = 0;
  for (local_14 = 0; local_14 < 0xc; local_14 = local_14 + 1) {
    sVar2 = _strlen(*(char **)(puVar1 + local_14 * 4 + 0x38));
    sVar3 = _strlen(*(char **)(puVar1 + local_14 * 4 + 0x68));
    local_c = sVar3 + local_c + 2 + sVar2;
  }
  puVar4 = _malloc(local_c + 1);
  if (puVar4 != (undefined1 *)0x0) {
    local_18 = puVar4;
    for (local_14 = 0; local_14 < 0xc; local_14 = local_14 + 1) {
      *local_18 = 0x3a;
      puVar5 = FUN_1000cf30((uint *)(local_18 + 1),*(uint **)(puVar1 + local_14 * 4 + 0x38));
      sVar2 = _strlen((char *)puVar5);
      puVar6 = (undefined1 *)((int)(local_18 + 1) + sVar2);
      *puVar6 = 0x3a;
      puVar5 = (uint *)(puVar6 + 1);
      _Str = FUN_1000cf30(puVar5,*(uint **)(puVar1 + local_14 * 4 + 0x68));
      sVar2 = _strlen((char *)_Str);
      local_18 = (undefined1 *)((int)puVar5 + sVar2);
    }
    *local_18 = 0;
  }
  return puVar4;
}



/* FUN_100184e0 @ 100184e0 (878 bytes) */

undefined4 * FUN_100184e0(void)

{
  undefined *puVar1;
  size_t sVar2;
  size_t sVar3;
  size_t sVar4;
  size_t sVar5;
  size_t sVar6;
  undefined4 *puVar7;
  uint *puVar8;
  uint *local_18;
  uint local_14;
  int local_c;
  
  puVar1 = PTR_PTR_1003b1b8;
  local_c = 0;
  for (local_14 = 0; local_14 < 7; local_14 = local_14 + 1) {
    sVar2 = _strlen(*(char **)(puVar1 + local_14 * 4));
    sVar3 = _strlen(*(char **)(puVar1 + local_14 * 4 + 0x1c));
    local_c = sVar3 + local_c + 2 + sVar2;
  }
  for (local_14 = 0; local_14 < 0xc; local_14 = local_14 + 1) {
    sVar2 = _strlen(*(char **)(puVar1 + local_14 * 4 + 0x38));
    sVar3 = _strlen(*(char **)(puVar1 + local_14 * 4 + 0x68));
    local_c = sVar3 + local_c + 2 + sVar2;
  }
  sVar2 = _strlen(*(char **)(puVar1 + 0x98));
  sVar3 = _strlen(*(char **)(puVar1 + 0x9c));
  sVar4 = _strlen(*(char **)(puVar1 + 0xa0));
  sVar5 = _strlen(*(char **)(puVar1 + 0xa4));
  sVar6 = _strlen(*(char **)(puVar1 + 0xa8));
  puVar7 = _malloc(sVar3 + local_c + sVar2 + sVar4 + sVar5 + sVar6 + 0xb1);
  if (puVar7 != (undefined4 *)0x0) {
    local_18 = puVar7 + 0x2b;
    FUN_10007140(puVar7,(undefined4 *)PTR_PTR_1003b1b8,0xac);
    for (local_14 = 0; local_14 < 7; local_14 = local_14 + 1) {
      puVar7[local_14] = local_18;
      puVar8 = FUN_1000cf30(local_18,*(uint **)(puVar1 + local_14 * 4));
      sVar2 = _strlen((char *)puVar8);
      local_18 = (uint *)((int)local_18 + sVar2 + 1);
      puVar7[local_14 + 7] = local_18;
      puVar8 = FUN_1000cf30(local_18,*(uint **)(puVar1 + local_14 * 4 + 0x1c));
      sVar2 = _strlen((char *)puVar8);
      local_18 = (uint *)((int)local_18 + sVar2 + 1);
    }
    for (local_14 = 0; local_14 < 0xc; local_14 = local_14 + 1) {
      puVar7[local_14 + 0xe] = local_18;
      puVar8 = FUN_1000cf30(local_18,*(uint **)(puVar1 + local_14 * 4 + 0x38));
      sVar2 = _strlen((char *)puVar8);
      local_18 = (uint *)((int)local_18 + sVar2 + 1);
      puVar7[local_14 + 0x1a] = local_18;
      puVar8 = FUN_1000cf30(local_18,*(uint **)(puVar1 + local_14 * 4 + 0x68));
      sVar2 = _strlen((char *)puVar8);
      local_18 = (uint *)((int)local_18 + sVar2 + 1);
    }
    puVar7[0x26] = local_18;
    puVar8 = FUN_1000cf30(local_18,*(uint **)(puVar1 + 0x98));
    sVar2 = _strlen((char *)puVar8);
    local_18 = (uint *)((int)local_18 + sVar2 + 1);
    puVar7[0x27] = local_18;
    puVar8 = FUN_1000cf30(local_18,*(uint **)(puVar1 + 0x9c));
    sVar2 = _strlen((char *)puVar8);
    local_18 = (uint *)((int)local_18 + sVar2 + 1);
    puVar7[0x28] = local_18;
    puVar8 = FUN_1000cf30(local_18,*(uint **)(puVar1 + 0xa0));
    sVar2 = _strlen((char *)puVar8);
    local_18 = (uint *)((int)local_18 + sVar2 + 1);
    puVar7[0x29] = local_18;
    puVar8 = FUN_1000cf30(local_18,*(uint **)(puVar1 + 0xa4));
    sVar2 = _strlen((char *)puVar8);
    puVar7[0x2a] = (int)local_18 + sVar2 + 1;
  }
  return puVar7;
}



/* FUN_10018850 @ 10018850 (31 bytes) */

void __cdecl FUN_10018850(byte *param_1,uint param_2,byte *param_3,int *param_4)

{
  FUN_10018870(param_1,param_2,param_3,param_4,(undefined *)0x0);
  return;
}



/* FUN_10018870 @ 10018870 (394 bytes) */

int __cdecl FUN_10018870(byte *param_1,uint param_2,byte *param_3,int *param_4,undefined *param_5)

{
  byte *pbVar1;
  int iVar2;
  void *this;
  bool bVar3;
  undefined *local_14;
  uint local_10;
  uint local_c;
  undefined *local_8;
  
  local_10 = param_2;
  InterlockedIncrement(&DAT_1003c338);
  bVar3 = DAT_1003c328 != 0;
  if (bVar3) {
    InterlockedDecrement(&DAT_1003c338);
    FUN_1000d100(this,0x13);
  }
  local_c = (uint)bVar3;
  if (param_5 == (undefined *)0x0) {
    local_14 = PTR_PTR_1003b1b8;
  }
  else {
    local_14 = param_5;
  }
  local_8 = local_14;
  for (; (local_10 != 0 && (*param_3 != 0)); param_3 = param_3 + 1) {
    if (*param_3 == 0x25) {
      bVar3 = param_3[1] == 0x23;
      pbVar1 = param_3 + 1;
      if (bVar3) {
        pbVar1 = param_3 + 2;
      }
      param_3 = pbVar1;
      DAT_1003c314 = (uint)bVar3;
      FUN_10018a00(*param_3,param_4,(char **)&param_1,&local_10,(int)local_8);
    }
    else {
      if (((*(ushort *)(PTR_DAT_1003a140 + (uint)*param_3 * 2) & 0x8000) != 0) && (1 < local_10)) {
        *param_1 = *param_3;
        param_1 = param_1 + 1;
        param_3 = param_3 + 1;
        local_10 = local_10 - 1;
      }
      *param_1 = *param_3;
      param_1 = param_1 + 1;
      local_10 = local_10 - 1;
    }
  }
  if (local_c == 0) {
    InterlockedDecrement(&DAT_1003c338);
  }
  else {
    FUN_1000d1a0(0x13);
  }
  if (local_10 == 0) {
    iVar2 = 0;
  }
  else {
    *param_1 = 0;
    iVar2 = param_2 - local_10;
  }
  return iVar2;
}



/* FUN_10018a00 @ 10018a00 (1389 bytes) */

void __cdecl FUN_10018a00(char param_1,int *param_2,char **param_3,uint *param_4,int param_5)

{
  int local_c;
  int local_8;
  
  switch(param_1) {
  case '%':
    **param_3 = '%';
    *param_3 = *param_3 + 1;
    *param_4 = *param_4 - 1;
    break;
  case 'A':
    FID_conflict__store_str(*(char **)(param_5 + 0x1c + param_2[6] * 4),param_3,param_4);
    break;
  case 'B':
    FID_conflict__store_str(*(char **)(param_5 + 0x68 + param_2[4] * 4),param_3,param_4);
    break;
  case 'H':
    DAT_1003c324 = DAT_1003c314;
    FUN_10019070(param_2[2],2,param_3,param_4);
    break;
  case 'I':
    DAT_1003c324 = DAT_1003c314;
    local_8 = param_2[2] % 0xc;
    if (local_8 == 0) {
      local_8 = 0xc;
    }
    FUN_10019070(local_8,2,param_3,param_4);
    break;
  case 'M':
    DAT_1003c324 = DAT_1003c314;
    FUN_10019070(param_2[1],2,param_3,param_4);
    break;
  case 'S':
    DAT_1003c324 = DAT_1003c314;
    FUN_10019070(*param_2,2,param_3,param_4);
    break;
  case 'U':
    local_c = param_2[6];
    goto LAB_10018dad;
  case 'W':
    if (param_2[6] == 0) {
      local_c = 6;
    }
    else {
      local_c = param_2[6] + -1;
    }
LAB_10018dad:
    DAT_1003c324 = DAT_1003c314;
    if (param_2[7] < local_c) {
      local_8 = 0;
    }
    else {
      local_8 = param_2[7] / 7;
      if (local_c <= param_2[7] % 7) {
        local_8 = local_8 + 1;
      }
    }
    FUN_10019070(local_8,2,param_3,param_4);
    break;
  case 'X':
    DAT_1003c314 = 0;
    FUN_100191d0(*(byte **)(param_5 + 0xa8),(int)param_2,(int *)param_3,param_4,param_5);
    break;
  case 'Y':
    DAT_1003c324 = DAT_1003c314;
    FUN_10019070((param_2[5] / 100 + 0x13) * 100 + param_2[5] % 100,4,param_3,param_4);
    break;
  case 'Z':
  case 'z':
    FUN_1001a2a0((void *)(param_1 + -0x25));
    FID_conflict__store_str((&PTR_DAT_1003b33c)[param_2[8] != 0],param_3,param_4);
    break;
  case 'a':
    FID_conflict__store_str(*(char **)(param_5 + param_2[6] * 4),param_3,param_4);
    break;
  case 'b':
    FID_conflict__store_str(*(char **)(param_5 + 0x38 + param_2[4] * 4),param_3,param_4);
    break;
  case 'c':
    if (DAT_1003c314 == 0) {
      FUN_100191d0(*(byte **)(param_5 + 0xa0),(int)param_2,(int *)param_3,param_4,param_5);
      if (*param_4 != 0) {
        **param_3 = ' ';
        *param_3 = *param_3 + 1;
        *param_4 = *param_4 - 1;
        FUN_100191d0(*(byte **)(param_5 + 0xa8),(int)param_2,(int *)param_3,param_4,param_5);
      }
    }
    else {
      DAT_1003c314 = 0;
      FUN_100191d0(*(byte **)(param_5 + 0xa4),(int)param_2,(int *)param_3,param_4,param_5);
      if (*param_4 != 0) {
        **param_3 = ' ';
        *param_3 = *param_3 + 1;
        *param_4 = *param_4 - 1;
        FUN_100191d0(*(byte **)(param_5 + 0xa8),(int)param_2,(int *)param_3,param_4,param_5);
      }
    }
    break;
  case 'd':
    DAT_1003c324 = DAT_1003c314;
    FUN_10019070(param_2[3],2,param_3,param_4);
    break;
  case 'j':
    DAT_1003c324 = DAT_1003c314;
    FUN_10019070(param_2[7] + 1,3,param_3,param_4);
    break;
  case 'm':
    DAT_1003c324 = DAT_1003c314;
    FUN_10019070(param_2[4] + 1,2,param_3,param_4);
    break;
  case 'p':
    if (param_2[2] < 0xc) {
      FID_conflict__store_str(*(char **)(param_5 + 0x98),param_3,param_4);
    }
    else {
      FID_conflict__store_str(*(char **)(param_5 + 0x9c),param_3,param_4);
    }
    break;
  case 'w':
    DAT_1003c324 = DAT_1003c314;
    FUN_10019070(param_2[6],1,param_3,param_4);
    break;
  case 'x':
    if (DAT_1003c314 == 0) {
      FUN_100191d0(*(byte **)(param_5 + 0xa0),(int)param_2,(int *)param_3,param_4,param_5);
    }
    else {
      DAT_1003c314 = 0;
      FUN_100191d0(*(byte **)(param_5 + 0xa4),(int)param_2,(int *)param_3,param_4,param_5);
    }
    break;
  case 'y':
    DAT_1003c324 = DAT_1003c314;
    FUN_10019070(param_2[5] % 100,2,param_3,param_4);
  }
  return;
}



/* FID_conflict:_store_str @ 10019020 (72 bytes) */

/* Library Function - Multiple Matches With Different Base Names
    void __cdecl _store_str(char *,char * *,unsigned int *)
    __store_str
   
   Libraries: Visual Studio 2003 Debug, Visual Studio 2005 Debug, Visual Studio 2008 Debug, Visual
   Studio 2010 Debug */

void __cdecl FID_conflict__store_str(char *param_1,char **param_2,uint *param_3)

{
  while ((*param_3 != 0 && (*param_1 != '\0'))) {
    **param_2 = *param_1;
    *param_2 = *param_2 + 1;
    param_1 = param_1 + 1;
    *param_3 = *param_3 - 1;
  }
  return;
}



/* FUN_10019070 @ 10019070 (173 bytes) */

void __cdecl FUN_10019070(int param_1,uint param_2,char **param_3,uint *param_4)

{
  int local_8;
  
  local_8 = 0;
  if (DAT_1003c324 == 0) {
    if (param_2 < *param_4) {
      while (param_2 = param_2 - 1, param_2 != 0xffffffff) {
        (*param_3)[param_2] = (char)(param_1 % 10) + '0';
        param_1 = param_1 / 10;
        local_8 = local_8 + 1;
      }
      *param_3 = *param_3 + local_8;
      *param_4 = *param_4 - local_8;
    }
    else {
      *param_4 = 0;
    }
  }
  else {
    FID_conflict__store_number(param_1,param_3,param_4);
  }
  return;
}



/* FID_conflict:_store_number @ 10019120 (172 bytes) */

/* Library Function - Multiple Matches With Different Base Names
    void __cdecl _store_number(int,char * *,unsigned int *)
    __store_number
   
   Libraries: Visual Studio 2003 Debug, Visual Studio 2005 Debug, Visual Studio 2008 Debug, Visual
   Studio 2010 Debug */

void __cdecl FID_conflict__store_number(int param_1,char **param_2,uint *param_3)

{
  char cVar1;
  uint uVar2;
  char *local_c;
  char *local_8;
  
  local_8 = *param_2;
  uVar2 = *param_3;
  while (1 < uVar2) {
    *local_8 = (char)(param_1 % 10) + '0';
    local_8 = local_8 + 1;
    *param_3 = *param_3 - 1;
    param_1 = param_1 / 10;
    if (param_1 < 1) break;
    uVar2 = *param_3;
  }
  local_c = *param_2;
  *param_2 = local_8;
  local_8 = local_8 + -1;
  do {
    cVar1 = *local_8;
    *local_8 = *local_c;
    local_8 = local_8 + -1;
    *local_c = cVar1;
    local_c = local_c + 1;
  } while (local_c < local_8);
  return;
}



/* FUN_100191d0 @ 100191d0 (1305 bytes) */

void __cdecl FUN_100191d0(byte *param_1,int param_2,int *param_3,uint *param_4,int param_5)

{
  uint uVar1;
  void *this;
  byte *local_14;
  uint local_10;
  char local_c;
  byte *local_8;
  
LAB_100191d6:
  do {
    if ((*param_1 == 0) || (*param_4 == 0)) {
      return;
    }
    local_c = '\0';
    DAT_1003c324 = 0;
    local_10 = 0;
    local_8 = param_1;
    while (*local_8 == *param_1) {
      local_10 = local_10 + 1;
      local_8 = local_8 + 1;
    }
    switch(*param_1) {
    case 0x27:
      if ((local_10 & 1) == 0) {
        param_1 = param_1 + local_10;
      }
      else {
        param_1 = param_1 + local_10;
        while( true ) {
          if ((*param_1 == 0) || (*param_4 == 0)) goto LAB_100191d6;
          if (*param_1 == 0x27) break;
          if (((*(ushort *)(PTR_DAT_1003a140 + (uint)*param_1 * 2) & 0x8000) != 0) && (1 < *param_4)
             ) {
            *(byte *)*param_3 = *param_1;
            *param_3 = *param_3 + 1;
            param_1 = param_1 + 1;
            *param_4 = *param_4 - 1;
          }
          *(byte *)*param_3 = *param_1;
          *param_3 = *param_3 + 1;
          param_1 = param_1 + 1;
          *param_4 = *param_4 - 1;
        }
        param_1 = param_1 + 1;
      }
      goto LAB_100191d6;
    case 0x41:
    case 0x61:
      uVar1 = FUN_10019ca0(param_1,param_1,(byte *)"am/pm");
      if (uVar1 == 0) {
        local_8 = param_1 + 5;
      }
      else {
        uVar1 = FUN_10019ca0(this,param_1,&DAT_10035a1c);
        if (uVar1 == 0) {
          local_8 = param_1 + 3;
        }
      }
      local_c = 'p';
      break;
    case 0x48:
      if (local_10 == 1) {
        DAT_1003c324 = 1;
      }
      else if (local_10 != 2) break;
      local_c = 'H';
      break;
    case 0x4d:
      switch(local_10) {
      case 1:
        DAT_1003c324 = 1;
      case 2:
        local_c = 'm';
        break;
      case 3:
        local_c = 'b';
        break;
      case 4:
        local_c = 'B';
      }
      break;
    case 100:
      switch(local_10) {
      case 1:
        DAT_1003c324 = 1;
      case 2:
        local_c = 'd';
        break;
      case 3:
        local_c = 'a';
        break;
      case 4:
        local_c = 'A';
      }
      break;
    case 0x68:
      if (local_10 == 1) {
        DAT_1003c324 = 1;
      }
      else if (local_10 != 2) break;
      local_c = 'I';
      break;
    case 0x6d:
      if (local_10 == 1) {
        DAT_1003c324 = 1;
      }
      else if (local_10 != 2) break;
      local_c = 'M';
      break;
    case 0x73:
      if (local_10 == 1) {
        DAT_1003c324 = 1;
      }
      else if (local_10 != 2) break;
      local_c = 'S';
      break;
    case 0x74:
      goto switchD_10019261_caseD_74;
    case 0x79:
      if (local_10 == 2) {
        local_c = 'y';
      }
      else if (local_10 == 4) {
        local_c = 'Y';
      }
    }
    if (local_c == '\0') {
      if ((*(ushort *)(PTR_DAT_1003a140 + (uint)*param_1 * 2) & 0x8000) != 0) {
        *(byte *)*param_3 = *param_1;
        *param_3 = *param_3 + 1;
        param_1 = param_1 + 1;
        *param_4 = *param_4 - 1;
      }
      *(byte *)*param_3 = *param_1;
      *param_3 = *param_3 + 1;
      param_1 = param_1 + 1;
      *param_4 = *param_4 - 1;
    }
    else {
      FUN_10018a00(local_c,(int *)param_2,(char **)param_3,param_4,param_5);
      param_1 = local_8;
    }
  } while( true );
switchD_10019261_caseD_74:
  if (*(int *)(param_2 + 8) < 0xc) {
    local_14 = *(byte **)(param_5 + 0x98);
  }
  else {
    local_14 = *(byte **)(param_5 + 0x9c);
  }
  if ((local_10 == 1) && (*param_4 != 0)) {
    if (((*(ushort *)(PTR_DAT_1003a140 + (uint)*local_14 * 2) & 0x8000) != 0) && (1 < *param_4)) {
      *(byte *)*param_3 = *local_14;
      *param_3 = *param_3 + 1;
      local_14 = local_14 + 1;
      *param_4 = *param_4 - 1;
    }
    *(byte *)*param_3 = *local_14;
    *param_3 = *param_3 + 1;
    *param_4 = *param_4 - 1;
  }
  else {
    while ((*local_14 != 0 && (*param_4 != 0))) {
      if (((*(ushort *)(PTR_DAT_1003a140 + (uint)*local_14 * 2) & 0x8000) != 0) && (1 < *param_4)) {
        *(byte *)*param_3 = *local_14;
        *param_3 = *param_3 + 1;
        local_14 = local_14 + 1;
        *param_4 = *param_4 - 1;
      }
      *(byte *)*param_3 = *local_14;
      *param_3 = *param_3 + 1;
      local_14 = local_14 + 1;
      *param_4 = *param_4 - 1;
    }
  }
  param_1 = local_8;
  goto LAB_100191d6;
}



/* FUN_10019790 @ 10019790 (650 bytes) */

undefined4 __cdecl FUN_10019790(int param_1,LCID param_2,LCTYPE param_3,int *param_4)

{
  byte bVar1;
  DWORD DVar2;
  int iVar3;
  void *this;
  uint local_ac;
  int local_a4;
  CHAR local_90 [128];
  LPSTR local_10;
  void *local_c;
  int local_8;
  
  if (param_1 != 1) {
    if (param_1 != 0) {
      return 0xffffffff;
    }
    iVar3 = FUN_1001abe0(param_2,param_3,(LPWSTR)&DAT_1003c228,4,0);
    if (iVar3 == 0) {
      return 0xffffffff;
    }
    *(undefined1 *)param_4 = 0;
    local_a4 = 0;
    while( true ) {
      if (3 < local_a4) {
        return 0;
      }
      if (DAT_1003a34c < 2) {
        bVar1 = (&DAT_1003c228)[local_a4 * 2];
        local_ac = *(ushort *)(PTR_DAT_1003a140 + (uint)bVar1 * 2) & 4;
      }
      else {
        bVar1 = (&DAT_1003c228)[local_a4 * 2];
        local_ac = FUN_10010d50((uint)bVar1,4);
      }
      if (local_ac == 0) break;
      *(byte *)param_4 = (char)*param_4 * '\n' + -0x30 + bVar1;
      local_a4 = local_a4 + 1;
    }
    return 0;
  }
  local_10 = local_90;
  local_8 = 0;
  local_c = (void *)FUN_1001ad80(param_2,param_3,local_10,0x80,0);
  if (local_c == (void *)0x0) {
    DVar2 = GetLastError();
    if (((DVar2 != 0x7a) || (iVar3 = FUN_1001ad80(param_2,param_3,(LPSTR)0x0,0,0), iVar3 == 0)) ||
       (local_10 = (LPSTR)__malloc_dbg(this,iVar3,2,"inithelp.c",0x58), local_10 == (LPSTR)0x0))
    goto LAB_100198dd;
    local_8 = 1;
    local_c = (void *)FUN_1001ad80(param_2,param_3,local_10,iVar3,0);
    if (local_c == (void *)0x0) goto LAB_100198dd;
  }
  iVar3 = __malloc_dbg(local_c,local_c,2,"inithelp.c",99);
  *param_4 = iVar3;
  if (*param_4 != 0) {
    _strncpy((char *)*param_4,local_10,(size_t)local_c);
    if (local_8 != 0) {
      __free_dbg(local_10,2);
    }
    return 0;
  }
LAB_100198dd:
  if (local_8 != 0) {
    __free_dbg(local_10,2);
  }
  return 0xffffffff;
}



/* FUN_10019a20 @ 10019a20 (10 bytes) */

undefined * FUN_10019a20(void)

{
  return PTR_PTR_1003b2a8;
}



/* FUN_10019a30 @ 10019a30 (575 bytes) */

BOOL __cdecl
FUN_10019a30(DWORD param_1,LPCWSTR param_2,int param_3,LPWORD param_4,UINT param_5,LCID param_6)

{
  undefined4 *puVar1;
  BOOL BVar2;
  size_t _Size;
  int iVar3;
  undefined1 unaff_DI;
  undefined1 uStack00000000;
  WORD WStack_36;
  undefined4 local_34 [5];
  WORD local_20 [2];
  undefined1 *local_1c;
  void *local_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_10035a38;
  puStack_10 = &LAB_1000d4d8;
  local_14 = ExceptionList;
  local_1c = (undefined1 *)(local_34 + -4);
  ExceptionList = &local_14;
  puVar1 = local_34 + -4;
  if (DAT_1003c234 == 0) {
    ExceptionList = &local_14;
    BVar2 = GetStringTypeW(1,L"",1,local_20);
    if (BVar2 == 0) {
      BVar2 = GetStringTypeA(0,1,"",1,local_20);
      if (BVar2 == 0) {
        ExceptionList = local_14;
        return 0;
      }
      DAT_1003c234 = 2;
      puVar1 = (undefined4 *)local_1c;
    }
    else {
      DAT_1003c234 = 1;
      puVar1 = (undefined4 *)local_1c;
    }
  }
  local_1c = (undefined1 *)puVar1;
  if (DAT_1003c234 == 1) {
    BVar2 = GetStringTypeW(param_1,param_2,param_3,param_4);
  }
  else if (DAT_1003c234 == 2) {
    if (param_5 == 0) {
      param_5 = DAT_1003c1a8;
    }
    _Size = WideCharToMultiByte(param_5,0x220,param_2,param_3,(LPSTR)0x0,0,(LPCSTR)0x0,(LPBOOL)0x0);
    if (_Size == 0) {
      BVar2 = 0;
    }
    else {
      local_8 = 0;
      FUN_10011010(unaff_DI);
      local_1c = (undefined1 *)(local_34 + -4);
      _memset(local_34 + -4,0,_Size);
      local_8 = 0xffffffff;
      if (&uStack00000000 == (undefined1 *)0x44) {
        BVar2 = 0;
      }
      else {
        iVar3 = WideCharToMultiByte(param_5,0x220,param_2,param_3,(LPSTR)(local_34 + -4),_Size,
                                    (LPCSTR)0x0,(LPBOOL)0x0);
        if (iVar3 == 0) {
          BVar2 = 0;
        }
        else {
          local_8 = 1;
          FUN_10011010(unaff_DI);
          local_8 = 0xffffffff;
          if (&uStack00000000 == (undefined1 *)0x44) {
            BVar2 = 0;
          }
          else {
            if (param_6 == 0) {
              param_6 = DAT_1003c198;
            }
            *(undefined2 *)((int)local_34 + param_3 * 2 + -0x10) = 0xffff;
            *(undefined2 *)((int)local_34 + param_3 * 2 + -0x12) = 0xffff;
            local_1c = (undefined1 *)(local_34 + -4);
            BVar2 = GetStringTypeA(param_6,param_1,(LPCSTR)(local_34 + -4),_Size,
                                   (LPWORD)(local_34 + -4));
            if ((*(short *)((int)local_34 + param_3 * 2 + -0x12) == -1) ||
               (*(short *)((int)local_34 + param_3 * 2 + -0x10) != -1)) {
              BVar2 = 0;
            }
            else {
              FUN_10006da0((undefined4 *)param_4,local_34 + -4,param_3 << 1);
            }
          }
        }
      }
    }
  }
  else {
    BVar2 = 0;
  }
  ExceptionList = local_14;
  return BVar2;
}



/* FUN_10019ca0 @ 10019ca0 (208 bytes) */

uint __thiscall FUN_10019ca0(void *this,byte *param_1,byte *param_2)

{
  bool bVar1;
  int iVar2;
  byte bVar3;
  byte bVar4;
  byte bVar5;
  char cVar6;
  uint uVar7;
  uint uVar8;
  uint uVar9;
  
  iVar2 = DAT_1003c338;
  if (DAT_1003c198 == 0) {
    bVar5 = 0xff;
    do {
      do {
        cVar6 = '\0';
        if (bVar5 == 0) goto LAB_10019cee;
        bVar5 = *param_2;
        param_2 = param_2 + 1;
        bVar4 = *param_1;
        param_1 = param_1 + 1;
      } while (bVar4 == bVar5);
      bVar3 = bVar5 + 0xbf + (-((byte)(bVar5 + 0xbf) < 0x1a) & 0x20U) + 0x41;
      bVar4 = bVar4 + 0xbf;
      bVar5 = bVar4 + (-(bVar4 < 0x1a) & 0x20U) + 0x41;
    } while (bVar5 == bVar3);
    cVar6 = (bVar5 < bVar3) * -2 + '\x01';
LAB_10019cee:
    uVar7 = (uint)cVar6;
  }
  else {
    LOCK();
    DAT_1003c338 = DAT_1003c338 + 1;
    UNLOCK();
    bVar1 = 0 < DAT_1003c328;
    if (bVar1) {
      LOCK();
      UNLOCK();
      DAT_1003c338 = iVar2;
      FUN_1000d100(this,0x13);
    }
    uVar9 = (uint)bVar1;
    uVar7 = 0xff;
    uVar8 = 0;
    do {
      do {
        if ((char)uVar7 == '\0') goto LAB_10019d4f;
        bVar5 = *param_2;
        uVar7 = CONCAT31((int3)(uVar7 >> 8),bVar5);
        param_2 = param_2 + 1;
        bVar4 = *param_1;
        uVar8 = CONCAT31((int3)(uVar8 >> 8),bVar4);
        param_1 = param_1 + 1;
      } while (bVar5 == bVar4);
      uVar8 = FUN_1001afe0(uVar8);
      uVar7 = FUN_1001afe0(uVar7);
    } while ((byte)uVar8 == (byte)uVar7);
    uVar8 = (uint)((byte)uVar8 < (byte)uVar7);
    uVar7 = (1 - uVar8) - (uint)(uVar8 != 0);
LAB_10019d4f:
    if (uVar9 == 0) {
      LOCK();
      DAT_1003c338 = DAT_1003c338 + -1;
      UNLOCK();
    }
    else {
      FUN_1000d1a0(0x13);
    }
  }
  return uVar7;
}



/* FUN_10019d70 @ 10019d70 (257 bytes) */

undefined4 __cdecl FUN_10019d70(byte *param_1,char *param_2,void *param_3)

{
  char cVar1;
  int iVar2;
  byte bVar3;
  ushort uVar4;
  uint uVar5;
  undefined4 uVar6;
  uint uVar7;
  bool bVar8;
  uint uVar9;
  
  iVar2 = DAT_1003c338;
  uVar6 = 0;
  if (param_3 != (void *)0x0) {
    if (DAT_1003c198 == 0) {
      do {
        bVar3 = *param_1;
        cVar1 = *param_2;
        uVar4 = CONCAT11(bVar3,cVar1);
        if (bVar3 == 0) break;
        uVar4 = CONCAT11(bVar3,cVar1);
        uVar7 = (uint)uVar4;
        if (cVar1 == '\0') break;
        param_1 = param_1 + 1;
        param_2 = param_2 + 1;
        if ((0x40 < bVar3) && (bVar3 < 0x5b)) {
          uVar7 = (uint)CONCAT11(bVar3 + 0x20,cVar1);
        }
        uVar4 = (ushort)uVar7;
        bVar3 = (byte)uVar7;
        if ((0x40 < bVar3) && (bVar3 < 0x5b)) {
          uVar4 = (ushort)CONCAT31((int3)(uVar7 >> 8),bVar3 + 0x20);
        }
        bVar3 = (byte)(uVar4 >> 8);
        bVar8 = bVar3 < (byte)uVar4;
        if (bVar3 != (byte)uVar4) goto LAB_10019dcf;
        param_3 = (void *)((int)param_3 + -1);
      } while (param_3 != (void *)0x0);
      uVar6 = 0;
      bVar3 = (byte)(uVar4 >> 8);
      bVar8 = bVar3 < (byte)uVar4;
      if (bVar3 != (byte)uVar4) {
LAB_10019dcf:
        uVar6 = 0xffffffff;
        if (!bVar8) {
          uVar6 = 1;
        }
      }
    }
    else {
      LOCK();
      DAT_1003c338 = DAT_1003c338 + 1;
      UNLOCK();
      bVar8 = 0 < DAT_1003c328;
      if (bVar8) {
        LOCK();
        UNLOCK();
        DAT_1003c338 = iVar2;
        FUN_1000d100(param_3,0x13);
      }
      uVar9 = (uint)bVar8;
      uVar5 = 0;
      uVar7 = 0;
      do {
        uVar5 = CONCAT31((int3)(uVar5 >> 8),*param_1);
        uVar7 = CONCAT31((int3)(uVar7 >> 8),*param_2);
        if ((uVar5 == 0) || (uVar7 == 0)) break;
        param_1 = param_1 + 1;
        param_2 = param_2 + 1;
        uVar7 = FUN_1001afe0(uVar7);
        uVar5 = FUN_1001afe0(uVar5);
        bVar8 = uVar5 < uVar7;
        if (uVar5 != uVar7) goto LAB_10019e45;
        param_3 = (void *)((int)param_3 + -1);
      } while (param_3 != (void *)0x0);
      uVar6 = 0;
      bVar8 = uVar5 < uVar7;
      if (uVar5 != uVar7) {
LAB_10019e45:
        uVar6 = 0xffffffff;
        if (!bVar8) {
          uVar6 = 1;
        }
      }
      if (uVar9 == 0) {
        LOCK();
        DAT_1003c338 = DAT_1003c338 + -1;
        UNLOCK();
      }
      else {
        FUN_1000d1a0(0x13);
      }
    }
  }
  return uVar6;
}



/* FUN_10019e80 @ 10019e80 (255 bytes) */

int __cdecl FUN_10019e80(byte *param_1)

{
  byte *pbVar1;
  uint uVar2;
  uint local_18;
  uint local_14;
  int local_c;
  uint local_8;
  
  while( true ) {
    if (DAT_1003a34c < 2) {
      local_14 = *(ushort *)(PTR_DAT_1003a140 + (uint)*param_1 * 2) & 8;
    }
    else {
      local_14 = FUN_10010d50((uint)*param_1,8);
    }
    if (local_14 == 0) break;
    param_1 = param_1 + 1;
  }
  uVar2 = (uint)*param_1;
  if (uVar2 != 0x2d) {
    pbVar1 = param_1 + 1;
    local_8 = uVar2;
    if (uVar2 != 0x2b) goto LAB_10019f08;
  }
  local_8 = (uint)param_1[1];
  pbVar1 = param_1 + 2;
LAB_10019f08:
  param_1 = pbVar1;
  local_c = 0;
  while( true ) {
    if (DAT_1003a34c < 2) {
      local_18 = *(ushort *)(PTR_DAT_1003a140 + local_8 * 2) & 4;
    }
    else {
      local_18 = FUN_10010d50(local_8,4);
    }
    if (local_18 == 0) break;
    local_c = local_c * 10 + -0x30 + local_8;
    local_8 = (uint)*param_1;
    param_1 = param_1 + 1;
  }
  if (uVar2 == 0x2d) {
    local_c = -local_c;
  }
  return local_c;
}



/* FUN_10019f80 @ 10019f80 (17 bytes) */

void __cdecl FUN_10019f80(byte *param_1)

{
  FUN_10019e80(param_1);
  return;
}



/* FUN_10019fa0 @ 10019fa0 (297 bytes) */

undefined8 __cdecl FUN_10019fa0(byte *param_1)

{
  byte *pbVar1;
  uint uVar2;
  bool bVar3;
  uint local_1c;
  uint local_18;
  undefined8 local_10;
  uint local_8;
  
  while( true ) {
    if (DAT_1003a34c < 2) {
      local_18 = *(ushort *)(PTR_DAT_1003a140 + (uint)*param_1 * 2) & 8;
    }
    else {
      local_18 = FUN_10010d50((uint)*param_1,8);
    }
    if (local_18 == 0) break;
    param_1 = param_1 + 1;
  }
  uVar2 = (uint)*param_1;
  if (uVar2 != 0x2d) {
    pbVar1 = param_1 + 1;
    local_8 = uVar2;
    if (uVar2 != 0x2b) goto LAB_1001a029;
  }
  local_8 = (uint)param_1[1];
  pbVar1 = param_1 + 2;
LAB_1001a029:
  param_1 = pbVar1;
  local_10 = 0;
  while( true ) {
    if (DAT_1003a34c < 2) {
      local_1c = *(ushort *)(PTR_DAT_1003a140 + local_8 * 2) & 4;
    }
    else {
      local_1c = FUN_10010d50(local_8,4);
    }
    if (local_1c == 0) break;
    local_10 = __allmul((uint)local_10,local_10._4_4_,10,0);
    local_10 = local_10 + (int)(local_8 - 0x30);
    local_8 = (uint)*param_1;
    param_1 = param_1 + 1;
  }
  if (uVar2 == 0x2d) {
    bVar3 = (uint)local_10 != 0;
    local_10._0_4_ = -(uint)local_10;
    local_10._4_4_ = -(local_10._4_4_ + (uint)bVar3);
  }
  return CONCAT44(local_10._4_4_,(uint)local_10);
}



/* FUN_1001a0d0 @ 1001a0d0 (122 bytes) */

undefined4 __cdecl FUN_1001a0d0(uint param_1)

{
  DWORD *pDVar1;
  undefined4 uVar2;
  
  if ((param_1 < DAT_1003dabc) &&
     ((*(byte *)((&DAT_1003d980)[(int)param_1 >> 5] + 4 + (param_1 & 0x1f) * 0x24) & 1) != 0)) {
    FUN_10015910(param_1);
    uVar2 = __close_lk(param_1);
    __unlock_fhandle(param_1);
  }
  else {
    pDVar1 = FUN_10012820();
    *pDVar1 = 9;
    pDVar1 = FUN_10012830();
    *pDVar1 = 0;
    uVar2 = 0xffffffff;
  }
  return uVar2;
}



/* __close_lk @ 1001a150 (170 bytes) */

/* Library Function - Single Match
    __close_lk
   
   Library: Visual Studio 2003 Debug */

undefined4 __cdecl __close_lk(uint param_1)

{
  int iVar1;
  int iVar2;
  HANDLE hObject;
  BOOL BVar3;
  undefined4 uVar4;
  ulong local_8;
  
  iVar1 = FUN_10015790(param_1);
  if (iVar1 != -1) {
    if ((param_1 == 1) || (param_1 == 2)) {
      iVar1 = FUN_10015790(1);
      iVar2 = FUN_10015790(2);
      if (iVar1 == iVar2) goto LAB_1001a1a3;
    }
    hObject = (HANDLE)FUN_10015790(param_1);
    BVar3 = CloseHandle(hObject);
    if (BVar3 == 0) {
      local_8 = GetLastError();
      goto LAB_1001a1b5;
    }
  }
LAB_1001a1a3:
  local_8 = 0;
LAB_1001a1b5:
  FUN_100156b0(param_1);
  *(undefined1 *)((&DAT_1003d980)[(int)param_1 >> 5] + 4 + (param_1 & 0x1f) * 0x24) = 0;
  if (local_8 == 0) {
    uVar4 = 0;
  }
  else {
    __dosmaperr(local_8);
    uVar4 = 0xffffffff;
  }
  return uVar4;
}



/* FUN_1001a200 @ 1001a200 (146 bytes) */

void __cdecl FUN_1001a200(undefined4 *param_1)

{
  code *pcVar1;
  int iVar2;
  undefined4 unaff_EDI;
  
  if ((param_1 == (undefined4 *)0x0) &&
     (iVar2 = FUN_1000a330(2,0x10035a50,0x30,(char *)0x0,(byte *)"stream != NULL",unaff_EDI),
     iVar2 == 1)) {
    pcVar1 = (code *)swi(3);
    (*pcVar1)();
    return;
  }
  if (((param_1[3] & 0x83) != 0) && ((param_1[3] & 8) != 0)) {
    __free_dbg((void *)param_1[2],2);
    param_1[3] = param_1[3] & 0xfffffbf7;
    *param_1 = 0;
    param_1[2] = 0;
    param_1[1] = 0;
  }
  return;
}



/* FUN_1001a2a0 @ 1001a2a0 (61 bytes) */

void __fastcall FUN_1001a2a0(void *param_1)

{
  void *extraout_ECX;
  
  if (DAT_1003c2f0 == 0) {
    FUN_1000d100(param_1,0xb);
    if (DAT_1003c2f0 == 0) {
      FUN_1001a300(extraout_ECX);
      DAT_1003c2f0 = DAT_1003c2f0 + 1;
    }
    FUN_1000d1a0(0xb);
  }
  return;
}



/* FUN_1001a2e0 @ 1001a2e0 (30 bytes) */

void __fastcall FUN_1001a2e0(void *param_1)

{
  void *extraout_ECX;
  
  FUN_1000d100(param_1,0xb);
  FUN_1001a300(extraout_ECX);
  FUN_1000d1a0(0xb);
  return;
}



/* FUN_1001a300 @ 1001a300 (939 bytes) */

void __fastcall FUN_1001a300(void *param_1)

{
  byte bVar1;
  char *pcVar2;
  DWORD DVar3;
  int iVar4;
  size_t sVar5;
  void *this;
  byte *pbVar6;
  undefined4 uVar7;
  int in_stack_fffffff4;
  BOOL BVar8;
  
  FUN_1000d100(param_1,0xc);
  DAT_1003c238 = 0;
  DAT_1003b358 = 0xffffffff;
  DAT_1003b348 = 0xffffffff;
  pcVar2 = FID_conflict___getenv_lk("TZ");
  if (pcVar2 == (char *)0x0) {
    FUN_1000d1a0(0xc);
    DVar3 = GetTimeZoneInformation((LPTIME_ZONE_INFORMATION)&DAT_1003c240);
    if (DVar3 != 0xffffffff) {
      DAT_1003c238 = 1;
      DAT_1003b2b0 = DAT_1003c240 * 0x3c;
      if (DAT_1003c286 != 0) {
        DAT_1003b2b0 = DAT_1003b2b0 + DAT_1003c294 * 0x3c;
      }
      if ((DAT_1003c2da == 0) || (DAT_1003c2e8 == 0)) {
        DAT_1003b2b4 = 0;
        DAT_1003b2b8 = 0;
      }
      else {
        DAT_1003b2b4 = 1;
        DAT_1003b2b8 = (DAT_1003c2e8 - DAT_1003c294) * 0x3c;
      }
      iVar4 = WideCharToMultiByte(DAT_1003c1a8,0x220,(LPCWSTR)&DAT_1003c244,-1,PTR_DAT_1003b33c,0x3f
                                  ,(LPCSTR)0x0,(LPBOOL)((int)register0x00000010 + -0xc));
      if ((iVar4 == 0) || (in_stack_fffffff4 != 0)) {
        *PTR_DAT_1003b33c = 0;
      }
      else {
        PTR_DAT_1003b33c[0x3f] = 0;
      }
      iVar4 = WideCharToMultiByte(DAT_1003c1a8,0x220,(LPCWSTR)&DAT_1003c298,-1,PTR_DAT_1003b340,0x3f
                                  ,(LPCSTR)0x0,(LPBOOL)((int)register0x00000010 + -0xc));
      if ((iVar4 == 0) || (in_stack_fffffff4 != 0)) {
        *PTR_DAT_1003b340 = 0;
      }
      else {
        PTR_DAT_1003b340[0x3f] = 0;
      }
    }
  }
  else if ((*pcVar2 == '\0') ||
          ((DAT_1003c2ec != (uint *)0x0 &&
           (iVar4 = _strcmp(pcVar2,(char *)DAT_1003c2ec), iVar4 == 0)))) {
    FUN_1000d1a0(0xc);
  }
  else {
    __free_dbg(DAT_1003c2ec,2);
    BVar8 = 0x10c;
    pcVar2 = "tzset.c";
    uVar7 = 2;
    sVar5 = _strlen("tzset.c");
    DAT_1003c2ec = (uint *)__malloc_dbg(this,sVar5 + 1,uVar7,pcVar2,BVar8);
    if (DAT_1003c2ec == (uint *)0x0) {
      FUN_1000d1a0(0xc);
    }
    else {
      FUN_1000cf30(DAT_1003c2ec,(uint *)pcVar2);
      pcVar2 = (char *)0x1001a526;
      FUN_1000d1a0(0xc);
      _strncpy(PTR_DAT_1003b33c,pcVar2,3);
      PTR_DAT_1003b33c[3] = 0;
      pbVar6 = (byte *)(pcVar2 + 3);
      bVar1 = *pbVar6;
      if (bVar1 == 0x2d) {
        pbVar6 = (byte *)(pcVar2 + 4);
      }
      pcVar2 = (char *)0x1001a576;
      iVar4 = FUN_10019e80(pbVar6);
      DAT_1003b2b0 = iVar4 * 0xe10;
      for (; (*pcVar2 == '+' || (('/' < *pcVar2 && (*pcVar2 < ':')))); pcVar2 = pcVar2 + 1) {
      }
      if (*pcVar2 == ':') {
        pbVar6 = (byte *)(pcVar2 + 1);
        pcVar2 = (char *)0x1001a5d1;
        iVar4 = FUN_10019e80(pbVar6);
        DAT_1003b2b0 = DAT_1003b2b0 + iVar4 * 0x3c;
        for (; ('/' < *pcVar2 && (*pcVar2 < ':')); pcVar2 = pcVar2 + 1) {
        }
        if (*pcVar2 == ':') {
          pbVar6 = (byte *)(pcVar2 + 1);
          pcVar2 = (char *)0x1001a623;
          iVar4 = FUN_10019e80(pbVar6);
          DAT_1003b2b0 = DAT_1003b2b0 + iVar4;
          for (; ('/' < *pcVar2 && (*pcVar2 < ':')); pcVar2 = pcVar2 + 1) {
          }
        }
      }
      if (bVar1 == 0x2d) {
        DAT_1003b2b0 = -DAT_1003b2b0;
      }
      DAT_1003b2b4 = (int)*pcVar2;
      if (DAT_1003b2b4 == 0) {
        *PTR_DAT_1003b340 = 0;
      }
      else {
        _strncpy(PTR_DAT_1003b340,pcVar2,3);
        PTR_DAT_1003b340[3] = 0;
      }
    }
  }
  return;
}



/* FUN_1001a6b0 @ 1001a6b0 (46 bytes) */

undefined4 __thiscall FUN_1001a6b0(void *this,int *param_1)

{
  undefined4 uVar1;
  
  FUN_1000d100(this,0xb);
  uVar1 = FUN_1001a6e0(param_1);
  FUN_1000d1a0(0xb);
  return uVar1;
}



/* FUN_1001a6e0 @ 1001a6e0 (762 bytes) */

undefined4 __cdecl FUN_1001a6e0(int *param_1)

{
  undefined4 uVar1;
  int iVar2;
  
  if (DAT_1003b2b4 == 0) {
    return 0;
  }
  if ((param_1[5] != DAT_1003b348) || (param_1[5] != DAT_1003b358)) {
    if (DAT_1003c238 == 0) {
      FUN_1001a9e0(1,1,param_1[5],4,1,0,0,2,0,0,0);
      FUN_1001a9e0(0,1,param_1[5],10,5,0,0,2,0,0,0);
    }
    else {
      if (DAT_1003c2d8 == 0) {
        FUN_1001a9e0(1,1,param_1[5],(uint)DAT_1003c2da,(uint)DAT_1003c2de,(uint)DAT_1003c2dc,0,
                     (uint)DAT_1003c2e0,(uint)DAT_1003c2e2,(uint)DAT_1003c2e4,(uint)DAT_1003c2e6);
      }
      else {
        FUN_1001a9e0(1,0,param_1[5],(uint)DAT_1003c2da,0,0,(uint)DAT_1003c2de,(uint)DAT_1003c2e0,
                     (uint)DAT_1003c2e2,(uint)DAT_1003c2e4,(uint)DAT_1003c2e6);
      }
      if (DAT_1003c284 == 0) {
        FUN_1001a9e0(0,1,param_1[5],(uint)DAT_1003c286,(uint)DAT_1003c28a,(uint)DAT_1003c288,0,
                     (uint)DAT_1003c28c,(uint)DAT_1003c28e,(uint)DAT_1003c290,(uint)DAT_1003c292);
      }
      else {
        FUN_1001a9e0(0,0,param_1[5],(uint)DAT_1003c286,0,0,(uint)DAT_1003c28a,(uint)DAT_1003c28c,
                     (uint)DAT_1003c28e,(uint)DAT_1003c290,(uint)DAT_1003c292);
      }
    }
  }
  if (DAT_1003b34c < DAT_1003b35c) {
    if ((param_1[7] < DAT_1003b34c) || (DAT_1003b35c < param_1[7])) {
      return 0;
    }
    if ((DAT_1003b34c < param_1[7]) && (param_1[7] < DAT_1003b35c)) {
      return 1;
    }
  }
  else {
    if ((param_1[7] < DAT_1003b35c) || (DAT_1003b34c < param_1[7])) {
      return 1;
    }
    if ((DAT_1003b35c < param_1[7]) && (param_1[7] < DAT_1003b34c)) {
      return 0;
    }
  }
  iVar2 = (*param_1 + param_1[1] * 0x3c + param_1[2] * 0xe10) * 1000;
  if (param_1[7] == DAT_1003b34c) {
    if (iVar2 < DAT_1003b350) {
      uVar1 = 0;
    }
    else {
      uVar1 = 1;
    }
  }
  else if (iVar2 < DAT_1003b360) {
    uVar1 = 1;
  }
  else {
    uVar1 = 0;
  }
  return uVar1;
}



/* FUN_1001a9e0 @ 1001a9e0 (504 bytes) */

void __cdecl
FUN_1001a9e0(int param_1,int param_2,uint param_3,int param_4,int param_5,int param_6,int param_7,
            int param_8,int param_9,int param_10,int param_11)

{
  int iVar1;
  int local_18;
  int local_14;
  int local_10;
  int local_c;
  
  if (param_2 == 1) {
    if ((param_3 & 3) == 0) {
      local_10 = (&DAT_1003b360)[param_4];
    }
    else {
      local_10 = *(int *)(&DAT_1003b394 + param_4 * 4);
    }
    local_10 = local_10 + 1;
    iVar1 = (int)(local_10 + (param_3 - 0x46) * 0x16d + -0xd + ((int)(param_3 - 1) >> 2)) % 7;
    if (param_6 < iVar1) {
      local_c = param_5 * 7 + local_10 + (param_6 - iVar1);
    }
    else {
      local_c = (param_5 + -1) * 7 + local_10 + (param_6 - iVar1);
    }
    if (param_5 == 5) {
      if ((param_3 & 3) == 0) {
        local_14 = *(int *)(&DAT_1003b364 + param_4 * 4);
      }
      else {
        local_14 = *(int *)(&DAT_1003b398 + param_4 * 4);
      }
      if (local_14 < local_c) {
        local_c = local_c + -7;
      }
    }
  }
  else {
    if ((param_3 & 3) == 0) {
      local_18 = (&DAT_1003b360)[param_4];
    }
    else {
      local_18 = *(int *)(&DAT_1003b394 + param_4 * 4);
    }
    local_c = local_18 + param_7;
  }
  if (param_1 == 1) {
    DAT_1003b34c = local_c;
    DAT_1003b350 = param_11 + (param_10 + (param_9 + param_8 * 0x3c) * 0x3c) * 1000;
    DAT_1003b348 = param_3;
  }
  else {
    DAT_1003b35c = local_c;
    DAT_1003b360 = param_11 + (param_10 + (param_9 + param_8 * 0x3c) * 0x3c) * 1000 +
                   DAT_1003b2b8 * 1000;
    if (DAT_1003b360 < 0) {
      DAT_1003b360 = DAT_1003b360 + 86400000;
      DAT_1003b35c = local_c + -1;
    }
    else if (86399999 < DAT_1003b360) {
      DAT_1003b360 = DAT_1003b360 + -86400000;
      DAT_1003b35c = local_c + 1;
    }
    DAT_1003b358 = param_3;
  }
  return;
}



/* FUN_1001abe0 @ 1001abe0 (382 bytes) */

int __cdecl FUN_1001abe0(LCID param_1,LCTYPE param_2,LPWSTR param_3,int param_4,UINT param_5)

{
  int iVar1;
  int iVar2;
  undefined1 unaff_DI;
  undefined1 uStack00000000;
  CHAR aCStack_2a [2];
  int local_28;
  void *local_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_10035aa8;
  puStack_10 = &LAB_1000d4d8;
  local_14 = ExceptionList;
  ExceptionList = &local_14;
  if (DAT_1003c2f4 == 0) {
    ExceptionList = &local_14;
    iVar1 = GetLocaleInfoW(0,1,(LPWSTR)0x0,0);
    if (iVar1 == 0) {
      iVar1 = GetLocaleInfoA(0,1,(LPSTR)0x0,0);
      if (iVar1 == 0) {
        ExceptionList = local_14;
        return 0;
      }
      DAT_1003c2f4 = 2;
    }
    else {
      DAT_1003c2f4 = 1;
    }
  }
  if (DAT_1003c2f4 == 1) {
    iVar2 = GetLocaleInfoW(param_1,param_2,param_3,param_4);
  }
  else if (DAT_1003c2f4 == 2) {
    if (param_5 == 0) {
      param_5 = DAT_1003c1a8;
    }
    iVar1 = GetLocaleInfoA(param_1,param_2,(LPSTR)0x0,0);
    if (iVar1 == 0) {
      iVar2 = 0;
    }
    else {
      local_8 = 0;
      FUN_10011010(unaff_DI);
      local_8 = 0xffffffff;
      if (&uStack00000000 == (undefined1 *)0x38) {
        iVar2 = 0;
      }
      else {
        iVar1 = GetLocaleInfoA(param_1,param_2,aCStack_2a + -0xe,iVar1);
        if (iVar1 == 0) {
          iVar2 = 0;
        }
        else if (param_4 == 0) {
          iVar2 = MultiByteToWideChar(param_5,1,aCStack_2a + -0xe,-1,(LPWSTR)0x0,0);
        }
        else {
          iVar2 = MultiByteToWideChar(param_5,1,aCStack_2a + -0xe,-1,param_3,param_4);
        }
      }
    }
  }
  else {
    iVar2 = 0;
  }
  ExceptionList = local_14;
  return iVar2;
}



/* FUN_1001ad80 @ 1001ad80 (398 bytes) */

int __cdecl FUN_1001ad80(LCID param_1,LCTYPE param_2,LPSTR param_3,int param_4,UINT param_5)

{
  int iVar1;
  int iVar2;
  undefined1 unaff_DI;
  undefined1 uStack00000000;
  WCHAR WStack_2a;
  int local_28;
  void *local_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_10035ab8;
  puStack_10 = &LAB_1000d4d8;
  local_14 = ExceptionList;
  ExceptionList = &local_14;
  if (DAT_1003c2f8 == 0) {
    ExceptionList = &local_14;
    iVar1 = GetLocaleInfoW(0,1,(LPWSTR)0x0,0);
    if (iVar1 == 0) {
      iVar1 = GetLocaleInfoA(0,1,(LPSTR)0x0,0);
      if (iVar1 == 0) {
        ExceptionList = local_14;
        return 0;
      }
      DAT_1003c2f8 = 2;
    }
    else {
      DAT_1003c2f8 = 1;
    }
  }
  if (DAT_1003c2f8 == 2) {
    iVar2 = GetLocaleInfoA(param_1,param_2,param_3,param_4);
  }
  else if (DAT_1003c2f8 == 1) {
    if (param_5 == 0) {
      param_5 = DAT_1003c1a8;
    }
    iVar1 = GetLocaleInfoW(param_1,param_2,(LPWSTR)0x0,0);
    if (iVar1 == 0) {
      iVar2 = 0;
    }
    else {
      local_8 = 0;
      FUN_10011010(unaff_DI);
      local_8 = 0xffffffff;
      if (&uStack00000000 == (undefined1 *)0x38) {
        iVar2 = 0;
      }
      else {
        iVar1 = GetLocaleInfoW(param_1,param_2,(LPWSTR)((int)register0x00000010 + -0x38),iVar1);
        if (iVar1 == 0) {
          iVar2 = 0;
        }
        else if (param_4 == 0) {
          iVar2 = WideCharToMultiByte(param_5,0x220,(LPCWSTR)((int)register0x00000010 + -0x38),-1,
                                      (LPSTR)0x0,0,(LPCSTR)0x0,(LPBOOL)0x0);
        }
        else {
          iVar2 = WideCharToMultiByte(param_5,0x220,(LPCWSTR)((int)register0x00000010 + -0x38),-1,
                                      param_3,param_4,(LPCSTR)0x0,(LPBOOL)0x0);
        }
      }
    }
  }
  else {
    iVar2 = 0;
  }
  ExceptionList = local_14;
  return iVar2;
}



/* FUN_1001af30 @ 1001af30 (11 bytes) */

int __cdecl FUN_1001af30(int param_1)

{
  return param_1 + 0x20;
}



/* FUN_1001af40 @ 1001af40 (147 bytes) */

uint __cdecl FUN_1001af40(uint param_1)

{
  void *this;
  bool bVar1;
  
  if (DAT_1003c198 == 0) {
    if ((0x40 < (int)param_1) && ((int)param_1 < 0x5b)) {
      param_1 = param_1 + 0x20;
    }
  }
  else {
    InterlockedIncrement(&DAT_1003c338);
    bVar1 = DAT_1003c328 == 0;
    if (!bVar1) {
      InterlockedDecrement(&DAT_1003c338);
      FUN_1000d100(this,0x13);
    }
    param_1 = FUN_1001afe0(param_1);
    if (bVar1) {
      InterlockedDecrement(&DAT_1003c338);
    }
    else {
      FUN_1000d1a0(0x13);
    }
  }
  return param_1;
}



/* FUN_1001afe0 @ 1001afe0 (299 bytes) */

uint __cdecl FUN_1001afe0(uint param_1)

{
  int iVar1;
  uint local_14;
  uint local_10;
  char local_c;
  char local_b;
  undefined1 local_a;
  int local_8;
  
  if (DAT_1003c198 == 0) {
    if ((0x40 < (int)param_1) && ((int)param_1 < 0x5b)) {
      param_1 = param_1 + 0x20;
    }
  }
  else {
    if ((int)param_1 < 0x100) {
      if (DAT_1003a34c < 2) {
        local_14 = *(ushort *)(PTR_DAT_1003a140 + param_1 * 2) & 1;
      }
      else {
        local_14 = FUN_10010d50(param_1,1);
      }
      if (local_14 == 0) {
        return param_1;
      }
    }
    if ((*(ushort *)(PTR_DAT_1003a140 + ((int)param_1 >> 8 & 0xffU) * 2) & 0x8000) == 0) {
      local_c = (char)param_1;
      local_b = '\0';
      local_8 = 1;
    }
    else {
      local_c = (char)(param_1 >> 8);
      local_b = (char)param_1;
      local_a = 0;
      local_8 = 2;
    }
    iVar1 = FUN_10013bb0(DAT_1003c198,0x100,&local_c,local_8,(LPWSTR)&local_10,3,0,1);
    if (iVar1 != 0) {
      if (iVar1 == 1) {
        param_1 = local_10 & 0xff;
      }
      else {
        param_1 = local_10 & 0xff | (local_10 >> 8 & 0xff) << 8;
      }
    }
  }
  return param_1;
}



/* FUN_1001b110 @ 1001b110 (46 bytes) */

char * __thiscall FUN_1001b110(void *this,char *param_1)

{
  char *pcVar1;
  
  FUN_1000d100(this,0xc);
  pcVar1 = FID_conflict___getenv_lk(param_1);
  FUN_1000d1a0(0xc);
  return pcVar1;
}



/* FID_conflict:__getenv_lk @ 1001b140 (198 bytes) */

/* Library Function - Multiple Matches With Different Base Names
    __getenv_lk
    _getenv
   
   Library: Visual Studio 2003 Debug */

char * __cdecl FID_conflict___getenv_lk(char *_VarName)

{
  int iVar1;
  size_t _MaxCount;
  size_t sVar2;
  int *local_c;
  
  local_c = DAT_1003bfc4;
  if (DAT_1003dac0 != 0) {
    if ((DAT_1003bfc4 == (int *)0x0) && (DAT_1003bfcc != 0)) {
      iVar1 = FUN_1001b260();
      if (iVar1 != 0) {
        return (char *)0x0;
      }
      local_c = DAT_1003bfc4;
    }
    DAT_1003bfc4 = local_c;
    if ((local_c != (int *)0x0) && (_VarName != (char *)0x0)) {
      _MaxCount = _strlen(_VarName);
      for (; *local_c != 0; local_c = local_c + 1) {
        sVar2 = _strlen((char *)*local_c);
        if (((_MaxCount < sVar2) && (*(char *)(*local_c + _MaxCount) == '=')) &&
           (iVar1 = __mbsnbicoll((uchar *)*local_c,(uchar *)_VarName,_MaxCount), iVar1 == 0)) {
          return (char *)(*local_c + 1 + _MaxCount);
        }
      }
    }
  }
  return (char *)0x0;
}



/* __mbsnbicoll @ 1001b210 (79 bytes) */

/* Library Function - Single Match
    __mbsnbicoll
   
   Library: Visual Studio 2003 Debug */

int __cdecl __mbsnbicoll(uchar *_Str1,uchar *_Str2,size_t _MaxCount)

{
  int iVar1;
  
  if (_MaxCount == 0) {
    iVar1 = 0;
  }
  else {
    iVar1 = FUN_1001b310(DAT_1003d924,1,_Str1,_MaxCount,_Str2,_MaxCount,DAT_1003d684);
    if (iVar1 == 0) {
      iVar1 = 0x7fffffff;
    }
    else {
      iVar1 = iVar1 + -2;
    }
  }
  return iVar1;
}



/* FUN_1001b260 @ 1001b260 (174 bytes) */

undefined4 FUN_1001b260(void)

{
  void *this;
  uint *lpMultiByteStr;
  int iVar1;
  void *this_00;
  int *local_8;
  
  local_8 = DAT_1003bfcc;
  while( true ) {
    if (*local_8 == 0) {
      return 0;
    }
    this = (void *)WideCharToMultiByte(1,0,(LPCWSTR)*local_8,-1,(LPSTR)0x0,0,(LPCSTR)0x0,(LPBOOL)0x0
                                      );
    if (this == (void *)0x0) {
      return 0xffffffff;
    }
    lpMultiByteStr = (uint *)__malloc_dbg(this,this,2,"wtombenv.c",0x3d);
    if (lpMultiByteStr == (uint *)0x0) {
      return 0xffffffff;
    }
    iVar1 = WideCharToMultiByte(1,0,(LPCWSTR)*local_8,-1,(LPSTR)lpMultiByteStr,(int)this,(LPCSTR)0x0
                                ,(LPBOOL)0x0);
    if (iVar1 == 0) break;
    FUN_1001b760(this_00,lpMultiByteStr,0);
    local_8 = local_8 + 1;
  }
  return 0xffffffff;
}



/* FUN_1001b310 @ 1001b310 (970 bytes) */

int __cdecl
FUN_1001b310(LCID param_1,DWORD param_2,byte *param_3,int param_4,byte *param_5,int param_6,
            UINT param_7)

{
  code *pcVar1;
  WCHAR *pWVar2;
  int iVar3;
  BOOL BVar4;
  undefined4 unaff_EDI;
  undefined1 uStack00000000;
  undefined1 uVar5;
  WCHAR aWStack_4a [3];
  BYTE *local_44;
  _cpinfo local_40;
  PCNZWCH local_2c;
  PCNZWCH local_28;
  int local_24;
  int local_20;
  undefined1 *local_1c;
  void *local_14;
  undefined1 *puStack_10;
  undefined *puStack_c;
  undefined4 local_8;
  
  local_8 = 0xffffffff;
  puStack_c = &DAT_10035b18;
  puStack_10 = &LAB_1000d4d8;
  local_14 = ExceptionList;
  local_1c = (undefined1 *)(aWStack_4a + -7);
  ExceptionList = &local_14;
  pWVar2 = aWStack_4a + -7;
  if (DAT_1003c2fc == 0) {
    ExceptionList = &local_14;
    iVar3 = CompareStringW(0,0,L"",1,L"",1);
    if (iVar3 == 0) {
      iVar3 = CompareStringA(0,0,"",1,"",1);
      if (iVar3 == 0) {
        ExceptionList = local_14;
        return 0;
      }
      DAT_1003c2fc = 2;
      pWVar2 = (WCHAR *)local_1c;
    }
    else {
      DAT_1003c2fc = 1;
      pWVar2 = (WCHAR *)local_1c;
    }
  }
  local_1c = (undefined1 *)pWVar2;
  if (0 < param_4) {
    param_4 = FUN_1001b710((char *)param_3,param_4);
  }
  if (0 < param_6) {
    param_6 = FUN_1001b710((char *)param_5,param_6);
  }
  if (DAT_1003c2fc == 2) {
    iVar3 = CompareStringA(param_1,param_2,(PCNZCH)param_3,param_4,(PCNZCH)param_5,param_6);
  }
  else if (DAT_1003c2fc == 1) {
    if (param_7 == 0) {
      param_7 = DAT_1003c1a8;
    }
    if ((param_4 == 0) || (param_6 == 0)) {
      if (param_4 == param_6) {
        ExceptionList = local_14;
        return 2;
      }
      if (1 < param_6) {
        ExceptionList = local_14;
        return 1;
      }
      if (1 < param_4) {
        ExceptionList = local_14;
        return 3;
      }
      BVar4 = GetCPInfo(param_7,&local_40);
      if (BVar4 == 0) {
        ExceptionList = local_14;
        return 0;
      }
      if ((((param_4 != 0) || (param_6 != 1)) && ((param_4 != 1 || (param_6 != 0)))) &&
         (iVar3 = FUN_1000a330(2,0x10035ad0,0xb6,(char *)0x0,
                               (byte *)
                               "cchCount1==0 && cchCount2==1 || cchCount1==1 && cchCount2==0",
                               unaff_EDI), iVar3 == 1)) {
        pcVar1 = (code *)swi(3);
        iVar3 = (*pcVar1)();
        return iVar3;
      }
      if (0 < param_4) {
        if (local_40.MaxCharSize < 2) {
          ExceptionList = local_14;
          return 3;
        }
        local_44 = local_40.LeadByte;
        while( true ) {
          if ((*local_44 == 0) || (local_44[1] == 0)) {
            ExceptionList = local_14;
            return 3;
          }
          if ((*local_44 <= *param_3) && (*param_3 <= local_44[1])) break;
          local_44 = local_44 + 2;
        }
        ExceptionList = local_14;
        return 2;
      }
      if (0 < param_6) {
        if (local_40.MaxCharSize < 2) {
          ExceptionList = local_14;
          return 1;
        }
        local_44 = local_40.LeadByte;
        while( true ) {
          if ((*local_44 == 0) || (local_44[1] == 0)) {
            ExceptionList = local_14;
            return 1;
          }
          if ((*local_44 <= *param_5) && (*param_5 <= local_44[1])) break;
          local_44 = local_44 + 2;
        }
        ExceptionList = local_14;
        return 2;
      }
    }
    uVar5 = (undefined1)unaff_EDI;
    local_20 = MultiByteToWideChar(param_7,9,(LPCSTR)param_3,param_4,(LPWSTR)0x0,0);
    if (local_20 == 0) {
      iVar3 = 0;
    }
    else {
      local_8 = 0;
      FUN_10011010(uVar5);
      local_8 = 0xffffffff;
      if (&uStack00000000 == (undefined1 *)0x58) {
        iVar3 = 0;
      }
      else {
        local_28 = aWStack_4a + -7;
        local_1c = (undefined1 *)(aWStack_4a + -7);
        iVar3 = MultiByteToWideChar(param_7,1,(LPCSTR)param_3,param_4,aWStack_4a + -7,local_20);
        if (iVar3 == 0) {
          iVar3 = 0;
        }
        else {
          local_24 = MultiByteToWideChar(param_7,9,(LPCSTR)param_5,param_6,(LPWSTR)0x0,0);
          if (local_24 == 0) {
            iVar3 = 0;
          }
          else {
            local_8 = 1;
            FUN_10011010(uVar5);
            local_8 = 0xffffffff;
            if (&uStack00000000 == (undefined1 *)0x58) {
              iVar3 = 0;
            }
            else {
              local_2c = aWStack_4a + -7;
              local_1c = (undefined1 *)(aWStack_4a + -7);
              iVar3 = MultiByteToWideChar(param_7,1,(LPCSTR)param_5,param_6,aWStack_4a + -7,local_24
                                         );
              if (iVar3 == 0) {
                iVar3 = 0;
              }
              else {
                iVar3 = CompareStringW(param_1,param_2,local_28,local_20,local_2c,local_24);
              }
            }
          }
        }
      }
    }
  }
  else {
    iVar3 = 0;
  }
  ExceptionList = local_14;
  return iVar3;
}



/* FUN_1001b710 @ 1001b710 (80 bytes) */

int __cdecl FUN_1001b710(char *param_1,int param_2)

{
  int local_c;
  char *local_8;
  
  local_c = param_2;
  for (local_8 = param_1; (local_c != 0 && (*local_8 != '\0')); local_8 = local_8 + 1) {
    local_c = local_c + -1;
  }
  if (*local_8 == '\0') {
    param_2 = (int)local_8 - (int)param_1;
  }
  return param_2;
}



/* FUN_1001b760 @ 1001b760 (736 bytes) */

undefined4 __thiscall FUN_1001b760(void *this,uint *param_1,int param_2)

{
  uint *puVar1;
  int iVar2;
  int *piVar3;
  size_t sVar4;
  int *extraout_ECX;
  void *this_00;
  void *this_01;
  undefined1 *puVar5;
  uint uVar6;
  undefined4 uVar7;
  int iVar8;
  char *pcVar9;
  undefined4 uVar10;
  void *local_c;
  
  if (((param_1 == (uint *)0x0) ||
      (puVar1 = (uint *)FUN_1001bbb0(this,(byte *)param_1,0x3d), puVar1 == (uint *)0x0)) ||
     (param_1 == puVar1)) {
    return 0xffffffff;
  }
  uVar6 = (uint)(*(byte *)((int)puVar1 + 1) == 0);
  piVar3 = DAT_1003bfc4;
  if (DAT_1003bfc4 == DAT_1003bfc8) {
    DAT_1003bfc4 = copy_environ(DAT_1003bfc4);
    piVar3 = extraout_ECX;
  }
  if (DAT_1003bfc4 == (int *)0x0) {
    if ((param_2 == 0) || (DAT_1003bfcc == (undefined4 *)0x0)) {
      if (uVar6 != 0) {
        return 0;
      }
      DAT_1003bfc4 = (int *)__malloc_dbg(piVar3,4,2,"setenv.c",0x87);
      if (DAT_1003bfc4 == (int *)0x0) {
        return 0xffffffff;
      }
      *DAT_1003bfc4 = 0;
      if (DAT_1003bfcc == (undefined4 *)0x0) {
        DAT_1003bfcc = (undefined4 *)__malloc_dbg(this_00,4,2,"setenv.c",0x8e);
        if (DAT_1003bfcc == (undefined4 *)0x0) {
          return 0xffffffff;
        }
        *DAT_1003bfcc = 0;
      }
    }
    else {
      iVar2 = FUN_1001b260();
      if (iVar2 != 0) {
        return 0xffffffff;
      }
    }
  }
  piVar3 = DAT_1003bfc4;
  local_c = (void *)findenv((uchar *)param_1,(int)puVar1 - (int)param_1);
  if (((int)local_c < 0) || (*piVar3 == 0)) {
    if (uVar6 != 0) {
      return 0;
    }
    if ((int)local_c < 0) {
      local_c = (void *)-(int)local_c;
    }
    piVar3 = (int *)FID_conflict___realloc_dbg
                              (local_c,piVar3,(int)local_c * 4 + 8,2,"setenv.c",0xce);
    if (piVar3 == (int *)0x0) {
      return 0xffffffff;
    }
    piVar3[(int)local_c] = (int)param_1;
    piVar3[(int)local_c + 1] = 0;
    DAT_1003bfc4 = piVar3;
  }
  else if (uVar6 == 0) {
    piVar3[(int)local_c] = (int)param_1;
  }
  else {
    __free_dbg((void *)piVar3[(int)local_c],2);
    for (; piVar3[(int)local_c] != 0; local_c = (void *)((int)local_c + 1)) {
      piVar3[(int)local_c] = piVar3[(int)local_c + 1];
    }
    piVar3 = (int *)FID_conflict___realloc_dbg(piVar3,piVar3,(int)local_c << 2,2,"setenv.c",0xb9);
    if (piVar3 != (int *)0x0) {
      DAT_1003bfc4 = piVar3;
    }
  }
  if (param_2 != 0) {
    uVar10 = 0xe5;
    pcVar9 = "setenv.c";
    uVar7 = 2;
    sVar4 = _strlen((char *)param_1);
    iVar2 = sVar4 + 2;
    puVar1 = (uint *)__malloc_dbg(this_01,iVar2,uVar7,pcVar9,uVar10);
    if (puVar1 != (uint *)0x0) {
      iVar8 = 0x1001b9f4;
      FUN_1000cf30(puVar1,param_1);
      puVar5 = (undefined1 *)((int)puVar1 + (iVar2 - (int)param_1));
      *puVar5 = 0;
      SetEnvironmentVariableA((LPCSTR)puVar1,(LPCSTR)(~-(uint)(iVar8 != 0) & (uint)(puVar5 + 1)));
      __free_dbg(puVar1,2);
    }
  }
  return 0;
}



/* findenv @ 1001ba40 (124 bytes) */

/* Library Function - Single Match
    _findenv
   
   Library: Visual Studio 2003 Debug */

int __cdecl findenv(uchar *param_1,size_t param_2)

{
  int iVar1;
  int *local_8;
  
  local_8 = DAT_1003bfc4;
  while( true ) {
    if (*local_8 == 0) {
      return -((int)local_8 - (int)DAT_1003bfc4 >> 2);
    }
    iVar1 = __mbsnbicoll(param_1,(uchar *)*local_8,param_2);
    if ((iVar1 == 0) &&
       ((*(char *)(*local_8 + param_2) == '=' || (*(char *)(*local_8 + param_2) == '\0')))) break;
    local_8 = local_8 + 1;
  }
  return (int)local_8 - (int)DAT_1003bfc4 >> 2;
}



/* copy_environ @ 1001bac0 (238 bytes) */

/* Library Function - Single Match
    _copy_environ
   
   Library: Visual Studio 2003 Debug */

int * __cdecl copy_environ(int *param_1)

{
  int *piVar1;
  size_t sVar2;
  int iVar3;
  void *this;
  undefined4 uVar4;
  char *pcVar5;
  undefined4 uVar6;
  int local_14;
  int *local_10;
  int *local_c;
  
  local_14 = 0;
  local_10 = param_1;
  if (param_1 == (int *)0x0) {
    piVar1 = (int *)0x0;
  }
  else {
    while( true ) {
      if (*local_10 == 0) break;
      local_14 = local_14 + 1;
      local_10 = local_10 + 1;
    }
    piVar1 = (int *)__malloc_dbg(local_10,local_14 * 4 + 4,2,"setenv.c",0x146);
    if (piVar1 == (int *)0x0) {
      __amsg_exit(9);
    }
    local_c = piVar1;
    for (local_10 = param_1; *local_10 != 0; local_10 = local_10 + 1) {
      uVar6 = 0x14f;
      pcVar5 = "setenv.c";
      uVar4 = 2;
      sVar2 = _strlen((char *)*local_10);
      iVar3 = __malloc_dbg(this,sVar2 + 1,uVar4,pcVar5,uVar6);
      *local_c = iVar3;
      if (*local_c != 0) {
        FUN_1000cf30((uint *)*local_c,(uint *)*local_10);
      }
      local_c = local_c + 1;
    }
    *local_c = 0;
  }
  return piVar1;
}



/* FUN_1001bbb0 @ 1001bbb0 (237 bytes) */

byte * __thiscall FUN_1001bbb0(void *this,byte *param_1,uint param_2)

{
  ushort uVar1;
  byte *pbVar2;
  
  if (DAT_1003d70c == 0) {
    param_1 = (byte *)_strchr((char *)param_1,param_2);
  }
  else {
    FUN_1000d100(this,0x19);
    while( true ) {
      uVar1 = (ushort)*param_1;
      if (uVar1 == 0) break;
      if (((&DAT_1003d821)[uVar1] & 4) == 0) {
        pbVar2 = param_1;
        if (param_2 == uVar1) break;
      }
      else {
        pbVar2 = param_1 + 1;
        if (*pbVar2 == 0) {
          FUN_1000d1a0(0x19);
          return (byte *)0x0;
        }
        if (param_2 == CONCAT11(*param_1,*pbVar2)) {
          FUN_1000d1a0(0x19);
          return param_1;
        }
      }
      param_1 = pbVar2;
      param_1 = param_1 + 1;
    }
    FUN_1000d1a0(0x19);
    if (param_2 != uVar1) {
      param_1 = (byte *)0x0;
    }
  }
  return param_1;
}



/* Unwind@10022540 @ 10022540 (12 bytes) */

void Unwind_10022540(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@1002254c @ 1002254c (26 bytes) */

void Unwind_1002254c(void)

{
  int unaff_EBP;
  
  if ((*(uint *)(unaff_EBP + -0xb4) & 1) != 0) {
    thunk_FUN_10001340();
  }
  return;
}



/* Unwind@10022580 @ 10022580 (12 bytes) */

void Unwind_10022580(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@1002258c @ 1002258c (26 bytes) */

void Unwind_1002258c(void)

{
  int unaff_EBP;
  
  if ((*(uint *)(unaff_EBP + -0xb0) & 1) != 0) {
    thunk_FUN_10001340();
  }
  return;
}



/* Unwind@100225c0 @ 100225c0 (12 bytes) */

void Unwind_100225c0(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@100225cc @ 100225cc (26 bytes) */

void Unwind_100225cc(void)

{
  int unaff_EBP;
  
  if ((*(uint *)(unaff_EBP + -0xb4) & 1) != 0) {
    thunk_FUN_10001340();
  }
  return;
}



/* Unwind@10022600 @ 10022600 (12 bytes) */

void Unwind_10022600(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@1002260c @ 1002260c (26 bytes) */

void Unwind_1002260c(void)

{
  int unaff_EBP;
  
  if ((*(uint *)(unaff_EBP + -0xb0) & 1) != 0) {
    thunk_FUN_10001340();
  }
  return;
}



/* Unwind@10022640 @ 10022640 (26 bytes) */

void Unwind_10022640(void)

{
  int unaff_EBP;
  
  if ((*(uint *)(unaff_EBP + -0xc4) & 1) != 0) {
    thunk_FUN_10001340();
  }
  return;
}



/* Unwind@10022670 @ 10022670 (12 bytes) */

void Unwind_10022670(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@1002267c @ 1002267c (26 bytes) */

void Unwind_1002267c(void)

{
  int unaff_EBP;
  
  if ((*(uint *)(unaff_EBP + -0xb4) & 1) != 0) {
    thunk_FUN_10001340();
  }
  return;
}



/* Unwind@100226b0 @ 100226b0 (26 bytes) */

void Unwind_100226b0(void)

{
  int unaff_EBP;
  
  if ((*(uint *)(unaff_EBP + -0x41c) & 1) != 0) {
    thunk_FUN_10001340();
  }
  return;
}



/* Unwind@100226ca @ 100226ca (12 bytes) */

void Unwind_100226ca(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@100226d6 @ 100226d6 (12 bytes) */

void Unwind_100226d6(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@100226e2 @ 100226e2 (12 bytes) */

void Unwind_100226e2(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@100226ee @ 100226ee (12 bytes) */

void Unwind_100226ee(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@100226fa @ 100226fa (12 bytes) */

void Unwind_100226fa(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@10022706 @ 10022706 (12 bytes) */

void Unwind_10022706(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@10022712 @ 10022712 (12 bytes) */

void Unwind_10022712(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@10022750 @ 10022750 (12 bytes) */

void Unwind_10022750(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@1002275c @ 1002275c (26 bytes) */

void Unwind_1002275c(void)

{
  int unaff_EBP;
  
  if ((*(uint *)(unaff_EBP + -0xbc) & 1) != 0) {
    thunk_FUN_10001340();
  }
  return;
}



/* Unwind@10022790 @ 10022790 (12 bytes) */

void Unwind_10022790(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@1002279c @ 1002279c (12 bytes) */

void Unwind_1002279c(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@100227a8 @ 100227a8 (12 bytes) */

void Unwind_100227a8(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@100227b4 @ 100227b4 (12 bytes) */

void Unwind_100227b4(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@100227c0 @ 100227c0 (12 bytes) */

void Unwind_100227c0(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@100227cc @ 100227cc (26 bytes) */

void Unwind_100227cc(void)

{
  int unaff_EBP;
  
  if ((*(uint *)(unaff_EBP + -0x300) & 1) != 0) {
    thunk_FUN_10001340();
  }
  return;
}



/* Unwind@10022810 @ 10022810 (12 bytes) */

void Unwind_10022810(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@1002281c @ 1002281c (12 bytes) */

void Unwind_1002281c(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@10022840 @ 10022840 (9 bytes) */

void Unwind_10022840(void)

{
  int unaff_EBP;
  
  thunk_FUN_10003e60((void *)(unaff_EBP + -0x20));
  return;
}



/* Unwind@10022849 @ 10022849 (12 bytes) */

void Unwind_10022849(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@10022855 @ 10022855 (12 bytes) */

void Unwind_10022855(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@10022880 @ 10022880 (12 bytes) */

void Unwind_10022880(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@1002288c @ 1002288c (12 bytes) */

void Unwind_1002288c(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@10022898 @ 10022898 (12 bytes) */

void Unwind_10022898(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@100228a4 @ 100228a4 (12 bytes) */

void Unwind_100228a4(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@100228b0 @ 100228b0 (12 bytes) */

void Unwind_100228b0(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@100228bc @ 100228bc (12 bytes) */

void Unwind_100228bc(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@100228c8 @ 100228c8 (12 bytes) */

void Unwind_100228c8(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@100228d4 @ 100228d4 (12 bytes) */

void Unwind_100228d4(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@100228e0 @ 100228e0 (12 bytes) */

void Unwind_100228e0(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@100228ec @ 100228ec (12 bytes) */

void Unwind_100228ec(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@100228f8 @ 100228f8 (12 bytes) */

void Unwind_100228f8(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@10022904 @ 10022904 (12 bytes) */

void Unwind_10022904(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@10022910 @ 10022910 (26 bytes) */

void Unwind_10022910(void)

{
  int unaff_EBP;
  
  if ((*(uint *)(unaff_EBP + -0x6e8) & 1) != 0) {
    thunk_FUN_10001340();
  }
  return;
}



/* Unwind@10022980 @ 10022980 (9 bytes) */

void Unwind_10022980(void)

{
  int unaff_EBP;
  
  thunk_FUN_10003e60((void *)(unaff_EBP + 8));
  return;
}



/* Unwind@100229a0 @ 100229a0 (9 bytes) */

void Unwind_100229a0(void)

{
  int unaff_EBP;
  
  thunk_FUN_10003e60((void *)(unaff_EBP + -0x1c));
  return;
}



/* Unwind@100229a9 @ 100229a9 (23 bytes) */

void Unwind_100229a9(void)

{
  int unaff_EBP;
  
  if ((*(uint *)(unaff_EBP + -0x34) & 1) != 0) {
    thunk_FUN_10003e60(*(void **)(unaff_EBP + 8));
  }
  return;
}



/* Unwind@100229e0 @ 100229e0 (9 bytes) */

void Unwind_100229e0(void)

{
  int unaff_EBP;
  
  thunk_FUN_10003e60((void *)(unaff_EBP + -0x1c));
  return;
}



/* Unwind@100229e9 @ 100229e9 (23 bytes) */

void Unwind_100229e9(void)

{
  int unaff_EBP;
  
  if ((*(uint *)(unaff_EBP + -0x34) & 1) != 0) {
    thunk_FUN_10003e60(*(void **)(unaff_EBP + 8));
  }
  return;
}



/* Unwind@10022a20 @ 10022a20 (9 bytes) */

void Unwind_10022a20(void)

{
  int unaff_EBP;
  
  thunk_FUN_10003e60((void *)(unaff_EBP + -0x1c));
  return;
}



/* Unwind@10022a29 @ 10022a29 (23 bytes) */

void Unwind_10022a29(void)

{
  int unaff_EBP;
  
  if ((*(uint *)(unaff_EBP + -0x34) & 1) != 0) {
    thunk_FUN_10003e60(*(void **)(unaff_EBP + 8));
  }
  return;
}



/* Unwind@10022a60 @ 10022a60 (9 bytes) */

void Unwind_10022a60(void)

{
  int unaff_EBP;
  
  thunk_FUN_10003e60((void *)(unaff_EBP + 8));
  return;
}



/* Unwind@10022a69 @ 10022a69 (9 bytes) */

void Unwind_10022a69(void)

{
  int unaff_EBP;
  
  thunk_FUN_10003e60((void *)(unaff_EBP + -0x1c));
  return;
}



/* Unwind@10022a72 @ 10022a72 (9 bytes) */

void Unwind_10022a72(void)

{
  int unaff_EBP;
  
  thunk_FUN_10003e60((void *)(unaff_EBP + -0x2c));
  return;
}



/* Unwind@10022a7b @ 10022a7b (9 bytes) */

void Unwind_10022a7b(void)

{
  int unaff_EBP;
  
  thunk_FUN_10003e60((void *)(unaff_EBP + -0x3c));
  return;
}



/* Unwind@10022a84 @ 10022a84 (12 bytes) */

void Unwind_10022a84(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@10022a90 @ 10022a90 (12 bytes) */

void Unwind_10022a90(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@10022a9c @ 10022a9c (12 bytes) */

void Unwind_10022a9c(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@10022aa8 @ 10022aa8 (12 bytes) */

void Unwind_10022aa8(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@10022ab4 @ 10022ab4 (12 bytes) */

void Unwind_10022ab4(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@10022ac0 @ 10022ac0 (12 bytes) */

void Unwind_10022ac0(void)

{
  thunk_FUN_10001340();
  return;
}



/* Unwind@10022af0 @ 10022af0 (9 bytes) */

void Unwind_10022af0(void)

{
  int unaff_EBP;
  
  thunk_FUN_10003e60((void *)(unaff_EBP + -0x38));
  return;
}



/* Unwind@10022b10 @ 10022b10 (9 bytes) */

void Unwind_10022b10(void)

{
  int unaff_EBP;
  
  exception::~exception(*(exception **)(unaff_EBP + -0x10));
  return;
}



/* Unwind@10022b30 @ 10022b30 (9 bytes) */

void Unwind_10022b30(void)

{
  int unaff_EBP;
  
  exception::~exception(*(exception **)(unaff_EBP + -0x10));
  return;
}



/* Unwind@10022b50 @ 10022b50 (9 bytes) */

void Unwind_10022b50(void)

{
  int unaff_EBP;
  
  exception::~exception(*(exception **)(unaff_EBP + -0x14));
  return;
}



/* Unwind@10022b70 @ 10022b70 (9 bytes) */

void Unwind_10022b70(void)

{
  int unaff_EBP;
  
  thunk_FUN_10003e60((void *)(unaff_EBP + -0x38));
  return;
}



