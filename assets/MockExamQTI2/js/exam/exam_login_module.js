// 页面通用元素DOM
var $commonElements = {
    commonTop: $('#commonTop'), // 考试机登录title
    commonExamNo: $('#commonExamNo'), // 考试机号
    examVersion: $('#examVersion'), // 考试机版本
    commonModule: $('.mk-login'), // 登录模块
    initModule: $('#initModule'), // 启动模块
    examNo: $('#examNo'), // 启动页考试机号
}

// 人像登录DOM
var $faceElements = {
    faceModule: $('#faceModule'), // 人脸识别模块
    faceVideo: $('#face-video'), // 人脸识别video
    faceLoadingAnimation: $('#faceLoading'), // 人脸识别动画
    faceClock: $('#faceTimer'), // 时间倒计时
    faceVerifyTips: $('#faceTips'), // 人脸识别提示
    faceTimer: '', // 识别倒计时
    faceLoginBtn: $('#faceLoginBtn'), // 开始人脸识别登录
    faceLoginAgainBtn: $('#faceLoginAgainBtn'), // 重新进行人脸识别登录
    faceCheckSuccess: $('#faceCheckSuccess'), // 校验成功
    faceCheckFail: $('#faceCheckFail'), // 校验失败
    faceCheckError: $('#faceCheckError'), // 设备启动失败
}

// 指纹登录DOM
var $fingerElements = {
    fingerModule: $('#fingerModule'), // 指纹识别模块
}

// 准考证登录DOM
var $examnumElements = {
    examnumModule: $('#examnumModule'), // 准考证号登录模块
    examnumInput: $('#examnum_input'), // 准考证输入
    tipMsg: $('#examnum_tips'), // 提示信息
    resetBtn: $('#examnum_resetBtn'), // 重填按钮
    enterBtn: $('#examnum_enterBtn'), // 登录按钮
}

// 信息确认DOM
var $confirmElements = {
    confirmModule: $('#confirmModule'), // 信息确认模块
    imgBox: $('#confirm_img'), // 头像
    name: $('#confirm_name'), // 姓名
    examNum: $('#confirm_examnum'), // 准考证号
    resetBtn: $('#confirm_reset'), // 重填
    resetTips: $('#confirm_reset_tips'), // 重填提示信息
    enterBtn: $('#confirm_enter'), // 进入
    
    resetInfo: $('#reset_info'), // 重填信息
    reset_info_Resume: $("#reset_info_Resume") //续考信息提示
}

// 登录页各个模块
var LOGIN_MODE = {
    START: $commonElements.initModule,
    FACE: $faceElements.faceModule,
    FINGER: $fingerElements.fingerModule,
    EXAMNUM: $examnumElements.examnumModule,
    CONFIRM: $confirmElements.confirmModule
}

var fea1;

// 展示对应模块
function showAloneModule(mode) {
    $commonElements.commonModule.hide();
    if (!mode) return;
    if (mode == LOGIN_MODE.START) {
        $commonElements.commonTop.hide();
    } else {
        $commonElements.commonTop.show();
    }
    mode.show();
}

