CEFWrapper.GetClientOptions = function (callback) { //从客户端获取数据 
    this.__callClient("GetClientOptions", "", function (result) {
        callback(__evalData(result));
    });
};

CEFWrapper.OnReceiveCmd = function (data, callback) { //从客户端获取数据 
    this.__callClient("Command", JSON.stringify(data), callback);
};

CEFWrapper.OnNetStatusChange = function (status, callback) { //通知客户端网络状态发生变化 
    this.__callClient("NetStatusChange", status, callback);
};

function ExamSocket(clientOps) {
    this.socketUrl = clientOps.SocketUrl;
    this.ecpKeyValue = clientOps.EcpKey;
    this.roomValue = clientOps.EcpRoomCode;
    this.socketType = 'client';
    this.disconnectStatus = false;
    this.IO = io.connect(this.socketUrl + '?ecpKey=' + this.ecpKeyValue + '&room=' + this.roomValue + '&type=' + this.socketType);
}

ExamSocket.prototype.start = function () {
    this._onConnect();
    this._onDisconnect();
    this._onPing();
    this._onBroadcast();
}

ExamSocket.prototype._onConnect = function () {
    var _this = this;
    this.IO.on('connect', function (data) {
        CEFWrapper.OnNetStatusChange(1);
        if (_this.disconnectStatus) {
            // 重新连接
            _this._reconnect();
            return;
        }

        // socket连接成功
        _this.disconnectStatus = false; // 已连接
        console.log("websocket connected.", data);
    })
}

ExamSocket.prototype._reconnect = function () {
    var _this = this;
    // 重新连接
    console.log('重新连接')
    console.log("websocket reconnected.");
}

ExamSocket.prototype._onDisconnect = function () {
    var _this = this;
    // 断开连接
    this.IO.on('disconnect', function (data) {
        _this.disconnectStatus = true;
        CEFWrapper.OnNetStatusChange(0);
        console.log("websocket disconnect.", data);
    });
}

ExamSocket.prototype._onOpen = function () {
    var _this = this;
    this.IO.on('open', function (data) {
        console.log("websocket opened.", data);
    });
}

ExamSocket.prototype._onPing = function () {
    var _this = this;
    this.IO.on('ping', function (data, ack) {
        // console.info("websocket ping.", data, ack);
        if (!data || !ack) return;
        // 响应参数
        ack('pong');
    });
}

ExamSocket.prototype._onBroadcast = function () {
    var _this = this;
    // 响应广播
    this.IO.on('broadcast', function (data, ack) {
        console.log(data);
        CEFWrapper.OnReceiveCmd(data, function(callback){
            console.log("CEFWrapper.OnReceiveCmd：" + callback);
            ack(callback);
        });
    })
}

ExamSocket.prototype._broadcastUtil = function (broadcastCode, data) {
    // 自定义响应状态码
    console.log('broadcastCode : ', broadcastCode);
}

ExamSocket.prototype._command = function () {
    var _this = this;
    // 响应指令
    this.IO.on('command', function (data, ack) {
        console.log("websocket command.", data);
        ack('ok');
    });
}