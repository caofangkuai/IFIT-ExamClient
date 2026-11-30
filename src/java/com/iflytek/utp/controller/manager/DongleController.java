/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.controller.manager;

import com.iflytek.utp.commons.common.JsonResponseStatus;
import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.commons.util.kernel.KernelUtil;
import com.iflytek.utp.dao.pojo.PaperGroup;
import com.iflytek.utp.service.DongleService;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/dongle"})
public class DongleController {
    private static final Logger LOGGER = LoggerFactory.getLogger(DongleController.class);
    @Autowired
    private DongleService dongleService;

    @GetMapping(value={"/checkDog"})
    public JsonResult<Boolean> checkDog() {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        result.setSuccess(this.dongleService.checkDog());
        return result;
    }

    @GetMapping(value={"/verifyAllDonglePassword"})
    public JsonResult<Boolean> verifyAllDonglePassword(String taskId) {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        if (StringUtils.isBlank(taskId)) {
            result.setFail(JsonResponseStatus.BlankParamsError);
            return result;
        }
        result.setSuccess(this.dongleService.verifyAllDonglePassword(taskId));
        return result;
    }

    @GetMapping(value={"/getCurDonglePassword"})
    public JsonResult<String> getCurDonglePassword() {
        JsonResult<String> result = new JsonResult<String>();
        String word = "55555555";
        if (StringUtils.isNotBlank(word)) {
            result.setSuccess(word);
            return result;
        }
        result.setFail(JsonResponseStatus.NoResult);
        return result;
    }

    @GetMapping(value={"/verifyPassword"})
    public JsonResult<PaperGroup> verifyPasswordNL(Integer batchNum, String password, String pinCodeSign, String taskId) {
        JsonResult<PaperGroup> result = new JsonResult<PaperGroup>();
        if (StringUtils.isAnyBlank(password, taskId)) {
            result.setFail(JsonResponseStatus.BlankParamsError);
            return result;
        }
        result.setSuccess(this.dongleService.verifyPassword(batchNum, password, pinCodeSign, taskId));
        return result;
    }

    @GetMapping(value={"/getDongleTime"})
    public JsonResult<Long> getDongleTime() {
        JsonResult<Long> jsonResult = new JsonResult<Long>();
        if (KernelUtil.isDongleExist().booleanValue()) {
            try {
                jsonResult.setSuccess(KernelUtil.getCurDongleTime());
            }
            catch (Error e) {
                LOGGER.error(e.getMessage());
                jsonResult.setFail(JsonResponseStatus.FAILURE);
            }
        } else {
            jsonResult.setFail(JsonResponseStatus.FAILURE);
        }
        return jsonResult;
    }
}

