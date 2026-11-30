// 考试流程相关Dom
var $examflow = {
    commonPage: $('.mk-content'), // 通用页面
    flowModule: $('#context'), // 考试流程
    uploadIngModule: $('#uploading'), // 上传中
    uploadSuccessModule: $('#uploadsuccess'), // 上传成功
    uploadFailModule: $('#uploadfail'), // 上传失败
    upAgainBtn: $('#uploadagainBtn'), // 重新上传按钮
    recordPanle :$(".record-ing") //录音条容器
}
// 底部模块
var $footerElements = {
    flowTips: $('#flow_tips'), // 流程状态提示
    commonCountDown: $('#commonCountDown'), // 等待计时
    playContainer: $('#playContainer'), // 播放相关容器
    recordContainer: $('#recordContainer'), // 录音相关容器
    waveCon: $('#waveCon'), // 波形容器
    waveCanvas: $('#waveform'), // 波形canvas
    progressCon: $('#progressCon'), // 进度容器
    progressCell: $('#progressCell'), // 进度值item
    recordTime: $('#recordCountDown'), // 录音计时
    submitQuestionBtn: $('#btnFinish'), //提交本题
    wavFromCtr: new waveForm({
        domId: 'waveform', // 绘制波形对应容器DOM ID
    })
}
var CUR_FLOWSTATE=STU_STATE.answering;  //当前流程进度
var CUR_TESTPAER_TITLE=''; //题目Title

// 绑定页面事件
function bindPageEvents() {
    // 重新上传答卷包
    $examflow.upAgainBtn.on('click', function () {
        console.log('重新上传答卷包');
        uploadIng();
    });

    //提交本题
    $footerElements.submitQuestionBtn.on('click', function () {
        // QtiMedia.stopRecord();
        QTIEngine.skipAction();
        $(this).hide();
        var identifier = QTIEngine.currentItemRef ? QTIEngine.currentItemRef.identifier : "";
        ExamBehavior.submitAnswer(identifier);
    });
    
    // 暂停
    $('#pauseItem').on('click', function() {
        // pause && continue
        var currentStatus = $(this).data('qtistatus');
        console.log(currentStatus)
        if (currentStatus == 'pause') {
            // 暂停逻辑
            QTIEngine.pause();
            $(this).html('<span>继<em style="visibility: hidden;">一</em>续</span>');
            $(this).data('qtistatus', 'continue');
            // 禁用 上一题/下一题/下一步
            $('#preItem').addClass('btn-disabled');
            $('#nextItem').addClass('btn-disabled');
            $('#nextStep').addClass('btn-disabled');
        }else if (currentStatus == 'continue') {
            // 继续逻辑
            QTIEngine.continue();
            $(this).html('<span>暂<em style="visibility: hidden;">一</em>停</span>');
            $(this).data('qtistatus', 'pause');
            // 启用 上一题/下一题/下一步
            $('#preItem').removeClass('btn-disabled');
            $('#nextItem').removeClass('btn-disabled');
            $('#nextStep').removeClass('btn-disabled');
        }else {
            alert('错误')
        }
    })
    // 上一题
    $('#preItem').on('click', function() {
        if ($(this).hasClass('btn-disabled') && $('#pauseItem').data('qtistatus') == 'continue') return;
        QTIEngine.preItem();
    })

    // 下一题
    $('#nextItem').on('click', function() {
        if ($(this).hasClass('btn-disabled') && $('#pauseItem').data('qtistatus') == 'continue') return;
        QTIEngine.nextItem();
    })

    // 下一步
    $('#nextStep').on('click', function() {
        if ($(this).hasClass('btn-disabled') && $('#pauseItem').data('qtistatus') == 'continue') return;
        QTIEngine.skipAction();
    })

    // 关闭考试机
    $('#closeClient').on('click', function() {
        ExamCefPln.initWindow(function(pln) {
            pln.OnClose();
        })
    })
    
    window.addEventListener('mousedown', function(e){
        if(e.button == 1){
            e.preventDefault();
        }
    });
}
//初始化页面
function initWebpages(){
    if(EXAMCLIENT_TYPE == 1){
        //单机体验版
        $('#btnsContainer').show();
        $('#closeClient').show();
        $('#recordVoice').hide();
    }else{
        //正式版本
        $('#btnsContainer').hide();
        $('#closeClient').hide();
    }

    window.addEventListener('mousedown', function(e){
        if(e.button == 1){
            e.preventDefault();
        }
    });
}

