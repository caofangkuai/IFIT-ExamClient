/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.controller.simulation;

import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.dao.pojo.MkClassInfo;
import com.iflytek.utp.service.MkClassService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/mkclass"})
public class MkClassController {
    @Autowired
    private MkClassService mkClassService;

    @PostMapping(value={"/getClassList"})
    public JsonResult<List<MkClassInfo>> getClassList(String userId) {
        return this.mkClassService.getServiceClassList(userId);
    }
}

