/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.common;

import java.io.File;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.system.ApplicationHome;

public class Constants {
    private static final Logger LOGGER = LoggerFactory.getLogger(Constants.class);
    public static String SYSTEM;
    public static String ENGINE_SUFFIX;
    public static String SYSTEM_WIN;
    public static String SYSTEM_LINUX;
    public static long TOTAL_LENGTH;
    public static final Integer CLIENT_TYPE_WINDOWS;
    public static final Integer CLIENT_TYPE_GUOCHANHUA;
    public static final String DEFAULT_CHARSET = "UTF-8";
    public static final String TASK_SOURCE_SUFFIX = "oec";
    public static final String EXAMINEE_ANSWER_SUFFIX = ".oef";
    public static final String PAPER_SUFFIX = ".oee";
    public static final String PAPER_ITEM_ZIP_NAME = "paperitem.zip";
    public static final String SUPER_ADMIN_VENUECODE = "-1";
    public static final String EXAM_CODE_MAX_WARNING = "\u8003\u8bd5\u673a\u7f16\u53f7\u5df2\u8fbe\u6700\u5927\u503c\uff01";
    public static final String[] AUDIO_ABNORMAL;
    public static final String EXAM_SERVER_IP = "ExamServerIP";
    public static final String EXAM_INSTALL_PATH = "ExamInstallPath";
    public static final String AUTH_CODE = "authCode";
    public static final String AUTH_TYPE = "authType";
    public static final String BIND_SCHOOL = "bindSchool";
    public static final String EXPIRE_TIME = "expireTime";
    public static final String ANSWER_WORD_PREFIX = "a2f918118e1248aaa4bce7789a8b9fcd";
    public static final String EXAMCLIENT_CMD_CHANNEL = "CoreCmdList";
    public static final String EXAMCLIENT_CMD_UPGRADE = "GetUpgradeInfoCmd";
    public static final String EXAMCLIENT_CMD_VERSION = "GetVersionInfoCmd";
    public static final String EXAM_MK_DEFAULTPAPERPSW = "55555555";
    public static final String IMPORT_MK_PACKAGE = "ZmzxMDYMMDQ2UWYxYTQ3NTA5MDQyOTY0MjRkNGM5YTg";
    public static final String PINCODEICON = "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAABgAAAASCAYAAAE26y4IAAAAAXNSR0IArs4c6QAAAERlWElmTU0AKgAAAAgAAYdpAAQAAAABAAAAGgAAAAAAA6ABAAMAAAABAAEAAKACAAQAAAABAAAAGKADAAQAAAABAAAAEgAAAACohW0MAAAC8klEQVQ4EY1UTUgVURT+7rx5PiuUVFA0NVLLwkoKIeuFSrSLglpl2CIIciOWC1dKOxMXURQYCEZQSQQuXGRQhJFPTIjSfkQJtTJNS/OH/Hk/cztnxnFm9A164HL/vvOdc8895wiwVAYlTwovHpap2LFd0LZapg/9kZKHMCEQYhx8klcfMm54w8qT84AOG6r18h4vByRO5jIRM6/I3U4Nw9MST3t1JdK4GnwMiVIToM8+b4YweR0XtFml6vkmMfDbunbXuBfQLNjKak9deFo3PlTjdRpfBzUOmESxe9raJzG1AHz/C7wblegekbj+3LJU7leg2smStgFnmsKIjwWykwTe/5QIVDogZIEDvCLF2QIc3FivwAcCJ8eJ1cAxxAg5fROC4R5CppqKUWeBFtyKuaBW+7Uf5X6n2agKQGkWglD4IWul5pn1UMcdfaUDXduuoX8CmFk0otU1bH2+qehQGJyUaH4bwd4UgY9jElt9gH+XkUZRFRK2AKoH+DIu0dStIYdCmxZvQo3ZYaGIwnrjlAd5aQKPyjy6khNOhBzb5Djr+GxzBBNzUs/qXzRfK7Zx0p8JtSo01VmhJtqVLHVrxXnUEFAyBNeXGg73VhUriecOKg5rFnzzK/a4tU/DzdfadFhV8ym7Q2PdlWrqRh5t3oSBZEOFt8PjKqdcNPKOrxKNa2puYl7iXxDIot+xy5VjCk7sdp7pnMTtmqMlOQI+VcELajHzyxIXCxREqFBeDXKSScxQWV4qVOAh3sPpTnK7cdsX2o+B2SWg7bOGiiIFY3PA5ScRdFF9876OUieWWtzsIjA4Cdx541IKROn6gvZ+iSOZ1CAocTkHl0LA/R4ND2gcz1JQf9oDjXgFuejjZ7iI6wvOHxJYoLbOhCzssennvhQghgw3dmlo+2Q0Yhd+eHC0Npc8OFCQud6LXKrRvFSB5Qj0kU8Vtd+25+a1M0FETW2ug8CIbDFY9SYWaqAHl2zYyNxcNc/1Dio7EOOtRoMY/Q9K9TT275Y7wQAAAABJRU5ErkJggg==";

