// 工具栏展示
var $toolElements = {
    toolModule: $('#toolBox'),
    flowTips: $('#flow_tips'),
    wave: $('#wave_box'),
    wavePos: $('#wavePos'),
    flowTime: $('#flow_time'),
    playWave: $('#voice-playing'),
}
// 放音模块
var $playElements = {
    playModule: $('#playTest'),
    clearBtn: $('#play_clearBtn'), // 清晰
    beginBtn: $('#play_beginBtn'), // 播放音频
}
// 试音模块
var $auditionElements = {
    auditionModule: $('#auditionTest'),
    sloganBtn: $('#auditionSloganBtn'), // 示例音频播放按钮
    playStayIco: $('#audition_stay'), // slogan待播放
    playIngIco: $('#audition_ing'), // slogan播放中
    clearBtn: $('#audition_clearBtn'), // 清晰
    noclearBtn: $('#audition_noclearBtn'), // 不清晰
    playRecordBtn: $('#audition_playRecordBtn'), // 回放录音
    beginReocrdBtn: $('#audition_recordBtn'), // 开始录音
}
var isResume;
var SND_PLN;
var SND_PLN_ERROR;
var progressTimer; // 全局计时器
var aqcStatus; // aqc音质检测结果
var aqcMessage; // aqc音质检测信息
var wavFromCtr = new waveForm({
    domId: 'waveform', // 绘制波形对应容器DOM ID
});
var clearFlag; // 清晰按钮
// 异常操作断点数据
var currentVoice = ''; // 当前播放音频(路径)
var currentVoiceLength = ''; // 当前播放音频总时间长度
var currentVoicePos = ''; // 当前异常音频播放进度
var currentVoiceFn = ''; // 当前播放回调方法
var currentVoiceWave = ''; // 当前播放波形状态

function initSND(callback) {
    if (SND_PLN) {
        if (callback)
            callback();

        return;
    }
    // 初始化录放音组件
    SND_PLN = new sndhelper({
        // 错误回调
        error_callback: function (data) {
            sndDeviceErrHandle(data);
        },
        // 能量值回调
        energy_callback: function (data) {
            // console.log('-----energy_callback-----', data);
        },
        curplaypos_callback: function (pos) {
            // console.log('========== 播放进度 ==========', pos);
            currentVoicePos = pos;
            if (SS_CLIENT_TYPE_DATA == 'Win32') {
                $toolElements.wavePos.css('width', pos * 100 + '%');
            }else {
                $toolElements.wavePos.hide();
            }
            
        },
        waveform_callback: function (data) {
            // console.log('-----waveform_callback-----', data);
            wavFromCtr.__onWaveform(data);
        },
    });

    SND_PLN.init({
        "option": "clearandnew"
    }, function (data) {
        console.log('-------sndhelperIns初始化完成--------');
        console.log("result:" + data);
        if (callback)
            callback()
    }, null);
}