//选择题点击选择答案
function CheckAnswer(questionId, radioBox) {
    //设置点中的样式
    var $parent = $(radioBox).parent().children();
    $.each($parent, function (liIndex, li) {
        $(li).removeClass("active");
        $(radioBox).find(":radio").removeAttr("checked");
    })
    $(radioBox).addClass("active");
    var radio = $(radioBox).find(":radio")
    radio.prop("checked", true); //选中
    
    ExamBehavior.selectAnswer(questionId, radio.val());
}
//填空题内容发生改变且失去焦点
function FillBlankChanged(obj){
    var questionId = $(obj).attr("name") || "";
    ExamBehavior.writeAnswer(questionId, $(obj).val());
}

//添加样式,选项口语题去掉浮动样式
function addClass(questionId, radiobox){
    $(radiobox).css("color","black");
    $(".choiceOral").css('border-color',"white");
    // .question-type .type-choice-item .choice-item-option li.active
    // .question-type .type-choice-item .choice-item-option li:hover .choice-item-img, .question-type .type-choice-item .choice-item-option li:hover i:before
}


// 获取试卷所有录音文件列表
function getAllFileList() {
    // var voiceFileList = QTIEngine.getAllExternalAnswers().allItems();
    var answerList = QTIEngine.getAllAnswers().allItems();
    console.log('答卷录音文件列表', answerList);
    var list = [];
    for (var answerKey in answerList) {
        var curAnswer = answerList[answerKey];
        curAnswer = typeof curAnswer == 'string' ? JSON.parse(curAnswer) : curAnswer;
        if (curAnswer.type == 'oral') {
            // 提取口语题
            var newObj = {};
            newObj.name = curAnswer.value;
            newObj.type = curAnswer.category ? curAnswer.category.toLowerCase() : '';
            list.push(newObj);
        }
    }
    return list;
}

// 开始上传
function beginUpload() {
    console.log('最终答卷包开始上传...');

    if (EXAMCLIENT_TYPE == 1) {
        return uploadEndSuccess();
    }

    var uploadFileList = getAllFileList();
    var uploadAnswerJson = QTIEngine.getAllAnswers().allItems();

    // 格式化数据
    // 区分上传文件列表 && xml文件
    // var uploadAnswerJson = {
    //     "LASAAAA": {
    //         "serialNum": "",
    //         "type": "listen",
    //         "category": ,
    //         "value": "1"
    //     },
    //     "RTRAAA": {
    //         "category": "read_chapter",
    //         "serialNum": "2-1-1-1",
    //         "type": "oral",
    //         "value": "RTRAAA.wov"
    //     }
    // }

    console.log('获取上传文件列表 uploadFileList =>>>>', uploadFileList);
    console.log('获取答卷列表 uploadAnswerJson =>>>>', uploadAnswerJson);
    var aqcSwitch= uploadFileList.length == 0 ? false : true;
    uploadAnswer(uploadFileList, uploadAnswerJson, aqcSwitch, true, true, function (result, code) {
        if (result) {
            uploadEndSuccess();
        } else {
            // 上传失败
            if (code == 2105) {
                // 接口限流&重新上传
                console.log('接口限流, 重新上传');
                uploadIng();
            }else {
                uploadEndFail();
            }
        }
    })
}

// uploadIng 上传答卷中
function uploadIng() {
    // 作答完成, 开始上传答卷包
    $examflow.commonPage.hide();
    $examflow.uploadIngModule.show();
    // 开始上传
    beginUpload();
    // 更新考试状态
    ExamApiService.updateExamState({
        examineeId: SS_STU_INFOS_DATA.examineeId, // 考生号
        examineeName: SS_STU_INFOS_DATA.examineeName, // 考生姓名
        paperCode: SS_STU_INFOS_DATA.paperCode, // 试卷code
        batchNum: SS_STU_INFOS_DATA.batchNum, // 当前场次
        ecpKey: SS_CLIENT_INFOS_DATA.Mac, //考试机Mac地址
        status: STU_STATE.uploading, // 答卷上传中
        message: '上传中',
    })
    CUR_FLOWSTATE = STU_STATE.uploading;
}

