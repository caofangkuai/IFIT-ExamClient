// =============================== SSESSION 页面公用配置数据 ===============================
// session存储key值
var SS_CLIENT_TYPE = 'CLIENT_TYPE'; // 客户端type --- win32 / Linux
var SS_CLIENT_INFOS = 'CLIENT_INFOS'; // 客户端key
var SS_EXAM_INFOS = 'EXAM_INFOS'; // 考试信息key
var SS_STU_INFOS = 'STU_INFOS'; // 考生信息key
var SS_STU_CURSTATE = 'STU_CURSTATE'; // 当前考生最新状态
var SS_EXAM_CURSTATE = 'EXAM_CURSTATE'; // 当前考生考试阶段 (对应值在 EXAM_STATE )
var SS_ACT_CURSTATE = 'ACT_CURSTATE'; // 当前试音action状态
var SS_EXAM_BEGINTIME = 'EXAM_BEGINTIME'; // 考试开始时间记录
var SS_EXAM_ENDTIME = 'EXAM_ENDTIME'; // 考试结束时间记录
var SS_EXAM_MODE = 'SS_EXAM_MODE'; // 考试模式(normal---正常模式 resume---断点续考模式)
// 页面公用参数
var SS_CLIENT_INFOS_DATA; // 客户端信息
var SS_EXAM_INFOS_DATA; // 考试信息
var SS_STU_INFOS_DATA; // 考生信息
var SS_CLIENT_TYPE_DATA; // 客户端类型type
var SS_CLIENT_ANTIVIRUS = "ESET:ekrn,360安全卫士:360tray,360杀毒软件:360sd,金山杀毒软件:KANSvr,QQ管家杀毒软件:QQPCRTP,瑞星杀毒软件:rstray,江民杀毒软件:UIHost,诺顿杀毒软件:NPFMntor,卡巴斯基杀毒软件:AVP,百度杀毒软件:BaiduSdSvc,火绒安全:HipsTray"; //需要检查的杀毒防护软件
var STU_AUTHFLAG = 0; // 考生身份状态标识(防作弊验证标识) // 0 未开始 // 1 正常 // 2 异常
var STU_AUTHFLAGMAP = {}; // 考生身份状态标识 // key//题号 value//当前题抓拍照片身份校验结果
var EXAMCLIENT_TYPE = 0; //考试客户端类型；0正式版；1单机版体验
var EXAM_SPEECHPATTERN = {"Pattern":2, "ErrorLevel": 0.7 };   //音质检查评测配置，Pattern=1使用AQC30,Pattern=2使用AQC40。

function GET_EXAMCLIENT_TYPE(){
    var clientOpts = JSON.parse(cef.message.getAppConfig());
    if(typeof(clientOpts.ExamClientType) != "undefined"){
        EXAMCLIENT_TYPE = clientOpts.ExamClientType;
    }
}
GET_EXAMCLIENT_TYPE();

function GETSS_EXAM_INFOS_DATA() {
    if (sessionStorage.getItem(SS_EXAM_INFOS)) {
        SS_EXAM_INFOS_DATA = sessionStorage.getItem(SS_EXAM_INFOS);
        SS_EXAM_INFOS_DATA = typeof SS_EXAM_INFOS_DATA == 'string' ? JSON.parse(SS_EXAM_INFOS_DATA) : SS_EXAM_INFOS_DATA;
    }
}
// 获取考试信息
GETSS_EXAM_INFOS_DATA();

function GETSS_STU_INFOS_DATA() {
    if (sessionStorage.getItem(SS_STU_INFOS)) {
        SS_STU_INFOS_DATA = sessionStorage.getItem(SS_STU_INFOS);
        SS_STU_INFOS_DATA = typeof SS_STU_INFOS_DATA == 'string' ? JSON.parse(SS_STU_INFOS_DATA) : SS_STU_INFOS_DATA;
        // 断点续考重置STU_AUTHFLAG
        STU_AUTHFLAG = SS_STU_INFOS_DATA['authFlag'] || STU_AUTHFLAG;
    }
}
// 获取考生信息
GETSS_STU_INFOS_DATA();

// 获取客户端信息
function GETSS_CLIENT_INFOS_DATA() {
    if (sessionStorage.getItem(SS_CLIENT_INFOS)) {
        SS_CLIENT_INFOS_DATA = sessionStorage.getItem(SS_CLIENT_INFOS);
        SS_CLIENT_INFOS_DATA = typeof SS_CLIENT_INFOS_DATA == 'string' ? JSON.parse(SS_CLIENT_INFOS_DATA) : SS_CLIENT_INFOS_DATA;
    }
}
// 获取客户端信息
GETSS_CLIENT_INFOS_DATA();

// 获取客户端运行平台类型
function GETSS_CLIENT_TYPE_DATA() {
    SS_CLIENT_TYPE_DATA = navigator.platform;
    return SS_CLIENT_TYPE_DATA;
}
GETSS_CLIENT_TYPE_DATA();

// 获取音质评测配置
function GET_EXAM_SPEECHPATTERN() {
    if(SS_EXAM_INFOS_DATA && SS_EXAM_INFOS_DATA.speechPattern){
        EXAM_SPEECHPATTERN = JSON.parse(SS_EXAM_INFOS_DATA.speechPattern);
    }
}
GET_EXAM_SPEECHPATTERN();

// =============================== PATH ===============================
// 路径
var PATH_SOURCE; // 考试机存放数据根路径
var PATH_COMMON_MEDIA; // 通用音频地址
var PATH_ANSWER; // 答卷路径
var PATH_PAPER; // 试卷路径
var UT_PATH_PAPER; // 加密试卷路径
var PATH_ANSWERZIP; // 答卷压缩包路径

