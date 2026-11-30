/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.config;

import com.corundumstudio.socketio.SocketIOServer;
import com.corundumstudio.socketio.annotation.SpringAnnotationScanner;
import com.iflytek.utp.commons.config.QuietSocketIoExceptionListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource(value={"classpath:mkcommon.properties"})
public class SocketIoServerConfig {
    @Value(value="${socketio.port}")
    private int port;
    @Value(value="${socketio.upgradeTimeout}")
    private int upgradeTimeout;
    @Value(value="${socketio.pingInterval}")
    private int pingInterval;
    @Value(value="${socketio.pingTimeout}")
    private int pingTimeout;

    @Bean
    public SocketIOServer socketIOServer() {
        com.corundumstudio.socketio.Configuration config = new com.corundumstudio.socketio.Configuration();
        config.setPort(this.port);
        config.setUpgradeTimeout(this.upgradeTimeout);
        config.setPingInterval(this.pingInterval);
        config.setPingTimeout(this.pingTimeout);
        config.setRandomSession(true);
        config.getSocketConfig().setReuseAddress(true);
        config.setExceptionListener(new QuietSocketIoExceptionListener());
        SocketIOServer server = new SocketIOServer(config);
        return server;
    }

    @Bean
    public SpringAnnotationScanner springAnnotationScanner(SocketIOServer socketServer) {
        return new SpringAnnotationScanner(socketServer);
    }
}

