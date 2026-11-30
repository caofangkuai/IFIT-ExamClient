/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.config;

import com.iflytek.utp.commons.util.ApiRequestUtil;
import java.util.Map;

public class MkConfig {
    public static String AppKey;
    public static String AppSecret;
    public static String ServiceUrl;
    public static String SsoUrl;
    public static String ApiRootUrl;
    public static String AuthStage;
    public static String ClientType;
    public static String SsoExtInfo;
    public static String ApiExtInfo;
    public static String Ip;
    public static String FileServiceAppKey;
    public static String FileServiceAppSecret;
    public static String FileServiceUploadUrl;
    public static String FileServiceUrl;
    public static String IdataAppKey;
    public static String AcountSuffix;
    public static String AcountPrefix;
    public static String LocalMac;
    public static int uploadTimeOut;
    public static String serInformation;
    public static String supportResumeProduct;
    public static String LoginType;
    public static String GetUserInfoUrlKey;
    public static String ValidateUserUrlKey;
    public static String ValidateAccountKey;
    public static String ValidatePasswordKey;
    public static String examClientType;
    public static String apiPrefix;
    public static String apiconfigHost;
    public static int apiconfigHttpPort;
    public static int apiconfigHttpsPort;
    public static String apiconfigPublicKey;
    public static String Token;
    public static ApiRequestUtil ApiRequestUtil;
    public static String webUrl;
    public static String firstLoad;
    public static String AuthOverTime;
    public static String DogOverTime;
    public static Boolean IsAuthBindState;
    public static String AuthBindSchoolName;
    public static String ActSerProCode;
    public static String ActSerUrl;
    public static String ActivateCode;
    public static String DogKey;
    public static String DogId;
    public static String ClientAuthType;
    public static String JumpPlatformBackUrl;
    public static String CurLoginTgt;
    public static String MachineId;
    public static String jkptHelpUrl;
    public static Map<String, String> GradeMap;
    public static String currUserName;
    public static String loginDeviceId;
    public static String ossTokenUrl;
    public static String ossEndpoint;
    public static String ossBucketForFile;
    public static String ossBucketForLog;
    public static boolean actInitState;
    public static boolean largeSeatNum;
    public static Map<String, String> LocalMacMap;
    public static String periodType;
    public static String answerUploadType;
    public static String choosePeriodType;
    public static String choosePhaseCode;
    public static String authApplyFor;
    public static String authToken;
    public static boolean isOverdue;
    public static String isIsOverdueType;
    public static String computerName;
    public static String authSalesExtTime;
    public static String dogSalesExtTime;
    public static boolean expiredAccessState;
    public static String ossTokenAppID;
    public static String oosTokenPublicKey;

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MkConfig)) {
            return false;
        }
        MkConfig other = (MkConfig)o;
        return other.canEqual(this);
    }

    protected boolean canEqual(Object other) {
        return other instanceof MkConfig;
    }

    public int hashCode() {
        boolean result = true;
        return 1;
    }

    public String toString() {
        return "MkConfig()";
    }

    static {
        actInitState = false;
        largeSeatNum = false;
    }
}