// 上传成功
function uploadEndSuccess(msg) {
    // 成功
    $examflow.commonPage.hide();
    $examflow.uploadSuccessModule.show();

    // TODO 展示aqc结果
    // 答卷校验成功并且上传成功才作为考试完成
    ExamApiService.updateExamState({
        examineeId: SS_STU_INFOS_DATA.examineeId, // 考生号
        examineeName: SS_STU_INFOS_DATA.examineeName, // 考生姓名
        paperCode: SS_STU_INFOS_DATA.paperCode, // 试卷code
        batchNum: SS_STU_INFOS_DATA.batchNum, // 当前场次
        ecpKey: SS_CLIENT_INFOS_DATA.Mac, //考试机Mac地址
        status: aqcFlag ? STU_STATE.finish : STU_STATE.abnormal, // 考试完成
        message: aqcFlag ? '考试完成' : '语音异常',
    })
    CUR_FLOWSTATE = STU_STATE.finish;
    // 清空文件夹
    clearStuDir();
}

// 上传失败
function uploadEndFail(msg) {
    // 失败
    $examflow.commonPage.hide();
    $examflow.uploadFailModule.show();
    // 更新考试状态
    ExamApiService.updateExamState({
        examineeId: SS_STU_INFOS_DATA.examineeId, // 考生号
        examineeName: SS_STU_INFOS_DATA.examineeName, // 考生姓名
        paperCode: SS_STU_INFOS_DATA.paperCode, // 试卷code
        batchNum: SS_STU_INFOS_DATA.batchNum, // 当前场次
        ecpKey: SS_CLIENT_INFOS_DATA.Mac, //考试机Mac地址
        status: STU_STATE.uploadfail, // 答卷上传失败
        message: '上传失败',
    })
    CUR_FLOWSTATE = STU_STATE.uploadfail;
}

// 展示流程状态
function showFlowTips(showFlag, msg) {
    $footerElements.flowTips.html(msg);
    if (showFlag) {
        $footerElements.flowTips.show();
    } else {
        $footerElements.flowTips.hide();
    }
}

// 展示record相关进度操作
function showRecord(showFlag, type) {
    if (showFlag) {
        // 展示进度
        if (type == 'wave') {
            $footerElements.waveCon.show();
            $footerElements.progressCon.hide();
        } else {
            $footerElements.progressCon.show();
            $footerElements.waveCon.hide();
        }
        $footerElements.recordContainer.show();
    } else {
        $footerElements.recordContainer.hide();
        $footerElements.waveCon.hide();
        $footerElements.progressCon.hide();
    }
}

// 展示放音动画
function showPlayAnimation(showFlag) {
    if (showFlag) {
        $footerElements.playContainer.show();
    } else {
        $footerElements.playContainer.hide();
    }
}