    public static Integer getClientType() {
        return SYSTEM_WIN.equals(SYSTEM) ? CLIENT_TYPE_WINDOWS : CLIENT_TYPE_GUOCHANHUA;
    }

    static {
        SYSTEM_WIN = "windows";
        SYSTEM_LINUX = "linux";
        TOTAL_LENGTH = 0L;
        CLIENT_TYPE_WINDOWS = 1;
        CLIENT_TYPE_GUOCHANHUA = 2;
        String os = System.getProperty("os.name");
        LOGGER.info("\u542f\u7528\u9ed8\u8ba4\u914d\u7f6e\u7cfb\u7edf\u73af\u5883... " + os);
        if (os.toLowerCase().startsWith("win")) {
            SYSTEM = SYSTEM_WIN;
            ENGINE_SUFFIX = ".dll";
        } else if (os.toLowerCase().startsWith("linux")) {
            ENGINE_SUFFIX = ".so";
            SYSTEM = SYSTEM_LINUX;
        } else {
            ENGINE_SUFFIX = ".so";
            SYSTEM = SYSTEM_LINUX;
        }
        AUDIO_ABNORMAL = new String[]{"1003", "1008", "1012", "1013", "1014"};
    }

    public static class paperMode {
        public static final String NORMAL = "13001";
        public static final String LISTEN = "13002";
        public static final String ORAL = "13003";
        public static final String SPECIAL = "13004";
    }

    public static class PersonalPaperType {
        public static final String SYS_PAPER = "0";
        public static final String DYNAMIC_PAPER = "1";
        public static final String CUSTOM_PAPER = "2";
    }

    public static class PlanPaperAuth {
        public static final int Noauth = 0;
        public static final int Normal = 1;
        public static final int Charge = 2;
        public static final int Overdue = 3;
        public static final int Forbidden = 4;
    }

    public static class AnswerUploadType {
        public static final String Oss = "0";
        public static final String Api = "1";
    }

    public static class PeriodType {
        public static final String Base = "0";
        public static final String Primary = "1";
        public static final String Junior = "2";
        public static final String Senior = "3";
    }

    public static class UsageType {
        public static final String PinCode = "1";
        public static final String general = "0";
    }

    public static class MachineBindSchoolStatus {
        public static final int WEIBANGDING = 1601;
        public static final int YISHOUQUAN = 1602;
        public static final int WEISHOUQIAN = 1603;
    }

    public static class EnumDongleState {
        public static final int UnAuthorized = 1;
        public static final int Disabled = 2;
        public static final int Overdue = 3;
        public static final int UnActivated = 4;
        public static final int Normal = 5;
    }

    public static class AuthType {
        public static final String dongle = "dongle";
        public static final String activationCode = "activationCode";
    }

    public static class DogAuthErrorCode {
        public static final Integer notInserted = 11;
        public static final Integer inconsistentType = 12;
        public static final Integer expire = 13;
        public static final Integer disable = 14;
        public static final Integer unauthorized = 15;
        public static final Integer other = 16;
    }