// ============== examNum start ==============
// 提示信息
function showPreLoginMsg(showFlag, message) {
    if (message) {
        $examnumElements.tipMsg.find('span').html(message);
    };
    if (showFlag) {
        $examnumElements.tipMsg.show();
    } else {
        $examnumElements.tipMsg.find('span').html('');
        $examnumElements.tipMsg.hide();
    }
}
// 准考证前置校验
function checkInput(val, callback) {
    // TODO 可添加其他正则处理

    if (!val) {
        // 提示登录异常
        console.log('准考证号码不能为空!');
        ExamMessageBox._message('准考证号码不能为空!')
        callback(false);
    } else {
        callback(true);
    }
}
// 登录
function preLogin(callback) {
    var inputVal = $examnumElements.examnumInput.val();
    checkInput(inputVal, function (checkFlag) {
        if (checkFlag) {
            ExamApiService.examLogin({
                ecpKey: SS_CLIENT_INFOS_DATA.Mac, //考试机Mac地址
                ecpId: SS_EXAM_INFOS_DATA.ecpId, //考试机号
                taskId: SS_EXAM_INFOS_DATA.taskId, //任务编码
                examineeId: inputVal.toUpperCase(), //准考证号
                loginIp: SS_CLIENT_INFOS_DATA.IP, // 考试机IP
                resumeFlag: sessionStorage.getItem(SS_EXAM_MODE) == 'resume' ? 1 : 0, // 正常登录 0 // 断点续考登录 1 
                authType: 1, // 登录类型 1准考证 2人脸 3指纹
            }, function (res) {
                if (res.code == 1000 && res.data) {
                    // 信息确认页信息
                    console.log('获取考生信息requestLogin =>', JSON.stringify(res));
                    var datas = typeof res.data == 'string' ? JSON.parse(res.data) : res.data;
                    try {
                        sessionStorage.setItem(SS_STU_INFOS, JSON.stringify(datas));
                    } catch (error) {
                        console.log(error);
                        console.log('考生照片过大');
                        // 图片过大异常
                        delete datas.photo;
                        sessionStorage.setItem(SS_STU_INFOS, JSON.stringify(datas));
                    }
                    GETSS_STU_INFOS_DATA();
                    $confirmElements.name.html(datas.examineeName);
                    $confirmElements.examNum.html(datas.examineeId);
                    $confirmElements.imgBox.attr('src', datas.photo);
                    showAloneModule(LOGIN_MODE.CONFIRM);
                    callback(true);
                } else {
                    // 异常
                    console.log('获取考生信息异常');
                    showPreLoginMsg(true, res.message);
                    callback(false);
                }
            }, function () {
                showPreLoginMsg(true, '获取考生信息异常');
                callback(false);
            })
        } else {
            // 输入校验不通过
            callback(false);
            console.log('准考证输入校验不通过');
        }
    })
}
// 重填 --- 清空输入内容
function clearInput() {
    // 重置本地缓存数据
    SS_STU_INFOS_DATA = '';
    sessionStorage.removeItem(SS_STU_INFOS);
    // 清空文本输入
    $examnumElements.examnumInput.val('');
    showPreLoginMsg(false);
}
// ============== examNum end ==============

