/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import java.util.List;

public class EcpDetailsVo {
    private String mac;
    private List<String> ip;
    private String seatCode;
    private String operatingSys;
    private String ecpVersion;
    private String firewall;
    private int firewallState;
    private String antivirusSoftware;
    private int antivirusSoftwareState;
    private String remainingSpace;
    private String inputDevice;
    private String outDevice;
    private String otherInputDevice;
    private String otherOutDevice;
    private String headphoneModel;
    private boolean isExamSuccess;
    private String mixing;
    private int mixingState;
    private String computerName;
    private String installDisk;
    private String cpuInfo;
    private String ramInfo;

    public String getMac() {
        return this.mac;
    }

    public List<String> getIp() {
        return this.ip;
    }

    public String getSeatCode() {
        return this.seatCode;
    }

    public String getOperatingSys() {
        return this.operatingSys;
    }

    public String getEcpVersion() {
        return this.ecpVersion;
    }

    public String getFirewall() {
        return this.firewall;
    }

    public int getFirewallState() {
        return this.firewallState;
    }

    public String getAntivirusSoftware() {
        return this.antivirusSoftware;
    }

    public int getAntivirusSoftwareState() {
        return this.antivirusSoftwareState;
    }

    public String getRemainingSpace() {
        return this.remainingSpace;
    }

    public String getInputDevice() {
        return this.inputDevice;
    }

    public String getOutDevice() {
        return this.outDevice;
    }

    public String getOtherInputDevice() {
        return this.otherInputDevice;
    }

    public String getOtherOutDevice() {
        return this.otherOutDevice;
    }

    public String getHeadphoneModel() {
        return this.headphoneModel;
    }

    public boolean isExamSuccess() {
        return this.isExamSuccess;
    }

    public String getMixing() {
        return this.mixing;
    }

    public int getMixingState() {
        return this.mixingState;
    }

    public String getComputerName() {
        return this.computerName;
    }

    public String getInstallDisk() {
        return this.installDisk;
    }

    public String getCpuInfo() {
        return this.cpuInfo;
    }

    public String getRamInfo() {
        return this.ramInfo;
    }

    public void setMac(String mac) {
        this.mac = mac;
    }

    public void setIp(List<String> ip) {
        this.ip = ip;
    }

    public void setSeatCode(String seatCode) {
        this.seatCode = seatCode;
    }

    public void setOperatingSys(String operatingSys) {
        this.operatingSys = operatingSys;
    }

    public void setEcpVersion(String ecpVersion) {
        this.ecpVersion = ecpVersion;
    }

    public void setFirewall(String firewall) {
        this.firewall = firewall;
    }

    public void setFirewallState(int firewallState) {
        this.firewallState = firewallState;
    }

    public void setAntivirusSoftware(String antivirusSoftware) {
        this.antivirusSoftware = antivirusSoftware;
    }

    public void setAntivirusSoftwareState(int antivirusSoftwareState) {
        this.antivirusSoftwareState = antivirusSoftwareState;
    }

    public void setRemainingSpace(String remainingSpace) {
        this.remainingSpace = remainingSpace;
    }

    public void setInputDevice(String inputDevice) {
        this.inputDevice = inputDevice;
    }

    public void setOutDevice(String outDevice) {
        this.outDevice = outDevice;
    }

    public void setOtherInputDevice(String otherInputDevice) {
        this.otherInputDevice = otherInputDevice;
    }

    public void setOtherOutDevice(String otherOutDevice) {
        this.otherOutDevice = otherOutDevice;
    }

    public void setHeadphoneModel(String headphoneModel) {
        this.headphoneModel = headphoneModel;
    }

    public void setExamSuccess(boolean isExamSuccess) {
        this.isExamSuccess = isExamSuccess;
    }

    public void setMixing(String mixing) {
        this.mixing = mixing;
    }

    public void setMixingState(int mixingState) {
        this.mixingState = mixingState;
    }

    public void setComputerName(String computerName) {
        this.computerName = computerName;
    }

    public void setInstallDisk(String installDisk) {
        this.installDisk = installDisk;
    }

    public void setCpuInfo(String cpuInfo) {
        this.cpuInfo = cpuInfo;
    }

