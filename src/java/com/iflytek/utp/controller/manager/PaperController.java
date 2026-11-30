/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.controller.manager;

import com.google.common.collect.Maps;
import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.common.JsonResponseStatus;
import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.FileUtils;
import com.iflytek.utp.commons.util.HttpUtil;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.commons.util.kernel.KernelUtil;
import com.iflytek.utp.dao.LoginDao;
import com.iflytek.utp.dao.pojo.ManagerCenters;
import com.iflytek.utp.dao.vo.PaperPackageVo;
import com.iflytek.utp.service.PaperService;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(value={"/paper"})
public class PaperController {
    @Autowired
    private PaperService paperService;
    @Autowired
    private LoginDao loginDao;

    @PostMapping(value={"/insertPaper"})
    public JsonResult<Integer> insertPaper(@RequestParam(value="paperFile") MultipartFile paperFile, @RequestParam(value="taskId") String taskId) {
        JsonResult<Integer> jsonResult = new JsonResult<Integer>();
        jsonResult.setSuccess(this.paperService.insertPaper(paperFile, taskId));
        return jsonResult;
    }

    @GetMapping(value={"/onlineDownloadPaper"})
    public JsonResult<Integer> onlineDownloadPaper(@RequestParam(value="planId") Integer planId, @RequestParam(value="taskId") String taskId) {
        JsonResult<Integer> jsonResult;
        block14: {
            jsonResult = new JsonResult<Integer>();
            HashMap<String, String> params = Maps.newHashMap();
            params.put("planId", String.valueOf(planId));
            FileInputStream inputStream = null;
            try {
                List<ManagerCenters> managerCentersList = this.loginDao.getCenterByType(PackagePathUtil.getExamInfoPath(), 0);
                if (CollectionUtils.isEmpty(managerCentersList)) {
                    throw new BusinessError("\u8bf7\u914d\u7f6e\u7ba1\u7406\u4e2d\u5fc3\u5730\u5740\uff01");
                }
                String address = managerCentersList.get(0).getAddress();
                if (StringUtils.isEmpty(address)) {
                    throw new BusinessError("\u672a\u914d\u7f6e\u5728\u7ebf\u767b\u5f55\u5730\u5740\uff01");
                }
                HttpUtil.doPostStream(address + "/paper/downloadPost", params, "paperTemp.zip");
                String tempFolder = Constants.ResourceContants.RESOURCES_TEMP + File.separator + "paperTemp";
                boolean decryptBlob = KernelUtil.decryptBlob(Constants.ResourceContants.RESOURCES_TEMP + File.separator + "paperTemp.zip", tempFolder, "", "", false, true);
                if (decryptBlob) {
                    File[] files;
                    File baseFile = new File(tempFolder);
                    for (File file : files = baseFile.listFiles()) {
                        if (!file.getName().endsWith(".oec")) continue;
                        this.paperService.insertPaper(FileUtils.getMultipartFile(file), taskId);
                    }
                    FileUtils.deleteFolderOrFile(tempFolder);
                    break block14;
                }
                throw new BusinessError("\u89e3\u538b\u8bd5\u5377\u5305\u5931\u8d25");
            }
            catch (Exception e) {
                throw new BusinessError(e.getMessage());
            }
            finally {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    }
                    catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        jsonResult.setSuccess();
        return jsonResult;
    }

    @GetMapping(value={"/deletePapers"})
    public JsonResult<Boolean> deletePapers(String taskId) {
        if (StringUtils.isBlank(taskId)) {
            throw new BusinessError("taskId\u4e0d\u80fd\u4e3a\u7a7a\uff01");
        }
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        if (this.paperService.deletePapers(taskId)) {
            jsonResult.setSuccess();
        } else {
            jsonResult.setFail(JsonResponseStatus.FAILURE);
        }
        return jsonResult;
    }

    @GetMapping(value={"/getPaperPackage"})
    public JsonResult<List<PaperPackageVo>> getPaperPackage(String taskId) {
        if (StringUtils.isBlank(taskId)) {
            throw new BusinessError("taskId\u4e0d\u80fd\u4e3a\u7a7a\uff01");
        }
        List<PaperPackageVo> paperGroups = this.paperService.getPaperPackage(taskId);
        JsonResult<List<PaperPackageVo>> result = new JsonResult<List<PaperPackageVo>>();
        result.setSuccess(paperGroups);
        return result;
    }

    @GetMapping(value={"/getConfig"})
    public JsonResult<String> getConfig(String taskId, String key) {
        JsonResult<String> result = new JsonResult<String>();
        String value = this.paperService.getConfig(taskId, key);
        if (StringUtils.isNotBlank(value)) {
            result.setSuccess(value);
            return result;
        }
        result.setFail(JsonResponseStatus.NoResult);
        return result;
    }
}

