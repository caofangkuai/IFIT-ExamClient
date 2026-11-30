var ExamApiService = (function () {

    function ExamApiService() {
        this.network_err_count = 0;
    }

    //发起http请求
    ExamApiService.prototype.__sendRequest = function (path, sendType, param, success_callback, err_callback) {
        var _this = this;
        var clientOps = JSON.parse(cef.message.getAppConfig());
        if(typeof(clientOps.ExamClientType) != "undefined" && clientOps.ExamClientType == 1){
            var mockResult = mockResponseResult();
            if (success_callback)
                success_callback(mockResult);
            return; 
        }
        var baseUrl = clientOps.BaseUrl;
        if (sendType == 'POST' && param)
            param = JSON.stringify(param);

        $.ajax({
            url: baseUrl + path,
            contentType: "application/json",
            type: sendType,
            data: param,
            success: function (result) {
                if (success_callback)
                    success_callback(result);
            },
            error: function (error) {
                console.log('网络请求异常...');
                console.log(error);
                if (err_callback)
                    err_callback(error);
            }
        })
    };

    //获取考试机信息
    ExamApiService.prototype.getExamInfo = function (param, success_callback, err_callback) {
        this.__sendRequest('/client/getStartupInfoExamClient', 'GET', param, success_callback, err_callback);
    };

    // 人脸识别登录
    ExamApiService.prototype.facefeaLogin = function (param, success_callback, err_callback) {
        this.__sendRequest('/examinee/featureLogin', 'POST', param, success_callback, err_callback);
    };

    //查询登录权限 -- 判断是否可登录
    ExamApiService.prototype.examLogin = function (param, success_callback, err_callback) {
        this.__sendRequest('/examinee/requestLogin', 'POST', param, success_callback, err_callback);
    };

    //确认登录
    ExamApiService.prototype.confirmLogin = function (param, success_callback, err_callback) {
        this.__sendRequest('/examinee/login', 'POST', param, success_callback, err_callback);
    };

    //更新考生状态
    ExamApiService.prototype.updateExamState = function (param, success_callback, err_callback) {
        // 本地记录最新考生状态
        sessionStorage.setItem(SS_STU_CURSTATE, JSON.stringify(param));
        console.log("更新考生状态 => " + JSON.stringify(param));
        if (EXAM_SOCKET.disconnectStatus)  {
            console.log('失去连接状态, 仅本地记录, 等待socket重连状态判断...');
            return;
        }
        this.__sendRequest('/client/sendExamState', 'POST', param, success_callback, err_callback);
    };

    // 获取考生状态 client/getExamState
    ExamApiService.prototype.getExamState = function (param, success_callback, err_callback) {
        this.__sendRequest('/client/getExamState', 'GET', param, success_callback, err_callback);
    };

    // 获取试卷md5
    ExamApiService.prototype.getDownloadPaperMd5 = function (param, success_callback, err_callback) {
        this.__sendRequest('/client/getPaperMD5', 'GET', param, success_callback, err_callback);
    };

    // 更新考试机硬件信息
    ExamApiService.prototype.updatePcInfo = function (param, success_callback, err_callback) {
        this.__sendRequest('/environmentCheck/addCheckData', 'POST', param, success_callback, err_callback);
    };

    //同步考生行为轨迹
    ExamApiService.prototype.updateExamBehavior = function (param, success_callback, err_callback) {
        this.__sendRequest('/client/sendExamBehavior', 'POST', param, success_callback, err_callback);
    };
    
    // 下载断点续考考中数据前置校验(是否可下载答卷包)
    ExamApiService.prototype.prepareDownloadAnswer = function (param, success_callback, err_callback) {
        this.__sendRequest('/client/prepareDownloadAnswer', 'GET', param, success_callback, err_callback);
    };

    // 打开考试机获取考生信息(本场考试机重新打开)
    ExamApiService.prototype.getClientRestoreInfo = function (param, success_callback, err_callback) {
        this.__sendRequest('/client/getClientRestoreInfo', 'GET', param, success_callback, err_callback);
    };

    return new ExamApiService();
})();