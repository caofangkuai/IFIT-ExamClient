/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.exception;

import com.iflytek.utp.commons.common.JsonResponseStatus;
import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.exception.ParamsException;
import com.iflytek.utp.commons.exception.RateLimitException;
import com.iflytek.utp.commons.exception.SystemException;
import com.iflytek.utp.commons.util.LogSampler;
import java.io.IOException;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger LOGGER = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    private static final String RATE_LIMIT_LOG_KEY_PREFIX = "rateLimit:";
    private static final int RATE_LIMIT_LOG_SAMPLE_RATE = 20;

    @ExceptionHandler(value={ParamsException.class})
    @ResponseBody
    public JsonResult<Object> jsonErrorHandler(ParamsException e) {
        LOGGER.warn(e.getMessage());
        JsonResult<Object> result = new JsonResult<Object>();
        result.setCode(JsonResponseStatus.ParamsFormatError.getCode());
        result.setMessage(e.getMessage());
        return result;
    }

    @ExceptionHandler(value={BusinessError.class})
    @ResponseBody
    public JsonResult<Object> jsonErrorHandler(BusinessError e) {
        LOGGER.warn(e.getMessage());
        JsonResult<Object> result = new JsonResult<Object>();
        result.setCode(JsonResponseStatus.BusinessError.getCode());
        result.setMessage(e.getMessage());
        return result;
    }

    @ExceptionHandler(value={RateLimitException.class})
    @ResponseBody
    public JsonResult<Object> jsonErrorHandler(RateLimitException e, HttpServletRequest request) {
        String sampleKey = RATE_LIMIT_LOG_KEY_PREFIX + request.getRequestURI();
        long limitedCount = LogSampler.countAndGet(sampleKey);
        if (limitedCount == 1L || limitedCount % 20L == 0L) {
            LOGGER.warn("{}: ip={}, uri={}, query={}, 该接口累计被限流={}次", e.getMessage(), request.getRemoteAddr(), request.getRequestURI(), request.getQueryString(), limitedCount);
        }
        JsonResult<Object> result = new JsonResult<Object>();
        result.setCode(JsonResponseStatus.RateLimiterError.getCode());
        result.setMessage(e.getMessage());
        return result;
    }

    @ExceptionHandler(value={SystemException.class})
    @ResponseBody
    public JsonResult<Object> jsonErrorHandler(SystemException e) {
        LOGGER.error(e.getMessage());
        JsonResult<Object> result = new JsonResult<Object>();
        result.setCode(JsonResponseStatus.SystemError.getCode());
        result.setMessage(JsonResponseStatus.SystemError.getMessage() + ": " + e.getMessage());
        return result;
    }

    @ExceptionHandler(value={MethodArgumentNotValidException.class})
    @ResponseBody
    public JsonResult<Object> jsonErrorHandler(MethodArgumentNotValidException e) {
        LOGGER.warn(e.getMessage());
        JsonResult<Object> result = new JsonResult<Object>();
        result.setCode(JsonResponseStatus.BusinessError.getCode());
        List<ObjectError> allErrors = e.getBindingResult().getAllErrors();
        StringBuilder sb = new StringBuilder();
        for (ObjectError allError : allErrors) {
            sb.append(((FieldError)allError).getField()).append(":").append(allError.getDefaultMessage()).append("|");
        }
        result.setMessage(sb.substring(0, sb.length() - 1));
        return result;
    }

    @ExceptionHandler(value={MissingServletRequestParameterException.class})
    @ResponseBody
    public JsonResult<Object> jsonErrorHandler(MissingServletRequestParameterException e) {
        LOGGER.warn(e.getMessage());
        JsonResult<Object> result = new JsonResult<Object>();
        result.setFail(JsonResponseStatus.ParamError.getCode(), "缺少参数：" + e.getParameterName());
        return result;
    }

    @ExceptionHandler(value={IllegalArgumentException.class})
    @ResponseBody
    public JsonResult<Object> jsonErrorHandler(IllegalArgumentException e) {
        LOGGER.warn(e.getMessage());
        JsonResult<Object> result = new JsonResult<Object>();
        result.setFail(JsonResponseStatus.ParamError.getCode(), "参数类型不正确");
        return result;
    }

    @ExceptionHandler(value={Throwable.class})
    @ResponseBody
    public JsonResult<Object> jsonErrorHandler(Throwable t) {
        this.logError(t);
        JsonResult<Object> result = new JsonResult<Object>();
        result.setCode(JsonResponseStatus.FAILURE.getCode());
        result.setMessage(JsonResponseStatus.FAILURE.getMessage() + " : 服务异常！");
        return result;
    }

    private void logError(Throwable t) {
        if (this.isClientAbort(t)) {
            LOGGER.warn("客户端连接已中断，跳过响应写出: {}", (Object)t.getMessage());
            return;
        }
        LOGGER.error(t.getMessage(), t);
    }

    private boolean isClientAbort(Throwable t) {
        for (Throwable cur = t; cur != null; cur = cur.getCause()) {
            String msg;
            if (!(cur instanceof IOException) || (msg = cur.getMessage()) == null || !msg.contains("UT010029") && !msg.contains("Stream is closed") && !msg.contains("Connection reset") && !msg.contains("已建立的连接") && !msg.contains("Broken pipe")) continue;
            return true;
        }
        return false;
    }
}

