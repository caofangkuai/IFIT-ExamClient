var window_control = (function () {
    function window_control(options) {
        //私有回调的id
        this.__uid = cef.message.createGuid();
        this.__uid_error = this.__uid + '@error';
        this.__uid_init = this.__uid + '@init';
        this.__uid_destroy = this.__uid + '@destroy';
        this.__uid_close = this.__uid + '@close';
        this.__uid_maximize = this.__uid + '@maximize';
        this.__uid_minimize = this.__uid + '@minimize';
        this.__uid_restore = this.__uid + '@restore';
        this.__uid_move = this.__uid + '@move';

        //传入参数
        this.topDomId = options.topDomId || '';
        this.init_callback = options.init_callback || this.__onInit;
        this.error_callback = options.error_callback || this.__onError;
        this.destroy_callback = options.destroy_callback || this.__onDestroy;
        this.move_callback = options.move_callback || this.__onMoveWindow;

        //获取Top区域dom对象
        this.canvas = document.getElementById(this.topDomId);

        //初始化事件注册
        this.__init_events();
    }

    //可继承的init函数
    window_control.prototype.__init_events = function () {
        var that = this;
        if (!this.topDomId) return;
        that.mouseDown = false;
        that.startPoint = {
            x: 0,
            y: 0
        };
        that.endPoint = {
            x: 0,
            y: 0
        };

        //鼠标按下事件，记录当前坐标点
        that.canvas.onmousedown = function (e) {
            that.mouseDown = true;
            //that.startPoint = {x: e.screenX, y: e.screenY};
            that.startPoint = {
                x: e.clientX,
                y: e.clientY
            };
        }

        //鼠标移动事件
        window.onmousemove = function (e) {
            if (!that.mouseDown) {
                return;
            }
            that.endPoint = {
                x: e.screenX,
                y: e.screenY
            };
            if (that.move_callback) {
                that.move_callback(that, that.startPoint, that.endPoint);
            }
        }
        //鼠标弹起事件
        window.onmouseup = function (e) {
            if (!that.mouseDown) {
                return;
            }
            that.endPoint = {
                x: e.screenX,
                y: e.screenY
            };
            if (that.move_callback) {
                that.move_callback(that, that.startPoint, that.endPoint);
            }
            that.mouseDown = false;
        }
    }

    //初始化, init_callback优先于options中的回调设置
    window_control.prototype.init = function (init_callback) {
        var that = this;
        //注册init回调
        var cb_init = init_callback || that.init_callback || null;
        cef.message.setMessageCallback(that.__uid_init, function (data) {
            if (cb_init) {
                cb_init.apply(that, [data]);
            }
        });
        //注册error回调
        cef.message.setMessageCallback(that.__uid_error, function (data) {
            if (that.error_callback) {
                that.error_callback.apply(that, [data]);
            }
        });

        //调用初始化
        var data = {
            "id": that.__uid,
            "error_callback_id": that.__uid_error
        };
        cef.message.sendMessage(that.__uid_init, 'window_control', 'init', JSON.stringify(data));
    };

    // close window
    window_control.prototype.OnClose = function (callback) {
        var that = this;
        cef.message.setMessageCallback(that.__uid_close, function (data) {
            cef.message.removeMessageCallback(that.__uid_close);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(that.__uid_close, 'window_control', 'close', '');
    };

    // maximize window
    window_control.prototype.OnMaximize = function (callback) {
        var that = this;
        cef.message.setMessageCallback(that.__uid_maximize, function (data) {
            cef.message.removeMessageCallback(that.__uid_maximize);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(that.__uid_maximize, 'window_control', 'maximize', '');
    };

    // minimize window
    window_control.prototype.OnMinimize = function (callback) {
        var that = this;
        cef.message.setMessageCallback(that.__uid_minimize, function (data) {
            cef.message.removeMessageCallback(that.__uid_minimize);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(that.__uid_minimize, 'window_control', 'minimize', '');
    };

    // restore window
    window_control.prototype.OnRestore = function (callback) {
        var that = this;
        cef.message.setMessageCallback(that.__uid_restore, function (data) {
            cef.message.removeMessageCallback(that.__uid_restore);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(that.__uid_restore, 'window_control', 'restore', '');
    };

    // move window
    window_control.prototype.OnMoveWindow = function (start, end, callback) {
        var that = this;
        cef.message.setMessageCallback(that.__uid_move, function (data) {
            cef.message.removeMessageCallback(that.__uid_move);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        var data = {
            "startPoint": start,
            "endPoint": end
        }
        cef.message.sendMessage(that.__uid_move, 'window_control', 'move', JSON.stringify(data));
    };

    // destroy callback
    window_control.prototype.__onDestroy = function (data) {
        console.log('window_control/onDestroy, result:%s', data);
    };

    // init callback
    window_control.prototype.__onInit = function (data) {
        console.log('window_control/onInit, result:%s', data);
    };

    // error callback
    window_control.prototype.__onError = function (data) {
        console.error('window_control/onError,error:%s', data);
    };

    // error callback
    window_control.prototype.__onMoveWindow = function (data) {
        console.error('window_control/onMoveWindow,error:%s', data);
    };
    
    return window_control;
})();