/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.impl;

import com.google.common.collect.Maps;
import com.iflytek.utp.commons.util.DbHelper;
import com.iflytek.utp.dao.ConfigDao;
import com.iflytek.utp.dao.pojo.DBParam;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.collections4.MapUtils;
import org.springframework.stereotype.Repository;

@Repository
public class ConfigDaoImpl
implements ConfigDao {
    @Override
    public String getConfigByKey(String password, String path, String key) {
        String sql = "select * from Configuration where key = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(key);
        List<Map<String, Object>> list = DbHelper.dbConnectionSelect(sql, password, path, dbParam);
        Map<Object, Object> map = new HashMap();
        if (CollectionUtils.isNotEmpty(list)) {
            map = list.get(0);
            return (String)map.get("Value");
        }
        return null;
    }

    @Override
    public boolean checkKey(String password, String path, String key) {
        String sql = "select count(1) as count from Configuration where key = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(key);
        Map map = DbHelper.dbQueryOne(sql, password, path, dbParam, Map.class);
        Integer count = MapUtils.getInteger(map, "count");
        return count > 0;
    }

    @Override
    public Map<String, Object> getAllConfig(String password, String path) {
        String sql = "select * from Configuration";
        List<Map<String, Object>> list = DbHelper.dbConnectionSelect(sql, password, path);
        HashMap<String, Object> configs = Maps.newHashMap();
        list.stream().forEach(t -> configs.put((String)t.get("Key"), t.get("Value")));
        return configs;
    }

    @Override
    public boolean setConfiguration(Map<String, String> configMap, String path, String password) {
        boolean result = false;
        for (Map.Entry<String, String> entry : configMap.entrySet()) {
            if (this.checkKey(password, path, entry.getKey())) {
                result = this.updateConfig(entry.getKey(), entry.getValue(), path, password);
                continue;
            }
            result = this.insertConfig(entry.getKey(), entry.getValue(), path, password);
        }
        return result;
    }

    private boolean insertConfig(String key, String value, String path, String password) {
        String sql = "insert into Configuration(Key,Value) values(?,?)";
        DBParam dbParam = new DBParam();
        dbParam.addParam(key);
        dbParam.addParam(value);
        Integer result = DbHelper.dbConnectionUpdate(sql, password, path, dbParam);
        return result > 0;
    }

    private boolean updateConfig(String key, String value, String path, String password) {
        String sql = "update Configuration set `value`= ? where `key` = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(value);
        dbParam.addParam(key);
        Integer result = DbHelper.dbConnectionUpdate(sql, password, path, dbParam);
        return result > 0;
    }
}

