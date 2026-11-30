var EXAM_SOCKET = (function () {
    function EXAM_SOCKET() {
        this.clientOps = JSON.parse(cef.message.getAppConfig()); // 客户端配置
        this.socketUrl = this.clientOps.SocketUrl;
        this.ecpKeyValue = this.clientOps.Mac;
        this.roomValue = this.clientOps.ecpRoomCode;
        this.socketType = 'client';
        this.disconnectStatus = false;
        this.codeForStatus = {
            signOut: 3001, // 退出登录(全流程响应)
            monRecover: 3002, // 监考机恢复(全流程响应)
            toExamnum: 3003, // 跳至准考证登录(登录模块响应)
            uploadAgain: 3004, // 重新上传答卷包(考试模块响应)
            toAuditionSuccess: 3005, // 强制试音成功(准备模块响应)
            toSign: 3006, // 准备考试 --- 展示对应登录模块(登录模块响应)
            toStart: 3007, // 开始考试 --- 考试流程开启(准备模块响应)
            toClose: 3008, // 结束考试 --- 关闭考试机(全流程响应)
            toResume: 3009, // 断点续考 --- 断点续考(登录模块响应)
            downloadPaperAgain: 3010, // 重新下在试卷 --- (试音模块响应)
        }
        if(EXAMCLIENT_TYPE !=1){
            this.IO = io.connect(this.socketUrl + '?ecpKey=' + this.ecpKeyValue + '&room=' + this.roomValue + '&type=' + this.socketType);
        }
    }

    EXAM_SOCKET.prototype._start = function () {
        this._onConnect();
        this._onDisconnect();
        this._onPing();
        this._onBroadcast();
    }

    EXAM_SOCKET.prototype._onConnect = function () {
        var _this = this;
        this.IO.on('connect', function (data, ack) {
            if (_this.disconnectStatus) {
                // 重新连接
                _this._reconnect();
                if (ack)
                    ack('pong');

                return;
            }

            console.log("websocket connected. 已连接", data);
            // 连接即更新考生最新状态(页面跳转socket都会触发该事件, 跨批次考试失败页面无需发送该状态)
            var locationData = location.search.slice(1).split('='); // 页面sendFlag判断
            var sendFlag = locationData[1];
            if (sessionStorage.getItem(SS_STU_CURSTATE) && sendFlag != 0) {
                var currentState = JSON.parse(sessionStorage.getItem(SS_STU_CURSTATE));
                // 更新考生状态
                ExamApiService.updateExamState(currentState);
            }

            // socket连接成功
            _this.disconnectStatus = false; // 已连接
            if (ack)
                ack('pong');
        })
    }

    EXAM_SOCKET.prototype._reconnect = function () {
        var _this = this;
        // 重新连接
        console.log("websocket reconnected. 重新连接");

        if (!SS_EXAM_INFOS_DATA) return;
        if (!SS_EXAM_INFOS_DATA.batchNum || !SS_EXAM_INFOS_DATA.taskId) return;
        // 重连校验
        ExamApiService.getExamState({
            ecpKey: JSON.parse(cef.message.getAppConfig()).Mac,
            batchNum: SS_EXAM_INFOS_DATA.batchNum,
            taskId: SS_EXAM_INFOS_DATA.taskId
        }, function (res) {
            if (res.code == 1000 && res.data) {
                console.log('ExamApiService.getExamState/重连校验');
                console.log(JSON.stringify(res.data));
                // 获取考生信息
                // 判断考生状态
                // bacth&task是否正常  isCurrentBatch
                // phase是否正常  batchState
                // 考生信息 isExist
                if (!res.data.isCurrentBatch || !res.data.isExist && location.href.indexOf('exam_login') == -1) {
                    location.href = 'exam_login.html';
                }else if (res.data.isExist && res.data.batchState != sessionStorage.getItem(SS_EXAM_CURSTATE)) {
                    location.href = 'exam_end.html';
                } else {
                    // 重连正常
                    _this.disconnectStatus = false;
                    // 连接即更新考生最新状态
                    if (sessionStorage.getItem(SS_STU_CURSTATE)) {
                        var currentState = JSON.parse(sessionStorage.getItem(SS_STU_CURSTATE));
                        // 更新考生状态
                        ExamApiService.updateExamState(currentState);
                    }
                }
            } else {
                // 异常
                console.log('重连状态更新异常');
            }
        })
    }

    EXAM_SOCKET.prototype._onDisconnect = function () {
        var _this = this;
        // 断开连接
        this.IO.on('disconnect', function (data, ack) {
            _this.disconnectStatus = true;
            console.log("websocket disconnect. 失去连接");
            console.log(data);
            if (ack)
                ack('pong');
        });
    }

    EXAM_SOCKET.prototype._onOpen = function () {
        var _this = this;
        this.IO.on('open', function (data, ack) {
            console.log("websocket opened.", data);
            if (ack)
                ack('pong');
        });
    }

    EXAM_SOCKET.prototype._onPing = function () {
        var _this = this;
        this.IO.on('ping', function (data, ack) {
            // console.info("websocket ping.", data, ack);
            if (!data || !ack) return;
            // 响应参数
            ack('pong');
        });
    }

    EXAM_SOCKET.prototype._onBroadcast = function () {
        var _this = this;
        // 响应广播
        this.IO.on('broadcast', function (data, ack) {
            console.log("websocket broadcast.");
            console.log(data && JSON.stringify(data));
            var broadcastCode = parseInt(data.code);
            switch (broadcastCode) {
                case _this.codeForStatus.signOut:
                    console.log('退出登录');
                    // 重新进入登录界面
                    location.href = 'exam_login.html';
                    break;
                case _this.codeForStatus.monRecover:
                    console.log('监考机恢复');

                    // TODO

                    break;
                case _this.codeForStatus.toClose:
                    console.log('结束考试');
                    // 注销keyboardHook
                    // ExamCefPln.initKeyboardHook(function (pln) {
                    //     pln.enable('', function (data) {
                    //         console.log("kbHookInst.disable 执行了: " + data);
                    //     });
                    // })
                    // 关闭考试机
                    ExamCefPln.initWindow(function (pln) {
                        pln.OnClose(function (data) {
                            console.log('关闭考试机 close window : ', data);
                        });
                    })
                    break;
                default:
                    break;
            }
            // 供单个页面模块响应其他状态码
            _this._broadcastUtil(broadcastCode, data);
            if (ack)
                ack('pong');
        })
    }

    EXAM_SOCKET.prototype._broadcastUtil = function (broadcastCode, data) {
        // 自定义响应状态码
        console.log('broadcastCode : ', broadcastCode);
    }

    EXAM_SOCKET.prototype._command = function () {
        var _this = this;
        // 响应指令
        this.IO.on('command', function (data, ack) {
            console.log("websocket command.", data);
            if (ack)
                ack('pong');
        });
    }

    return new EXAM_SOCKET();
})();

if(EXAMCLIENT_TYPE != 1){
    // 开启socket
    EXAM_SOCKET._start();
}