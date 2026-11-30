/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.aop;

import java.util.Arrays;
import javax.servlet.http.HttpServletRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Aspect
@Component
public class WebLogAspect {
    private static final Logger LOGGER = LoggerFactory.getLogger(WebLogAspect.class);

    @Pointcut(value="execution(public * com.iflytek.utp.controller.manager..*.*(..)) && !execution(public * com.iflytek.utp.controller.manager..*.*NL(..))  && !execution(public * com.iflytek.utp.controller.manager.LoginController.*ogin(..))")
    public void managerControllerLog() {
    }

    @Pointcut(value="execution(public * com.iflytek.utp.controller.simulation..*.*(..)) && !execution(public * com.iflytek.utp.controller.simulation..*.*NL(..))")
    public void simulationControllerLog() {
    }

    @Around(value="managerControllerLog() || simulationControllerLog()")
    public Object logAroundController(ProceedingJoinPoint joinPoint) throws Throwable {
        ServletRequestAttributes attributes = (ServletRequestAttributes)RequestContextHolder.getRequestAttributes();
        String remoteAddr = "127.0.0.1";
        if (attributes != null) {
            HttpServletRequest request = attributes.getRequest();
            remoteAddr = request.getRemoteAddr();
        }
        String methodSignature = joinPoint.getSignature().getDeclaringTypeName() + "." + joinPoint.getSignature().getName();
        LOGGER.info("[access log]: [{}][{}]{}", remoteAddr, methodSignature, Arrays.toString(joinPoint.getArgs()));
        long startTime = System.currentTimeMillis();
        try {
            Object result = joinPoint.proceed();
            LOGGER.info("[access log end]: [{}][{}] cost={}ms", remoteAddr, methodSignature, System.currentTimeMillis() - startTime);
            return result;
        }
        catch (Throwable e) {
            LOGGER.info("[access log catch]: [{}][{}] cost={}ms, exception={}", remoteAddr, methodSignature, System.currentTimeMillis() - startTime, e.toString());
            throw e;
        }
    }
}