    public static class AuthCodeAuthErrorCode {
        public static final Integer notActive = 21;
        public static final Integer expire = 22;
        public static final Integer other = 23;
    }

    public static class ActivateResultStatus {
        public static final Integer WUXIAO = 0;
        public static final Integer YIJIHUO = 1;
        public static final Integer CHENGGONG = 2;
    }

    public static class SeviceActivationStatus {
        public static final Integer WEIJIHUO = 1501;
        public static final Integer YIJIHUO = 1502;
        public static final Integer YISHIXIAO = 1503;
        public static final Integer YIJINYONG = 1504;
    }

    public static class MkLoginType {
        public static final String phone = "login_mobile";
        public static final String loginname = "login_name";
        public static final String email = "login_email";
    }

    public static class MkTaskState {
        public static final String WEIJIESHOU = "0";
        public static final String WEIXIAFA = "1";
        public static final String WEIKAOSHI = "22";
        public static final String YIXIAZAI = "23";
        public static final String KAOSHIZHONG = "3";
        public static final String DAISHANGCHAUN = "38";
        public static final String PINGCEZHONG = "4";
        public static final String YIWANCHENG = "5";
        public static final String YIFABU = "6";
        public static final String YIBAOBGAO = "7";
        public static final String GUOQIJIESU = "98";
        public static final String QIKAO = "99";
        public static final String SHANCHU = "100";
        public static final String K_WEIXIAZAI = "200";
        public static final String K_KEXUKAO = "300";
    }

    public static class MkSourcePlanType {
        public static final Integer CITY = 5;
        public static final Integer CENTER = 4;
        public static final Integer PLAN = 3;
        public static final Integer MOCK = 2;
        public static final Integer TASK = 1;
    }

    public static class MkApiErrorState {
        public static final Integer UNKNOWN = -1;
        public static final String TIPS = "QM-1000";
        public static final Integer INVALID_PARAMETER = 1001;
        public static final Integer NOTLOGGEDIN = 1002;
        public static final String UNAUTHORIZED = "QM-1003";
        public static final Integer DATAERROR = 1004;
        public static final Integer EXTERNAL = 1005;
        public static final String EMPTY_RESPONSE = "QM-EMPTY";
    }

    public static class MkSsoErrorState {
        public static final Integer VOUCHER = 1002;
        public static final Integer MANYTIMES = 2002;
        public static final Integer FROZEN = 2003;
        public static final Integer ORDINARY = 2004;
        public static final Integer UNBOUND = 2005;
        public static final Integer VALIDATIONFAIL = 2006;
        public static final Integer OVERTIME = 2007;
        public static final Integer BEOVERDUE = 2008;
        public static final Integer USERNOTEXIST = 2009;
        public static final Integer CYPASSERROR = 2010;
        public static final Integer KEYVALUEERROR = 2011;
    }

    public static class MkUsageType {
        public static final Integer DONGLE = 0;
        public static final Integer PASSCODE = 1;
    }

    public static class AiResResultState {
        public static final Integer SUCCESS = 200;
        public static final Integer FAIL = 500;
    }

    public static class MkSsoResultState {
        public static final String OK = "1";
        public static final String FAIL = "0";
    }

