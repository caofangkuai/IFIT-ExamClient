/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.controller.manager;

import com.iflytek.utp.commons.common.JsonResponseStatus;
import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.dao.pojo.ExamBatch;
import com.iflytek.utp.dao.pojo.ExamineeCount;
import com.iflytek.utp.service.ExamBatchService;
import java.util.List;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/examBatch"})
public class ExamBatchController {
    @Autowired
    private ExamBatchService examBatchService;

    @GetMapping(value={"/getAllBatchList"})
    public JsonResult<List<ExamBatch>> getAllBatchList(String taskId) {
        List<ExamBatch> examBatches = this.examBatchService.getAllBatchList(taskId);
        JsonResult<List<ExamBatch>> result = new JsonResult<List<ExamBatch>>();
        result.setSuccess(examBatches);
        return result;
    }

    @GetMapping(value={"/currentBatch"})
    public JsonResult<ExamBatch> currentBatch(String taskId) {
        ExamBatch examBatches = this.examBatchService.currentBatch(taskId);
        JsonResult<ExamBatch> result = new JsonResult<ExamBatch>();
        result.setSuccess(examBatches);
        return result;
    }

    @GetMapping(value={"/getBatchByNum"})
    public JsonResult<ExamBatch> getBatchByNum(String taskId, Integer batchNum) {
        JsonResult<ExamBatch> result = new JsonResult<ExamBatch>();
        ExamBatch examBatch = this.examBatchService.getBatchByNum(taskId, batchNum);
        if (Objects.isNull(examBatch)) {
            result.setFail(JsonResponseStatus.NoResult);
            return result;
        }
        result.setSuccess(examBatch);
        return result;
    }

    @GetMapping(value={"/examineeInfoCount"})
    public JsonResult<ExamineeCount> examineeInfoCount(String taskId) {
        ExamineeCount examineeCount = this.examBatchService.examineeInfoCount(taskId);
        JsonResult<ExamineeCount> result = new JsonResult<ExamineeCount>();
        result.setSuccess(examineeCount);
        return result;
    }
}

