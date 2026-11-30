var $downloadPaperElements = {
    downloadPaperModule: $('#downloadPaper'), // 下载试卷模块
    downloadStep: $('.test-progress'), // 下载各个阶段
    downloadIng: $('#progress-ing'), // 下载中
    downloadSuccess: $('#progress-success'), // 下载成功
    downloadFail: $('#progress-error'), // 下载失败
    downloadAgainBtn: $('#againBtn'), // 重新下载
}

// 配置数据
var clientOps = JSON.parse(cef.message.getAppConfig()); // 客户端
var baseUrl = clientOps.BaseUrl; // 下载地址

// 下载试卷参数
var downloadUrl = SS_CLIENT_INFOS_DATA.BaseUrl + "/client/downloadPaper?" +
    "ecpKey=" + SS_EXAM_INFOS_DATA.ecpKey +
    "&ecpId=" + SS_EXAM_INFOS_DATA.ecpId +
    "&paperCode=" + SS_STU_INFOS_DATA.paperCode +
    "&examineeId=" + SS_STU_INFOS_DATA.examineeId +
    "&taskId=" + SS_EXAM_INFOS_DATA.taskId +
    "&paperGroupPassword=" + SS_STU_INFOS_DATA.paperGroupPassword;
var curPaper = GETPATH_PAPER() + "paper.upk"; // 下载试卷
var destDir = GETPATH_PAPER(); // 解压试卷目录
// var paperPassword = SS_STU_INFOS_DATA.password; // 压缩试卷密码 --- 解压操作实时计算
var downloadCountLimit = 0; // 下载试卷次数 --- 暂未记录
var downloadStatus = 0; // 下载状态   0 -- 下载中    1 -- 下载成功    2 -- 下载失败
var downEndHandle; // 下载结束事件操作

// 试音阶段同步进行试卷下载, downloadPaper只记录下载状态(downloadStatus), 下载结束逻辑操作(页面展示等)有end_fn传入
function downloadPaper(end_fn) {
    // 重置下载状态
    downloadStatus = 0;
    // 开始下载
    async.waterfall([
        function (callback) {
            var paper_download = {
                "appType": "default",
                "timeout": "60",
                "connecttimeout": "60",
                "retrycount": "2",
                "url": downloadUrl,
                "localFile": curPaper
            }
            // 下载试卷
            ExamCefPln.initHttp(function (pln) {
                pln.download(paper_download, function (data) {
                    console.log('=== 下载试卷包 ===');
                    console.log(data);
                    data = JSON.parse(data);
                    if (data.rncode == 0) {
                        // 下载成功
                        callback(null, {
                            flag: true,
                            msg: '下载成功'
                        });
                    } else {
                        // 下载失败
                        callback(null, {
                            flag: false,
                            msg: '下载失败'
                        });
                    }
                });
            })
        },
        function (temp, callback) {
            if (!temp.flag)
                return callback(null, temp);
            // 校验试卷md5
            ExamCefPln.initFile(function (pln) {
                pln.getMd5(curPaper, function (local_md5) {
                    console.log('=== 本地试卷包md5 ===');
                    console.log(local_md5);
                    getServicePaperMd5(function (serverMD5) {
                        if (local_md5 == serverMD5) {
                            // 解压试卷
                            callback(null, {
                                flag: true,
                                msg: 'md5校验通过'
                            });
                        } else {
                            // 校验失败
                            callback(null, {
                                flag: false,
                                msg: 'md5校验不通过'
                            });
                        }
                    })
                })
            })
        }
    ], function (err, result) {
        console.log('试卷下载流程over')
        console.log(err);
        console.log(JSON.stringify(result));
        if (result.flag) {
            // 下载试卷完成
            downloadSuccess();
        } else {
            // 下载试卷失败
            downloadFail();
        }

        if (end_fn) {
            downEndHandle = end_fn;
        }
        if (downEndHandle) {
            downEndHandle();
        }
        
    })
}