    public static class MkApiSerUrl {
        public static final String CONFIG_LISTINFO = "/config/list/info";
        public static final String USER_GETLOGINUSER = "/jk/user/user/loginUser";
        public static final String COMDATA_CHECKDONGLE = "/jk/ems/comdata/checkDongle";
        public static final String TESTTASK_LISTTESTTASKCLIENT = "/jk/ems/testtask/listTestTaskClientV2";
        public static final String USER_LISTTEACHERCLASS = "/jk/user/user/list/teacherClass";
        public static final String TESTTASK_GETPAPERINFOFORTASK = "/jk/ems/testtask/getPaperInfoForTaskClientV2";
        public static final String TESTTASK_GETTESTTASKDETAILCLIENT = "/jk/ems/testtask/getTestTaskDetailClient";
        public static final String EXAM_LISTTASKSTUDENTSINFO = "/jk/ems/exam/listTaskStudentsInfo";
        public static final String EXAM_UPDATETASKEXAMINEES = "/jk/ems/exam/updateTaskExaminees";
        public static final String TESTTASK_UPDATETESTTASKSTATECLIENT = "/jk/ems/testtask/updateTestTaskStateClient";
        public static final String COMDATA_LISTAREASBYPARENTID = "/jk/ems/comdata/listAreasByParentId";
        public static final String COMDATA_UPDATEDONGLETOACTIVATE = "/jk/ems/comdata/updateDongleToActivate";
        public static final String COMDATA_GETDONGLEINFO = "/jk/ems/comdata/getDongleInfo";
        public static final String TESTTASK_SAVEBINDMAC = "/jk/ems/testtask/saveBindMac";
        public static final String CONFIG_GETEXAMUPLOADPATH = "/jk/user/config/getExamUploadPath";
        public static final String EXAM_UPDATERECORDEXAMSTATE = "/jk/ems/exam/updateRecordExamState";
        public static final String EXAM_DELETETASKEXAMINEES = "/jk/ems/exam/deleteTaskExaminees";
        public static final String EXAM_UPDATEEXAMSTUDENTCOUNT = "/jk/ems/exam/updateExamStudentCount";
        public static final String CONFIG_GETSERVERTIME = "/jk/user/config/serverTime";
        public static final String USER_GETSCHOOL = "/jk/user/user/getSchool";
        public static final String TESTTASK_CHECKTESTTASKUPLOAD = "/jk/ems/testtask/checkTestTaskUpload";
        public static final String TESTTASK_LISTEXAMCLIENTICON = "/jk/ems/testtask/listExamClientIcon";
        public static final String EXAM_UPLOADEXAMSTUDENTLIST = "/jk/ems/exam/uploadExamStudentList";
        public static final String CODE_ACTIVE = "/sn/code/active";
        public static final String MACHINE_AUTH = "/sn/machine/auth";
        public static final String MACHINE_TOKEN = "/sn/machine/token";
        public static final String AUTHCODE_BIND_AUTH = "/jk/auth/authcode/bind/auth";
        public static final String DONGLE_GETMACHINETOKEN = "/jk/ems/dongle/getMachineToken";
        public static final String AUTHCODE_BIND_SCHOOL = "/jk/auth/authcode/bind/school";
        public static final String PAPER_USAGE_INFO = "/jk/ems/testtask/getPaperUsageForClientV2";
        public static final String PAPER_UPDATA_INFO = "/jk/res/res/paper/v2/listPaperVersion";
        public static final String CONFIG_SERVERTIME = "/jk/user/config/serverTime";
        public static final String LIST_TASK_PAPER_AUTH = "/jk/ems/testtask/listTaskPaperAuth";
        public static final String EMS_CHECKEXPIREDACCESS = "/jk/ems/ems/checkExpiredAccess";
        public static final String EXAM_GETTASKPROCESSINGINFO = "/jk/ems/exam/getTaskProcessingInfo";
        public static final String RESMAKE_CONVERTERITEM = "/jk/resmake/paperitem/converterItem";
        public static final String RESMAKE_CONVERTERSCHEMA = "/jk/resmake/paperTemplate/converter2Schema";
        public static final String RESMAKE_CONVERTERASSESSMENTTEST = "/jk/resmake/paperTemplate/converter2AssessmentTest";
        public static final String SRS_URL_TICKET = "/jk/user/user/sts/url/ticket";
        public static final String EMS_FINDCONTENTBYITEMIDS = "/jk/ems/v1/item/findByIds";
        public static final String EMS_FINDPAPERTEMPLATEBYCODE = "/jk/ems/v1/paperTemplate/findByCode";
        public static final String EMS_FINDTEMPLATEBYRESID = "/jk/ems/v1/paperTemplate/findTemplateByResId";
        public static final String EMS_FINDBYIDS = "/jk/ems/v1/paper/findByIds";
    }

