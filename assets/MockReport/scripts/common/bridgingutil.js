/*
* @author: szsheng
* @date: 2013/4/2
* @description: 与外壳通信
*/

function documentReady() { }

/* ---------------------------------------------------------------------------------------- */
var BridgingUtil = {}; //与客户端通信桥接
BridgingUtil.exchangeElementId = "_pscp_exchangedata_hide_";
BridgingUtil.initialized = false;
BridgingUtil.init = function () {
    if (this.initialized) return;
    var ele = document.createElement("input");
    ele.id = this.exchangeElementId;
    ele.type = "hidden";
    document.body.appendChild(ele);
    this.initialized = true;
};
BridgingUtil.getDataFromDOM = function () {
    this.init();
    var ele = document.getElementById(this.exchangeElementId);
    return ele.value;
};
BridgingUtil.setDataToDOM = function (txt) {
    this.init();
    var ele = document.getElementById(this.exchangeElementId);
    ele.value = txt;
};
BridgingUtil.Clear = function () {
    if (this.initialized) {
        this.setDataToDOM("");
    }
    else {
        this.init();
    }
};

function GetClientData(key) { //从客户端获取数据
    if(!isIEBrowse())
        return callClient("getdata", key);

    BridgingUtil.Clear();
    callClient("getdata", key);
    return BridgingUtil.getDataFromDOM();
}
function isIEBrowse() {
    var ua = navigator.userAgent.toLowerCase();
    return ua.indexOf("msie") > 0;
};
function callClient(cmdname, cmdargs) { //向客户端发送命令
    try {
        if (!isIEBrowse()) {
            var delObj = cef.exten.object();
            // 通过发送cmd的方式调用client函数，返回值为client函数的执行结果
            return delObj.SendCmd(cmdname, cmdargs);
        }

        if (gCallType == 1) {
            if (arguments.length < 2)
                cmdargs = "";
            BridgingUtil.setDataToDOM(cmdargs);
            window.location = "trig:/" + "/" + cmdname + "/null/";
        }
    }
    catch (ex) { }
}

