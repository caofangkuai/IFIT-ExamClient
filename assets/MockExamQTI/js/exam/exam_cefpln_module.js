// 页面公用cef插件集合
var ExamCefPln = (function () {
    function ExamCefPln() {
        this.shellPln; // shell相关插件
        this.filePln; // 文件相关操作
        this.zipPln; // 压缩
        this.httpPln; // 上传 & 下载
        this.windowPln; // 窗口操作
        this.sndPln; // 录放音
        this.facePln; // 人脸识别
        this.keyboardHook; // 键盘禁用
    }

    // 插件初始化方法

    ExamCefPln.prototype.initShell = function (callback) {
        var _this = this;
        if (!_this.shellPln) {
            _this.shellPln = new ShellHelper({});
            _this.shellPln.init(function (data) {
                console.log("shellHelper init completed!", data);
                callback(_this.shellPln);
            });
        } else {
            callback(_this.shellPln)
        }
    }

    ExamCefPln.prototype.initFile = function (callback) {
        var _this = this;
        if (!_this.filePln) {
            _this.filePln = new FileHelper({
                init_callback: function (data) {
                    console.log(data);
                },
                destroy_callback: function (data) {
                    console.log(data);
                },
                error_callback: function (data) {
                    console.log(data);
                },
            });
            _this.filePln.init({}, function (data) {
                console.log("filehelper init completed!", data);
                callback(_this.filePln);
            });
        } else {
            callback(_this.filePln)
        }
    }

    ExamCefPln.prototype.initZip = function (callback) {
        var _this = this;
        if (!_this.zipPln) {
            _this.zipPln = new SevenZip({
                error_callback: function (data) {
                    console.log(data);
                }
            });
            _this.zipPln.init({}, function (data) {
                console.log("SevenZip init completed!", data);
                callback(_this.zipPln);
            });
        } else {
            callback(_this.zipPln)
        }
    }

    ExamCefPln.prototype.initHttp = function (callback) {
        var _this = this;
        if (!_this.httpPln) {
            _this.httpPln = new HttpHelper({
                error_callback: function (data) {
                    console.log(data);
                }
            });
            _this.httpPln.init({}, function (data) {
                console.log("httphelper init completed!", data);
                callback(_this.httpPln);
            });
        } else {
            callback(_this.httpPln)
        }
    }

    ExamCefPln.prototype.initWindow = function (callback) {
        var _this = this;
        if (!_this.windowPln) {
            _this.windowPln = new window_control({});

            _this.windowPln.init(function (data) {
                console.log("window_control init completed!");
                callback(_this.windowPln);
            });
        } else {
            callback(_this.windowPln)
        }
    }

    ExamCefPln.prototype.initSnd = function (callback) {
        var _this = this;
        if (!_this.sndPln) {
            _this.sndPln = new sndhelper({});
        
            _this.sndPln.init({
                "option": "clearandnew"
            }, function (data) {
                console.log("sndhelper init completed!");
                callback(_this.sndPln)
            });
        } else {
            callback(_this.sndPln)
        }
    }

    ExamCefPln.prototype.initFace = function (callback) {
        var _this = this;
        if (!_this.facePln) {
            _this.facePln = new IFLYFace({});
        
            _this.facePln.IFRInit({
                "path": cef.message.getExePath()
            }, function () {
                console.log("IFLYFace init completed!");
                callback(_this.facePln);
            });
        } else {
            callback(_this.facePln);
        }
    }

    ExamCefPln.prototype.initFinger = function (callback) {
        var _this = this;
        if (!_this.fingerPln) {
            _this.fingerPln = new zkfinger({
                error_callback: function(data){
                    console.log(data);
                }
            });
            _this.fingerPln.init({}, function(){
                console.log("zkfinger init completed!");
            });
        } else {
            callback(_this.fingerPln);
        }
    }

    ExamCefPln.prototype.initKeyboardHook = function (callback) {
        var _this = this;
        if (!_this.keyboardHook) {
            _this.keyboardHook = new KeyboardHook({});
            console.log("keyboardHook init completed!");
            callback(_this.keyboardHook);
        } else {
            callback(_this.keyboardHook);
        }
    }

    return new ExamCefPln();
})()