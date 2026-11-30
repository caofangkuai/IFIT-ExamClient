/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.controller.manager;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import com.alibaba.fastjson.JSON;
import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.common.JsonResponseStatus;
import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.ExcelUtils;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.dao.dto.ExamineeDto;
import com.iflytek.utp.dao.dto.SelectExamineeDto;
import com.iflytek.utp.dao.dto.VerifyAnswerDto;
import com.iflytek.utp.dao.pojo.Examinee;
import com.iflytek.utp.dao.pojo.ExamineeInfo;
import com.iflytek.utp.dao.vo.ExamineeDetailVo;
import com.iflytek.utp.dao.vo.ExamineeLoginVo;
import com.iflytek.utp.dao.vo.OnSiteExcelTemplateVo;
import com.iflytek.utp.dao.vo.OriginOnSiteListVo;
import com.iflytek.utp.dao.vo.OriginOnSiteVo;
import com.iflytek.utp.service.ExamineeService;
import com.iflytek.utp.service.MonitorService;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(value={"/examinee"})
public class ExamineeController {
    private static final Logger log = LoggerFactory.getLogger(ExamineeController.class);
    @Autowired
    private ExamineeService examineeService;
    @Autowired
    private MonitorService monitorService;

    @PostMapping(value={"/login"})
    public JsonResult<String> login(@RequestBody ExamineeDto examineeDto) throws IllegalAccessException {
        JsonResult<String> result = new JsonResult<String>();
        if (StringUtils.isAnyBlank(examineeDto.getEcpKey(), examineeDto.getTaskId(), examineeDto.getExamineeId()) || examineeDto.getEcpId() == null) {
            result.setFail(JsonResponseStatus.BlankParamsError);
            return result;
        }
        ExamineeLoginVo examineeLoginVo = this.examineeService.login(examineeDto);
        result.setSuccess(JSON.toJSONString(examineeLoginVo));
        return result;
    }

    @PostMapping(value={"/requestLogin"})
    public JsonResult<String> requestLogin(@RequestBody ExamineeDto examineeDto) throws IOException {
        JsonResult<String> result = new JsonResult<String>();
        if (StringUtils.isAnyBlank(examineeDto.getEcpKey(), examineeDto.getExamineeId()) || examineeDto.getEcpId() == null) {
            result.setFail(JsonResponseStatus.BlankParamsError);
            return result;
        }
        ExamineeLoginVo examineeLoginVo = this.examineeService.requestLogin(examineeDto);
        result.setSuccess(JSON.toJSONString(examineeLoginVo));
        return result;
    }

    @GetMapping(value={"/examineePhoto"})
    public void examineePhoto(String taskId, String examineeId, HttpServletRequest request, HttpServletResponse response) throws IOException {
        if (StringUtils.isBlank(taskId)) {
            throw new BusinessError("taskId\u4e0d\u80fd\u4e3a\u7a7a\uff01");
        }
        if (StringUtils.isBlank(examineeId)) {
            throw new BusinessError("\u51c6\u8003\u8bc1\u53f7\u4e0d\u80fd\u4e3a\u7a7a\uff01");
        }
        this.examineeService.examineePhoto(taskId, examineeId, response);
    }

    @GetMapping(value={"/getExamineeList"})
    public JsonResult<List<ExamineeInfo>> getExamineeList(@Valid SelectExamineeDto selectExamineeDto) throws IllegalAccessException {
        JsonResult<List<ExamineeInfo>> result = new JsonResult<List<ExamineeInfo>>();
        if (selectExamineeDto.getBatchNum() == null) {
            selectExamineeDto.setBatchNum(1);
        }
        selectExamineeDto.setEnabled(1);
        List<ExamineeInfo> examineeList = this.examineeService.getExamineeList(selectExamineeDto);
        result.setSuccess(examineeList);
        return result;
    }

    @GetMapping(value={"/selectExamineeList"})
    public JsonResult<List<ExamineeInfo>> selectExamineeList(@Valid SelectExamineeDto selectExamineeDto) throws IllegalAccessException {
        JsonResult<List<ExamineeInfo>> result = new JsonResult<List<ExamineeInfo>>();
        List<ExamineeInfo> examineeList = this.examineeService.selectExamineeList(selectExamineeDto);
        result.setSuccess(examineeList);
        return result;
    }

    @GetMapping(value={"/examineeDetail"})
    public JsonResult<ExamineeDetailVo> examineeDetail(@RequestParam String taskId, @RequestParam String examineeId) {
        ExamineeDetailVo examineeDetailVo = this.examineeService.examineeDetail(taskId, examineeId);
        JsonResult<ExamineeDetailVo> result = new JsonResult<ExamineeDetailVo>();
        result.setSuccess(examineeDetailVo);
        return result;
    }

    @GetMapping(value={"/getRecoverList"})
    public JsonResult<List<Examinee>> getRecoverList(String taskId) {
        JsonResult<List<Examinee>> result = new JsonResult<List<Examinee>>();
        result.setSuccess(this.examineeService.getRecoverList(taskId));
        return result;
    }