    public void setRamInfo(String ramInfo) {
        this.ramInfo = ramInfo;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof EcpDetailsVo)) {
            return false;
        }
        EcpDetailsVo other = (EcpDetailsVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$mac = this.getMac();
        String other$mac = other.getMac();
        if (this$mac == null ? other$mac != null : !this$mac.equals(other$mac)) {
            return false;
        }
        List<String> this$ip = this.getIp();
        List<String> other$ip = other.getIp();
        if (this$ip == null ? other$ip != null : !((Object)this$ip).equals(other$ip)) {
            return false;
        }
        String this$seatCode = this.getSeatCode();
        String other$seatCode = other.getSeatCode();
        if (this$seatCode == null ? other$seatCode != null : !this$seatCode.equals(other$seatCode)) {
            return false;
        }
        String this$operatingSys = this.getOperatingSys();
        String other$operatingSys = other.getOperatingSys();
        if (this$operatingSys == null ? other$operatingSys != null : !this$operatingSys.equals(other$operatingSys)) {
            return false;
        }
        String this$ecpVersion = this.getEcpVersion();
        String other$ecpVersion = other.getEcpVersion();
        if (this$ecpVersion == null ? other$ecpVersion != null : !this$ecpVersion.equals(other$ecpVersion)) {
            return false;
        }
        String this$firewall = this.getFirewall();
        String other$firewall = other.getFirewall();
        if (this$firewall == null ? other$firewall != null : !this$firewall.equals(other$firewall)) {
            return false;
        }
        if (this.getFirewallState() != other.getFirewallState()) {
            return false;
        }
        String this$antivirusSoftware = this.getAntivirusSoftware();
        String other$antivirusSoftware = other.getAntivirusSoftware();
        if (this$antivirusSoftware == null ? other$antivirusSoftware != null : !this$antivirusSoftware.equals(other$antivirusSoftware)) {
            return false;
        }
        if (this.getAntivirusSoftwareState() != other.getAntivirusSoftwareState()) {
            return false;
        }
        String this$remainingSpace = this.getRemainingSpace();
        String other$remainingSpace = other.getRemainingSpace();
        if (this$remainingSpace == null ? other$remainingSpace != null : !this$remainingSpace.equals(other$remainingSpace)) {
            return false;
        }
        String this$inputDevice = this.getInputDevice();
        String other$inputDevice = other.getInputDevice();
        if (this$inputDevice == null ? other$inputDevice != null : !this$inputDevice.equals(other$inputDevice)) {
            return false;
        }
        String this$outDevice = this.getOutDevice();
        String other$outDevice = other.getOutDevice();
        if (this$outDevice == null ? other$outDevice != null : !this$outDevice.equals(other$outDevice)) {
            return false;
        }
        String this$otherInputDevice = this.getOtherInputDevice();
        String other$otherInputDevice = other.getOtherInputDevice();
        if (this$otherInputDevice == null ? other$otherInputDevice != null : !this$otherInputDevice.equals(other$otherInputDevice)) {
            return false;
        }
        String this$otherOutDevice = this.getOtherOutDevice();
        String other$otherOutDevice = other.getOtherOutDevice();
        if (this$otherOutDevice == null ? other$otherOutDevice != null : !this$otherOutDevice.equals(other$otherOutDevice)) {
            return false;
        }
        String this$headphoneModel = this.getHeadphoneModel();
        String other$headphoneModel = other.getHeadphoneModel();
        if (this$headphoneModel == null ? other$headphoneModel != null : !this$headphoneModel.equals(other$headphoneModel)) {
            return false;
        }
        if (this.isExamSuccess() != other.isExamSuccess()) {
            return false;
        }
        String this$mixing = this.getMixing();
        String other$mixing = other.getMixing();
        if (this$mixing == null ? other$mixing != null : !this$mixing.equals(other$mixing)) {
            return false;
        }
        if (this.getMixingState() != other.getMixingState()) {
            return false;
        }
        String this$computerName = this.getComputerName();
        String other$computerName = other.getComputerName();
        if (this$computerName == null ? other$computerName != null : !this$computerName.equals(other$computerName)) {
            return false;
        }
        String this$installDisk = this.getInstallDisk();
        String other$installDisk = other.getInstallDisk();
        if (this$installDisk == null ? other$installDisk != null : !this$installDisk.equals(other$installDisk)) {
            return false;
        }
        String this$cpuInfo = this.getCpuInfo();
        String other$cpuInfo = other.getCpuInfo();
        if (this$cpuInfo == null ? other$cpuInfo != null : !this$cpuInfo.equals(other$cpuInfo)) {
            return false;
        }
        String this$ramInfo = this.getRamInfo();
        String other$ramInfo = other.getRamInfo();
        return !(this$ramInfo == null ? other$ramInfo != null : !this$ramInfo.equals(other$ramInfo));
    }

    protected boolean canEqual(Object other) {
        return other instanceof EcpDetailsVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $mac = this.getMac();
        result = result * 59 + ($mac == null ? 43 : $mac.hashCode());
        List<String> $ip = this.getIp();
        result = result * 59 + ($ip == null ? 43 : ((Object)$ip).hashCode());
        String $seatCode = this.getSeatCode();
        result = result * 59 + ($seatCode == null ? 43 : $seatCode.hashCode());
        String $operatingSys = this.getOperatingSys();
        result = result * 59 + ($operatingSys == null ? 43 : $operatingSys.hashCode());
        String $ecpVersion = this.getEcpVersion();
        result = result * 59 + ($ecpVersion == null ? 43 : $ecpVersion.hashCode());
        String $firewall = this.getFirewall();
        result = result * 59 + ($firewall == null ? 43 : $firewall.hashCode());
        result = result * 59 + this.getFirewallState();
        String $antivirusSoftware = this.getAntivirusSoftware();
        result = result * 59 + ($antivirusSoftware == null ? 43 : $antivirusSoftware.hashCode());
        result = result * 59 + this.getAntivirusSoftwareState();
        String $remainingSpace = this.getRemainingSpace();
        result = result * 59 + ($remainingSpace == null ? 43 : $remainingSpace.hashCode());
        String $inputDevice = this.getInputDevice();
        result = result * 59 + ($inputDevice == null ? 43 : $inputDevice.hashCode());
        String $outDevice = this.getOutDevice();
        result = result * 59 + ($outDevice == null ? 43 : $outDevice.hashCode());
        String $otherInputDevice = this.getOtherInputDevice();
        result = result * 59 + ($otherInputDevice == null ? 43 : $otherInputDevice.hashCode());
        String $otherOutDevice = this.getOtherOutDevice();
        result = result * 59 + ($otherOutDevice == null ? 43 : $otherOutDevice.hashCode());
        String $headphoneModel = this.getHeadphoneModel();
        result = result * 59 + ($headphoneModel == null ? 43 : $headphoneModel.hashCode());
        result = result * 59 + (this.isExamSuccess() ? 79 : 97);
        String $mixing = this.getMixing();
        result = result * 59 + ($mixing == null ? 43 : $mixing.hashCode());
        result = result * 59 + this.getMixingState();
        String $computerName = this.getComputerName();
        result = result * 59 + ($computerName == null ? 43 : $computerName.hashCode());
        String $installDisk = this.getInstallDisk();
        result = result * 59 + ($installDisk == null ? 43 : $installDisk.hashCode());
        String $cpuInfo = this.getCpuInfo();
        result = result * 59 + ($cpuInfo == null ? 43 : $cpuInfo.hashCode());
        String $ramInfo = this.getRamInfo();
        result = result * 59 + ($ramInfo == null ? 43 : $ramInfo.hashCode());
        return result;
    }

    public String toString() {
        return "EcpDetailsVo(mac=" + this.getMac() + ", ip=" + this.getIp() + ", seatCode=" + this.getSeatCode() + ", operatingSys=" + this.getOperatingSys() + ", ecpVersion=" + this.getEcpVersion() + ", firewall=" + this.getFirewall() + ", firewallState=" + this.getFirewallState() + ", antivirusSoftware=" + this.getAntivirusSoftware() + ", antivirusSoftwareState=" + this.getAntivirusSoftwareState() + ", remainingSpace=" + this.getRemainingSpace() + ", inputDevice=" + this.getInputDevice() + ", outDevice=" + this.getOutDevice() + ", otherInputDevice=" + this.getOtherInputDevice() + ", otherOutDevice=" + this.getOtherOutDevice() + ", headphoneModel=" + this.getHeadphoneModel() + ", isExamSuccess=" + this.isExamSuccess() + ", mixing=" + this.getMixing() + ", mixingState=" + this.getMixingState() + ", computerName=" + this.getComputerName() + ", installDisk=" + this.getInstallDisk() + ", cpuInfo=" + this.getCpuInfo() + ", ramInfo=" + this.getRamInfo() + ")";
    }
}