// qti集成相关业务操作 --- media
function QTIMeidaWithBusiness() {
    /**显示倒计时 */
    QtiMedia.events.onCountDown = function (leftTime, userData) {
        // console.log(' %c ' + leftTime + ' | %c ' + userData, 'color:blue;', 'color:red;');
        if (leftTime > 0) {
            // 开始计时
            if (userData == "interrupt" || userData == "recordCount") {
                // 录音倒计时
                $footerElements.recordTime.html(leftTime).show();
                $footerElements.commonCountDown.html('').hide();
            } else {
                // 等待倒计时
                $footerElements.recordTime.html('').hide();
                $footerElements.commonCountDown.html(leftTime).show();
            }
        } else {
            QtiMedia.events.onWaitDec = null;
            // 计时结束
            $footerElements.recordTime.html('').hide();
            $footerElements.commonCountDown.html('').hide();
        }
    }

    // 进度???
    QtiMedia.events.onProgress = function (progress, userData) {
        if (progress >= 1 && userData == "interrupt") {
            // 展示提交按钮
            $footerElements.submitQuestionBtn.show();
        }
    }

    // 展示流程状态文本
    QtiMedia.events.onShowTitle = function (title) {
        showFlowTips(true, title);
    }

    // 等待流程结束
    QtiMedia.events.onWaitEnd = function () {
        $footerElements.commonCountDown.html('')
    }

    // 开始录音
    QtiMedia.events.onRecordBegin = function (data) {
        showRecord(true, 'wave');
        $footerElements.wavFromCtr.__clearWaveForm();
    }

    // 录音结束
    QtiMedia.events.onRecordEnd = function (data) {
        showRecord(false);
        $footerElements.submitQuestionBtn.hide();
        $footerElements.wavFromCtr.__clearWaveForm();
    }

    // 开始播放
    QtiMedia.events.onPlayBegin = function (data) {
        showPlayAnimation(true);
        $footerElements.wavFromCtr.__clearWaveForm();
    }

    // 播放结束
    QtiMedia.events.onPlayEnd = function (data) {
        showPlayAnimation(false);
        $footerElements.wavFromCtr.__clearWaveForm();
    }

    QtiMedia.events.onWaveform = function (data) {
        // 缓存波形数据
        $footerElements.wavFromCtr.__setCacheWave(data, QtiMedia.recordAllTime);
        // 绘制波形图
        // $footerElements.wavFromCtr.__onWaveform(data, QtiMedia.recordAllTime);
    }

    // 插拔耳机异常处理
    var deviceInputStatus = true; // 耳机是否插入状态
    QtiMedia.events.onError = function (data) {
        console.error('QtiMedia.events.onError/errcallback');
        console.error(data);
        var errorCode = data; // 异常状态码
        if (errorCode == '16950') return; // 16950异常状态码暂不处理
        if (errorCode == '16944' || errorCode == '16948') {
            if (!QtiMedia.sndErrorStatus || deviceInputStatus) return;
            deviceInputStatus = true; // 插入
            console.log('重新插入设备...');
            // 重新初始化snd
            QtiMedia.initSndUtil(function () {
                ExamMessageBox._closeDialog();
                // 继续流程
                QTIEngine.continue();
                QtiMedia.sndErrorStatus = false;
                if(CUR_FLOWSTATE == STU_STATE.answering){
                    ExamApiService.updateExamState({
                        examineeId: SS_STU_INFOS_DATA.examineeId, // 考生号
                        examineeName: SS_STU_INFOS_DATA.examineeName, // 考生姓名
                        paperCode: SS_STU_INFOS_DATA.paperCode, // 试卷code
                        batchNum: SS_STU_INFOS_DATA.batchNum, // 当前场次
                        ecpKey: SS_CLIENT_INFOS_DATA.Mac, //考试机Mac地址
                        status: STU_STATE.answering, // 考试中
                        message: CUR_TESTPAER_TITLE || '正在答题',
                    })
                }
            })
        } else {
            // 设备异常处理
            // 停止流程 展示弹框
            if (!QtiMedia.sndUtil) return;
            QtiMedia.sndErrorStatus = true;
            deviceInputStatus = false; // 拔出
			//正在录音立即跳转到结束页面
            if(!$examflow.recordPanle.is(":hidden")){
                location.href = 'exam_end.html';
            }
            ExamMessageBox._tips('耳机脱落，请检查重新连接耳机。');
            // 暂停流程
            QTIEngine.pause();
            QtiMedia.sndUtil.destroy();
            QtiMedia.sndUtil = null;
            if(CUR_FLOWSTATE == STU_STATE.answering){
                ExamApiService.updateExamState({
                    examineeId: SS_STU_INFOS_DATA.examineeId, // 考生号
                    examineeName: SS_STU_INFOS_DATA.examineeName, // 考生姓名
                    paperCode: SS_STU_INFOS_DATA.paperCode, // 试卷code
                    batchNum: SS_STU_INFOS_DATA.batchNum, // 当前场次
                    ecpKey: SS_CLIENT_INFOS_DATA.Mac, //考试机Mac地址
                    status: STU_STATE.answering, // 考试中
                    message: '耳机脱落',
                })
            }
        }
    }

    QtiMedia.events.onRecordError = function() {
        console.log('QtiMedia.events.onRecordError / 录音异常, 考试结束');
        ExamMessageBox._tips('录音中耳机脱落，考试即将终止，请联系相关人员进行重考。');
        setTimeout(function() {
            location.href = 'exam_end.html';
        }, 2000)
    }
}