// 耳机设备异常处理
function sndDeviceErrHandle(data) {
    //play // record
    console.error('-----error_callback-----', data);
    if (data == '16950') return; // 16950异常状态码暂不处理
    var CUR_FLOWSTATE = JSON.parse(sessionStorage.getItem(SS_STU_CURSTATE)).status;
    if (CUR_FLOWSTATE != 2) return; // 非试音过程不响应异常状态码
    var currentAct = sessionStorage.getItem(SS_ACT_CURSTATE);
    console.log('当前流程 => ' + currentAct);
    if (data == '16944' || data == '16948') {
        if (!SND_PLN_ERROR) return;
        SND_PLN_ERROR = false;
        // 插入设备(重新开始录音, 不区分录放音设备插入)
        // 重新初始化snd
        initSND(function () {
            ExamMessageBox._closeDialog();
            if (currentAct == 'play') {
                // 重新播放当前音频
                // currentVoicePos = parseInt(currentVoicePos * 10) / 10;
                playVoice(currentVoice, currentVoiceWave, currentVoicePos, currentVoiceFn);
            } else if (currentAct == 'record') {
                $auditionElements.noclearBtn.trigger('click');
                $auditionElements.sloganBtn.removeClass('btn-disabled');
            } else {
                $auditionElements.noclearBtn.trigger('click');
            }
        });
        if(CUR_FLOWSTATE == STU_STATE.auditioning){
            ExamApiService.updateExamState({
                examineeId: SS_STU_INFOS_DATA.examineeId, // 考生号
                examineeName: SS_STU_INFOS_DATA.examineeName, // 考生姓名
                paperCode: SS_STU_INFOS_DATA.paperCode, // 试卷code
                batchNum: SS_STU_INFOS_DATA.batchNum, // 当前场次
                ecpKey: SS_CLIENT_INFOS_DATA.Mac, //考试机Mac地址
                status: STU_STATE.auditioning, // 考试中
                message: '试音中',
            })
        }
    } else {
        // 设备异常处理
        // 停止流程 展示弹框
        if (!SND_PLN) return;
        SND_PLN_ERROR = true;
        ExamMessageBox._tips('耳机脱落，请检查重新连接耳机。');
        if (currentAct == 'play') {
            SND_PLN.playend_callback = null;
        } else if (currentAct == 'record') {
            $toolElements.playWave.hide();
            waveProgress(false);
            flowText(false, '');
            timeProgress(false);
            // 录音结束回调
            SND_PLN.recordend_callback = null;
        }
        SND_PLN.destroy();
        SND_PLN = null;
        if(CUR_FLOWSTATE == STU_STATE.auditioning){
            ExamApiService.updateExamState({
                examineeId: SS_STU_INFOS_DATA.examineeId, // 考生号
                examineeName: SS_STU_INFOS_DATA.examineeName, // 考生姓名
                paperCode: SS_STU_INFOS_DATA.paperCode, // 试卷code
                batchNum: SS_STU_INFOS_DATA.batchNum, // 当前场次
                ecpKey: SS_CLIENT_INFOS_DATA.Mac, //考试机Mac地址
                status: STU_STATE.auditioning, // 考试中
                message: '耳机脱落',
            })
        }
    }
}

// 播放音频
function playVoice(voicePath, waveSwitch, beginPos, fn) {
    currentVoice = voicePath;
    currentVoiceFn = fn;
    currentVoiceWave = waveSwitch;
    if (waveSwitch) {
        waveProgress(true);
    } else {
        $toolElements.playWave.show();
    }
    var beginPosValue = 0;
    var endPosValue = 0;
    SND_PLN.playbegin_callback = function (beginData) {
        console.log('===== 开始播放 =====', beginData);
        if (SS_CLIENT_TYPE_DATA == 'Win32') {
            $toolElements.wavePos.show();
        }else {
            $toolElements.wavePos.hide();
        }
        beginData = typeof beginData == 'string' ? JSON.parse(beginData) : beginData;
        currentVoiceLength = beginData.time_len;
    }
    if (beginPos) {
        beginPosValue = currentVoiceLength * beginPos;
        endPosValue = currentVoiceLength;
    }
    SND_PLN.play(voicePath, beginPosValue, endPosValue, function (data) {
        console.log('音频播放返回参数', data);
        // 更新当前action状态值
        sessionStorage.setItem(SS_ACT_CURSTATE, 'play');
        if (!SND_PLN) return console.log('插件未初始化...');
        SND_PLN.playend_callback = function (endData) {
            console.log('放音结束')
            sessionStorage.setItem(SS_ACT_CURSTATE, '');
            if (waveSwitch) {
                waveProgress(false);
            } else {
                $toolElements.playWave.hide();
            }
            if (fn)
                fn();
        };
    });
}