// 获取试卷md5
function getServicePaperMd5(callback) {
    ExamApiService.getDownloadPaperMd5({
        taskId: SS_EXAM_INFOS_DATA.taskId,
        paperCode: SS_STU_INFOS_DATA.paperCode
    }, function (data) {
        console.log('=== 服务端获取md5 ===');
        console.log(JSON.stringify(data));
        var serverMD5Value = '';
        if (data.code == 1000 && data.data) {
            serverMD5Value = data.data;
        } else {
            console.log('获取服务端试卷md5异常');
        }
        if (callback)
            callback(serverMD5Value);
    }, function (err) {
        console.log(err);
        if (callback)
            callback('');
    })
}

// 下载试卷成功
function downloadSuccess() {
    downloadStatus = 1;
    console.log('下载成功');
}

// 下载试卷异常
function downloadFail() {
    downloadStatus = 2;
    console.log('下载失败');
}

// 展示download相应状态
function showDownloadModule() {
    // 初始化下载模块展示
    $downloadPaperElements.downloadStep.hide();
    $downloadPaperElements.downloadAgainBtn.hide();
    switch (downloadStatus) {
        case 0:
            // 下载中
            $downloadPaperElements.downloadIng.show();
            // 更新下载试卷状态
            ExamApiService.updateExamState({
                examineeId: SS_STU_INFOS_DATA.examineeId, // 考生号
                examineeName: SS_STU_INFOS_DATA.examineeName, // 考生姓名
                paperCode: SS_STU_INFOS_DATA.paperCode, // 试卷code
                batchNum: SS_STU_INFOS_DATA.batchNum, // 当前场次
                ecpKey: SS_CLIENT_INFOS_DATA.Mac, //考试机Mac地址
                status: STU_STATE.downpaper, // 下载试卷中
                message: '下载试卷中',
            })
            break;
        case 1:
            // 下载成功
            $downloadPaperElements.downloadSuccess.show();
            // 准备就绪
            ExamApiService.updateExamState({
                examineeId: SS_STU_INFOS_DATA.examineeId, // 考生号
                examineeName: SS_STU_INFOS_DATA.examineeName, // 考生姓名
                paperCode: SS_STU_INFOS_DATA.paperCode, // 试卷code
                batchNum: SS_STU_INFOS_DATA.batchNum, // 当前场次
                ecpKey: SS_CLIENT_INFOS_DATA.Mac, //考试机Mac地址
                status: STU_STATE.ready, // 准备就绪
                message: '准备就绪',
            })
            // 下载成功并且为续考模式
            if (isResume) {
                location.href = "exam_integration.html";
            }
            break;
        case 2:
            // 下载失败
            $downloadPaperElements.downloadFail.show();
            // 展示重试按钮
            $downloadPaperElements.downloadAgainBtn.show();
            // 更新下载试卷状态
            ExamApiService.updateExamState({
                examineeId: SS_STU_INFOS_DATA.examineeId, // 考生号
                examineeName: SS_STU_INFOS_DATA.examineeName, // 考生姓名
                paperCode: SS_STU_INFOS_DATA.paperCode, // 试卷code
                batchNum: SS_STU_INFOS_DATA.batchNum, // 当前场次
                ecpKey: SS_CLIENT_INFOS_DATA.Mac, //考试机Mac地址
                status: STU_STATE.downpaperFail, // 下载试卷中
                message: '下载失败',
            })
            break;
        default:
            break;
    }
}

// 重新下载试卷
function downloadAgain(callback) {
    // 展示下载页
    downloadStatus = 0;
    showDownloadModule();
    // 开始重新下载
    downloadPaper(function () {
        // 下载过渡 一秒延时
        setTimeout(function () {
            showDownloadModule();
            if (callback)
                callback();
        }, 1000);
    });
}

// 绑定页面操作逻辑
function bindDowloadEvents() {
    // 重试下载试卷
    $downloadPaperElements.downloadAgainBtn.on('click', function () {
        var _this = this;
        if ($(this).hasClass('btn-disabled')) return;
        $(this).addClass('btn-disabled');
        // 重新下载
        downloadAgain(function () {
            $(_this).removeClass('btn-disabled');
        })
    })
}

$(function () {
    bindDowloadEvents();
})