// ============== examFace start ==============
// 初始化摄像设备
function openFaceVideo(callback) {
    if (!navigator.webkitGetUserMedia) {
        // 不支持多媒体设备
        // ExamMessageBox._message('启动摄像设备异常...');
        $faceElements.faceCheckError.show();
        $faceElements.faceLoginAgainBtn.show();
        console.log('webkitGetUserMedia&不支持多媒体设备');
        return;
    }
    // 默认视频展示范围
    $faceElements.faceVideo[0].width = 416;
    $faceElements.faceVideo[0].height = 312;
    navigator.webkitGetUserMedia({
        video: true,
        audio: false
    }, function (stream) {
        console.log('摄像头参数', stream, stream.getTracks().length);
        if (stream.getTracks().length <= 0) {
            // 摄像设备连接异常
            $faceElements.faceCheckError.show();
            $faceElements.faceLoginAgainBtn.show();
            // ExamMessageBox._message('摄像头连接异常，请重新连接');
            console.log('摄像头连接异常，请重新连接');
            return
        }
        $faceElements.camera = typeof stream.stop === 'function' ? stream : (stream.getTracks()[0] || stream.getTracks()[1]);
        // stream音视频流
        $faceElements.faceVideo[0].src = window.URL.createObjectURL(stream) || window.webkitURL.createObjectURL(stream);
        stream.onended = function (error) {
            // 摄像设备关闭
            console.log('摄像设备关闭onended:', error);
        };
        stream.onactive = function (data) {
            console.log("onactive:" + data);
        };
        stream.oninactive = function (data) {
            console.log("oninactive:" + data);
        };
        stream.onremovetrack = function (data) {
            console.log("onremovetrack:" + data);
        };
        stream.onaddtrack = function (data) {
            console.log("onaddtrack:" + data);
        };
        // 释放内存stream对象
        URL.revokeObjectURL(stream);
        $faceElements.faceVideo[0].play();
        $faceElements.faceVideo[0].oncanplay = function () {
            // 打开摄像设备
            console.log('摄像设备开启成功');
            if (callback)
                callback()
        };
    }, function (error) {
        console.error('打开摄像头失败', error);
        $faceElements.faceCheckError.show();
        $faceElements.faceLoginAgainBtn.show();
        // ExamMessageBox._message('启动摄像设备异常');
    });
}
// 识别动画
function faceCheckAnimation() {
    var str = "";
    for (var i = 0; i < 121; i++) {
        str += "<div></div>";
    }
    $faceElements.faceLoadingAnimation.append(str).show();
    var faceTimeLimit = 30;
    $faceElements.faceClock.html(faceTimeLimit).show();
    $faceElements.faceVerifyTips.show();
    $faceElements.faceTimer = setInterval(function () {
        faceTimeLimit--;
        if (faceTimeLimit <= 0) {
            clearInterval($faceElements.faceTimer);
            $faceElements.faceClock.hide();
            $faceElements.faceLoadingAnimation.hide();
            return
        }
        $faceElements.faceClock.html(faceTimeLimit).show();
    }, 1000)
}
// 开始抓拍
function startCheckFace() {
    if (!$faceElements.faceClock.is(":visible")) {
        // 识别失败&倒计时结束
        faceCheckFail();
        return
    };
    var drawWidth = $faceElements.faceVideo.width();
    var drawHeight = $faceElements.faceVideo.height();
    var canvasTemp = document.createElement('canvas');
    canvasTemp.width = drawWidth;
    canvasTemp.height = drawHeight;
    var contextTemp = canvasTemp.getContext('2d');
    // 抓拍视频图像
    contextTemp.drawImage($faceElements.faceVideo[0], 0, 0, drawWidth, drawHeight);
    
    // 按尺寸截取模板canvas 宽高比3:4
    var canvasHeight = $faceElements.faceVideo.height();
    var canvasWidth = canvasHeight * 0.75;
    var sliceX = (drawWidth - canvasWidth) / 2;
    var sliceY = (drawHeight - canvasHeight) / 2;
    var canvas = document.createElement('canvas');
    canvas.width = canvasWidth;
    canvas.height = canvasHeight;
    var context = canvas.getContext('2d');

    // 截取最终图片数据
    var imgSrc = contextTemp.getImageData(sliceX, sliceY, drawWidth, drawHeight);
    context.putImageData(imgSrc, 0, 0, 0, 0, drawWidth, drawHeight);
    var confirmImgSrc = canvas.toDataURL('image/jpeg', 1); // base64
    var params_pic = {
        "type": 1,
        "picValue": confirmImgSrc,
        "picWidth": canvasWidth,
        "picHeight": canvasHeight
    }
    ExamCefPln.initFace(function (pln) {
        window.onbeforeunload = function() {
            // 注销人脸识别引擎
            pln.IFRUnInit();
            $faceElements.camera.stop();
        }
        pln.IFRVGetFea(params_pic, function (faceData) {
            console.log(faceData);

            var faceObj = JSON.parse(faceData);
            var faceFea = null;
            if (faceObj.flag == 0 && faceObj.data) {
                faceFea = faceObj.data;
                console.log('脸部特征值facefea' + faceFea);
                // TODO 上传监考机进行人脸识别校验(因为弱编排默认下无法获取对应考生特征值,所以统一传递监考机做匹配)
                getCheckFaceResult(faceFea);
                
            } else {
                startCheckFace();
                console.log('未检测到人脸数据');
            }
        });
    })
}
// 获取人脸识别结果
function getCheckFaceResult(fea) {
    ExamApiService.facefeaLogin({
        ecpKey: SS_CLIENT_INFOS_DATA.Mac, //考试机Mac地址
        ecpId: SS_EXAM_INFOS_DATA.ecpId, //考试机号
        taskId: SS_EXAM_INFOS_DATA.taskId, //任务编码
        fea: fea, // 人脸特征值
        loginIp: SS_CLIENT_INFOS_DATA.IP, // 考试机IP
        resumeFlag: sessionStorage.getItem(SS_EXAM_MODE) == 'resume' ? 1 : 0, // 正常登录 0 // 断点续考登录 1 
        authType: 2, // 登录类型 1准考证 2人脸 3指纹
    }, function(res) {
        if (res.code == 1000 && res.data) {
            // 信息确认页信息
            console.log('获取考生信息requestLogin =>', JSON.stringify(res));
            var datas = typeof res.data == 'string' ? JSON.parse(res.data) : res.data;
            try {
                sessionStorage.setItem(SS_STU_INFOS, JSON.stringify(datas));
            } catch (error) {
                console.log(error);
                console.log('考生照片过大');
                // 图片过大异常
                delete datas.photo;
                sessionStorage.setItem(SS_STU_INFOS, JSON.stringify(datas));
            }
            GETSS_STU_INFOS_DATA();
            $confirmElements.name.html(datas.examineeName);
            $confirmElements.examNum.html(datas.examineeId);
            $confirmElements.imgBox.attr('src', datas.photo);
            faceCheckSuccess();
        }else {
            // 识别失败
            if (!$faceElements.faceClock.is(":visible")) {
                // 识别失败&倒计时结束
                faceCheckFail();
            }else {
                // 再次进行识别
                startCheckFace();
            }
        }
    }, function(error) {
        console.log('人脸识别服务异常')
        // 服务异常
        if (!$faceElements.faceClock.is(":visible")) {
            // 识别失败&倒计时结束
            faceCheckFail();
        }else {
            // 再次进行识别
            startCheckFace();
        }
    })
}
// 识别成功
function faceCheckSuccess() {
    $faceElements.camera.stop();
    clearInterval($faceElements.faceTimer);
    $faceElements.faceClock.html('').hide();
    $faceElements.faceVerifyTips.hide();
    $faceElements.faceLoadingAnimation.hide();
    $faceElements.faceCheckSuccess.show();
    // 一秒后跳转信息确认页
    setTimeout(function() {
        $confirmElements.resetBtn.hide(); // 信息确认页 重填按钮隐藏
        $confirmElements.resetTips.hide(); // 信息确认页 重填按钮隐藏
        showAloneModule(LOGIN_MODE.CONFIRM);
        $faceElements.camera.stop();
    },1000);
}
// 识别失败
function faceCheckFail() {
    console.log('识别失败');
    // $faceElements.camera.stop();
    clearInterval($faceElements.faceTimer);
    $faceElements.faceClock.html('').hide();
    $faceElements.faceVerifyTips.hide();
    $faceElements.faceLoadingAnimation.hide();
    $faceElements.faceCheckFail.show();
    $faceElements.faceLoginAgainBtn.show();
}
// ============== examFace end ==============