// 录制音频
function recordVoice(voiceName, voiceTime, fn) {
    var param_record = {
        // "type": "aqc",
        'filePath': GETPATH_ANSWER() + voiceName,
        "recordTime": 10 * voiceTime
    }
    // 播放录音前置提示 & 开始录音
    flowText(true, '听指令');
    playVoice(GETPATH_COMMON_MEDIA() + 'RecordGuide.wav', false, 0, function () {
        // 提示音结束开始录音
        SND_PLN.recordbegin_callback = function () {
            $toolElements.wavePos.hide();
            // 录音中
            flowText(true, '录音中');
            // 声纹展示
            waveProgress(true);
            // 开启进度显示
            timeProgress(voiceTime);
        }
        SND_PLN.record(param_record, function (data) {
            console.log('录音返回参数', data);
            // 更新当前action状态值
            sessionStorage.setItem(SS_ACT_CURSTATE, 'record');
            // 设置录音结束回调
            if (!SND_PLN) return console.log('插件未初始化...');
            SND_PLN.recordend_callback = function (endData) {
                console.log('录音结束');
                sessionStorage.setItem(SS_ACT_CURSTATE, '');
                if (fn)
                    fn();
            }
        });
    })
}

function aqcCheck(voiceName, callback) {
    var checkResult={ flag: true, message: ''};
    SND_PLN.startAQCWavFile({
        wavPath: GETPATH_ANSWER() + voiceName,
        type: EXAM_SPEECHPATTERN.Pattern == 1 || SS_CLIENT_TYPE_DATA != 'Win32' ? "aqc" : "aqc40"
    }, function (data) {
        console.log('试音aqc音质检测结果', data);
        checkResult= EXAM_SPEECHPATTERN.Pattern == 1 || SS_CLIENT_TYPE_DATA != 'Win32' ? analysisAqc(data) : analysisAqc4(data);
        if (callback)
            callback(checkResult.flag, checkResult.message);
    })
}
function analysisAqc(data){
    var checkResult={ flag: true, message: ''};
    var datas = JSON.parse(data);
    if (datas.errorCode == 0 && datas.data) {
        var aqcResult = typeof datas.data == 'string' ? JSON.parse(datas.data) : datas.data;
        var aqcArr = [];
        aqcResult.forEach(function (item, index) {
            console.log(item.nExcepCode);
            aqcArr.push(parseInt(item.nExcepCode));
            if (item.nExcepCode == 1003 || item.nExcepCode == 1005 || item.nExcepCode == 1008) {
                checkResult.flag = false;
            }
        });

        if (aqcArr.indexOf(1003) != -1) {
            checkResult.message = '无语音';
        } else if (aqcArr.indexOf(1005) != -1) {
            checkResult.message = '音量小';
        } else if (aqcArr.indexOf(1008) != -1){
            checkResult.message = '信噪比低';
        }
    }else {
        // AQC异常处理
        checkResult.flag  = false;
        checkResult.message = '检测异常';
    }
    return checkResult;
}
function analysisAqc4(data){
    var checkResult={ flag: true, message: ''};
    var datas = JSON.parse(data);
    if (datas.data == null || datas.data == '' || datas.data == undefined) {
        checkResult.flag=false;
        checkResult.message = '检测异常';
    }else{
        var aqcLimit = parseFloat(EXAM_SPEECHPATTERN.ErrorLevel);
        var curAqcVal = parseFloat(datas.data);
        if(curAqcVal > aqcLimit){
            checkResult.flag=false;
            checkResult.message = '检测不通过';
        }
    }
    return checkResult;
}
// 流程状态展示
function flowText(showStatus, msg) {
    $toolElements.flowTips.html(msg);
    if (showStatus) {
        wavFromCtr.__clearWaveForm();
        $toolElements.flowTips.show();
    } else {
        wavFromCtr.__clearWaveForm();
        $toolElements.flowTips.hide();
    }
}

// 时间进度
function timeProgress(timeInt) {
    if (!timeInt) {
        clearInterval(progressTimer);
        $toolElements.flowTime.html('').hide();
        return
    }
    var progressTime = timeInt;
    $toolElements.flowTime.html(progressTime);
    $toolElements.flowTime.show();
    progressTimer = setInterval(function () {
        // 展示时间进度
        progressTime--;
        $toolElements.flowTime.html(progressTime);
        // 关闭事件进度展示
        if (progressTime <= 0) {
            $toolElements.flowTime.html('').hide();
            clearInterval(progressTimer);
        }
    }, 1000);
}

