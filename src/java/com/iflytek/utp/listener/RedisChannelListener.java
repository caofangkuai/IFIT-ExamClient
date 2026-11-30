/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.listener;

import com.alibaba.fastjson.JSONObject;
import com.iflytek.utp.dao.pojo.RedisMessage;
import java.io.UnsupportedEncodingException;
import org.redisson.api.RMap;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.data.redis.core.RedisTemplate;

public class RedisChannelListener
implements MessageListener {
    private static final Logger LOGGER = LoggerFactory.getLogger(RedisChannelListener.class);
    @Autowired
    private RedisTemplate redisTemplate;
    @Autowired
    private RedissonClient redissonClient;

    @Override
    public void onMessage(Message message, byte[] bytes) {
        byte[] body = message.getBody();
        try {
            String content = new String(body, "UTF-8");
            LOGGER.info("RedisChannelListener.onMessage\uff1a" + content);
            RedisMessage redisMessage = JSONObject.parseObject(content, RedisMessage.class);
            if ("GetUpgradeInfoCmd".equals(redisMessage.Name) || "GetVersionInfoCmd".equals(redisMessage.Name)) {
                RMap map = this.redissonClient.getMap("appConfig");
                String ip = "";
                if (map.get("ExamServerIP") != null) {
                    ip = (String)map.get("ExamServerIP");
                }
                String clientVer = "";
                if (map.get("ClientVersion") != null) {
                    clientVer = (String)map.get("ClientVersion");
                }
                String response = String.format("{\"IsOneWay\":true,\"ID\":\"%s\",\"Name\":\"\",\"Type\":1,\"From\":\"CoreCmdList\",\"Flag\":0,\"Data\":\"{\\\"Version\\\":{\\\"FileVersion\\\":\\\"%s\\\",\\\"ProductName\\\":\\\"UTP\\\"},\\\"ClientFtpInfo\\\":{\\\"UserName\\\":\\\"test\\\",\\\"Password\\\":\\\"iflytek\\\",\\\"IP\\\":\\\"%s\\\",\\\"Port\\\":\\\"1500\\\",\\\"Path\\\":\\\"ExamClient_Setup_%s.exe\\\"}}\",\"FlagMsg\":\"\"}", redisMessage.ID, clientVer, ip, clientVer);
                this.redisTemplate.setValueSerializer(null);
                this.redisTemplate.convertAndSend(redisMessage.From, response.getBytes());
            }
        }
        catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }
}