// ============== examConfirm start ==============
// 登录
function login(callback) {
    ExamApiService.confirmLogin({
        ecpKey: SS_CLIENT_INFOS_DATA.Mac, //考试机Mac地址
        ecpId: SS_EXAM_INFOS_DATA.ecpId, //考试机号
        taskId: SS_EXAM_INFOS_DATA.taskId, //任务编码
        examineeId: SS_STU_INFOS_DATA.examineeId, //准考证号
        loginIp: SS_CLIENT_INFOS_DATA.IP, // 考试机IP
        resumeFlag: sessionStorage.getItem(SS_EXAM_MODE) == 'resume' ? 1 : 0, // 正常登录 0 // 断点续考登录 1 
    }, function (res) {
        if (res.code == 1000 && res.data) {
            console.log('登录login =>', JSON.stringify(res));
            var datas = typeof res.data == 'string' ? JSON.parse(res.data) : res.data;
            for (var key in datas) {
                //if (SS_STU_INFOS_DATA.hasOwnProperty(key) && datas[key]) {
                // if (datas[key]) {
                    SS_STU_INFOS_DATA[key] = datas[key];
                // }
            }
            sessionStorage.setItem(SS_STU_INFOS, JSON.stringify(SS_STU_INFOS_DATA));
            // 进入试音准备模块
            toPrepare();
            callback(true);
        } else {
            // 异常
            ExamMessageBox._message(res.message);
            callback(false);
        }
    }, function () {
        // 异常
        ExamMessageBox._message('登录异常');
        callback(false);
    })
}

// 新建考生答卷目录
function initStuDir(callback) {
    // 文件夹操作插件
    ExamCefPln.initShell(function (pln) {
        pln.CreateFolder({
            "destPath": GETPATH_ANSWER()
        }, function (data) {
            console.log("新建答卷包文件夹：" + data);
            data = JSON.parse(data);
            if (data.result) {
                console.log('新建考生答卷目录');
                callback();
            } else {
                console.log('新建考生答卷目录失败, 1s重试');
                setTimeout(function () {
                    arguments.callee(callback)
                }, 1000)
            }
        });
    })
}
// ============== examConfirm end ==============

