/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao;

import com.iflytek.utp.dao.pojo.PaperGroup;
import com.iflytek.utp.dao.pojo.PaperList;
import com.iflytek.utp.dao.pojo.ResourceInfo;
import java.util.List;

public interface PaperDao {
    public List<PaperGroup> getPaperGroup(String var1);

    public List<PaperList> getPapers(String var1, String var2);

    public PaperList getPaperListByCode(String var1, String var2);

    public List<PaperList> getAllPapers(String var1);

    public ResourceInfo getResourceInfo(String var1, String var2);

    public PaperGroup getPaperGroupByCode(String var1, String var2);

    public PaperGroup getPaperGroupByPassword(String var1, String var2);

    public boolean insertPaperGroup(PaperGroup var1, String var2);

    public boolean insertPapers(List<PaperList> var1, String var2);

    public boolean insertResIndex(List<ResourceInfo> var1, String var2);

    public List<PaperList> getPaperListCodeAndName(String var1, String var2);
}

