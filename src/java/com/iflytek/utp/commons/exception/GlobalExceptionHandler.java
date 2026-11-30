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
            LOGGER.warn("{}: ip={}, uri={}, query={}, \u8be5\u63a5\u53e3\u7d2f\u8ba1\u88ab\u9650\u6d41={}\u6b21", e.getMessage(), request.getRemoteAddr(), request.getRequestURI(), request.getQueryString(), limitedCount);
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
        result.setFail(JsonResponseStatus.ParamError.getCode(), "\u7f3a\u5c11\u53c2\u6570\uff1a" + e.getParameterName());
        return result;
    }

    @ExceptionHandler(value={IllegalArgumentException.class})
    @ResponseBody
    public JsonResult<Object> jsonErrorHandler(IllegalArgumentException e) {
        LOGGER.warn(e.getMessage());
        JsonResult<Object> result = new JsonResult<Object>();
        result.setFail(JsonResponseStatus.ParamError.getCode(), "\u53c2\u6570\u7c7b\u578b\u4e0d\u6b63\u786e");
        return result;
    }

    @ExceptionHandler(value={Throwable.class})
    @ResponseBody
    public JsonResult<Object> jsonErrorHandler(Throwable t) {
        this.logError(t);
        JsonResult<Object> result = new JsonResult<Object>();
        result.setCode(JsonResponseStatus.FAILURE.getCode());
        result.setMessage(JsonResponseStatus.FAILURE.getMessage() + " : \u670d\u52a1\u5f02\u5e38\uff01");
        return result;
    }

    private void logError(Throwable t) {
        if (this.isClientAbort(t)) {
            LOGGER.warn("\u5ba2\u6237\u7aef\u8fde\u63a5\u5df2\u4e2d\u65ad\uff0c\u8df3\u8fc7\u54cd\u5e94\u5199\u51fa: {}", (Object)t.getMessage());
            return;
        }
        LOGGER.error(t.getMessage(), t);
    }

    private boolean isClientAbort(Throwable t) {
        for (Throwable cur = t; cur != null; cur = cur.getCause()) {
            String msg;
            if (!(cur instanceof IOException) || (msg = cur.getMessage()) == null || !msg.contains("UT010029") && !msg.contains("Stream is closed") && !msg.contains("Connection reset") && !msg.contains("\u5df2\u5efa\u7acb\u7684\u8fde\u63a5") && !msg.contains("Broken pipe")) continue;
            return true;
        }
        return false;
    }
}