// 获取客户端数据
function initClientOps() {
    var clientOps = cef.message.getAppConfig(); // 客户端
    console.log('考试机配置信息', clientOps);
    sessionStorage.setItem(SS_CLIENT_INFOS, clientOps);
    GETSS_CLIENT_INFOS_DATA();
    if (SS_CLIENT_INFOS_DATA.version) {
        $commonElements.examVersion.html('版本号：' + SS_CLIENT_INFOS_DATA.version);
    } else {
        // UOS无法获取考试机版本
        $commonElements.examVersion.hide();
    }
    // 环境检查任务不响应锁屏码
    // if (SS_CLIENT_INFOS_DATA.SuperLock == 1) {
    //     ExamCefPln.initKeyboardHook(function (pln) {
    //         pln.disable('', function (data) {
    //             console.log("kbHookInst.disable 执行了: " + data);
    //         });
    //     })
    // }
    $commonElements.examNo.html(SS_CLIENT_INFOS_DATA.ecpId);
    updateExamClientState();
}

function updateExamClientState() {
    // 启动考试机成功
    ExamApiService.updateExamState({
        ecpKey: SS_CLIENT_INFOS_DATA.Mac,
        status: STU_STATE.upsuccess, // 启动成功
        message: '启动成功',
    })
}

// 绑定页面事件
function bindPageEvents() {
    // ========== 人脸识别登录 ==========
    // 开始人脸识别
    $faceElements.faceLoginBtn.on('click', function () {
        var _this = this;
        $(_this).hide();
        // 重置摄像设备异常提示
        $faceElements.faceCheckError.hide();
        openFaceVideo(function() {
            faceCheckAnimation();

            // TODO 开始抓拍识别
            startCheckFace();
        });
    })
    // 重新开始
    $faceElements.faceLoginAgainBtn.on('click', function () {
        $(this).hide();
        $faceElements.faceCheckFail.hide();
        $faceElements.faceLoginBtn.click();
    })
    // ========== 准考证登录 ========== 
    // 登录
    var preloginFlag = true;
    $examnumElements.enterBtn.on('click', function () {
        // plan1 回调标识
        if (!preloginFlag) return;
        preloginFlag = false;
        preLogin(function () {
            preloginFlag = true;
        });

        // plan2 节流 防暴力点击
        // clearTimeout(preloginFlag);
        // preloginFlag = setTimeout(function() {
        //     preLogin(function () {
        //     });
        // }, 500)
    });
    // 准考证enter事件 --- 易用性优化
    $examnumElements.examnumInput.unbind('keypress').bind('keypress', function (event) {
        if (event.keyCode == "13") {
            $examnumElements.enterBtn.trigger('click');
        }
    });
    // 重填
    $examnumElements.resetBtn.on('click', function () {
        clearInput();
    })

    // ========== 信息确认 ==========
    // 确认
    var loginFlag = true;
    $confirmElements.enterBtn.on('click', function () {
        if (!loginFlag) return;
        loginFlag = false;
        login(function () {
            loginFlag = true;
        });
    })
    // 重填确认
    $confirmElements.resetBtn.on('click', function () {
        clearInput();
        showAloneModule(LOGIN_MODE.EXAMNUM)
    })
}

function toPrepare() {
    // 更新考生状态 --- 试音中
    // ExamApiService.updateExamState({
    //     examineeId: SS_STU_INFOS_DATA.examineeId, // 考生号
    //     examineeName: SS_STU_INFOS_DATA.examineeName, // 考生姓名
    //     paperCode: SS_STU_INFOS_DATA.paperCode, // 试卷code
    //     ecpKey: SS_CLIENT_INFOS_DATA.Mac, //考试机Mac地址
    //     status: STU_STATE.auditioning, // 试音中
    //     message: '试音中',
    // })
    location.href = 'exam_prepare.html'
}

