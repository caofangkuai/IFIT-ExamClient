/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.config;

import com.corundumstudio.socketio.handler.ClientHead;
import com.corundumstudio.socketio.listener.DefaultExceptionListener;
import io.netty.channel.ChannelHandlerContext;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class QuietSocketIoExceptionListener
extends DefaultExceptionListener {
    private static final Logger LOGGER = LoggerFactory.getLogger(QuietSocketIoExceptionListener.class);

    @Override
    public boolean exceptionCaught(ChannelHandlerContext ctx, Throwable e) throws Exception {
        if (this.isClientAbort(e)) {
            LOGGER.warn("Socket.IO \u5ba2\u6237\u7aef\u8fde\u63a5\u4e2d\u65ad: {} - {}", (Object)ctx.channel().remoteAddress(), (Object)e.getMessage());
            return true;
        }
        if (this.isAckArgsNpe(e)) {
            LOGGER.warn("Socket.IO ACK \u5305\u7f3a\u5c11\u53c2\u6570\uff0c\u5ffd\u7565: remote={}, sessionId={}", (Object)ctx.channel().remoteAddress(), (Object)this.resolveSessionId(ctx));
            return true;
        }
        return super.exceptionCaught(ctx, e);
    }

    private String resolveSessionId(ChannelHandlerContext ctx) {
        try {
            ClientHead client = ctx.channel().attr(ClientHead.CLIENT).get();
            return client == null || client.getSessionId() == null ? "unknown" : client.getSessionId().toString();
        }
        catch (Exception ex) {
            return "unknown";
        }
    }

    private boolean isClientAbort(Throwable t) {
        for (Throwable cur = t; cur != null; cur = cur.getCause()) {
            String msg;
            if (!(cur instanceof IOException) || (msg = cur.getMessage()) == null || !msg.contains("Connection reset") && !msg.contains("\u5df2\u5efa\u7acb\u7684\u8fde\u63a5") && !msg.contains("Broken pipe") && !msg.contains("\u8fdc\u7a0b\u4e3b\u673a\u5f3a\u8feb\u5173\u95ed")) continue;
            return true;
        }
        return false;
    }

    private boolean isAckArgsNpe(Throwable t) {
        if (!(t instanceof NullPointerException)) {
            return false;
        }
        StackTraceElement[] stack = t.getStackTrace();
        if (stack == null) {
            return false;
        }
        for (int i = 0; i < Math.min(stack.length, 5); ++i) {
            StackTraceElement frame = stack[i];
            if (!"com.corundumstudio.socketio.JsonSupportWrapper".equals(frame.getClassName()) || !"readAckArgs".equals(frame.getMethodName())) continue;
            return true;
        }
        return false;
    }
}