    public static class MkconfigCommKey {
        public static final String CONFIGPUBLICKEY = "MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAIfwvE/OBhduAdTTcMFqP1BPQNDeo/jaVa7mRq64s8grSEknhFnARm76wO5Whlv4Wl+aSTnMOqoxwsC+JJPEaiECAwEAAQ==";
        public static final String RSA_PRIVATE_KEY_VALUE = "MIIBVAIBADANBgkqhkiG9w0BAQEFAASCAT4wggE6AgEAAkEAh/C8T84GF24B1NNwwWo/UE9A0N6j+NpVruZGrrizyCtISSeEWcBGbvrA7laGW/haX5pJOcw6qjHCwL4kk8RqIQIDAQABAkA9ggJihZCiB0dS2by59u3g04s7NpGwpnGAanbu1WmbFrj9Y21yZ9cslyqy5bOiSVsq1lDwtMduW8JMuAGHLZOVAiEAytAzfnucPSs1p0OD509Y1KKwC4I7lS3rLysWE6EPba8CIQCrlwt/fCSXo7vIVVv873Ogmk8axQs6WKu3n8E0NFXpLwIgTNMK/nliWIVaoI5hk6gp1Pn/R4zAdyTatpZSmYLj7j8CIQClq5RiZk4+SswHxMKoF9mf+tzdj9ojX3GMPSahbNZ16QIgTBgz4HxDUtJq0Rg2vVCzH/Xe3hZR9f+hdaXkDDSd1QM=";
        public static final String SSOPUBLICKEY = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDM2AagPHOR7o+IT1kCEC2V9tU01ZesQiGd2KebFGXhhsAWKmdxtV5750IsSvSUugES7eTrAPx1FyPywjXKQZh25xA+qQTClSK3LXVPZv8ZWAmDlvF8bNLJRG6MK7X0AAqcHGV3I2pX4nC+8H5/57vsHw6Jk3NMi9R1DgH+shttyQIDAQAB";
        public static final String CLIENT_INFO = "client=ems&version=v1.0";
        public static final String AESKEY = "efe19b7f6d824362";
        public static final String DEFAULTPAPERRESOURCECODE = "025bae47-2ef6-4b90-9d2f-6c0753cc56b5";
        public static final String DEFAULTPAPERRESOURCEPS = "k4aM8AGK4oJd3yEUz7FZDDQ05dTVw21y+6a1kfrvG6+pe1YvEikezmwBNapv4plX";
    }

    public static class AssignRegulationType {
        public static final Integer MODULO = 0;
        public static final Integer ORDER = 1;
        public static final Integer RANDOM = 2;
    }

    public static class ClientName {
        public static final String CLIENT_NAME_LINUX = "com.iflytek.ustp.examclient.deb";
        public static final String CLIENT_NAME_LINUX_XX = "com.iflytek.ustp.examclientxx.deb";
        public static final String CLIENT_NAME_DEPLOY_LINUX = "ExamClient_Setup.zip";
        public static final String CLIENT_NAME_LINUX_INC = "ExamClient_Inc.zip";
        public static final String CLIENT_NAME_PREFIX = "ExamClient_Setup_";
        public static final String CLIENT_NAME_SUFFIX_EXE = ".exe";
        public static final String CLIENT_NAME_SUFFIX_UPDATE = ".update";
        public static final String CLIENT_NAME_SUFFIX_PATCH = ".patch";
    }