// qti集成相关业务操作 --- Engine(流程关键节点)
function QTIEngineWithBusiness() {

    // 每道题testPart开始()
    QTIEngine.events.onTestPartStart = function (eventArgs, callback) {
        console.log('===== 答题中 =====', eventArgs.segement.title);
        CUR_TESTPAER_TITLE = eventArgs.segement.title;
        // 更新考试中状态
        ExamApiService.updateExamState({
            examineeId: SS_STU_INFOS_DATA.examineeId, // 考生号
            examineeName: SS_STU_INFOS_DATA.examineeName, // 考生姓名
            paperCode: SS_STU_INFOS_DATA.paperCode, // 试卷code
            batchNum: SS_STU_INFOS_DATA.batchNum, // 当前场次
            ecpKey: SS_CLIENT_INFOS_DATA.Mac, //考试机Mac地址
            status: STU_STATE.answering, // 考试中
            message: CUR_TESTPAER_TITLE || '正在答题',
        })

        // 抓拍照片 // 区分LEI欢迎语节点(page为数值型,page值有itemScreen反推,欢迎语testPart没有item故page值为默认id字符)
        if (!isNaN(parseInt(eventArgs.segement.page)) && SS_EXAM_INFOS_DATA.isCapturePhoto == 1 && SS_CLIENT_TYPE_DATA == 'Win32') {
            setTimeout(function() {
                Kodak.captureStart(eventArgs.segement.title, false);
            }, (Math.random()*5 + 5)*1000);
        }

        if (callback) callback();
    }

    // PageEnd 断点存储的节点
    QTIEngine.events.onAssessmentPageEnd = function (eventArgs, callback) {
        if (EXAMCLIENT_TYPE == 1) {
            return callback && callback();
        }
        
        console.log('===== 断点信息保存 ===== / onAssessmentPageEnd', eventArgs);
        // 断点数据保存
        // page / randomInfo
        // 缓存断点续考数据
        var randomInfo = QTIResource.getRandomInfo();
        sessionStorage.setItem('QTI_RANDOMINFO', JSON.stringify(randomInfo));
        var pageId = eventArgs.pageId;
        sessionStorage.setItem('QTI_PAGE', pageId);

        // 过程中上传答卷包
        var uploadFileList = getAllFileList();
        var uploadAnswerJson = QTIEngine.getAllAnswers().allItems();
        uploadAnswer(uploadFileList, uploadAnswerJson, false, false, false, function(result) {
            console.log('过程中上传oef数据');
            console.log(result);
        })

        if (callback) callback();
    }

    // 试卷流程结束
    QTIEngine.events.onAssessmentTestEnd = function (eventArgs) {
        console.log('===== 作答完成 =====', eventArgs);
        // 关闭摄像设备
        if (SS_CLIENT_TYPE_DATA == 'Win32')
            Kodak.stopCamera();
        // 校验考生身份信息(是否超过60%正常比率)
        console.log(STU_AUTHFLAGMAP);
        var authFlagValues = Object.keys(STU_AUTHFLAGMAP).map(function(e) { // values数组中值仅有(1or2)直接sort即可
            return STU_AUTHFLAGMAP[e];
        }).sort()
        console.log(authFlagValues)
        if (authFlagValues.length > 0) {
            // 正常抓拍比例计算[]中值1为正常,2为异常
            var authSuccessResultRate = (authFlagValues.lastIndexOf(1)+1)/authFlagValues.length || 0;
            if (authSuccessResultRate > 0.6) {
                STU_AUTHFLAG = 1;
            }else {
                STU_AUTHFLAG = 2;
            }
        }
        console.log(STU_AUTHFLAG)
        var currentStuState = JSON.parse(sessionStorage.getItem(SS_STU_CURSTATE));
        ExamApiService.updateExamState(currentStuState);
        
        sessionStorage.setItem(SS_EXAM_ENDTIME, new Date());
        showFlowTips(false);
        // 开始上传
        uploadIng();
    }
}

// 开始考试 校验是否为断点续考
function startExam(callback) {
    var examMode = sessionStorage.getItem(SS_EXAM_MODE);
    if (examMode == 'resume') {
        // 读取答卷数据
        // randominfo & lastposition & answers
        ExamCefPln.initFile(function (pln) {
            pln.readfile(GETPATH_ANSWER() + SS_STU_INFOS_DATA.examineeId + '.xml', function(data) {
                console.log('===============resume data===============', data);
                // 监考机无考中数据包, 无法读取答卷数据xml, 从第一题开始重新作答
                var xmldata = JSON.parse(data).data;
                // var xmldata = data;
                if (!xmldata) return callback();
                var x = new X2JS();
                var xmlJson = x.xml2js(xmldata);
                console.log('===============resume===============', xmlJson);
                // 断点续考前考生抓拍身份验证信息
                STU_AUTHFLAGMAP = xmlJson.examination.examinfo.authflag || {};
                STU_AUTHFLAGMAP = typeof STU_AUTHFLAGMAP == 'string'? JSON.parse(STU_AUTHFLAGMAP) : STU_AUTHFLAGMAP;
                var resumeInfo = {
                    answers: xmlJson.examination.answersheet.answers.question || [],
                    randomInfo: xmlJson.examination.examinfo.randominfo || null,
                    lastposition: xmlJson.examination.examinfo.lastposition || ''
                }
                if (resumeInfo.answers.length == undefined) {
                    var temp = new Array();
                    temp.push(resumeInfo.answers);
                    resumeInfo.answers = temp;
                }
                console.log('===============resume change===============', resumeInfo)
                callback(resumeInfo)
            })
        })
    }else {
        callback()
    }
}

