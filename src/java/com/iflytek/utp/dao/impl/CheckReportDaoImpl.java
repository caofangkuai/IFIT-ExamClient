/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.impl;

import com.iflytek.utp.commons.util.DbHelper;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.dao.CheckReportDao;
import com.iflytek.utp.dao.pojo.CheckReport;
import com.iflytek.utp.dao.pojo.DBParam;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

@Repository
public class CheckReportDaoImpl
implements CheckReportDao {
    @Value(value="${task.password}")
    protected String taskPassword;

    @Override
    public List<CheckReport> getAllReportInfo() {
        String sql = "select * from CheckReport";
        return DbHelper.dbQuery(sql, this.taskPassword, PackagePathUtil.getTaskPath("1000"), CheckReport.class);
    }

    @Override
    public Integer countReportInfoByKey(String ecpKey, Integer type) {
        String sql = String.format("select count(*) from CheckReport where EcpKey = '%s' and Type=%s", ecpKey, type);
        return DbHelper.dbSelectCount(sql, this.taskPassword, PackagePathUtil.getTaskPath("1000"));
    }

    @Override
    public boolean insert(CheckReport checkReport) {
        String sql = "insert into CheckReport(EcpKey,Type,CheckDogNum,SeatCode,CheckData,CreateTime) values (?,?,?,?,?,?)";
        DBParam dbParam = new DBParam();
        dbParam.addParam(checkReport.getEcpKey());
        dbParam.addParam(checkReport.getType());
        dbParam.addParam(checkReport.getCheckDogNum());
        dbParam.addParam(checkReport.getSeatCode());
        dbParam.addParam(checkReport.getCheckData());
        dbParam.addParam(checkReport.getCreateTime());
        return DbHelper.dbConnectionUpdate(sql, this.taskPassword, PackagePathUtil.getTaskPath("1000"), dbParam) > 0;
    }

    @Override
    public boolean update(CheckReport checkReport) {
        String sql = "update CheckReport set Type = ?, CheckDogNum = ? ,SeatCode = ?, CheckData = ? where EcpKey = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(checkReport.getType());
        dbParam.addParam(checkReport.getCheckDogNum());
        dbParam.addParam(checkReport.getSeatCode());
        dbParam.addParam(checkReport.getCheckData());
        dbParam.addParam(checkReport.getEcpKey());
        return DbHelper.dbConnectionUpdate(sql, this.taskPassword, PackagePathUtil.getTaskPath("1000"), dbParam) > 0;
    }

    @Override
    public Integer addDogNum(String ecpKey) {
        String sql = "update CheckReport set CheckDogNum = ifnull(CheckDogNum,0) + 1 where EcpKey = ? and Type = 0";
        DBParam dbParam = new DBParam();
        dbParam.addParam(ecpKey);
        return DbHelper.dbConnectionUpdate(sql, this.taskPassword, PackagePathUtil.getTaskPath("1000"), dbParam);
    }

    @Override
    public Integer deleteAllInfo() {
        String sql = "delete from CheckReport";
        return DbHelper.dbConnectionUpdate(sql, this.taskPassword, PackagePathUtil.getTaskPath("1000"), null);
    }
}

