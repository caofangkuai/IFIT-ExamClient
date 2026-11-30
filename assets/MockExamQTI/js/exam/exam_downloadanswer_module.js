var $downloadAnswerElements = {
    downloadAnswerModule: $('#downloadAnswer'), // 下载续考答卷模块
    downloadStep: $('#downloadAnswer > .test-progress'), // 下载各个阶段
    downloadIng: $('#downloadAnswer-ing'), // 下载中
    downloadSuccess: $('#downloadAnswer-success'), // 下载成功
    downloadFail: $('#downloadAnswer-error'), // 下载失败
    downloadAgainBtn: $('#downloadAnswerAgainBtn'), // 重新下载
}

// 下载答卷参数
var downloadAnswerUrl = SS_CLIENT_INFOS_DATA.BaseUrl + "/client/downloadResumeAnswer?" +
    "&examineeId=" + SS_STU_INFOS_DATA.examineeId +
    "&taskId=" + SS_EXAM_INFOS_DATA.taskId +
    "&batchNum=" + SS_STU_INFOS_DATA.batchNum;
var curAnswer = GETPATH_ANSWERZIP(); // 下载答卷
var destAnswerDir = GETPATH_ANSWER(); // 解压答卷目录
// var paperPassword = SS_STU_INFOS_DATA.password; // 压缩答卷密码 --- 解压操作实时计算
var downloadAnswerCountLimit = 0; // 下载答卷次数 --- 暂未记录
var downloadAnswerStatus = 0; // 下载状态   0 -- 下载中    1 -- 下载成功    2 -- 下载失败

function downloadAnswer(end_fn) {
    // 重置下载状态
    downloadAnswerStatus = 0;
    // 开始下载
    async.waterfall([
        function (callback) {
            // 校验服务端是否有当前考生过程中答卷包
            ExamApiService.prepareDownloadAnswer({
                "examineeId": SS_STU_INFOS_DATA.examineeId,
                "taskId": SS_EXAM_INFOS_DATA.taskId,
                "batchNum": SS_STU_INFOS_DATA.batchNum
            }, function (data) {
                var res = typeof data == 'string' ? JSON.parse(data) : data;
                if (res.code && res.code == 1000) {
                    if (res.data) {
                        // 可下载过程中答卷包
                        callback(null, {
                            flag: true,
                            msg: '准备下载答卷包'
                        });
                    }else {
                        // 服务端无暂存答卷包&直接进行下一步
                        downloadAnswerSuccess();
                        showDownloadAnswerModule();
                    }
                }
            })
        },
        function (temp, callback) {
            var paper_download = {
                "appType": "default",
                "timeout": "60",
                "connecttimeout": "60",
                "retrycount": "2",
                "url": downloadAnswerUrl,
                "localFile": curAnswer
            }
            // 下载答卷
            ExamCefPln.initHttp(function (pln) {
                pln.download(paper_download, function (data) {
                    console.log('=== 下载答卷包 ===');
                    data = JSON.parse(data);
                    if (data.rncode == 0) {
                        // 下载成功
                        callback(null, {
                            flag: true,
                            msg: '下载成功'
                        });
                    }else {
                        // 下载失败
                        callback(null, {
                            flag: false,
                            msg: '下载失败'
                        });
                    }
                });
            })
        },
        // function (temp, callback) {
        //     if (!temp.flag)
        //         return callback(null, temp);
        //     // 校验答卷md5
        //     ExamCefPln.initFile(function (pln) {
        //         pln.getMd5(curAnswer, function (local_md5) {
        //             console.log('=== 本地答卷包md5 ===', local_md5);
        //             getServiceAnswerMd5(function (serverMD5) {
        //                 if (local_md5 == serverMD5) {
        //                     // 解压答卷
        //                     callback(null, {
        //                         flag: true,
        //                         msg: 'md5校验通过'
        //                     });
        //                 } else {
        //                     // 校验失败
        //                     callback(null, {
        //                         flag: false,
        //                         msg: 'md5校验不通过'
        //                     });
        //                 }
        //             })
        //         })
        //     })
        // },
        function (temp, callback) {
            if (!temp.flag)
                return callback(null, temp);
            // paperCode值的md5作为试卷的password
            var paperPassword = md5(SS_STU_INFOS_DATA.paperCode);
            paperPassword = typeof paperPassword == 'string' ? paperPassword.toLowerCase() : paperPassword;
            // 解压答卷
            var params_unzip = {
                zipFile: curAnswer, //待解压的源文件
                destPath: destAnswerDir, //解压目录
                filter: '', //默认空
                passWord: SS_STU_INFOS_DATA.answerPassword //默认空
            }
            ExamCefPln.initZip(function (pln) {
                pln.unzip(params_unzip, function (data) {
                    console.log('=== 解压完成 ===', data)
                    if (data == 0) {
                        // 解压成功
                        callback(null, {
                            flag: true,
                            msg: '解压完成'
                        });
                    } else {
                        // 解压失败
                        callback(null, {
                            flag: false,
                            msg: '解压失败'
                        });
                    }
                });
            })
        }
    ], function (err, result) {
        console.log(err, result);
        if (result.flag) {
            // 下载答卷完成
            downloadAnswerSuccess();
        } else {
            // 下载答卷失败
            downloadAnswerFail();
        }

        if (end_fn) {
            end_fn(result);
        } 
    })
}