// 设置考试模式
function setLoginMode(modeCode) {
    // 1：准考证号
    // 2：人脸识别模式
    // 3：指纹识别模式
    modeCode = parseInt(modeCode);
    switch (modeCode) {
        case 1:
            sessionStorage.setItem(SS_EXAM_CURSTATE, EXAM_STATE.prepare);
            showAloneModule(LOGIN_MODE.EXAMNUM);
            break;
        case 2:
            showAloneModule(LOGIN_MODE.FACE);
            break;
        case 3:
            showAloneModule(LOGIN_MODE.FINGER);
            break;
        default:
            showAloneModule(LOGIN_MODE.START);
            break;
    }

}
// 初始化考试信息
function initExamInfos(callback) {
    ExamApiService.getExamInfo({
        ecpKey: SS_CLIENT_INFOS_DATA.Mac,
    }, function (res) {
        // phase：
        // 0：默认阶段--保持锁定界面
        // 1：准备考试--进入登录界面，根据登录校验方式进入相应的界面
        // 2：开始考试--进入考试失败界面
        // 3：结束考试--退出考试机程序
        console.log('获取考试信息getStartupInfoExamClient =>', JSON.stringify(res));
        if (res.code == 1000 && res.data) {
            var datas = typeof res.data == 'string' ? JSON.parse(res.data) : res.data;
            if (!datas.taskId || SS_CLIENT_INFOS_DATA.TaskId != datas.taskId) {
                ExamMessageBox._message('获取任务异常或错误');
                // 当前无考试任务
                ExamCefPln.initWindow(function (pln) {
                    setTimeout(function() {
                        pln.OnClose(function (data) {
                            console.log('获取任务异常或错误, 关闭考试机');
                        });
                    },1000)
                })
                return;
            }
            datas.ecpKey = SS_CLIENT_INFOS_DATA.Mac;
            sessionStorage.setItem(SS_EXAM_INFOS, JSON.stringify(datas));
            GETSS_EXAM_INFOS_DATA();
            // 启动页信息
            $commonElements.commonExamNo.html(datas.ecpId);
            var phaseCode = parseInt(datas.phase);
            switch (phaseCode) {
                case 0:
                    break;
                case 1:
                    setLoginMode(1);
                    break;
                case 2:
                    // 开始考试
                    break;
                case 3:
                    // 结束考试
                    break;
                default:
                    break;
            }
            if (callback)
                callback();
        } else {
            // 异常
            ExamMessageBox._message('获取考试信息异常');
        }
    })
}

function updateResumeExamClientState() {
    // 续考确认更新状态
    ExamApiService.updateExamState({
        ecpKey: SS_CLIENT_INFOS_DATA.Mac,
        status: STU_STATE.upsuccess, // 启动成功
        message: '续考确认',
    })
}

$(function () {
    // 页面启动
    sessionStorage.clear(); // 清空考生数据
    // 清空temp缓存文件
    clearStuDir();
    // 初始化版本信息
    sessionStorage.setItem(SS_EXAM_CURSTATE, EXAM_STATE.lock);
    initClientOps();
    // 初始化考试信息
    initExamInfos();
    // 绑定页面事件
    bindPageEvents();
    // 响应登录模块对应的socket Code
    EXAM_SOCKET._broadcastUtil = function (code, data) {
        switch (code) {
            case EXAM_SOCKET.codeForStatus.toExamnum:
                console.log('强制跳转考生号登录');
                // 进入考生信息确认页后不响应跳转考生号登录
                if ($confirmElements.confirmModule.is(":visible")) return;
                if ($faceElements.camera) {
                    // 关闭摄像
                    $faceElements.camera.stop();
                }
                setLoginMode(1);
                break;
            case EXAM_SOCKET.codeForStatus.toSign:
                console.log('准备考试');
                // setLoginMode(SS_EXAM_INFOS_DATA.authType);
                // TODO 待优化
                initExamInfos()
                break;
            case EXAM_SOCKET.codeForStatus.toStart:
                console.log('开始考试');
                // 未准备就绪
                location.href = 'exam_login.html';
                break;
            case EXAM_SOCKET.codeForStatus.toResume:
                console.log('=============执行断点续考=============', data.data);
                // data.data 为考生账号    data {code:3009, data: 1001}
                sessionStorage.setItem(SS_EXAM_MODE, 'resume');
                // 准备证登录模式
                $examnumElements.examnumInput.val(data.data);
                console.log('=============自动预登陆=============');
                preLogin(function() {
                    console.log('=============开始登陆=============');
                    $confirmElements.resetBtn.hide();
                    $confirmElements.resetInfo.hide();
                    $confirmElements.reset_info_Resume.show();
                    updateResumeExamClientState();
                    //login(function() {});
                });
                break;
            default:
                break;
        }
    }
    sessionStorage.setItem("CURRENT_WEBPAGE", "exam_login.html");
})