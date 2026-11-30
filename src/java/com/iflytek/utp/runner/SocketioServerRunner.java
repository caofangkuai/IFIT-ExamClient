/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.runner;

import com.corundumstudio.socketio.SocketIOServer;
import com.iflytek.utp.service.socketIo.MessageEventHandler;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(value=1)
public class SocketioServerRunner
implements CommandLineRunner {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    private static final ThreadPoolExecutor executorService = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new ArrayBlockingQueue<Runnable>(1), new ThreadPoolExecutor.DiscardOldestPolicy());
    @Autowired
    private MessageEventHandler messageEventHandler;
    @Autowired
    private SocketIOServer socketIOServer;

    @Override
    public void run(String ... args) throws Exception {
        this.logger.info("ServerRunner \u5f00\u59cb\u542f\u52a8\u5566...");
        this.socketIOServer.start();
        executorService.submit(() -> {
            while (true) {
                this.messageEventHandler.heartBeat();
                TimeUnit.SECONDS.sleep(5L);
            }
        });
    }
}

