var zkfinger = (function () {
    function zkfinger(options) {
        this.__uid = cef.message.createGuid();
        this.__uid_error = this.__uid + '@error';
        this.__uid_message = this.__uid + '@message';

        this.error_callback = options.error_callback || this.__onError;
        this.message_callback = options.message_callback || this.__onMessage;
    }

    zkfinger.prototype.init = function (param, init_callback) {
        var __uid_init = cef.message.createGuid() + '@init';
        var that = this;
        cef.message.setMessageCallback(__uid_init, function (data) {
            cef.message.removeMessageCallback(__uid_init);
            if (init_callback) {
                init_callback.apply(that, [data]);
            }
        });
        cef.message.setMessageCallback(that.__uid_error, function (data) {
            if (that.error_callback) {
                that.error_callback.apply(that, [data]);
            }
        });
        cef.message.setMessageCallback(that.__uid_message, function (data) {
            if (that.message_callback) {
                that.message_callback.apply(that, [data]);
            }
        });
        var data = {
            "id": that.__uid,
            "error_callback_id": that.__uid_error,
            "message_callback_id": that.__uid_message
        };
        cef.message.sendMessage(__uid_init, 'zkfinger', 'init', JSON.stringify(data));
    }
    zkfinger.prototype.destroy = function () {
        console.log('destroy.');
        var uid_destroy = cef.message.createGuid() + '@destroy';
        var data = {"id": this.__uid};
        cef.message.sendMessage(uid_destroy, 'zkfinger', 'destroy', JSON.stringify(data));
    };
    zkfinger.prototype.connect = function (param, callback) {
        var __uid_connect = cef.message.createGuid() + '@connect';
        var that = this;
        cef.message.setMessageCallback(__uid_connect, function (data) {
            cef.message.removeMessageCallback(__uid_connect);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        param.id = that.__uid;
        cef.message.sendMessage(__uid_connect, 'zkfinger', 'connect', JSON.stringify(param));
    }
    zkfinger.prototype.disconnect = function (param, callback) {
        var __uid_disconnect = cef.message.createGuid() + '@disconnect';
        var that = this;
        cef.message.setMessageCallback(__uid_disconnect, function (data) {
            cef.message.removeMessageCallback(__uid_disconnect);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        param.id = that.__uid;
        cef.message.sendMessage(__uid_disconnect, 'zkfinger', 'disconnect', JSON.stringify(param));
    }
    zkfinger.prototype.register = function (param, callback) {
        var __uid_register = cef.message.createGuid() + '@register';
        var that = this;
        cef.message.setMessageCallback(__uid_register, function (data) {
            cef.message.removeMessageCallback(__uid_register);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        param.id = that.__uid;
        cef.message.sendMessage(__uid_register, 'zkfinger', 'register', JSON.stringify(param));
    }
    zkfinger.prototype.verify = function (param, callback) {
        var __uid_verify = cef.message.createGuid() + '@verify';
        var that = this;
        cef.message.setMessageCallback(__uid_verify, function (data) {
            cef.message.removeMessageCallback(__uid_verify);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        param.id = that.__uid;
        cef.message.sendMessage(__uid_verify, 'zkfinger', 'verify', JSON.stringify(param));
    }
    zkfinger.prototype.identity = function (param, callback) {
        var __uid_identity = cef.message.createGuid() + '@identity';
        var that = this;
        cef.message.setMessageCallback(__uid_identity, function (data) {
            cef.message.removeMessageCallback(__uid_identity);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        param.id = that.__uid;
        cef.message.sendMessage(__uid_identity, 'zkfinger', 'identity', JSON.stringify(param));
    }
    zkfinger.prototype.__onMessage = function (data) {
        //console.log("energy:" + data);
    }
    zkfinger.prototype.__onError = function (msg) {
        console.error('zkfinger/onError,error:%s', msg);
        //alert('zkfinger error:' + msg);
    }

    return zkfinger;
})();