// 获取答卷md5
// function getServiceAnswerMd5(callback) {
//     ExamApiService.getDownloadPaperMd5({
//         taskId: SS_EXAM_INFOS_DATA.taskId,
//         paperCode: SS_STU_INFOS_DATA.paperCode
//     }, function (data) {
//         console.log('=== 服务端获取md5 ===', data.data);
//         var serverMD5Value = '';
//         if (data.code == 1000 && data.data) {
//             serverMD5Value = data.data;
//         } else {
//             console.log(data.message);
//         }
//         if (callback)
//             callback(serverMD5Value);
//     }, function (err) {
//         console.log(err);
//         if (callback)
//             callback('');
//     })
// }

// 下载答卷成功
function downloadAnswerSuccess() {
    downloadAnswerStatus = 1;
    console.log('下载成功');
}

// 下载答卷异常
function downloadAnswerFail() {
    downloadAnswerStatus = 2;
    console.log('下载失败');
}

// 展示download相应状态
function showDownloadAnswerModule() {
    // 初始化下载模块展示
    $downloadAnswerElements.downloadStep.hide();
    $downloadAnswerElements.downloadAgainBtn.hide();
    switch (downloadAnswerStatus) {
        case 0:
            // 下载中
            $downloadAnswerElements.downloadIng.show();
            // TODO 更新下载答卷状态
            // ExamApiService.updateExamState({
            //     examineeId: SS_STU_INFOS_DATA.examineeId, // 考生号
            //     examineeName: SS_STU_INFOS_DATA.examineeName, // 考生姓名
            //     paperCode: SS_STU_INFOS_DATA.paperCode, // 试卷code
            //     ecpKey: SS_CLIENT_INFOS_DATA.Mac, //考试机Mac地址
            //     status: STU_STATE.downpaper, // 下载答卷中
            //     message: '下载答卷中',
            // })
            break;
        case 1:
            // 下载成功&校验试卷下载状态
            // $downloadAnswerElements.downloadSuccess.show();
            $downloadAnswerElements.downloadAnswerModule.hide();
            // TODO 准备就绪
            // ExamApiService.updateExamState({
            //     examineeId: SS_STU_INFOS_DATA.examineeId, // 考生号
            //     examineeName: SS_STU_INFOS_DATA.examineeName, // 考生姓名
            //     paperCode: SS_STU_INFOS_DATA.paperCode, // 试卷code
            //     ecpKey: SS_CLIENT_INFOS_DATA.Mac, //考试机Mac地址
            //     status: STU_STATE.ready, // 准备就绪
            //     message: '答卷下载成功',
            // })
            toDownloadPage();
            break;
        case 2:
            // 下载失败
            $downloadAnswerElements.downloadFail.show();
            // 展示重试按钮
            $downloadAnswerElements.downloadAgainBtn.show();
            // TODO 更新下载答卷状态
            // ExamApiService.updateExamState({
            //     examineeId: SS_STU_INFOS_DATA.examineeId, // 考生号
            //     examineeName: SS_STU_INFOS_DATA.examineeName, // 考生姓名
            //     paperCode: SS_STU_INFOS_DATA.paperCode, // 试卷code
            //     ecpKey: SS_CLIENT_INFOS_DATA.Mac, //考试机Mac地址
            //     status: STU_STATE.downpaperFail, // 下载答卷中
            //     message: '下载失败',
            // })
            break;
        default:
            break;
    }
}

// 重新下载试卷
function downloadAnswerAgain(callback) {
    // 展示下载页
    downloadAnswerStatus = 0;
    showDownloadAnswerModule();
    // 开始重新下载
    downloadAnswer(function () {
        // 下载过渡 一秒延时
        setTimeout(function () {
            showDownloadAnswerModule();
            if (callback)
                callback();
        }, 1000);
    });
}

// 绑定页面操作逻辑
function bindDowloadAnswerEvents() {
    // 重试下载答卷
    $downloadAnswerElements.downloadAgainBtn.on('click', function () {
        var _this = this;
        if ($(this).hasClass('btn-disabled')) return;
        $(this).addClass('btn-disabled');
        // 重新下载
        downloadAnswerAgain(function () {
            $(_this).removeClass('btn-disabled');
        })
    })
}

$(function () {
    bindDowloadAnswerEvents();
})