// 声纹绘制并展示
function waveProgress(showWave) {
    if (showWave) {
        $toolElements.wave.show();
    } else {
        $toolElements.wave.hide();
    }
}

// 停止SND
function stopSNDPln(callback) {
    if (!SND_PLN) return callback();
    flowText(false, '');
    waveProgress(false);
    $toolElements.playWave.hide();
    SND_PLN.stop(function () {
        if (callback)
            callback();
    })
}

// 考试准备流程
// 放音流程
function playFlow() {
    // 展示模块页面
    $playElements.playModule.show();
    // 播放提示音
    flowText(true, '听语音');
    playVoice(GETPATH_COMMON_MEDIA() + 'PlayMusicOnly.wav', false, 0, function () {
        flowText(false, '');
        $playElements.clearBtn.removeClass('btn-disabled');
        $playElements.beginBtn.removeClass('btn-disabled');
    })
}

// 录音流程
function auditionFlow() {
    // 展示模块页面
    $auditionElements.auditionModule.show();
    // 播放提示音
    flowText(true, '听语音');
    playVoice(GETPATH_COMMON_MEDIA() + 'PlayMusic.wav', false, 0, function () {
        flowText(false, '');
        $auditionElements.beginReocrdBtn.removeClass('btn-disabled');
        $auditionElements.sloganBtn.removeClass('btn-disabled');
    })
}

// 强制结束试音流程
function forceAuditionSuccess() {
    // 销毁
    if(SND_PLN != null){
        SND_PLN.playend_callback = null;
        SND_PLN.recordend_callback = null;
        SND_PLN.destroy();
        SND_PLN = null;
    }
    // 流程状态切换
    timeProgress();
    flowText(false);
    waveProgress(false);
    $toolElements.playWave.hide();
    // 关闭所有弹框
    ExamMessageBox._closeDialog();
    // 强制音质成功
    aqcStatus = true;
    // 强制结束试音 模拟清晰按钮点击
    clearFlag = true;
    // 进入下载试卷准备页
    toDownloadPage();
}

function toDownloadPage() {
    $playElements.playModule.hide();
    $auditionElements.auditionModule.hide();
    $downloadPaperElements.downloadPaperModule.show();
    showRecordVoiceSet(false);
    if (downloadStatus == 2) {
        // 如果失败再次重试
        downloadAgain();
    } else if (downloadStatus == 1) {
        // 下载成功
        showDownloadModule();
    } else {
        // 下载中(重写下载试卷回调, 下载结束后可展示相应界面)
        showDownloadModule();
        downEndHandle = function () {
            showDownloadModule();
        }
    }
}