    public static class CacheKey {
        public static final String APP_CONFIG = "appConfig";
        public static final String ECP_STATE = "ecpState";
        public static final String EXAM_STATE = "examState";
        public static final String EXAM_ANSWER_PROGRESS = "examAnswerProgress";
        public static final String EXAM_CLIENT_INFO = "examClientInfo";
        public static final String BATCH_IDENTITY = "batchIdentity";
        public static final String HEARTBEAT_SUFFIX = "_Connection";
        public static final String TOKEN_SUFFIX = "_token";
        public static final String UTM_ADDRESS_SUFFIX = "_utmAddress";
        public static final String UTM_UPLOAD_SUFFIX = "_utmUpload";
        public static final String CLIENT_VERSION = "ClientVersion";
        public static final String PAPER_GOURP = "_paperGroup";
        public static final String RECOVER_EXAMINEES = "recoverExaminees";
        public static final String ENVIRONMENT = "environment_";
        public static final String ENVIRONMENT_PATTERN = "environment_*";
        public static final String EXAMCLIENT_SILENCE = "examClientSilence";
        public static final String ENVIRONMENT_PREPARE = "_prepare";
        public static final String ENVIRONMENT_BEGIN = "_begin";
        public static final String ENVIRONMENT_END = "_end";
        public static final String BACKUP_PATH = "backupPath";
        public static final String TASK_CONFIGURATIONS = "task_configurations";
        public static final String TASK_EXAMINEELOGINED_LIST = "taskExamineeLoginedList";
        public static final String TASK_EXAMPHASE = "task_examphase";
        public static final String LOCAL_ALLCLIENT = "local_allclient";
        public static final String TASK_MODULES_MD5 = "cuurenttaskmodulesmd";
        public static final String OSS_TOKEN_DATA = "oss_token_data";
    }

    public static class FlowState {
        public static final Integer DEFAULT = 0;
        public static final Integer CLIENT_SUCCESS = 1;
        public static final Integer TESTING = 2;
        public static final Integer DOWN_PAPER = 3;
        public static final Integer DOWN_PAPER_FAIL = 4;
        public static final Integer READY = 5;
        public static final Integer ANSWERING = 6;
        public static final Integer UPLOADING = 7;
        public static final Integer UPLOAD_FAIL = 8;
        public static final Integer ABNORMAL = 9;
        public static final Integer FINISH = 10;
        public static final Integer FAILURE = 99;
    }

    public static class EnvironmentConstants {
        public static final String DEFAULT_TASKID = "1000";
        public static final String DEFAULT_PAPER_PS = "55555555";
        public static final String DEFAULT_TASK_DIR = ResourceContants.RESOURCE_KDXF + File.separator + "1000";
        public static final String DEFAULT_TASK_FILE = ResourceContants.RESOURCE_KDXF + File.separator + "1000" + File.separator + "Task.db3";
        public static final String DEFAULT_ZIPFILE = ResourceContants.RESOURCES_ROOT + File.separator + "1000" + ".zip";
        public static final String EXAMINEES_DIR = ResourceContants.RESOURCE_KDXF + File.separator + "1000" + File.separator + "Examinees";
    }

    public static class ResumeState {
        public static final Integer DEFAULT = 0;
        public static final Integer RESUME = 1;
    }

    public static class StartupState {
        public static final String IS_START_UP = "isStartUp";
        public static final Integer DEFAULT = 0;
        public static final Integer STARTUP = 1;
    }

    public static class UploadFlag {
        public static final Integer DEFAULT = 0;
        public static final Integer UPLOADED = 1;
        public static final Integer UPLOADPHOTO = 2;
    }

    public static class Enabled {
        public static final Integer DISALLOWED = 0;
        public static final Integer ALLOWED = 1;
    }

    public static class Origin {
        public static final Integer NORMAL = 0;
        public static final Integer ABNORMAL = 1;
    }

    public static class PaperType {
        public static final Integer UN_IMPORT = 0;
        public static final Integer IMPORTED = 1;
    }

    public static class LoginType {
        public static final Integer OFFLINE = 0;
        public static final Integer ONLINE = 1;
    }

    public static class ArrangeCategory {
        public static final String WEEK = "1";
        public static final String FIXED = "2";
    }

    public static class RecoveryStatus {
        public static final String SUCCESS = "1";
        public static final String FAILED = "2";
    }

    public static class ResultState {
        public static final Integer DEFAULT = 0;
        public static final Integer ABANDON_EXAM = 1;
        public static final Integer RE_EXAMINE = 2;
        public static final Integer RECOVER_EXAM = 3;
        public static final Integer SUCCEED_EXAM = 4;
        public static final Integer SOUND_NORMAL_EXAM = 5;
        public static final Integer CHANGE_BATCH_EXAM = 6;
    }

