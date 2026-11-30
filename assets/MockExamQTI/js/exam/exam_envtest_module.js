// **************************** 环境检测 重写登录/试音等方法 自动执行流程 **************************** //
// 获取batchNum后调用
function autoLogin() {
    async.waterfall([function (callback) {
        // 登录
        var userAccount = SS_EXAM_INFOS_DATA.batchNum + (1000 + parseInt(SS_EXAM_INFOS_DATA.ecpId) + '').slice(1);
        // var userAccount = parseInt(SS_EXAM_INFOS_DATA.ecpId);
        bluelog('填写准考证号码');
        $examnumElements.examnumInput.val(userAccount);
        callback();
    }, function (callback) {
        // 点击进入信息确认页面
        $examnumElements.enterBtn.off('click').on('click', function () {
            preLogin(function (flag) {
                if (!flag) {
                    bluelog('账号有误');
                    return;
                }
                if (LOGIN_MODE.CONFIRM.is(':hidden')) {
                    bluelog('账号有误');
                    return;
                }
                bluelog('确认, 进入信息确认');
                callback();
            });
        });
        // 延迟一秒触发
        setTimeout(function () {
            $examnumElements.enterBtn.trigger('click');
        }, 1000);
    }, function (callback) {
        //  点击信息确认按钮进入试音
        $confirmElements.enterBtn.off('click').on('click', function () {
            login(function (flag) {
                if (!flag) {
                    bluelog('登录异常');
                    return;
                }
                bluelog('信息确认, 进入试音');
                callback();
            });
        })
        // 延迟一秒触发
        setTimeout(function () {
            $confirmElements.enterBtn.trigger('click');
        }, 1000)
    }], function (err, result) {
        bluelog('进入试音');
    })
}

// 轮询等待登录信息
function preAutoLogin(intervalObj) {
    if (SS_EXAM_INFOS_DATA) {
        bluelog('获取考生登录账号信息 Ing...');
        if (SS_EXAM_INFOS_DATA.phase == 1) {
            // 准备考试阶段 直接自动登录
            autoLogin();
        }
    } else {
        setTimeout(function () {
            preAutoLogin()
        }, 1000)
    }
}

// 在试音页面中提示音播放完毕后调用
function auditionFlow() {
    bluelog('播放试音指示音');
    // 展示模块页面
    $auditionElements.auditionModule.show();
    // 播放提示音
    flowText(true, '听语音');
    playVoice(GETPATH_COMMON_MEDIA() + 'PlayMusic.wav', false, 0, function () {
        flowText(false, '');
        $auditionElements.beginReocrdBtn.removeClass('btn-disabled');
        $auditionElements.sloganBtn.removeClass('btn-disabled');
        bluelog('开始试音');
        $auditionElements.beginReocrdBtn.trigger('click');
    })
}

// 耳机设备异常处理
function sndDeviceErrHandle(data) {
    //play // record
    console.error('-----error_callback-----', data);
    if (data == '16950') return; // 16950异常状态码暂不处理
    if (JSON.parse(sessionStorage.getItem(SS_STU_CURSTATE)).status != 2) return; // 非试音过程不响应异常状态码
    var currentAct = sessionStorage.getItem(SS_ACT_CURSTATE);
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
                // 环境检测
                againRecord();
            } else {
                $auditionElements.noclearBtn.trigger('click');
                // 环境检测
                againRecord();
            }
        })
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
    }
}

// 插拔耳机后自动重新开始录音
function againRecord() {
    setTimeout(function () {
        bluelog('重新开始试音');
        $auditionElements.beginReocrdBtn.trigger('click');
    }, 1500)
}

// 开始试音
function autoAudition() {
    // 开始试音
    $auditionElements.beginReocrdBtn.off('click').on('click', function () {
        if ($(this).hasClass('btn-disabled')) return;
        console.log('开始录音');
        $(this).addClass('btn-disabled');
        $auditionElements.sloganBtn.addClass('btn-disabled');
        bluelog('开始录音');
        recordVoice('auditionTest.wov', 10, function (data) {
            console.log('录音结束 ===============>>>', data);
            // aqc音质检测 & 播放录音音频
            bluelog('录音结束');
            // aqc 音质检测
            aqcCheck('auditionTest.wov', function (resultFlag, resultMsg) {
                aqcStatus = resultFlag;
                aqcMessage = resultMsg;
                bluelog('强制音质检测成功');
                aqcStatus = true;
                aqcMessage = '音质检测通过';

                waveProgress(false);
                flowText(true, '录音回放');
                // loadfile 加载音频全部波形
                bluelog('录音回放');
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
                            setTimeout(function () {
                                bluelog('录音清晰, 点击清晰按钮');
                                $auditionElements.clearBtn.trigger('click');
                                // 二次弹框确认
                                setTimeout(function () {
                                    bluelog('弹框确认');
                                    ExamMessageBox._closeDialog();
                                    clearFlag = true;
                                    toDownloadPage();
                                }, 600);
                            }, 600)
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
}

var stepIndex = 1;
function bluelog(msg) {
    console.log(' %c STEP '+ stepIndex +' ===>>> ' + msg, 'color:blue;');
    stepIndex++;
}

$(function () {
    console.log('环境检查')
    var currentHref = location.href;
    if (currentHref.indexOf('exam_login') != -1) {
        // 登录页面
        // 重写 _broadcastUtil
        EXAM_SOCKET._broadcastUtil = function (code) {
            switch (code) {
                case EXAM_SOCKET.codeForStatus.toExamnum:
                    console.log('强制跳转准考证登录');
                    setLoginMode(1);
                    break;
                case EXAM_SOCKET.codeForStatus.toSign:
                    console.log('准备考试');
                    // setLoginMode(SS_EXAM_INFOS_DATA.authType);
                    // 自动
                    bluelog('======== socket toLogin ========');
                    initExamInfos(function () {
                        autoLogin();
                    })
                    break;
                case EXAM_SOCKET.codeForStatus.toStart:
                    console.log('开始考试');
                    // 未准备就绪
                    location.href = 'exam_login.html';
                    break;
                default:
                    break;
            }
        }
        preAutoLogin();
    } else if (currentHref.indexOf('exam_prepare') != -1) {
        autoAudition();
    } else if (currentHref.indexOf('exam_integration') != -1) {
        // 发送环境检测报告数据
        ExamCefPln.initShell(function(pln) {
            pln.GetPcInfo(SS_CLIENT_ANTIVIRUS, function(data) {
                var version = SS_CLIENT_INFOS_DATA.version;
                try {
                    if (data) {
                        var pcinfos = JSON.parse(data);
                        pcinfos.versioninfo = version;
                        ExamApiService.updatePcInfo({
                            ecpKey: SS_CLIENT_INFOS_DATA.Mac, // MAC地址
                            type: 1, // 0 监考机    1 考试机
                            seatCode: SS_CLIENT_INFOS_DATA.ecpId, // 座位号
                            checkDogNum: 0, // 加密狗
                            checkData: JSON.stringify(pcinfos)
                        }, function(res) {
                            console.log('update pcInfos Success');
                        }, function(err) {
            
                        })
                    }
                } catch (error) {
                    console.log('获取pcinfos异常')
                }
            })
        })
    }
})