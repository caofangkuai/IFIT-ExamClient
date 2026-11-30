// 右侧栏考生信息展示
var $slideModule = {
    stuImg: $('#stuImg'), // 考生头像
    stuName: $('#stuName'), // 考生姓名
    stuNum: $('#stuNum'), // 考生准考证号码
    examNum: $('#examNum'), // 考试机号
    playVoiceSet: $('#playVoice'), // 放音音量调节
    recordVoiceSet: $('#recordVoice'), // 录音音量设置
}

// 放音调节是否展示
function showPlayVoiceSet(showFlag) {
    if (showFlag) {
        $slideModule.playVoiceSet.css('visibility', 'visible');
    }else {
        $slideModule.playVoiceSet.css('visibility', 'hidden');
    }
}
// 录音调节是否展示
function showRecordVoiceSet(showFlag) {
    if (showFlag) {
        $slideModule.recordVoiceSet.css('visibility', 'visible');
    }else {
        $slideModule.recordVoiceSet.css('visibility', 'hidden');
    }
}

function bindVoiceSetHandle($DomContainerObj, setType) {
    // 调节音量大小
    if ($DomContainerObj.length <= 0) return;

    // 初始化音量
    ExamCefPln.initShell(function(pln) {
        pln.GetVol(setType, function(data) {
            console.log('获取完毕' + (setType == 1?'放音':'录音'), data);
            data = typeof data == 'string'? JSON.parse(data) : data;
            $DomContainerObj.find('em').css('width', data.volume + '%');
        })
    })

    // setType   0-录音，1-放音
    // 鼠标按下
    $DomContainerObj.off('mousedown').on('mousedown', function(ed) {
        var allD = $(this).width();
        var curD = ed.offsetX;
        var curValueD = curD / allD * 100;
        curValueD = parseInt(curValueD);
        if (curValueD >= 100 || curValueD <= 10) return;
        ExamCefPln.initShell(function(pln) {
            pln.SetVol(curValueD, setType, function(data) {
                console.log('设置完毕' + (setType == 1?'放音':'录音'), curValueD);
            })
        })
        $(this).find('em').css('width', curValueD + '%');
        // 绑定move事件
        $DomContainerObj.off('mousemove').on('mousemove', function(e) {
            var _this = this;
            var all = $(this).width();
            var cur = e.offsetX;
            var curValue = cur / all * 100;
            curValue = parseInt(curValue);
            if (curValue >= 100 || curValue <= 10) return;
            ExamCefPln.initShell(function(pln) {
                pln.SetVol(curValue, setType, function(data) {
                    console.log('设置完毕' + (setType == 1?'放音':'录音'), curValue);
                })
            })
            $(_this).find('em').css('width', curValue + '%');
        })
    })
    // 鼠标放开&鼠标离开操作区域
    $DomContainerObj.off('mouseup mouseleave').on('mouseup mouseleave', function(e) {
        $DomContainerObj.off('mousemove');
    })
}

// 绑定slide相关事件
function bindEvents() {
    // 放音音量设置
    bindVoiceSetHandle($slideModule.playVoiceSet.find('.voice-progress'), 1);
    // 录音音量设置
    bindVoiceSetHandle($slideModule.recordVoiceSet.find('.voice-progress'), 0);
}

// 展示考生数据信息
function showStuInfos() {
    if (!SS_STU_INFOS_DATA) return;
    // 展示学生头像图片
    $slideModule.stuImg.attr('src', SS_STU_INFOS_DATA.photo);
    // 姓名
    $slideModule.stuName.html(SS_STU_INFOS_DATA.examineeName);
    // 准考证号码
    if (SS_STU_INFOS_DATA.examineeId.length > 14) {
        // 超出部分文本前方添加省略符(考生号前方数字为统一编号)
        var html = '<span class="tooltip" data-tip="'+SS_STU_INFOS_DATA.examineeId+'">...' + 
                    SS_STU_INFOS_DATA.examineeId.slice(-14) + '</sapn>';
        $slideModule.stuNum.html(html);
    }else {
        $slideModule.stuNum.html(SS_STU_INFOS_DATA.examineeId);
    }
    // 考试机号
    $slideModule.examNum.html(SS_EXAM_INFOS_DATA.ecpId);
}


$(function() {
    // 展示考生信息
    showStuInfos()
    // 绑定音量调试事件
    bindEvents();
})