    @GetMapping(value={"/originOnSiteList"})
    public JsonResult<OriginOnSiteListVo> originOnSiteList(@RequestParam String taskId) {
        OriginOnSiteListVo originOnSiteListVo = this.examineeService.originOnSiteList(taskId);
        JsonResult<OriginOnSiteListVo> result = new JsonResult<OriginOnSiteListVo>();
        result.setSuccess(originOnSiteListVo);
        return result;
    }

    @PostMapping(value={"/saveOriginOnSite"})
    public JsonResult<Boolean> saveOriginOnSite(@RequestBody OriginOnSiteVo originOnSiteVo) {
        Boolean saveOriginOnSite = this.examineeService.saveOriginOnSite(originOnSiteVo.getTaskId(), originOnSiteVo.getExamineeInfo());
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        if (saveOriginOnSite.booleanValue()) {
            result.setSuccess();
        } else {
            result.setFail(JsonResponseStatus.FAILURE);
        }
        return result;
    }

    @GetMapping(value={"/downloadOnSiteTemplate"})
    public void downloadOnSiteTemplate(HttpServletResponse response) {
        ClassPathResource resource = new ClassPathResource("/Templates/\u6279\u91cf\u73b0\u573a\u62a5\u540d\u6a21\u677f.xlsx");
        InputStream inputStream = null;
        try {
            inputStream = resource.getInputStream();
            Workbook workbook = WorkbookFactory.create(inputStream);
            String fileName = "\u6279\u91cf\u73b0\u573a\u62a5\u540d\u6a21\u677f";
            ExcelUtils.downLoadExcel(fileName, response, workbook);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    @PostMapping(value={"/batchImportOnSite"})
    public JsonResult<Boolean> batchImportOnSite(@RequestParam String taskId, @RequestParam(value="file") MultipartFile file) {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        ImportParams importParams = new ImportParams();
        importParams.setHeadRows(1);
        List<OnSiteExcelTemplateVo> batchOnSiteList = null;
        try {
            batchOnSiteList = ExcelImportUtil.importExcel(file.getInputStream(), OnSiteExcelTemplateVo.class, importParams);
        }
        catch (Exception e) {
            log.error("\u89e3\u6790\u6279\u91cf\u62a5\u540d\u6a21\u677f\u51fa\u9519\uff1a{}", (Object)e.getMessage());
        }
        Boolean flag = this.examineeService.batchImportOnSite(taskId, batchOnSiteList);
        result.setSuccess(flag);
        return result;
    }

    @PostMapping(value={"/uploadAnswer"})
    public JsonResult<Boolean> uploadAnswer(ExamineeDto examineeDto) throws IOException {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        MultipartFile answer = examineeDto.getFile();
        if (Objects.isNull(answer) || org.apache.commons.lang3.StringUtils.isAnyBlank(examineeDto.getTaskId(), examineeDto.getChecksum()) || Objects.isNull(examineeDto.getBatchNum())) {
            jsonResult.setFail(JsonResponseStatus.BlankParamsError);
            return jsonResult;
        }
        if (Constants.UploadFlag.DEFAULT.equals(examineeDto.getUploadFlag())) {
            jsonResult.setSuccess(this.monitorService.uploadAnswer(examineeDto));
        } else if (Constants.UploadFlag.UPLOADED.equals(examineeDto.getUploadFlag())) {
            jsonResult.setSuccess(this.monitorService.uploadResumeAnswer(examineeDto));
        } else if (Constants.UploadFlag.UPLOADPHOTO.equals(examineeDto.getUploadFlag())) {
            jsonResult.setSuccess(this.monitorService.uploadExamPhoto(examineeDto));
        }
        return jsonResult;
    }

    @PostMapping(value={"/uploadResumeAnswer"})
    public JsonResult<Boolean> uploadResumeAnswer(ExamineeDto examineeDto) throws IOException {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        MultipartFile answer = examineeDto.getFile();
        if (Objects.isNull(answer) || org.apache.commons.lang3.StringUtils.isAnyBlank(examineeDto.getTaskId(), examineeDto.getChecksum()) || Objects.isNull(examineeDto.getBatchNum())) {
            jsonResult.setFail(JsonResponseStatus.BlankParamsError);
            return jsonResult;
        }
        jsonResult.setSuccess(this.monitorService.uploadResumeAnswer(examineeDto));
        return jsonResult;
    }

    @PostMapping(value={"/verifyAnswer"})
    public JsonResult<Boolean> verifyAnswer(@RequestBody VerifyAnswerDto verifyAnswerDto) throws IOException {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        jsonResult.setSuccess(this.monitorService.verifyAnswer(verifyAnswerDto));
        return jsonResult;
    }

    @PostMapping(value={"/examineeLogout"})
    public JsonResult<Boolean> examineeLogout(@RequestBody ExamineeDto examineeDto) {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        if (org.apache.commons.lang3.StringUtils.isAnyBlank(examineeDto.getExamineeId(), examineeDto.getTaskId(), examineeDto.getEcpKey(), examineeDto.getEcpRoomCode())) {
            result.setFail(JsonResponseStatus.BlankParamsError);
            return result;
        }
        Boolean flag = this.monitorService.examineeLogout(examineeDto);
        if (flag.booleanValue()) {
            result.setSuccess(flag);
        } else {
            result.setFail(JsonResponseStatus.FAILURE);
        }
        return result;
    }
}