    public static class StuState {
        public static final Integer UN_EXAM = 0;
        public static final Integer MISS_EXAM = 1;
        public static final Integer SUCCESS_EXAM = 2;
        public static final Integer FAIL_EXAM = 3;
        public static final Integer RECOVER_EXAM = 4;
    }

    public static class ExamResultFlag {
        public static final Integer DEFAULT = 0;
        public static final Integer ABANDON_EXAM = 1;
        public static final Integer RE_EXAMINE = 2;
        public static final Integer RECOVER_EXAM = 3;
        public static final Integer SUCCEED_EXAM = 4;
    }

    public static class ExamState {
        public static final Integer DEFAULT = 0;
        public static final Integer EXAM_SUCCESS = 1;
        public static final Integer EXAM_FAIL = 2;
        public static final Integer AUDIO_ABNORMAL = 3;
    }

    public static final class ResourceContants {
        public static final String ROOT_PATH = new ApplicationHome().getDir().getParent();
        public static final String APP_CONFIG_FILE = ROOT_PATH + File.separator + "shell" + File.separator + "packages" + File.separator + "app.json";
        public static final String RESOURCES_ROOT = ROOT_PATH + File.separator + "ExamData";
        public static final String RESOURCES_TEMP = RESOURCES_ROOT + File.separator + "Temp";
        public static final String RESOURCES_RECOVER_ANSWER = RESOURCES_ROOT + File.separator + "Temp" + File.separator + "RecoverAnswer";
        public static final String RESOURCES_PLAY_BACK_ANSWER = RESOURCES_ROOT + File.separator + "Temp" + File.separator + "PlayBack";
        public static final String RESOURCE_TASKTEMP = RESOURCES_ROOT + File.separator + "TaskTemp";
        public static final String RESOURCE_KDXF = RESOURCES_ROOT + File.separator + "kdxf";
        public static final String RESOURCE_PAPERLIST = RESOURCES_ROOT + File.separator + "PaperList";
        public static final String RESOURCE_HISTORY = RESOURCES_ROOT + File.separator + "History";
        public static final String TOOLS_PATH = ROOT_PATH + File.separator + "Tools";
        public static final String RESOURCES_UTINSTALLER = TOOLS_PATH + File.separator + "Deploy";
        public static final String RESOURCES_CLIENT_SETUP = RESOURCES_UTINSTALLER + File.separator;
        public static final String RESOURCE_MKTEMPLATE = RESOURCES_ROOT + File.separator + "Template";
        public static final String RESOURCE_EXAMTYPEICON = RESOURCES_ROOT + File.separator + "ExamTypeIcon";
        public static final String UPDATE_ROOT = ROOT_PATH + File.separator + "Bin" + File.separator + "Upgrade";
        public static final String UPDATE_PRODUCT_EXE_PATH = UPDATE_ROOT + File.separator + "UpdateProduct.exe";
        public static final String UPDATE_INI = UPDATE_ROOT + File.separator + "auc.ini";
        public static final String UPDATE_JSON = ROOT_PATH + File.separator + "Bin" + File.separator + "upgrade" + File.separator + "update.json";
        public static final String CHMFILE_PATH = TOOLS_PATH + File.separator + "ChmFile" + File.separator + "\u4ea7\u54c1\u5e2e\u52a9\u6587\u6863.chm";
        public static final String LAUNCH_PATH = ROOT_PATH + File.separator + "Bin" + File.separator + "USTP_LAUNCH.exe";
    }

    public static class BatchState {
        public static final Integer DEFAULT = 0;
        public static final Integer PREPARE = 1;
        public static final Integer EXAMING = 2;
        public static final Integer EXAMED = 3;
    }

    public static class TaskStatus {
        public static final Integer DEFAULT = 0;
        public static final Integer EXAMING = 1;
        public static final Integer EXAMED = 2;
        public static final Integer EXAM_RECOVERED = 3;
    }

    public static class FwAndAsStatus {
        public static final String OPEN_TXT = "\u5f00\u542f";
        public static final String CLOSE_TXT = "\u672a\u5f00\u542f";
        public static final Integer OPEN_INT = 1;
        public static final Integer CLOSE_INT = 0;
    }

