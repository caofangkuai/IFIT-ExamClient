//行为事件：选择、填写、提交等
var EXAM_BEHAVIOR_EVENT={
    SELECT:"select",
    WRITE:"write",
    SUBMIT:"submit"
}

var ExamBehavior = (function(){
    function ExamBehavior(){}

    ExamBehavior.prototype.updateExamBehavior=function(eventType, param){
        var behaviorMemo=JSON.stringify(param);
        ExamApiService.updateExamBehavior({
            "taskId": SS_EXAM_INFOS_DATA.taskId,
            "clientType": 1,
            "ecpKey": SS_CLIENT_INFOS_DATA.Mac,
            "behavior": eventType,
            "behaviorMemo": behaviorMemo
        });
    }
    //选择选项
    ExamBehavior.prototype.selectAnswer=function(questionId, answer){
        this.updateExamBehavior(EXAM_BEHAVIOR_EVENT.SELECT, {
            "name": SS_STU_INFOS_DATA.examineeName,
            "examineeid": SS_STU_INFOS_DATA.examineeId,
            "batchNum": SS_STU_INFOS_DATA.batchNum,
            "question": questionId,
            "answer": answer,
            "event": EXAM_BEHAVIOR_EVENT.SELECT,
            "date":new Date().toFormatString('yyyyMMddHHmmss')
        });
    }
    //填空填写答案
    ExamBehavior.prototype.writeAnswer=function(questionId, answer){
        this.updateExamBehavior(EXAM_BEHAVIOR_EVENT.WRITE, {
            "name": SS_STU_INFOS_DATA.examineeName,
            "examineeid": SS_STU_INFOS_DATA.examineeId,
            "batchNum": SS_STU_INFOS_DATA.batchNum,
            "question": questionId,
            "answer": answer,
            "event": EXAM_BEHAVIOR_EVENT.WRITE,
            "date":new Date().toFormatString('yyyyMMddHHmmss')
        });
    }
    //提前提交按钮
    ExamBehavior.prototype.submitAnswer=function(identifier){
        this.updateExamBehavior(EXAM_BEHAVIOR_EVENT.SUBMIT, {
            "name": SS_STU_INFOS_DATA.examineeName,
            "examineeid": SS_STU_INFOS_DATA.examineeId,
            "batchNum": SS_STU_INFOS_DATA.batchNum,
            "question":identifier,
            "event": EXAM_BEHAVIOR_EVENT.SUBMIT,
            "date":new Date().toFormatString('yyyyMMddHHmmss')
        });
    }
    return new ExamBehavior();
})();