// 绑定页面元素事件
function bindPageEvents() {
    window.onbeforeunload = function () {
        // 跳转页面停止snd相关操作
        stopSNDPln(function () {
            // 断点续考模式下SND_PLN没有初始化
            if (SND_PLN) {
                SND_PLN.playend_callback = null;
                SND_PLN.recordend_callback = null;
                SND_PLN.destroy();
                SND_PLN = null;
            }
        });
    }

    // ========== 放音 ==========
    // 清晰
    $playElements.clearBtn.on('click', function () {
        if ($(this).hasClass('btn-disabled')) return;
        // 放音模块点击清晰直接默认音质检测成功(开始考试需判断download和aqc的状态)
        aqcStatus = true;
        stopSNDPln(function () {
            // 流程状态切换
            flowText(false);
            waveProgress(false);
            ExamMessageBox._confirm('请确定您的放音音量大小是否调至合适位置？', function () {
                clearFlag = true;
                // 进入下载试卷准备页
                toDownloadPage();
            })
        })
    })
    // 放音播放
    $playElements.beginBtn.on('click', function () {
        if ($(this).hasClass('btn-disabled')) return;
        $(this).addClass('btn-disabled');
        flowText(true, '例音播放');
        playVoice(GETPATH_COMMON_MEDIA() + 'Original.wav', false, 0, function () {
            flowText(false, '');
            $playElements.beginBtn.removeClass('btn-disabled');
        })
    })

    // ========== 试音 ==========
    // 示例音频播放
    $auditionElements.sloganBtn.on('click', function () {
        if ($(this).hasClass('btn-disabled')) return;
        $auditionElements.playIngIco.toggle();
        $auditionElements.playStayIco.toggle();
        // 回放录音和示例音播放 功能互斥
        $(this).addClass('btn-disabled');
        $auditionElements.playRecordBtn.addClass('btn-disabled');
        $auditionElements.beginReocrdBtn.addClass('btn-disabled');
        flowText(true, '例音播放');
        playVoice(GETPATH_COMMON_MEDIA() + 'Original.wav', false, 0, function () {
            flowText(false, '');
            $auditionElements.playRecordBtn.removeClass('btn-disabled');
            $auditionElements.sloganBtn.removeClass('btn-disabled');
            $auditionElements.beginReocrdBtn.removeClass('btn-disabled');
            $auditionElements.playIngIco.toggle();
            $auditionElements.playStayIco.toggle();
        })
    })
    // 开始试音
    $auditionElements.beginReocrdBtn.on('click', function () {
        if ($(this).hasClass('btn-disabled')) return;
        console.log('开始试音');
        $(this).addClass('btn-disabled');
        $auditionElements.sloganBtn.addClass('btn-disabled');
        recordVoice('auditionTest.wov', 10, function (data) {
            console.log('录音结束 ===============>>>', data);
            // aqc音质检测 & 播放录音音频

            // aqc 音质检测
            aqcCheck('auditionTest.wov', function (resultFlag, resultMsg) {
                aqcStatus = resultFlag;
                aqcMessage = resultMsg;

                waveProgress(false);
                flowText(true, '录音回放');
                // loadfile 加载音频全部波形
                SND_PLN.loadfile(GETPATH_ANSWER() + 'auditionTest.wov', function (data) {
                    console.log('data1', data)
                }, function (data) {
                    console.log('data2', data)
                }, function (data) {
                    console.log('data3', data);
                    playVoice(GETPATH_ANSWER() + 'auditionTest.wov', true, 0, function () {
                        flowText(false, '回放结束');
                        // 根据音质检测结果进行展示逻辑
                        // slogan 恢复可点击状态
                        $auditionElements.sloganBtn.removeClass('btn-disabled');
                        if (aqcStatus) {
                            // aqc通过 展示相应按钮
                            $auditionElements.clearBtn.show();
                            $auditionElements.noclearBtn.show();
                            $auditionElements.playRecordBtn.show();
                            $auditionElements.beginReocrdBtn.hide();
                        } else {
                            // aqc未通过 展示相应提示进行重新试音
                            ExamMessageBox._dialog('你的录音' + aqcMessage + '，请重新试音。如果问题一直存在，请联系监考老师。', function () {
                                // 重新开始试音
                                $auditionElements.noclearBtn.trigger('click');
                            });
                        }
                    })
                })
            })
        })
    })
    // 清晰
    $auditionElements.clearBtn.on('click', function () {
        if ($(this).hasClass('btn-disabled')) return;
        stopSNDPln(function () {
            // 流程状态切换
            flowText(false);
            waveProgress(false);
            ExamMessageBox._confirm('请确认您的录音、放音音量大小已经调节至合适位置。', function () {
                clearFlag = true;
                // 进入下载试卷准备页
                toDownloadPage();
            })
        })
    })
    // 不清晰
    $auditionElements.noclearBtn.on('click', function () {
        if ($(this).hasClass('btn-disabled')) return;
        stopSNDPln(function () {
            // 按钮展示切换
            $auditionElements.clearBtn.hide();
            $auditionElements.noclearBtn.hide();
            $auditionElements.playRecordBtn.hide();
            $auditionElements.beginReocrdBtn.removeClass('btn-disabled').show();
            // 流程状态切换
            flowText(false);
            waveProgress(false);
        })
    })
    // 回放录音
    $auditionElements.playRecordBtn.on('click', function () {
        if ($(this).hasClass('btn-disabled')) return;
        // 回放录音和示例音播放 功能互斥
        $(this).addClass('btn-disabled');
        $auditionElements.sloganBtn.addClass('btn-disabled');
        flowText(true, '录音回放');
        // waveProgress(true);
        SND_PLN.loadfile(GETPATH_ANSWER() + 'auditionTest.wov', function (data) {
            console.log('data1', data)
        }, function (data) {
            console.log('data2', data)
        }, function (data) {
            console.log('data3', data);
            playVoice(GETPATH_ANSWER() + 'auditionTest.wov', true, 0, function () {
                flowText(false, '回放结束');
                // waveProgress(false);
                $auditionElements.playRecordBtn.removeClass('btn-disabled');
                $auditionElements.sloganBtn.removeClass('btn-disabled');
            })
        })
    })
}

