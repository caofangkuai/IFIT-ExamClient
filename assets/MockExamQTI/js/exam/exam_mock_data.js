/**
 * 单机版模拟数据
 */
function mockResponseResult(){
    return {"code":1000,"data":null,"message":""};
}

$(function(){
    if(EXAMCLIENT_TYPE == 1){
        SETSS_EXAM_INFOS_DATA();
        SETSS_STU_INFOS_DATA();
        SETSS_CLIENT_INFOS_DATA();
    }
});

function SETSS_EXAM_INFOS_DATA(){
    SS_EXAM_INFOS_DATA={
        "planName":"",
        "taskId":"1000",
        "taskName":"体验流程任务",
        "venueCode":"11001",
        "venueName":"",
        "examRoomName":"第01考场",
        "ecpKey":"",
        "ecpId":"001",
        "batchNum":1,
        "phase":2,
        "isCapturePhoto":0,
        "testAudio":1,
        "speechPattern":"{\"Pattern\":2, \"ErrorLevel\": 0.7 }"
    }
}

function SETSS_STU_INFOS_DATA(){
    SS_STU_INFOS_DATA={
        "batchNum":1,
        "examineeId":"2020062703",
        "examineeName":"李隽逸",
        "paperCode":"100001",
        "primitiveCode":"100001",
        "photo":"static/images/default_user.png",
        "authFlag": 0,
        "answerPassword":"",
        "paperGroupPassword":"",
    }
}

function SETSS_CLIENT_INFOS_DATA(){
    SS_CLIENT_INFOS_DATA={
        "Mac":"",
        "BaseUrl":"http//localhost:8083",
        "version":"6.0.0.1001",
        "ecpId":"001",
        "IP":"127.0.0.1",
        "SuperLock":0,
        "TaskId":"1000",
    }
}