/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.controller.manager;

import com.alibaba.fastjson.JSON;
import com.iflytek.utp.commons.common.JsonResponseStatus;
import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.FileUtils;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.dao.dto.UtmPlanDto;
import com.iflytek.utp.dao.dto.UtmPlanOrganizationDto;
import com.iflytek.utp.dao.dto.UtmPlanOrganizationExamRoomDto;
import com.iflytek.utp.dao.pojo.CheckReport;
import com.iflytek.utp.dao.pojo.ExamBatch;
import com.iflytek.utp.dao.vo.CheckReportForm;
import com.iflytek.utp.dao.vo.EnvExportJsonVo;
import com.iflytek.utp.dao.vo.EnviornmentCheckReportVo;
import com.iflytek.utp.service.EnvironmentCheckService;
import java.io.File;
import java.util.List;
import java.util.Objects;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/environmentCheck"})
public class EnvironmentCheckController {
    private static final Logger LOGGER = LoggerFactory.getLogger(EnvironmentCheckController.class);
    @Autowired
    private EnvironmentCheckService environmentCheckService;

    @GetMapping(value={"/setOneClickCheck"})
    public JsonResult setOneClickCheck(Integer runNumber) {
        JsonResult result = new JsonResult();
        boolean resultFlag = this.environmentCheckService.setOneClickCheck(runNumber);
        if (resultFlag) {
            result.setSuccess();
        } else {
            result.setFail(JsonResponseStatus.FAILURE);
        }
        return result;
    }

    @GetMapping(value={"/beginAutoCheck"})
    public JsonResult<Integer> beginAutoCheck() {
        JsonResult<Integer> result = new JsonResult<Integer>();
        Integer resultValue = this.environmentCheckService.beginAutoCheck();
        result.setSuccess(resultValue);
        return result;
    }

    @GetMapping(value={"/endAutoCheck"})
    public JsonResult<Integer> endAutoCheck() {
        JsonResult<Integer> result = new JsonResult<Integer>();
        Integer resultValue = this.environmentCheckService.endAutoCheck();
        result.setSuccess(resultValue);
        return result;
    }

    @GetMapping(value={"/envEndExam"})
    public JsonResult<Boolean> envEndExam(Integer batchNum) {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        Boolean re = this.environmentCheckService.envEndExam(batchNum);
        if (re.booleanValue()) {
            result.setSuccess();
            return result;
        }
        result.setFail(JsonResponseStatus.FAILURE);
        return result;
    }

    @GetMapping(value={"/getEnvPhase"})
    public JsonResult<ExamBatch> getEnvPhase() {
        JsonResult<ExamBatch> result = new JsonResult<ExamBatch>();
        ExamBatch examBatch = this.environmentCheckService.getEnvPhase();
        result.setSuccess(examBatch);
        return result;
    }

    @GetMapping(value={"/clearExamInfo"})
    public JsonResult<Boolean> clearExamInfo() {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        boolean clearFlag = this.environmentCheckService.clearExamInfo();
        if (clearFlag) {
            result.setSuccess();
        } else {
            result.setFail(JsonResponseStatus.FAILURE);
        }
        return result;
    }

    @GetMapping(value={"/unZipDefaultTask"})
    public JsonResult<Boolean> unZipDefaultTask() {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        boolean unZipFlag = this.environmentCheckService.unZipDefaultTask();
        if (unZipFlag) {
            result.setSuccess();
        } else {
            result.setFail(JsonResponseStatus.FAILURE);
        }
        return result;
    }

    @PostMapping(value={"/addCheckData"})
    public JsonResult addCheckDataNL(@RequestBody CheckReport checkReport) {
        JsonResult result = new JsonResult();
        if (StringUtils.isEmpty(checkReport.getEcpKey())) {
            throw new BusinessError("\u672a\u83b7\u53d6\u5230Mac\u5730\u5740");
        }
        if (Objects.isNull(checkReport.getType())) {
            throw new BusinessError("\u672a\u83b7\u53d6\u5230\u673a\u5668\u7c7b\u578b");
        }
        if (checkReport.getType() != 0 && checkReport.getType() != 1) {
            throw new BusinessError("\u673a\u5668\u7c7b\u578b\u8bbe\u7f6e\u9519\u8bef");
        }
        this.environmentCheckService.addCheckData(checkReport);
        result.setSuccess();
        return result;
    }