$(function () {
    var currentWebpage = sessionStorage.getItem("CURRENT_WEBPAGE");
    console.log(currentWebpage);
    if(EXAMCLIENT_TYPE != 1 && currentWebpage == "exam_integration.html"){
        console.log('考试页面回退到设备测试页，即将进入考试失败。');
        location.href = 'exam_end.html?sendFlag=2';
        return;
    }
    sessionStorage.setItem("CURRENT_WEBPAGE", "exam_prepare.html");
    // 考试准备模式
    // 0 放音       1 录放音
    var prepareMode = SS_EXAM_INFOS_DATA.testAudio;
    // 绑定页面事件
    bindPageEvents();
    
    // 考生断点续考(下载试卷状态)
    isResume = sessionStorage.getItem(SS_EXAM_MODE) == 'resume'? true : false;
    if (isResume) {
        // 断点续考
        // TODO 下载答卷包并解压删除过程答卷包
        $downloadAnswerElements.downloadAnswerModule.show();
        $downloadAnswerElements.downloadStep.hide();
        $downloadAnswerElements.downloadIng.show();
        // 公用http插件, 需要同步下载(优先试卷下载=>然后下载答卷包=>校验试卷下载情况)
        // 下载试卷包
        downloadPaper(function() {
            // 下载答卷包
            downloadAnswer(function(data) {
                // 展示答卷包下载结果
                showDownloadAnswerModule();
            })
        })
        return;
    }else{
        // 开始下载试卷(进入试音界面)
        downloadPaper();
    }

    // 初始化sndPln
    initSND(function () {
        if (prepareMode == 0) {
            playFlow();
        } else {
            auditionFlow();
        }
        // 更新考生状态 --- 试音中
        ExamApiService.updateExamState({
            examineeId: SS_STU_INFOS_DATA.examineeId, // 考生号
            examineeName: SS_STU_INFOS_DATA.examineeName, // 考生姓名
            paperCode: SS_STU_INFOS_DATA.paperCode, // 试卷code
            batchNum: SS_STU_INFOS_DATA.batchNum, // 当前场次
            ecpKey: SS_CLIENT_INFOS_DATA.Mac, //考试机Mac地址
            status: STU_STATE.auditioning, // 试音中
            message: '试音中',
        })
    });
    
    // 响应准备模块对应的socket Code
    EXAM_SOCKET._broadcastUtil = function (code, data) {
        switch (code) {
            case EXAM_SOCKET.codeForStatus.toAuditionSuccess:
                console.log('强制试音成功');
                forceAuditionSuccess();
                break;
            case EXAM_SOCKET.codeForStatus.toStart:
                console.log('开始考试');
                if (aqcStatus && downloadStatus == 1 && clearFlag) {
                    // aqc检测成功&&下载试卷成功&& 清晰按钮执行 --- 允许开始考试
                    location.href = 'exam_integration.html';
                } else {
                    console.log('未准备就绪');
                    console.log(aqcStatus);
                    console.log(downloadStatus);
                    console.log(clearFlag);
                    // 未准备就绪
                    location.href = 'exam_end.html';
                }
                break;
            case EXAM_SOCKET.codeForStatus.downloadPaperAgain:
                console.log('broadcast重新下载试卷', data.data);
                if(SS_EXAM_INFOS_DATA.taskId == data.data && downloadStatus == 2){
                    downloadAgain();
                }
                break;
            default:
                break;
        }
    }
})