function initWebpages(){
    if(EXAMCLIENT_TYPE == 1){
        //单机体验版
        $("#recordVoice").hide();
        $("#closeClient").show();
        // 关闭考试机
        $('#closeClient').on('click', function() {
            ExamCefPln.initWindow(function(pln) {
                pln.OnClose();
            })
        })
    }else{
        //正式版本
        $("#closeClient").hide();
    }
}

$(function () {
    // 考试结束
    console.log('考试结束');
    //初始化界面
    initWebpages();

    // 响应模块对应的socket Code
    EXAM_SOCKET._broadcastUtil = function (code) {
        switch (code) {
            case EXAM_SOCKET.codeForStatus.toSign:
                console.log('考试结束响应准备考试指令');
                ExamCefPln.initWindow(function (pln) {
                    pln.OnClose(function (data) {
                        console.log('关闭考试机 close window : ', data);
                    });
                })
                break;
            default:
                break;
        }
    }
    // 考试结束
    // 校验是否需要发送失败消息
    // 跨批次不会更新考生失败状态
    console.log(location.href)
    var locationData = location.search.slice(1).split('=');
    var sendFlag = locationData[1];
    if (sendFlag != 0) {
        ExamApiService.updateExamState({
            examineeId: SS_STU_INFOS_DATA.examineeId, // 考生号
            examineeName: SS_STU_INFOS_DATA.examineeName, // 考生姓名
            paperCode: SS_STU_INFOS_DATA.paperCode, // 试卷code
            batchNum: SS_STU_INFOS_DATA.batchNum, // 当前场次
            ecpKey: SS_CLIENT_INFOS_DATA.Mac, //考试机Mac地址
            status: STU_STATE.failure, // 考试结束
            message: '考试失败',
        })
    }
    if(sendFlag == 2){
        $("#tip-msg").html("<h4>考试终止，请联系监考老师处理。</h4>");
    }
    // TODO 轮询校验考试状态

})