    public static class SectionSync {
        public static final String UNSYNC_TYPE = "1";
        public static final String SYNC_TYPE = "2";
    }

    public static class ProductType {
        public static final String SIMULATION = "Simulation";
        public static final String PRIMARY = "Primary";
        public static final String FORMAL = "Formal";
    }

    public static class UtmValue {
        public static final String CLIENT_TYPE_VALUE = "1";
        public static final Integer RESPONSE_SUCCESS_CODE = 200;
        public static final String SUCCESS_CODE = "1000";
        public static final String UTM_VERIFYYCODE_URL = "/user/verificationCode";
        public static final String UTM_LOGIN_URL = "/user/login";
        public static final String UTM_LIST_URL = "/task/lists";
        public static final String UTM_TASK_DOWNLOAD_URL = "/task/downloadGet";
        public static final String UTM_PAPER_DOWNLOAD_URL = "/paper/downloadPost";
        public static final String UTM_UPLOAD_ANS_URL = "/task/answer/upload";
        public static final String UTM_UPLOAD_PROGRESS = "/progress";
        public static final String UTM_CHECK_ENVIRONMENT_LIST_PLANS_URL = "/checkEnvironment/listPlans";
        public static final String UTM_CHECK_ENVIRONMENT_LIST_URL = "/checkEnvironment/listPlanOrgs";
        public static final String UTM_CHECK_ENVIRONMENT_ROOM_URL = "/checkEnvironment/listPlanExamRooms";
        public static final String UTM_CHECK_ENVIRONMENT_UPLOAD_URL = "/checkEnvironment/upload";
        public static final String UTM_LOGIN_TOKEN = "utm-login-token";
        public static final Long UTM_LOGIN_TOKEN_EXPIRE_TIME_ = 2592000000L;
        public static final String JSON_CODE = "code";
        public static final String JSON_MESSAGE = "message";
        public static final String JSON_DATA = "data";
        public static final String JSON_ORG_CODE = "orgCode";
        public static final String JSON_ORG_ID = "orgid";
        public static final String JSON_ORG_ID_UPPER = "orgId";
        public static final String JSON_TASK_ID_LIST = "ids";
        public static final String JSON_PLAN_ID = "planId";
        public static final String JSON_EXAM_ROOM_ID = "examRoomId";
        public static final String JSON_ZIP_MD5 = "md5";
        public static final String EXAMINEE_STATE_LIST = "examineeStateList";
        public static final String EXAM_ROOM_NAME = "examRoomName";
        public static final String EXAM_ROOM_ANSWER = "examRoomAnswer";
        public static final String FILE = "file";
        public static final String PAPER_TEMP_ZIP_NAME = "paperTemp.zip";
        public static final String PAPER_TEMP_FLODER = "paperTemp";
        public static final String TASK_TEMP_ZIP_NAME = "taskTemp.oec";
        public static final String TASK_TEMP_FLODER = "taskTemp";
    }

    public static class FolderName {
        public static final String TEMP_EXAMINEES = "TempExaminees";
        public static final String EXAMINEES = "Examinees";
        public static final String TASK_DB = "Task.db3";
        public static final String CHECK_REPORT_NAME = "checkReport.json";
        public static final String REGISTER = "Register";
        public static final String PHOTOS = "Photos";
        public static final String DEFAULT_JPG = "default.jpg";
        public static final String DESKTOP = "Desktop";
    }

    public static class SocketIO {
        public static final String BROADCAST = "broadcast";
        public static final String HEART_BEAT = "ping";
        public static final String COMMAND = "command";
        public static final String MESSAGE = "message";
        public static final String CLIENT_ID = "ecpKey";
        public static final String ROOM = "room";
        public static final String TYPE = "type";
        public static final String CLIENT = "client";
        public static final String AGENT = "agent";
        public static final String EXAM_CODE = "examCode";
        public static final String EXAM_MSG = "examMsg";
        public static final String CLIENT_SUFFIX = "_ExamClient";
        public static final String ANGENT_SUFFIX = "_Agent";
    }
}