// 获取考试机数据根路径
function GETPATH_SOURCE() {
    // 数据存放在考试机根路径的上一层
    if (SS_CLIENT_TYPE_DATA == 'Win32') {
        PATH_SOURCE = cef.message.getExePath().substring(0, cef.message.getExePath().lastIndexOf("\\"));
        return PATH_SOURCE;
    }else {
        PATH_SOURCE = cef.message.getExePath()+"\\..";
        return FilePath.formatLinuxPath(PATH_SOURCE);
    }
}

// 获取答卷存放路径
function GETPATH_ANSWER() {
    PATH_ANSWER = GETPATH_SOURCE() + '\\Temp\\answer\\';
    if (SS_CLIENT_TYPE_DATA == 'Win32') {
        return PATH_ANSWER;
    }else {
        return FilePath.formatLinuxPath(PATH_ANSWER);
    }
}

// 获取考试试卷路径
function GETPATH_PAPER() {
    if(EXAMCLIENT_TYPE == 1){
        PATH_PAPER = GETPATH_SOURCE() + '\\Temp\\paper\\paper\\';
    }else{
        PATH_PAPER = GETPATH_SOURCE() + '\\Temp\\paper\\';
    }
    if (SS_CLIENT_TYPE_DATA == 'Win32') {
        return PATH_PAPER;
    }else {
        return FilePath.formatLinuxPath(PATH_PAPER);
    }
}

// 获取考试加密试卷路径
function GET_UT_PATH_PAPER() {
    return UT_PATH_PAPER = SS_CLIENT_TYPE_DATA == 'Win32'? "ut://Temp.paper.paper.upk" : "ut://upk.client.iflytek.com/paper?"
}

// 获取答卷压缩包路径
function GETPATH_ANSWERZIP() {
    PATH_ANSWERZIP = GETPATH_SOURCE() + '\\ExamData\\kdxf\\' + SS_EXAM_INFOS_DATA.taskId + '\\' + SS_STU_INFOS_DATA.batchNum + '\\' + SS_STU_INFOS_DATA.examineeId + '\\' + SS_STU_INFOS_DATA.examineeId + '.oef';
    if (SS_CLIENT_TYPE_DATA == 'Win32') {
        return PATH_ANSWERZIP;
    }else {
        return FilePath.formatLinuxPath(PATH_ANSWERZIP);
    }
}

// 获取考试机通用音频路径
function GETPATH_COMMON_MEDIA() {
    PATH_COMMON_MEDIA = cef.message.getExePath() + "\\packages\\media\\";
    if (SS_CLIENT_TYPE_DATA == 'Win32') {
        return PATH_COMMON_MEDIA;
    }else {
        return FilePath.formatLinuxPath(PATH_COMMON_MEDIA);
    }
}

//  =============================== STATUS =============================== 

// 考生状态码
var STU_STATE = {
    default: 0, // 默认状态
    upsuccess: 1, //启动成功
    auditioning: 2, //试音中 ---- 进入准备页面
    downpaper: 3, // 正在下载试卷
    downpaperFail: 4, // 试卷下载失败
    ready: 5, //准备就绪
    answering: 6, //作答中 ---- message中展示具体每一题题号
    uploading: 7, //答卷包上传中
    uploadfail: 8, // 上传失败
    abnormal: 9, //语音异常
    finish: 10, //考试完成
    failure: 99, //考试失败，考试异常
}

// 考试阶段
var EXAM_STATE = {
    lock: 0, // 锁定考试机
    prepare: 1, // 准备阶段
    exam: 2, // 开始考试
    finish: 3 // 考试完成
}

//  =============================== common handle ===============================
// 禁用页面拖拽事件
function forbidDrag() {
    document.addEventListener("dragover", function (event) {
        event.preventDefault(); //禁止浏览器默认行为
        return false; //禁止浏览器默认行为
    }, false);
    document.addEventListener("drop", function (event) {
        event.preventDefault(); //禁止浏览器默认行为
        return false; //禁止浏览器默认行为
    }, false);
}
forbidDrag();

// 清空考试临时数据
function clearStuDir(callback) {
    // 文件夹操作插件
    ExamCefPln.initShell(function (pln) {
        async.waterfall([function(flowback) {
            pln.DeleteFiles({
                "filePath": GETPATH_ANSWER()
            }, function (data) {
                console.log("清空答卷包临时文件夹：" + data);
                data = JSON.parse(data);
                if (data.result) {
                    flowback();
                } else {
                    if (callback)
                        callback(false);
                }
            });
        }, function(flowback) {
            pln.DeleteFiles({
                "filePath": GETPATH_PAPER()
            }, function (data) {
                console.log("清空试卷包临时文件夹：" + data);
                data = JSON.parse(data);
                if (data.result) {
                    flowback();
                } else {
                    if (callback)
                        callback(false);
                }
            });
        }],function(err, result) {
            if (callback)
                callback(true);
        })
    })
}

// 自适应屏幕分辨率缩放
function resizeScale() {
    // 标准高度
    var standardHeight = 768;
    // 获取当前宽高分辨率
    var screenHeight = window.screen.height;
    var scaleRatio = screenHeight / standardHeight;
    var container = $(".wrapper");
    container.css('transform', 'scale('+ scaleRatio +')');
}
// 首次展示执行分辨率校准
resizeScale();
window.onresize = function() {
    resizeScale();
}