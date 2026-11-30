var SevenZip = (function() {
    function SevenZip(options) {
        this.__uid = cef.message.createGuid();
        this.__uid_error = this.__uid + '@error';
        this.__uid_init = this.__uid + '@init';
        this.__uid_destroy = this.__uid + '@destroy';

        this.domId = options.domId || '';
        this.init_callback = options.init_callback || this.__onInit;
        this.error_callback = options.error_callback || this.__onError;
        this.destroy_callback = options.destroy_callback || this.__onDestroy;
    }
    SevenZip.prototype.init = function(params, init_callback) {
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
        var data = {
            "id": that.__uid,
            "error_callback_id": that.__uid_error
        };
        var data_new = {};
        for (var attr in params) {
            data_new[attr] = params[attr];
        }
        for (var attr in data) {
            data_new[attr] = data[attr];
        }
        cef.message.sendMessage(that.__uid_init, 'SevenZip', 'init', JSON.stringify(data_new));
    }
    SevenZip.prototype.unzip = function(params, callback) {
        // console.log('unzip execute, params:' + JSON.stringify(params));
        var that = this;
        var uid_unzip = that.__uid + '@unzip';
        cef.message.setMessageCallback(uid_unzip, function(data) {
            cef.message.removeMessageCallback(uid_unzip);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(uid_unzip, 'SevenZip', 'unzip', JSON.stringify(params));
    }
    SevenZip.prototype.zip = function(params, callback) {
        // console.log('zip execute, params:' + JSON.stringify(params));
        var that = this;
        var uid_zip = that.__uid + '@zip';
        cef.message.setMessageCallback(uid_zip, function(data) {
            cef.message.removeMessageCallback(uid_zip);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(uid_zip, 'SevenZip', 'zip', JSON.stringify(params));
    }
    SevenZip.prototype.testzip = function(params, callback) {
        // console.log('zip test, params:' + JSON.stringify(params));
        var that = this;
        var uid_ziptest = that.__uid + '@testzip';
        cef.message.setMessageCallback(uid_ziptest, function(data) {
            cef.message.removeMessageCallback(uid_ziptest);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(uid_ziptest, 'SevenZip', 'test', JSON.stringify(params));
    }
    SevenZip.prototype.__onError = function(msg) {
        console.error('SevenZip/onError,error:%s', msg);
        //alert('SevenZip error:' + msg);
    }
    SevenZip.prototype.__onRecieve = function(msg) {
        console.log('SevenZip/onRecieve,message:%s', msg);
    }
    return SevenZip;
})()