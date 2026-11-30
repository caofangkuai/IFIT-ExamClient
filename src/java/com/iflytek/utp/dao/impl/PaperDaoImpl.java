/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.impl;

import com.alibaba.fastjson.JSONObject;
import com.iflytek.utp.commons.annotation.ResourceTransaction;
import com.iflytek.utp.commons.util.DbHelper;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.dao.PaperDao;
import com.iflytek.utp.dao.pojo.DBParam;
import com.iflytek.utp.dao.pojo.PaperGroup;
import com.iflytek.utp.dao.pojo.PaperList;
import com.iflytek.utp.dao.pojo.ResourceInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.compress.utils.Lists;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.stereotype.Repository;

@Repository
@CacheConfig(cacheNames={"resource"})
public class PaperDaoImpl
implements PaperDao {
    private static final Logger LOGGER = LoggerFactory.getLogger(PaperDaoImpl.class);
    @Value(value="${resource.password}")
    private String password;

    @Override
    public List<PaperGroup> getPaperGroup(String taskId) {
        String path = PackagePathUtil.getResourcePath(taskId);
        String sql = "select * from PaperGroup";
        LOGGER.info("\u83b7\u53d6\u8bd5\u5377\u7ec4\u8bf7\u6c42\u6570\u636e\u5e93\u8def\u5f84\u548csql\u5206\u522b\u4e3a\uff1a{},{}", (Object)path, (Object)sql);
        List<Map<String, Object>> list = DbHelper.dbConnectionSelect(sql, this.password, path);
        ArrayList<PaperGroup> paperGroups = Lists.newArrayList();
        for (Map<String, Object> m : list) {
            PaperGroup paperGroup = JSONObject.parseObject(JSONObject.toJSONString(m), PaperGroup.class);
            paperGroups.add(paperGroup);
        }
        return paperGroups;
    }

    @Override
    public List<PaperList> getPapers(String taskId, String code) {
        String path = PackagePathUtil.getResourcePath(taskId);
        String sql = "select * from PaperList where PaperGroupCode = ? order by Code asc";
        DBParam dbParam = new DBParam();
        dbParam.addParam(code);
        LOGGER.info("\u83b7\u53d6\u8bd5\u5377\u8bf7\u6c42\u6570\u636e\u5e93\u8def\u5f84\u548csql\u5206\u522b\u4e3a\uff1a{},{}", (Object)path, (Object)sql);
        List<Map<String, Object>> list = DbHelper.dbConnectionSelect(sql, this.password, path, dbParam);
        ArrayList<PaperList> paperLists = Lists.newArrayList();
        for (Map<String, Object> m : list) {
            PaperList paperList = JSONObject.parseObject(JSONObject.toJSONString(m), PaperList.class);
            paperLists.add(paperList);
        }
        return paperLists;
    }

    @Override
    public PaperList getPaperListByCode(String taskId, String code) {
        String path = PackagePathUtil.getResourcePath(taskId);
        String sql = "select * from PaperList where Code = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(code);
        PaperList paperList = DbHelper.dbQueryOne(sql, this.password, path, dbParam, PaperList.class);
        return paperList;
    }

    @Override
    public List<PaperList> getAllPapers(String taskId) {
        String sql = "select * from PaperList";
        return DbHelper.dbQuery(sql, this.password, PackagePathUtil.getResourcePath(taskId), null, PaperList.class);
    }

    @Override
    public ResourceInfo getResourceInfo(String taskId, String resId) {
        String sql = "select ResIndex.*, Resource.Data from ResIndex left join Resource on ResIndex.ResourceId=Resource.ID where ResourceId = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(resId);
        List<Map<String, Object>> mapList = DbHelper.dbConnectionSelect(sql, this.password, PackagePathUtil.getResourcePath(taskId), dbParam);
        ResourceInfo resourceInfo = null;
        if (mapList != null && mapList.size() > 0) {
            Map<String, Object> map = mapList.get(0);
            resourceInfo = new ResourceInfo();
            resourceInfo.setResourceId(Objects.isNull(map.get("ResourceId")) ? "" : map.get("ResourceId").toString());
            resourceInfo.setResourceName(Objects.isNull(map.get("ResourceName")) ? "" : map.get("ResourceName").toString());
            resourceInfo.setAnswer(Objects.isNull(map.get("Answer")) ? "" : map.get("Answer").toString());
            resourceInfo.setData(Objects.isNull(map.get("Data")) ? new byte[]{} : (byte[])map.get("Data"));
            resourceInfo.setDuration(Objects.isNull(map.get("Duration")) ? 0 : (Integer)map.get("Duration"));
            resourceInfo.setPassword(Objects.isNull(map.get("Password")) ? "" : map.get("Password").toString());
        }
        return resourceInfo;
    }

    @Override
    public PaperGroup getPaperGroupByCode(String taskId, String paperGroupCode) {
        String sql = "select * from PaperGroup where Code = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(paperGroupCode);
        String sql2 = "select * from PaperList where PaperGroupCode = ?";
        PaperGroup paperGroup = DbHelper.dbQueryOne(sql, this.password, PackagePathUtil.getResourcePath(taskId), dbParam, PaperGroup.class);
        if (Objects.isNull(paperGroup)) {
            return null;
        }
        List<PaperList> paperLists = DbHelper.dbQuery(sql2, this.password, PackagePathUtil.getResourcePath(taskId), dbParam, PaperList.class);
        paperGroup.setPapers(paperLists);
        return paperGroup;
    }

    @Override
    public PaperGroup getPaperGroupByPassword(String taskId, String psw) {
        String sql = "select * from PaperGroup where Password = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(psw);
        PaperGroup paperGroup = DbHelper.dbQueryOne(sql, this.password, PackagePathUtil.getResourcePath(taskId), dbParam, PaperGroup.class);
        if (Objects.isNull(paperGroup)) {
            return null;
        }
        DBParam pParam = new DBParam();
        pParam.addParam(paperGroup.getCode());
        String sql2 = "select * from PaperList where PaperGroupCode = ?";
        List<PaperList> paperLists = DbHelper.dbQuery(sql2, this.password, PackagePathUtil.getResourcePath(taskId), pParam, PaperList.class);
        paperGroup.setPapers(paperLists);
        return paperGroup;
    }

    @Override
    public boolean insertPaperGroup(PaperGroup paperGroup, String taskId) {
        String path = PackagePathUtil.getResourcePath(taskId);
        String insertSql = "insert into PaperGroup(Code,Name,Password,BeginTime,EndTime,ActiveBeginTime,ActiveEndTime,Status,Type,BatchList) values(?,?,?,?,?,?,?,0,0,?)";
        DBParam dbParam = new DBParam();
        dbParam.addParam(paperGroup.getCode());
        dbParam.addParam(paperGroup.getName());
        dbParam.addParam(paperGroup.getPassword());
        dbParam.addParam(paperGroup.getBeginTime());
        dbParam.addParam(paperGroup.getEndTime());
        dbParam.addParam(paperGroup.getActiveBeginTime());
        dbParam.addParam(paperGroup.getActiveEndTime());
        dbParam.addParam(paperGroup.getBatchList());
        Integer result = DbHelper.dbConnectionUpdate(insertSql, this.password, path, dbParam);
        if (result > 0) {
            return true;
        }
        LOGGER.error("\u65b0\u589eExamBath\u5931\u8d25\uff01");
        return false;
    }

    @Override
    @ResourceTransaction(value="taskId")
    public boolean insertPapers(List<PaperList> paperLists, String taskId) {
        String sql = "insert into PaperList (Code,PrimitiveCode,Name,ItemList,PaperGroupCode,Status,Memo,CreateTime) values (?,?,?,?,?,0,0,?)";
        ArrayList<DBParam> dbParams = Lists.newArrayList();
        for (PaperList paperList : paperLists) {
            DBParam dbParam = new DBParam();
            dbParam.addParam(paperList.getCode());
            dbParam.addParam(paperList.getPrimitiveCode());
            dbParam.addParam(paperList.getName());
            dbParam.addParam(paperList.getItemList());
            dbParam.addParam(paperList.getPaperGroupCode());
            dbParam.addParam(paperList.getCreateTime());
            dbParams.add(dbParam);
        }
        return DbHelper.batchInsert(sql, this.password, PackagePathUtil.getResourcePath(taskId), dbParams);
    }

    @Override
    @ResourceTransaction(value="taskId")
    public boolean insertResIndex(List<ResourceInfo> resourceInfos, String taskId) {
        try {
            String sql = "insert into ResIndex (ResourceId,ResourceName,Answer,Duration,Password) values (?,?,?,?,?)";
            String sqlExtend = "insert into Resource (ID,Data) values (?,?)";
            ArrayList<DBParam> dbParams = Lists.newArrayList();
            ArrayList<DBParam> dbParamsExtend = Lists.newArrayList();
            for (ResourceInfo resourceInfo : resourceInfos) {
                DBParam dbParam = new DBParam();
                DBParam dbParamExtend = new DBParam();
                dbParam.addParam(resourceInfo.getResourceId());
                dbParam.addParam(resourceInfo.getResourceName());
                dbParam.addParam(resourceInfo.getAnswer());
                dbParam.addParam(resourceInfo.getDuration());
                dbParam.addParam(resourceInfo.getPassword());
                dbParamExtend.addParam(resourceInfo.getResourceId());
                dbParamExtend.addParam(resourceInfo.getData());
                dbParams.add(dbParam);
                dbParamsExtend.add(dbParamExtend);
            }
            boolean result = DbHelper.batchInsert(sql, this.password, PackagePathUtil.getResourcePath(taskId), dbParams);
            boolean resultExtend = DbHelper.batchInsert(sqlExtend, this.password, PackagePathUtil.getResourcePath(taskId), dbParamsExtend);
            return result && resultExtend;
        }
        catch (Exception e) {
            return false;
        }
    }

    @Override
    public List<PaperList> getPaperListCodeAndName(String taskId, String paperGroupCode) {
        String path = PackagePathUtil.getResourcePath(taskId);
        String sql = "select Code, Name from PaperList where PaperGroupCode = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(paperGroupCode);
        LOGGER.info("\u83b7\u53d6\u8bd5\u5377\u8bf7\u6c42\u6570\u636e\u5e93\u8def\u5f84\u548csql\u5206\u522b\u4e3a\uff1a{},{}", (Object)path, (Object)sql);
        List<Map<String, Object>> list = DbHelper.dbConnectionSelect(sql, this.password, path, dbParam);
        ArrayList<PaperList> paperLists = Lists.newArrayList();
        for (Map<String, Object> m : list) {
            PaperList paperList = JSONObject.parseObject(JSONObject.toJSONString(m), PaperList.class);
            paperLists.add(paperList);
        }
        return paperLists;
    }
}

