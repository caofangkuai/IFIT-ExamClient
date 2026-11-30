/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service.impl;

import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.dao.ExamBatchDao;
import com.iflytek.utp.dao.ExamineeDao;
import com.iflytek.utp.dao.TaskDao;
import com.iflytek.utp.dao.pojo.ExamBatch;
import com.iflytek.utp.dao.pojo.ExamInfoTask;
import com.iflytek.utp.dao.pojo.ExamineeCount;
import com.iflytek.utp.dao.pojo.ExamineeInfo;
import com.iflytek.utp.service.ExamBatchService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ExamBatchServiceImpl
implements ExamBatchService {
    @Autowired
    private ExamBatchDao examBatchDao;
    @Autowired
    private ExamineeDao examineeDao;
    @Autowired
    private TaskDao taskDao;

    @Override
    public List<ExamBatch> getAllBatchList(String taskId) {
        List<ExamineeInfo> examineeInfos = this.examineeDao.getAllExamineesNoState(taskId);
        List<ExamBatch> allBatchList = this.examBatchDao.getAllBatchList(taskId);
        for (ExamBatch examBatch : allBatchList) {
            List examineeByBatchNum = examineeInfos.stream().filter(o -> o.getBatchNum().equals(examBatch.getBatchNum())).collect(Collectors.toList());
            examBatch.setCountExamineeByBatchNum(examineeByBatchNum.size());
        }
        return allBatchList;
    }

    @Override
    public ExamBatch currentBatchAndCount(String taskId) {
        ExamBatch examBatch = this.examBatchDao.currentBatch(taskId);
        if (Objects.isNull(examBatch)) {
            return null;
        }
        examBatch.setCountExamineeByBatchNum(this.examineeDao.countExamineeByBatchNum(taskId, examBatch.getBatchNum()));
        return examBatch;
    }

    @Override
    public ExamBatch currentBatch(String taskId) {
        ExamBatch examBatch = this.examBatchDao.currentBatch(taskId);
        return examBatch;
    }

    @Override
    public ExamineeCount examineeInfoCount(String taskId) {
        ExamineeCount examineeCount = new ExamineeCount();
        List<ExamineeInfo> examineeInfos = this.examineeDao.getAllExaminees(taskId);
        List<ExamBatch> examBatchList = this.examBatchDao.getAllBatchList(taskId);
        examineeCount.setAllExamineeCount(examineeInfos.size());
        examineeCount.setOriginOnSiteCount(this.examineeDao.getOriginOnSiteCount(taskId));
        Map<String, Integer> countMap = this.countState(examineeInfos, examBatchList, taskId);
        examineeCount.setRecoverCount(countMap.get("recoverCount"));
        examineeCount.setSucCount(countMap.get("successCount"));
        examineeCount.setFailCount(countMap.get("failCount"));
        examineeCount.setMissExamCount(countMap.get("absentCount"));
        examineeCount.setUnExamCount(countMap.get("unExamCount"));
        examineeCount.setAllExamBatchesCount(this.examineeDao.getAllExamBatchesCount(taskId));
        examineeCount.setExamedBatches(this.examBatchDao.getExamedBatch(taskId, true));
        examineeCount.setUnExamBatches(this.examBatchDao.getExamedBatch(taskId, false));
        return examineeCount;
    }

    @Override
    public ExamBatch getBatchByNum(String taskId, Integer batchNum) {
        ExamBatch batchByBatchNum = this.examBatchDao.getBatchByBatchNum(taskId, batchNum);
        if (Objects.nonNull(batchByBatchNum)) {
            batchByBatchNum.setCountExamineeByBatchNum(this.examineeDao.countExamineeByBatchNum(taskId, batchNum));
        }
        return batchByBatchNum;
    }

    @Override
    public List<ExamBatch> getUnExaminedBatch(String taskId) {
        return this.examBatchDao.getUnExaminedBatch(taskId);
    }

    @Override
    public Integer updateExamBatchPaperCode(String paperCode, String taskId, Integer batchNum) {
        return this.examBatchDao.updateExamBatchPaperCode(paperCode, taskId, batchNum);
    }

    private Map<String, Integer> countState(List<ExamineeInfo> examineeInfos, List<ExamBatch> examBatchList, String taskId) {
        ExamInfoTask taskInfo = this.taskDao.getTaskInfoById(taskId);
        HashMap<String, Integer> countMap = new HashMap<String, Integer>();
        int recoverCount = 0;
        int successCount = 0;
        int failCount = 0;
        int absentCount = 0;
        int unExamCount = 0;
        Map batchMaps = examBatchList.stream().collect(Collectors.toMap(ExamBatch::getBatchNum, Function.identity()));
        for (ExamineeInfo examineeInfo : examineeInfos) {
            ExamBatch examBatch = (ExamBatch)batchMaps.get(examineeInfo.getBatchNum());
            Integer examBatchState = examBatch.getBatchState();
            Integer resultFlag = examineeInfo.getResultFlag();
            Integer examState = examineeInfo.getExamState();
            Integer enabled = examineeInfo.getEnabled();
            if (resultFlag.equals(Constants.ExamResultFlag.SUCCEED_EXAM) && enabled == 1) {
                ++successCount;
            }
            if (enabled == 1 && examState.equals(Constants.ExamState.EXAM_FAIL) && !resultFlag.equals(Constants.ExamResultFlag.RECOVER_EXAM) || enabled == 1 && examState.equals(Constants.ExamState.AUDIO_ABNORMAL) && !resultFlag.equals(Constants.ExamResultFlag.SUCCEED_EXAM)) {
                ++failCount;
            }
            if (examBatchState.equals(Constants.BatchState.EXAMED) && enabled == 1 && examState.equals(Constants.ExamState.DEFAULT) && (resultFlag.equals(Constants.ExamResultFlag.ABANDON_EXAM) || resultFlag.equals(Constants.ExamResultFlag.DEFAULT))) {
                ++absentCount;
            }
            if (enabled == 1 && resultFlag.equals(Constants.ExamResultFlag.RECOVER_EXAM)) {
                ++recoverCount;
            }
            if ((enabled != 1 || examBatchState.equals(Constants.BatchState.EXAMED) || !examState.equals(Constants.ExamState.DEFAULT) || !resultFlag.equals(Constants.ExamResultFlag.DEFAULT)) && (enabled != 1 || examBatchState.equals(Constants.BatchState.EXAMED) || !examState.equals(Constants.ExamState.DEFAULT) || !resultFlag.equals(Constants.ExamResultFlag.ABANDON_EXAM))) continue;
            ++unExamCount;
        }
        if (Constants.TaskStatus.EXAMED.equals(taskInfo.getStatus()) || Constants.TaskStatus.EXAM_RECOVERED.equals(taskInfo.getStatus())) {
            absentCount += unExamCount;
            unExamCount = 0;
        }
        countMap.put("successCount", successCount);
        countMap.put("failCount", failCount);
        countMap.put("absentCount", absentCount);
        countMap.put("recoverCount", recoverCount);
        countMap.put("unExamCount", unExamCount);
        return countMap;
    }
}

