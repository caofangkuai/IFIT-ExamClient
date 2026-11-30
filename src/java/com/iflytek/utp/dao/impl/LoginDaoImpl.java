/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.impl;

import com.alibaba.fastjson.JSONObject;
import com.iflytek.utp.commons.util.DbHelper;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.dao.LoginDao;
import com.iflytek.utp.dao.pojo.DBParam;
import com.iflytek.utp.dao.pojo.LoginParams;
import com.iflytek.utp.dao.pojo.ManagerCenters;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.commons.compress.utils.Lists;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

@Repository
public class LoginDaoImpl
implements LoginDao {
    @Value(value="${examInfo.password}")
    private String password;

    @Override
    public List<ManagerCenters> offlineLogin(LoginParams loginParams) {
        String path = PackagePathUtil.getExamInfoPath();
        String sql = "select * from ManagerCenters";
        List<Map<String, Object>> list = DbHelper.dbConnectionSelect(sql, this.password, path);
        ArrayList<ManagerCenters> managerCentersList = Lists.newArrayList();
        for (Map<String, Object> m : list) {
            ManagerCenters managerCenters = JSONObject.parseObject(JSONObject.toJSONString(m), ManagerCenters.class);
            managerCentersList.add(managerCenters);
        }
        return managerCentersList;
    }

    @Override
    public List<ManagerCenters> getCenterByType(String path, Integer type) {
        String sqlStr = "select * from ManagerCenters where Type =?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(type);
        List<Map<String, Object>> list = DbHelper.dbConnectionSelect(sqlStr, this.password, path, dbParam);
        ArrayList<ManagerCenters> managerCentersList = Lists.newArrayList();
        for (Map<String, Object> m : list) {
            ManagerCenters managerCenters = JSONObject.parseObject(JSONObject.toJSONString(m), ManagerCenters.class);
            managerCentersList.add(managerCenters);
        }
        return managerCentersList;
    }

    @Override
    public boolean updateSerAddress(String path, String address, String areaCode) {
        String sqlStr = "update ManagerCenters set Address=?, AreaCode=? where Type =0";
        DBParam dbParam = new DBParam();
        dbParam.addParam(address);
        dbParam.addParam(areaCode);
        Integer ret = DbHelper.dbConnectionUpdate(sqlStr, this.password, path, dbParam);
        return ret > 0;
    }

    @Override
    public Integer updateUser(LoginParams loginParams, String venueCode) {
        String sql = "update ManagerCenters set UserName=? , Password =? , VenueCode =? where Type = 0";
        DBParam dbParam = new DBParam();
        dbParam.addParam(loginParams.getUsername());
        dbParam.addParam(loginParams.getPassword());
        dbParam.addParam(venueCode);
        return DbHelper.dbConnectionUpdate(sql, this.password, PackagePathUtil.getExamInfoPath(), dbParam);
    }

    @Override
    public Integer updateMkVenueCode(String venueCode) {
        String sql = "update ManagerCenters set VenueCode =? where Type = 2";
        DBParam dbParam = new DBParam();
        dbParam.addParam(venueCode);
        return DbHelper.dbConnectionUpdate(sql, this.password, PackagePathUtil.getExamInfoPath(), dbParam);
    }
}

