/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service.socketIo;

import com.corundumstudio.socketio.AckCallback;
import com.corundumstudio.socketio.BroadcastAckCallback;
import com.corundumstudio.socketio.HandshakeData;
import com.corundumstudio.socketio.SocketIOClient;
import com.corundumstudio.socketio.SocketIOServer;
import com.corundumstudio.socketio.annotation.OnConnect;
import com.iflytek.utp.commons.common.WebsocketMsg;
import com.iflytek.utp.commons.enums.ClientState;
import com.iflytek.utp.commons.util.JsonUtil;
import com.iflytek.utp.dao.ExamClientsDao;
import com.iflytek.utp.dao.pojo.Client;
import com.iflytek.utp.dao.vo.EcpStateVo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.PreDestroy;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.StringUtils;
import org.redisson.api.RBucket;
import org.redisson.api.RMap;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MessageEventHandler {
    private static final Logger LOGGER = LoggerFactory.getLogger(MessageEventHandler.class);
    private static final int BROADCAST_ACK_TIMEOUT_SECONDS = 5;
    private static final long DEFAULT_BATCH_INTERVAL_MILLIS = 1000L;
    @Autowired
    private SocketIOServer server;
    @Autowired
    private RedissonClient redissonClient;
    @Autowired
    private ExamClientsDao examClientsDao;
    private final ScheduledThreadPoolExecutor batchBroadcastExecutor = new ScheduledThreadPoolExecutor(1, r -> {
        Thread thread = new Thread(r, "batch-broadcast");
        thread.setDaemon(true);
        return thread;
    });

    @PreDestroy
    public void shutdownBatchBroadcastExecutor() {
        List<Runnable> pending = this.batchBroadcastExecutor.shutdownNow();
        if (!pending.isEmpty()) {
            LOGGER.error("[\u5206\u6279\u5e7f\u64ad]\u670d\u52a1\u505c\u6b62\u65f6\u4ecd\u6709{}\u6279\u672a\u4e0b\u53d1\uff0c\u5bf9\u5e94\u8003\u8bd5\u673a\u4e0d\u4f1a\u6536\u5230\u672c\u6b21\u6307\u4ee4", (Object)pending.size());
        }
    }

    @OnConnect
    public void onConnect(final SocketIOClient client) {
        if (client != null) {
            String ecpKey = client.getHandshakeData().getSingleUrlParam("ecpKey");
            String room = client.getHandshakeData().getSingleUrlParam("room");
            if (StringUtils.isBlank(room)) {
                room = "1";
            }
            client.joinRoom(room);
            client.sendEvent("open", new AckCallback<String>(String.class){

                @Override
                public void onSuccess(String result) {
                    LOGGER.debug("ack from client: sessionId={}, data={}", (Object)client.getSessionId(), (Object)result);
                }
            }, "message with ack data");
        } else {
            LOGGER.error("\u5ba2\u6237\u7aef\u4e3a\u7a7a");
        }
    }

    public boolean handlerBroadcast(final WebsocketMsg data) {
        Map<String, Object> bodyMap = JsonUtil.objectToMap(data);
        String msg = MapUtils.getString(bodyMap, "message");
        if (!StringUtils.isNotBlank(msg)) {
            return false;
        }
        this.server.getBroadcastOperations().sendEvent("broadcast", (Object)data, new BroadcastAckCallback<String>(String.class, 5){

            @Override
            public void onAllSuccess() {
                LOGGER.info("\u5168\u90e8\u5e94\u7b54\uff1a" + data);
            }

            @Override
            public void onClientTimeout(SocketIOClient client) {
                LOGGER.info("\u5e94\u7b54\u8d85\u65f6\uff1a" + client.getSessionId().toString() + ", " + data.toString());
            }
        });
        return true;
    }

    public synchronized boolean handlerBroadcastInBatches(WebsocketMsg data, int batchSize, long intervalMillis) {
        Map<String, Object> bodyMap = JsonUtil.objectToMap(data);
        String msg = MapUtils.getString(bodyMap, "message");
        if (StringUtils.isBlank(msg)) {
            LOGGER.error("[\u5206\u6279\u5e7f\u64ad]\u6d88\u606f\u4f53\u4e3a\u7a7a\uff0c\u672a\u4e0b\u53d1\u4efb\u4f55\u6307\u4ee4\u3002data={}", (Object)data);
            return false;
        }
        int pending = this.batchBroadcastExecutor.getQueue().size();
        this.batchBroadcastExecutor.getQueue().clear();
        if (pending > 0) {
            LOGGER.warn("[\u5206\u6279\u5e7f\u64ad]\u68c0\u6d4b\u5230\u91cd\u590d\u89e6\u53d1\uff0c\u5df2\u6e05\u9664{}\u4e2a\u5f85\u6267\u884c\u65e7\u6279\u6b21\uff0c\u91cd\u65b0\u4e0b\u53d1\u3002msg={}", (Object)pending, (Object)msg);
        }
        if (intervalMillis < 1L) {
            LOGGER.warn("[\u5206\u6279\u5e7f\u64ad]\u6279\u6b21\u95f4\u9694\u975e\u6cd5({}ms)\uff0c\u56de\u9000\u4e3a{}ms", (Object)intervalMillis, (Object)1000L);
            intervalMillis = 1000L;
        }
        LinkedHashSet<String> ecpKeys = new LinkedHashSet<String>();
        ArrayList<SocketIOClient> others = new ArrayList<SocketIOClient>();
        for (SocketIOClient client : this.server.getAllClients()) {
            String ecpKey;
            HandshakeData handshake = client.getHandshakeData();
            String type = handshake == null ? null : handshake.getSingleUrlParam("type");
            String string = ecpKey = handshake == null ? null : handshake.getSingleUrlParam("ecpKey");
            if ("client".equals(type) && StringUtils.isNotBlank(ecpKey)) {
                ecpKeys.add(ecpKey.trim());
                continue;
            }
            others.add(client);
        }
        for (SocketIOClient client : others) {
            this.sendTo(client, data);
        }
        ArrayList all = new ArrayList(ecpKeys);
        int batchCount = batchSize < 1 || all.size() <= batchSize ? 1 : (all.size() + batchSize - 1) / batchSize;
        LOGGER.info("[\u5206\u6279\u5e7f\u64ad]\u8003\u8bd5\u673a={}\u53f0, \u5176\u4ed6\u7aef={}\u6761, \u6bcf\u6279={}\u53f0, \u95f4\u9694={}ms, \u5171{}\u6279, msg={}", all.size(), others.size(), batchSize, intervalMillis, batchCount, msg);
        for (int i = 0; i < batchCount; ++i) {
            ArrayList batch = batchCount == 1 ? all : new ArrayList(all.subList(i * batchSize, Math.min((i + 1) * batchSize, all.size())));
            int index = i + 1;
            if (i == 0) {
                this.sendToEcpKeys(batch, data, index, batchCount);
                continue;
            }
            this.batchBroadcastExecutor.schedule(() -> this.sendToEcpKeys(batch, data, index, batchCount), (long)i * intervalMillis, TimeUnit.MILLISECONDS);
        }
        return true;
    }

    private void sendToEcpKeys(List<String> ecpKeys, WebsocketMsg data, int index, int total) {
        try {
            HashSet<String> wanted = new HashSet<String>(ecpKeys);
            LinkedHashSet<String> sent = new LinkedHashSet<String>();
            for (SocketIOClient client : this.server.getAllClients()) {
                String ecpKey;
                HandshakeData handshake = client.getHandshakeData();
                if (handshake == null || !"client".equals(handshake.getSingleUrlParam("type")) || !StringUtils.isNotBlank(ecpKey = handshake.getSingleUrlParam("ecpKey")) || !wanted.contains(ecpKey.trim()) || !this.sendTo(client, data)) continue;
                sent.add(ecpKey.trim());
            }
            if (sent.size() < ecpKeys.size()) {
                ArrayList<String> missed = new ArrayList<String>(ecpKeys);
                missed.removeAll(sent);
            }
        }
        catch (Throwable t) {
            LOGGER.error("[\u5206\u6279\u5e7f\u64ad]\u7b2c{}/{}\u6279\u4e0b\u53d1\u5f02\u5e38\uff0c\u8fd9{}\u53f0\u8003\u8bd5\u673a\u53ef\u80fd\u672a\u6536\u5230\u6307\u4ee4", index, total, ecpKeys.size(), t);
        }
    }

    private boolean sendTo(final SocketIOClient client, final WebsocketMsg data) {
        try {
            if (!client.isChannelOpen()) {
                return false;
            }
            client.sendEvent("broadcast", new AckCallback<String>(String.class, 5){

                @Override
                public void onSuccess(String result) {
                    LOGGER.debug("ack: sessionId={}, result={}", (Object)client.getSessionId(), (Object)result);
                }

                @Override
                public void onTimeout() {
                    LOGGER.info("\u5e94\u7b54\u8d85\u65f6\uff1a" + client.getSessionId().toString() + ", " + data.toString());
                }
            }, data);
            return true;
        }
        catch (Exception e) {
            LOGGER.warn("[\u5206\u6279\u5e7f\u64ad]\u4e0b\u53d1\u5931\u8d25\uff0c\u8df3\u8fc7\u8be5\u5ba2\u6237\u7aef\u3002sessionId={}", (Object)client.getSessionId(), (Object)e);
            return false;
        }
    }

    public boolean handlerSingleton(WebsocketMsg data, String room, String clientId, String type, AckCallback callback) {
        SocketIOClient socketIOClient;
        Map<String, Object> bodyMap = JsonUtil.objectToMap(data);
        String msg = MapUtils.getString(bodyMap, "message");
        if (StringUtils.isNoneBlank(room, msg, type)) {
            Collection<SocketIOClient> clients = this.server.getRoomOperations(room).getClients();
            socketIOClient = null;
            for (SocketIOClient client : clients) {
                if (!clientId.equals(client.getHandshakeData().getSingleUrlParam("ecpKey")) || !type.equals(client.getHandshakeData().getSingleUrlParam("type"))) continue;
                socketIOClient = client;
                break;
            }
            if (Objects.isNull(socketIOClient)) {
                return false;
            }
        } else {
            return false;
        }
        socketIOClient.sendEvent("broadcast", callback, data);
        return true;
    }

    public boolean handlerSingleton(WebsocketMsg data, String room, String clientId, String type) {
        Map<String, Object> bodyMap = JsonUtil.objectToMap(data);
        String msg = MapUtils.getString(bodyMap, "message");
        if (StringUtils.isNoneBlank(room, msg, type)) {
            Collection<SocketIOClient> clients = this.server.getRoomOperations(room).getClients();
            for (SocketIOClient client : clients) {
                if (!clientId.equals(client.getHandshakeData().getSingleUrlParam("ecpKey")) || !type.equals(client.getHandshakeData().getSingleUrlParam("type"))) continue;
                client.sendEvent("broadcast", new AckCallback<String>(String.class, 5){

                    @Override
                    public void onSuccess(String result) {
                        LOGGER.debug("ack: {}", (Object)result);
                    }
                }, data);
            }
        } else {
            return false;
        }
        return true;
    }

    public void heartBeat() {
        this.server.getBroadcastOperations().sendEvent("ping", (Object)"ping", new BroadcastAckCallback<String>(String.class, 8){

            @Override
            public void onClientSuccess(SocketIOClient client, String result) {
                if (client.getHandshakeData() == null) {
                    return;
                }
                String ecpKey = client.getHandshakeData().getSingleUrlParam("ecpKey");
                if (StringUtils.isBlank(ecpKey)) {
                    return;
                }
                RMap<String, EcpStateVo> ecpState = MessageEventHandler.this.redissonClient.getMap("ecpState");
                if (!ecpState.containsKey(ecpKey)) {
                    Client clientByMac = MessageEventHandler.this.examClientsDao.getClientByMac(ecpKey);
                    EcpStateVo ecpStateVo = new EcpStateVo();
                    if (Objects.nonNull(clientByMac)) {
                        BeanUtils.copyProperties(clientByMac, ecpStateVo);
                    }
                    ecpStateVo.setStatus(ClientState.CONNECT.getState());
                    ecpStateVo.setMessage(ClientState.CONNECT.getMsg());
                    ecpState.putIfAbsent(ecpKey, ecpStateVo);
                }
                RBucket<String> ecpConnection = MessageEventHandler.this.redissonClient.getBucket(ecpKey + "_Connection");
                ecpConnection.set("pong", 15L, TimeUnit.SECONDS);
            }

            @Override
            public void onClientTimeout(SocketIOClient client) {
                LOGGER.info("\u5e94\u7b54\u8d85\u65f6\uff08HEART_BEAT\uff09\uff1a" + client.getHandshakeData().getAddress());
            }
        });
    }
}