// 初始化试卷加载
function initPaper(resumeData, callback) {
    // qti试卷资源路径配置
    QTIResource.paperRoot = EXAMCLIENT_TYPE == 1 ? window.GETPATH_PAPER() : window.GET_UT_PATH_PAPER();
    // 答卷路径
    QTIResource.answerRoot = window.GETPATH_ANSWER();
    // 断点续考信息默认null / 断点传入新值
    var randomInfo = null;
    if (resumeData) {
        randomInfo = resumeData.randomInfo || null;
        QTIResource.getResumeInfo = function(fn) {
            fn(resumeData);
        }
    }
    // 加载试卷
    QTIEngine.initialize(randomInfo==null?null:JSON.parse(randomInfo)._hash, function () {
        console.log('试卷已经解析完成...');

        // QTI集成考试相关业务
        QTIMeidaWithBusiness();
        QTIEngineWithBusiness();

        // 启动引擎流程
        QTIEngine.start();
        // 启动成功
        if (callback)
            callback();
    });
}

$(function () {
    var currentWebpage = sessionStorage.getItem("CURRENT_WEBPAGE");
    console.log(currentWebpage);
    if(EXAMCLIENT_TYPE != 1 && currentWebpage == "exam_integration.html"){
        console.log('考试页面重复加载，即将进入考试失败。');
        location.href = 'exam_end.html?sendFlag=2';
        return;
    }
    sessionStorage.setItem("CURRENT_WEBPAGE", "exam_integration.html");
    
    CUR_FLOWSTATE=STU_STATE.answering;
    // 不展示录音音量调节
    showRecordVoiceSet(false);
    // 绑定页面相关事件
    bindPageEvents();
    //初始化页面
    initWebpages();

    // 初始化抓拍(isCapturePhoto 0不进行抓拍 1执行考中抓拍)
    if (SS_EXAM_INFOS_DATA.isCapturePhoto === 1 && SS_CLIENT_TYPE_DATA == 'Win32') {
        Kodak.init(function() {console.log('Kodak.init / 考中抓拍初始化完成')});
    }
    // 记录开始考试时间
    sessionStorage.setItem(SS_EXAM_BEGINTIME, new Date());
    // 更新考试状态
    sessionStorage.setItem(SS_EXAM_CURSTATE, EXAM_STATE.exam);
    // 开始加载
    if(EXAMCLIENT_TYPE == 1){
        var params_unzip = {
            zipFile: GETPATH_PAPER() + 'paper.oee', //待解压的源文件
            destPath: GETPATH_PAPER(), //解压目录
            filter: '', //默认空
            passWord: '9290c9fe-3059-4651-a831-ae031801d523' //默认空
        }
        ExamCefPln.initZip(function (pln) {
            pln.unzip(params_unzip, function (data) {
                console.log('=== 解压完成 ===', data)
                if (data == 0) {
                    // 解压成功
                    console.log('解压成功');
                    initPaper();
                } else {
                    // 解压失败
                    console.error('解压失败');
                }
            });
        })
    }else{
        startExam(function(data) {
            initPaper(data, function(){
                CUR_TESTPAER_TITLE=QTIEngine.currentItemRef.title;
                // 更新考试中状态
                ExamApiService.updateExamState({
                    examineeId: SS_STU_INFOS_DATA.examineeId, // 考生号
                    examineeName: SS_STU_INFOS_DATA.examineeName, // 考生姓名
                    paperCode: SS_STU_INFOS_DATA.paperCode, // 试卷code
                    batchNum: SS_STU_INFOS_DATA.batchNum, // 当前场次
                    ecpKey: SS_CLIENT_INFOS_DATA.Mac, //考试机Mac地址
                    status: STU_STATE.answering, // 考试中
                    message: CUR_TESTPAER_TITLE || '正在答题',
                });
            });
        })
    }

    EXAM_SOCKET._broadcastUtil = function (code, data){
        switch(code){
            case EXAM_SOCKET.codeForStatus.uploadAgain:
                console.log('broadcast uploadAgain ', data.data);
                var taskId = data.data.taskId;
                if(SS_EXAM_INFOS_DATA.taskId == taskId && (CUR_FLOWSTATE==STU_STATE.uploading || CUR_FLOWSTATE == STU_STATE.uploadfail)){
                    //上传失败的响应
                    uploadIng();
                }
            break;
            default:
                break;
        }
    }
});