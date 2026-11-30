var KeyboardHook = (function() {
    function KeyboardHook(options) {
        this.__uid = cef.message.createGuid();
        this.__uid_error = this.__uid + '@error';
        this.__uid_init = this.__uid + '@init';
        this.__uid_destroy = this.__uid + '@destroy';
        this.__uid_recieve = this.__uid + '@recieve';

        this.domId = options.domId || '';
        this.init_callback = options.init_callback || this.__onInit;
        this.error_callback = options.error_callback || this.__onError;
        this.destroy_callback = options.destroy_callback || this.__onDestroy;
        this.recieve_callback = options.recieve_callback || this.__onRecieve;

    }
    KeyboardHook.prototype.init = function(params, init_callback) {
        var that = this;
        var cb_init = init_callback || that.init_callback || null;
        cef.message.setMessageCallback(that.__uid_init, function(data) {
            if (cb_init) {
                cb_init.apply(that, [data]);
            }
        });
        cef.message.setMessageCallback(that.__uid_error, function(data) {
            if (that.error_callback) {
                that.error_callback.apply(that, [data]);
            }
        });
        cef.message.setMessageCallback(that.__uid_recieve, function(data) {
            if (that.recieve_callback) {
                that.recieve_callback.apply(that, [data]);
            }
        });

        var data = {
            "id": that.__uid,
            "error_callback_id": that.__uid_error,
            "recieve_callback_id": that.__uid_recieve
        };
        var data_new = {};
        for (var attr in params) {
            data_new[attr] = params[attr];
        }
        for (var attr in data) {
            data_new[attr] = data[attr];
        }
        cef.message.sendMessage(that.__uid_init, 'keyboardHook', 'init', JSON.stringify(data_new));
    }
    KeyboardHook.prototype.disable = function(param, callback) {
        console.log('disable().');
        var that = this;
        var uid_disable = that.__uid + '@disable';
        cef.message.setMessageCallback(uid_disable, function(data) {
            cef.message.removeMessageCallback(uid_disable);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        var paramJson = { "param1": param };
        cef.message.sendMessage(uid_disable, 'keyboardHook', 'disable', JSON.stringify(paramJson));
    }
    KeyboardHook.prototype.enable = function(param, callback) {
        console.log('enable().');
        var that = this;
        var uid_enable = that.__uid + '@enable';
        cef.message.setMessageCallback(uid_enable, function(data) {
            cef.message.removeMessageCallback(uid_enable);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        var paramJson = { "param1": param };
        cef.message.sendMessage(uid_enable, 'keyboardHook', 'enable', JSON.stringify(paramJson));
    }
    KeyboardHook.prototype.destory = function(callback) {
        console.log('destroy.');
        var that = this;
        var uid_destroy = that.__uid + '@destroy';
        cef.message.setMessageCallback(uid_destroy, function(data) {
            cef.message.removeMessageCallback(uid_destroy);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(uid_destroy, 'keyboardHook', 'destroy', '');
    }

    KeyboardHook.prototype.__onError = function(msg) {
        console.error('KeyboardHook/onError,error:%s', msg);
    }
    return KeyboardHook;
})()