    @PostMapping(value={"/addDogNum"})
    public void addDogNum(@RequestParam(value="ecpKey") String ecpKey) {
        if (StringUtils.isEmpty(ecpKey)) {
            throw new BusinessError("MAC\u5730\u5740\u4e0d\u80fd\u4e3a\u7a7a");
        }
        this.environmentCheckService.addDogNum(ecpKey);
    }

    @PostMapping(value={"/checkReport"})
    public JsonResult<EnviornmentCheckReportVo> checkReport() {
        JsonResult<EnviornmentCheckReportVo> result = new JsonResult<EnviornmentCheckReportVo>();
        result.setSuccess(this.environmentCheckService.checkReport());
        return result;
    }

    @GetMapping(value={"/exportCheckReport"})
    public JsonResult exportCheckReport(HttpServletResponse response, @RequestParam String savePath) {
        JsonResult jsonResult = new JsonResult();
        EnvExportJsonVo checkReport = this.environmentCheckService.exportCheckReport();
        String reportFilePath = savePath + File.separator + "checkReport.json";
        if (FileUtils.writeTxt(reportFilePath, JSON.toJSONString(checkReport), "gbk")) {
            jsonResult.setSuccess();
        } else {
            jsonResult.setFail(JsonResponseStatus.FAILURE);
        }
        return jsonResult;
    }

    @PostMapping(value={"/clearReport"})
    public JsonResult<Boolean> clearReport() {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        result.setSuccess(this.environmentCheckService.clearReport());
        return result;
    }

    @PostMapping(value={"/getUploadAddress"})
    public JsonResult<String> getUploadAddress() {
        JsonResult<String> result = new JsonResult<String>();
        result.setSuccess(this.environmentCheckService.getUploadAddress());
        return result;
    }

    @PostMapping(value={"/updateUploadAddress"})
    public void updateUploadAddress(@RequestParam(value="address") String address) {
        if (StringUtils.isNotEmpty(address)) {
            this.environmentCheckService.updateUploadAddress(address);
        }
    }

    @GetMapping(value={"/getUTMPlanList"})
    public JsonResult<List<UtmPlanDto>> getUTMPlanList(@RequestParam(value="orgGroup") String orgGroup) {
        JsonResult<List<UtmPlanDto>> result = new JsonResult<List<UtmPlanDto>>();
        result.setSuccess(this.environmentCheckService.getUTMPlanList(orgGroup));
        return result;
    }

    @GetMapping(value={"/getUTMAreaInfo"})
    public JsonResult<List<UtmPlanOrganizationDto>> getUTMAreaInfo(@RequestParam(value="planId") Integer planId, @RequestParam(value="orgGroup") String orgGroup) {
        JsonResult<List<UtmPlanOrganizationDto>> result = new JsonResult<List<UtmPlanOrganizationDto>>();
        result.setSuccess(this.environmentCheckService.getUTMAreaInfo(planId, orgGroup));
        return result;
    }

    @GetMapping(value={"/getUTMRoomInfo"})
    public JsonResult<List<UtmPlanOrganizationExamRoomDto>> getUTMRoomInfo(@RequestParam(value="planId") Integer planId, @RequestParam(value="orgId") Integer orgId) {
        JsonResult<List<UtmPlanOrganizationExamRoomDto>> result = new JsonResult<List<UtmPlanOrganizationExamRoomDto>>();
        result.setSuccess(this.environmentCheckService.getUTMRoomInfo(planId, orgId));
        return result;
    }

    @PostMapping(value={"/uploadEnvRepToUTM"})
    public JsonResult uploadEnvRepToUTM(@RequestBody CheckReportForm checkReportForm) {
        JsonResult result = new JsonResult();
        this.environmentCheckService.uploadEnvRepToUTM(checkReportForm);
        result.setSuccess();
        return result;
    }
}

