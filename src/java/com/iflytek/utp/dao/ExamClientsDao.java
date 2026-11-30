/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao;

import com.iflytek.utp.dao.pojo.Client;
import java.util.List;

public interface ExamClientsDao {
    public Client getClientByMac(String var1);

    public Integer getMaxEcpId();

    public Boolean deleteExcessiveClient(int var1);

    public Integer registClient(Client var1);

    public Boolean updateClients(List<Client> var1);

    public List<Client> getAllClients();

    public Boolean deleteClients(List<Client> var1);

    public Boolean clearClients(List<Client> var1);

    public List<Client> getAllUsefulClients();

    public Client getClientByEcpId(String var1);

    public Boolean updateClientIp(String var1, String var2);

    public Client getClientByEcpKey(String var1);
}

