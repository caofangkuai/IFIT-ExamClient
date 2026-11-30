/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.OSSException;
import com.aliyun.oss.model.CompleteMultipartUploadResult;
import com.aliyun.oss.model.ObjectMetadata;
import com.aliyun.oss.model.PutObjectRequest;
import com.aliyun.oss.model.PutObjectResult;
import com.aliyun.oss.model.UploadFileRequest;
import com.aliyun.oss.model.UploadFileResult;
import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.commons.util.FileUtils;
import java.io.File;
import java.io.InputStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.multipart.MultipartFile;

public class AliyunUtils {
    private static String _endpoint;
    private static String _accessKeyId;
    private static String _secretAccessKey;
    private static String _securityToken;
    private static String _bucketName;
    private static final Logger LOGGER;

    public AliyunUtils(String endPoint, String accessKeyId, String secretAccessKey, String securityToken, String bucketName) {
        _accessKeyId = accessKeyId;
        _secretAccessKey = secretAccessKey;
        _securityToken = securityToken;
        _endpoint = endPoint;
        _bucketName = bucketName;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public JsonResult<String> upload(String filePath, String objectPath) {
        JsonResult<String> uploadResult = new JsonResult<String>();
        OSS ossClient = new OSSClientBuilder().build(_endpoint, _accessKeyId, _secretAccessKey, _securityToken);
        try {
            UploadFileRequest uploadFileRequest = new UploadFileRequest(_bucketName, objectPath);
            uploadFileRequest.setUploadFile(filePath);
            UploadFileResult uploadFileResult = ossClient.uploadFile(uploadFileRequest);
            CompleteMultipartUploadResult multipartUploadResult = uploadFileResult.getMultipartUploadResult();
            uploadResult.setSuccess(multipartUploadResult.getLocation());
        }
        catch (OSSException e) {
            LOGGER.error("\u65e5\u5fd7\u4e0a\u4f20OSS\u4e0a\u4f20\u5931\u8d25 OSSException - errorCode={}, requestId={}, message={}", e.getErrorCode(), e.getRequestId(), e.getErrorMessage());
        }
        catch (Throwable et) {
            LOGGER.error("\u65e5\u5fd7\u4e0a\u4f20OSS\u4e0a\u4f20\u5931\u8d25Throwable\uff1a{}", (Object)et.getMessage());
        }
        finally {
            ossClient.shutdown();
        }
        return uploadResult;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public JsonResult<String> uploadStuAnswer(File file, String objectPath) {
        JsonResult<String> uploadResult = new JsonResult<String>();
        OSS ossClient = new OSSClientBuilder().build(_endpoint, _accessKeyId, _secretAccessKey, _securityToken);
        try {
            MultipartFile multipartFile = FileUtils.getMultipartFile(file);
            ObjectMetadata meta = new ObjectMetadata();
            meta.setContentType("application/octet-stream;charset=utf-8");
            meta.setContentLength(multipartFile.getSize());
            InputStream inputStream = multipartFile.getInputStream();
            PutObjectRequest putObjectRequest = new PutObjectRequest(_bucketName, objectPath, inputStream, meta);
            PutObjectResult putObjectResult = ossClient.putObject(putObjectRequest);
            uploadResult.setSuccess(putObjectResult.getETag());
        }
        catch (OSSException e) {
            LOGGER.error("\u5b66\u751f\u7b54\u5377OSS\u4e0a\u4f20\u5931\u8d25 OSSException - errorCode={}, requestId={}, message={}", e.getErrorCode(), e.getRequestId(), e.getErrorMessage());
        }
        catch (Throwable et) {
            LOGGER.error("\u5b66\u751f\u7b54\u5377OSS\u4e0a\u4f20\u5931\u8d25Throwable\uff1a{}", (Object)et.getMessage());
        }
        finally {
            ossClient.shutdown();
        }
        return uploadResult;
    }

    static {
        LOGGER = LoggerFactory.getLogger(AliyunUtils.class);
    }
}

