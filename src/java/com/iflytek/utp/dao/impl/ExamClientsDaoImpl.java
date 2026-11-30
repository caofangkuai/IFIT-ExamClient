/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.impl;

import com.iflytek.utp.commons.util.DbHelper;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.dao.ExamClientsDao;
import com.iflytek.utp.dao.pojo.Client;
import com.iflytek.utp.dao.pojo.DBParam;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.commons.collections4.MapUtils;
import org.apache.commons.compress.utils.Lists;
import org.apache.commons.lang3.StringUtils;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.stereotype.Repository;

@Repository
@CacheConfig(cacheNames={"examClients"})
public class ExamClientsDaoImpl
implements ExamClientsDao {
    private static final Logger LOGGER = LoggerFactory.getLogger(ExamClientsDaoImpl.class);
    @Value(value="${client.password:9ac17a362cfa4f8e90586f43b68b3713}")
    private String localPw;
    @Autowired
    private RedissonClient redissonClient;

    @Override
    public Client getClientByMac(String mac) {
        String sql = "select * from Client where EcpKey = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(mac);
        return DbHelper.dbQueryOne(sql, this.localPw, PackagePathUtil.getClientsPath(), dbParam, Client.class);
    }

    @Override
    public Integer getMaxEcpId() {
        String sql = "select max(EcpId) as maxEcpId from Client";
        Map map = DbHelper.dbQueryOne(sql, this.localPw, PackagePathUtil.getClientsPath(), null, Map.class);
        return MapUtils.isNotEmpty(map) ? MapUtils.getInteger(map, "maxEcpId") : 0;
    }

    @Override
    public Boolean deleteExcessiveClient(int maxEcpId) {
        String sql = "delete from client where EcpId > ?";
        ArrayList<DBParam> params = Lists.newArrayList();
        DBParam dbParam = new DBParam();
        dbParam.addParam(maxEcpId);
        params.add(dbParam);
        return DbHelper.batchInsert(sql, this.localPw, PackagePathUtil.getClientsPath(), params);
    }

    @Override
    public Integer registClient(Client client) {
        String sql = "insert into Client (EcpKey,EcpId,EcpIp,Memo,EcpHostName,EcpVersion,EcpRoomCode,Enabled) values (?,?,?,?,?,?,?,1)";
        DBParam dbParam = new DBParam();
        dbParam.addParam(client.getEcpKey());
        dbParam.addParam(client.getEcpId());
        dbParam.addParam(client.getEcpIp());
        dbParam.addParam(client.getMemo());
        dbParam.addParam(client.getEcpHostName());
        dbParam.add(client.getEcpVersion());
        dbParam.add(client.getEcpRoomCode() == null ? "1" : client.getEcpRoomCode());
        return DbHelper.dbConnectionUpdate(sql, this.localPw, PackagePathUtil.getClientsPath(), dbParam);
    }

    @Override
    public Boolean updateClients(List<Client> clients) {
        String sql = "update Client set EcpId = ? where EcpKey = ?";
        ArrayList<DBParam> params = Lists.newArrayList();
        for (Client client : clients) {
            if (!StringUtils.isNotBlank(client.getEcpKey())) continue;
            DBParam dbParam = new DBParam();
            dbParam.addParam(client.getEcpId());
            dbParam.addParam(client.getEcpKey());
            params.add(dbParam);
        }
        return DbHelper.batchInsert(sql, this.localPw, PackagePathUtil.getClientsPath(), params);
    }

    @Override
    public List<Client> getAllClients() {
        String sql = "select * from Client order by EcpId asc";
        return DbHelper.dbQuery(sql, this.localPw, PackagePathUtil.getClientsPath(), null, Client.class);
    }

    @Override
    public Boolean deleteClients(List<Client> clients) {
        String sql = "delete from client where EcpKey = ?";
        ArrayList<DBParam> params = Lists.newArrayList();
        for (Client client : clients) {
            if (!StringUtils.isNotBlank(client.getEcpKey())) continue;
            DBParam dbParam = new DBParam();
            dbParam.addParam(client.getEcpKey());
            params.add(dbParam);
        }
        return DbHelper.batchInsert(sql, this.localPw, PackagePathUtil.getClientsPath(), params);
    }

    @Override
    public Boolean clearClients(List<Client> clients) {
        String sql = "update Client set EcpId = null where EcpKey = ?";
        ArrayList<DBParam> params = Lists.newArrayList();
        for (Client client : clients) {
            if (!StringUtils.isNotBlank(client.getEcpKey())) continue;
            DBParam dbParam = new DBParam();
            dbParam.addParam(client.getEcpKey());
            params.add(dbParam);
        }
        return DbHelper.batchInsert(sql, this.localPw, PackagePathUtil.getClientsPath(), params);
    }

    @Override
    public List<Client> getAllUsefulClients() {
        String sql = "select * from Client where EcpId not null and EcpId<>'' and Enabled = 1";
        return DbHelper.dbQuery(sql, this.localPw, PackagePathUtil.getClientsPath(), null, Client.class);
    }

    @Override
    public Client getClientByEcpId(String ecpId) {
        String sql = "select * from Client where EcpId = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(ecpId);
        return DbHelper.dbQueryOne(sql, this.localPw, PackagePathUtil.getClientsPath(), dbParam, Client.class);
    }

    @Override
    public Client getClientByEcpKey(String ecpId) {
        String sql = "select * from Client where EcpKey = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(ecpId);
        return DbHelper.dbQueryOne(sql, this.localPw, PackagePathUtil.getClientsPath(), dbParam, Client.class);
    }

    @Override
    public Boolean updateClientIp(String ecpKey, String ip) {
        String sql = "update Client set EcpIp = ? where EcpKey = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(ip);
        dbParam.addParam(ecpKey);
        return DbHelper.dbConnectionUpdate(sql, this.localPw, PackagePathUtil.getClientsPath(), dbParam) > 0;
    }
}

