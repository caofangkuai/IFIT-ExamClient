/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Maps;
import com.iflytek.utp.commons.common.JsonResponseStatus;
import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.commons.config.MkConfig;
import com.iflytek.utp.commons.util.JsonUtil;
import com.iflytek.utp.dao.pojo.MkClassInfo;
import com.iflytek.utp.dao.pojo.MkGradeInfo;
import com.iflytek.utp.service.MkClassService;
import com.iflytek.utp.service.impl.LoginServiceImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class MkClassServiceImpl
implements MkClassService {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoginServiceImpl.class);

    @Override
    public JsonResult<List<MkClassInfo>> getServiceClassList(String userId) {
        JsonResult<List<MkClassInfo>> jsonClassListResult = new JsonResult<List<MkClassInfo>>();
        try {
            HashMap param = Maps.newHashMap();
            JsonResult<String> classListResult = MkConfig.ApiRequestUtil.PostForm("/jk/user/user/list/teacherClass", MkConfig.Token, JsonUtil.toJsonString(param), 1);
            Integer classResultCode = classListResult.getCode();
            if (!classResultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkClassServiceImpl:getServiceClassList error,code={}.message={}", (Object)classResultCode, (Object)classListResult.getMessage());
                JSONObject resultObj = JSONObject.parseObject(classListResult.getMessage());
                if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    jsonClassListResult.setFailBusinessError("获取班级异常，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
                } else {
                    jsonClassListResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
            } else {
                ArrayList<MkClassInfo> mkClassInfos = new ArrayList<MkClassInfo>();
                JSONArray classList = JSONArray.parseArray(classListResult.getData());
                for (int i = 0; i < classList.size(); ++i) {
                    MkClassInfo mkClassInfo = JSONObject.parseObject(classList.getString(i), MkClassInfo.class);
                    if (MkConfig.periodType.equals("1")) {
                        if (!mkClassInfo.PhaseCode.equals("03")) continue;
                        mkClassInfos.add(mkClassInfo);
                        continue;
                    }
                    if (mkClassInfo.PhaseCode.equals("03")) continue;
                    mkClassInfos.add(mkClassInfo);
                }
                JsonResult<List<MkGradeInfo>> gradeListResult = this.getServiceGradeList();
                if (gradeListResult.getCode().equals(JsonResponseStatus.SUCCESS.getCode())) {
                    List<MkGradeInfo> listGrade = gradeListResult.getData();
                    HashMap<String, String> gradeMap = new HashMap<String, String>();
                    for (MkGradeInfo mkGradeInfo : listGrade) {
                        gradeMap.put(mkGradeInfo.gradeCode, mkGradeInfo.gradeName);
                    }
                    MkConfig.GradeMap = gradeMap;
                    List<MkClassInfo> newMkClassInfo = this.dealClassFullName(mkClassInfos, listGrade);
                    jsonClassListResult.setSuccess(newMkClassInfo);
                } else {
                    jsonClassListResult.setFail(gradeListResult.getCode(), gradeListResult.getMessage());
                }
            }
        }
        catch (Exception e) {
            LOGGER.error("MkClassServiceImpl:getServiceClassList Error, massage={}", (Object)e.getMessage(), (Object)e);
            jsonClassListResult.setFail(-1, "获取班级异常，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
        }
        return jsonClassListResult;
    }

    private List<MkClassInfo> dealClassFullName(List<MkClassInfo> classInfos, List<MkGradeInfo> gradeInfos) {
        for (MkClassInfo classInfo : classInfos) {
            for (MkGradeInfo gradeInfo : gradeInfos) {
                if (!classInfo.GradeCode.equals(gradeInfo.gradeCode)) continue;
                classInfo.className = String.format("%s%s", gradeInfo.gradeName, classInfo.className);
            }
        }
        return classInfos;
    }

    private JsonResult<List<MkGradeInfo>> getServiceGradeList() {
        JsonResult<List<MkGradeInfo>> jsonGradelistResult = new JsonResult<List<MkGradeInfo>>();
        try {
            HashMap param = Maps.newHashMap();
            JsonResult<String> gradeListResult = MkConfig.ApiRequestUtil.PostForm("/jk/user/user/getSchool", MkConfig.Token, JsonUtil.toJsonString(param), 1);
            Integer gradeResultCode = gradeListResult.getCode();
            if (!gradeResultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkClassServiceImpl:getServiceGradeList error,code={}.message={}", (Object)gradeListResult.getCode(), (Object)gradeListResult.getMessage());
                JSONObject resultObj = JSONObject.parseObject(gradeListResult.getMessage());
                if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    jsonGradelistResult.setFailBusinessError("获取年级异常，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
                } else {
                    jsonGradelistResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
            } else {
                ArrayList<MkGradeInfo> mkGradeInfos = new ArrayList<MkGradeInfo>();
                JSONObject gradeObj = JSONObject.parseObject(gradeListResult.getData());
                JSONArray gradePhaseList = JSONArray.parseArray(gradeObj.getString("phaseList"));
                for (int i = 0; i < gradePhaseList.size(); ++i) {
                    JSONArray gradeList = JSONArray.parseArray(JSONObject.parseObject(gradePhaseList.getString(i)).getString("gradeList"));
                    for (int j = 0; j < gradeList.size(); ++j) {
                        MkGradeInfo mkGradeInfo = JSONObject.parseObject(gradeList.getString(j), MkGradeInfo.class);
                        mkGradeInfos.add(mkGradeInfo);
                    }
                }
                jsonGradelistResult.setSuccess(mkGradeInfos);
            }
        }
        catch (Exception e) {
            LOGGER.error("MkClassServiceImpl:getServiceGradeList Error, massage={}", (Object)e.getMessage(), (Object)e);
            jsonGradelistResult.setFailSystemError("获取年级异常，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
        }
        return jsonGradelistResult;
    }
}

