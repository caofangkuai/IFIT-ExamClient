/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.aop;

import com.iflytek.utp.commons.annotation.ResourceTransaction;
import com.iflytek.utp.commons.annotation.TaskTransaction;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.DbHelper;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.commons.util.StringUtils;
import java.lang.reflect.Method;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Objects;
import org.apache.commons.lang3.ArrayUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class TransactionAspect {
    private static final Logger LOGGER = LoggerFactory.getLogger(TransactionAspect.class);
    @Value(value="${examInfo.password:4ffc5d437e684c0087429dcb95c557fb}")
    private String examInfoPs;
    @Value(value="${task.password:9290c9fe-3059-4651-a831-ae031801d523}")
    private String taskPs;
    @Value(value="${resource.password:d5bea6dcb7264e0c80350e3a58df5db4}")
    private String resourcePs;
    @Value(value="${client.password:9ac17a362cfa4f8e90586f43b68b3713}")
    private String localPw;

    @Pointcut(value="@annotation(com.iflytek.utp.commons.annotation.TaskTransaction)")
    public void taskTransaction() {
    }

    @Pointcut(value="@annotation(com.iflytek.utp.commons.annotation.ExamInfoTransaction)")
    public void examInfoTransaction() {
    }

    @Pointcut(value="@annotation(com.iflytek.utp.commons.annotation.ResourceTransaction)")
    public void resourceTransaction() {
    }

    @Pointcut(value="@annotation(com.iflytek.utp.commons.annotation.ClientTransaction)")
    public void clientTransaction() {
    }

    @Around(value="taskTransaction()")
    public Object taskAround(ProceedingJoinPoint joinPoint) {
        int i;
        MethodSignature signature = (MethodSignature)joinPoint.getSignature();
        Method method = signature.getMethod();
        TaskTransaction annotation = method.getAnnotation(TaskTransaction.class);
        if (StringUtils.isNotBlank(annotation.value()) && (i = ArrayUtils.indexOf(signature.getParameterNames(), annotation.value())) != -1) {
            String taskId = (String)joinPoint.getArgs()[i];
            return this.solvePoint(joinPoint, this.taskPs, PackagePathUtil.getTaskPath(taskId));
        }
        throw new BusinessError("\u8bf7\u4f20\u5165taskId");
    }

    @Around(value="examInfoTransaction()")
    public Object examInfoAround(ProceedingJoinPoint joinPoint) {
        return this.solvePoint(joinPoint, this.examInfoPs, PackagePathUtil.getExamInfoPath());
    }

    @Around(value="resourceTransaction()")
    public Object resourceAround(ProceedingJoinPoint joinPoint) {
        int i;
        MethodSignature signature = (MethodSignature)joinPoint.getSignature();
        Method method = signature.getMethod();
        ResourceTransaction annotation = method.getAnnotation(ResourceTransaction.class);
        if (StringUtils.isNotBlank(annotation.value()) && (i = ArrayUtils.indexOf(signature.getParameterNames(), annotation.value())) != -1) {
            String taskId = (String)joinPoint.getArgs()[i];
            return this.solvePoint(joinPoint, this.resourcePs, PackagePathUtil.getResourcePath(taskId));
        }
        throw new BusinessError("\u8bf7\u4f20\u5165taskId");
    }

    @Around(value="clientTransaction()")
    public Object clientAround(ProceedingJoinPoint joinPoint) {
        return this.solvePoint(joinPoint, this.localPw, PackagePathUtil.getClientsPath());
    }

    private Object solvePoint(ProceedingJoinPoint joinPoint, String ps, String dbPath) {
        Connection connection = null;
        try {
            connection = DbHelper.getConnection(ps, dbPath);
            connection.setAutoCommit(false);
            Object proceed = joinPoint.proceed(joinPoint.getArgs());
            connection.commit();
            Object object = proceed;
            return object;
        }
        catch (Throwable throwable) {
            LOGGER.error(throwable.getMessage(), throwable);
            try {
                if (Objects.nonNull(connection)) {
                    connection.rollback();
                }
            }
            catch (SQLException e) {
                LOGGER.error(e.getMessage());
            }
            throw new BusinessError(throwable.getMessage());
        }
        finally {
            DbHelper.closeConnection(connection);
        }
    }
}

