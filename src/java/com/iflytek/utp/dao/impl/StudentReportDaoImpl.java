/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.impl;

import com.alibaba.fastjson.JSONObject;
import com.iflytek.utp.commons.annotation.TaskTransaction;
import com.iflytek.utp.commons.util.DbHelper;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.dao.StudentReportDao;
import com.iflytek.utp.dao.pojo.DBParam;
import com.iflytek.utp.dao.pojo.StudentReportInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.compress.utils.Lists;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

@Repository
public class StudentReportDaoImpl
implements StudentReportDao {
    @Value(value="${task.password:9290c9fe-3059-4651-a831-ae031801d523}")
    private String password;

    @Override
    @TaskTransaction(value="taskId")
    public boolean insertStudentReport(List<StudentReportInfo> studentReportInfos, String taskId) {
        String sql = "insert into StudentReportInfo (EcpKey,SeatCode,JumpUrl,CreateTime) values (?,?,?,?)";
        ArrayList<DBParam> dbParams = Lists.newArrayList();
        for (StudentReportInfo studentReportInfo : studentReportInfos) {
            DBParam dbParam = new DBParam();
            dbParam.addParam(studentReportInfo.getEcpKey());
            dbParam.addParam(studentReportInfo.getSeatCode());
            dbParam.addParam(studentReportInfo.getJumpUrl());
            dbParam.addParam(studentReportInfo.getCreateTime());
            dbParams.add(dbParam);
        }
        return DbHelper.batchInsertV2(sql, this.password, PackagePathUtil.getReportPath(taskId), dbParams);
    }

    @Override
    public StudentReportInfo getJumpUrlByEcpKey(String ecpKey, String taskId) {
        String sql = "select * from StudentReportInfo where EcpKey = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(ecpKey);
        List<Map<String, Object>> tasks = DbHelper.dbConnectionSelect(sql, this.password, PackagePathUtil.getReportPath(taskId), dbParam);
        ArrayList<StudentReportInfo> studentReportInfos = Lists.newArrayList();
        for (Map<String, Object> m : tasks) {
            StudentReportInfo studentReportInfo = JSONObject.parseObject(JSONObject.toJSONString(m), StudentReportInfo.class);
            studentReportInfos.add(studentReportInfo);
        }
        if (CollectionUtils.isEmpty(studentReportInfos)) {
            return null;
        }
        return (StudentReportInfo)studentReportInfos.get(0);
    }

    @Override
    public void deleteStudentReport(String taskId) {
        String sql = "delete from StudentReportInfo";
        DbHelper.dbConnectionUpdate(sql, this.password, PackagePathUtil.getReportPath(taskId), null);
    }

    @Override
    public boolean singleInsertStudentReport(StudentReportInfo studentReportInfo, String taskId) {
        String sql = "insert into StudentReportInfo (EcpKey,SeatCode,JumpUrl,CreateTime) values (?,?,?,?)";
        ArrayList<DBParam> dbParams = Lists.newArrayList();
        DBParam dbParam = new DBParam();
        dbParam.addParam(studentReportInfo.getEcpKey());
        dbParam.addParam(studentReportInfo.getSeatCode());
        dbParam.addParam(studentReportInfo.getJumpUrl());
        dbParam.addParam(studentReportInfo.getCreateTime());
        dbParams.add(dbParam);
        return DbHelper.dbConnectionUpdate(sql, this.password, PackagePathUtil.getReportPath(taskId), dbParam) > 0;
    }
}

