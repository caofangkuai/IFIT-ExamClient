/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service;

import com.iflytek.utp.dao.pojo.PaperGroup;
import com.iflytek.utp.dao.pojo.PaperList;
import com.iflytek.utp.dao.vo.PaperPackageVo;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;

public interface PaperService {
    public List<PaperGroup> getAllPaperGroup(String var1);

    public PaperGroup getPaperGroupByCode(String var1, String var2);

    public boolean deletePapers(String var1);

    public List<PaperPackageVo> getPaperPackage(String var1);

    public Integer insertPaper(MultipartFile var1, String var2);

    public String getConfig(String var1, String var2);

    public PaperList getPaperListByCode(String var1, String var2);

    public List<PaperList> getPaperListCodeAndName(String var1, String var2);

    public PaperGroup getPaperGroupByPassword(String var1, String var2);
}

