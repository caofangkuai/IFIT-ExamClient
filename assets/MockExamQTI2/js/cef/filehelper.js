var FileHelper = (function() {

    function FileHelper(options, callback) {
        this.__uid = cef.message.createGuid();
        this.__uid_error = this.__uid + '@error';
        this.__uid_init = this.__uid + '@init';
        this.__uid_destroy = this.__uid + '@destroy';

        this.domId = options.domId || '';
        this.init_callback = options.init_callback || this.__onInit;
        this.error_callback = options.error_callback || this.__onError;
        this.destroy_callback = options.destroy_callback || this.__onDestroy;

    }
    FileHelper.prototype.init = function(params, init_callback) {
            var that = this;
            var cb_init = init_callback || that.init_callback || null;
            var uid_init = cef.message.createGuid() + '@init';
            cef.message.setMessageCallback(uid_init, function(data) {
                cef.message.removeMessageCallback(uid_init);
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
            cef.message.sendMessage(uid_init, 'FileHelper', 'init', JSON.stringify(data_new));
        }
        //readnpk
    FileHelper.prototype.readnpk = function(npkPath, filepath, npkPassword, callback) {
        console.log('readnpk /执行了.');
        var that = this;
        var uid_readnpk = cef.message.createGuid() + '@readnpk';
        cef.message.setMessageCallback(uid_readnpk, function(data) {
            cef.message.removeMessageCallback(uid_readnpk);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        var filePathJson = { "npkpath": npkPath, "filepath": filepath, "npkPassword": npkPassword };
        cef.message.sendMessage(uid_readnpk, 'FileHelper', 'readnpk', JSON.stringify(filePathJson));
    }
    FileHelper.prototype.readfile = function (filePath, callback) {
        if (filePath.indexOf("ut://") !== 0) {
            var that = this;
            var uid_readfile = cef.message.createGuid() + '@readfile';
            var uid_readfile_content = cef.message.createGuid() + '@readfile_content';
            cef.message.setMessageCallback(uid_readfile, function (data) {
                cef.message.removeMessageCallback(uid_readfile);
                //if (callback) {
                //    callback.apply(that, [data]);
                //}
            });
            cef.message.setMessageCallback(uid_readfile_content, function (data) {
                cef.message.removeMessageCallback(uid_readfile_content);
                if (callback) {
                    callback.apply(that, [data]);
                }
            });
            var filePathJson = {
                "filepath": filePath,
                "readfile_callback": uid_readfile_content
            };
            cef.message.sendMessage(uid_readfile, 'FileHelper', 'readfile', JSON.stringify(filePathJson));
        } else {
            // ut://协议加载本地资源
            var xhrFile = new XMLHttpRequest();
            xhrFile.open("GET", filePath, true);
            xhrFile.onload = function () {
                callback(xhrFile.response);
            }
            xhrFile.send();
        }
    }
    FileHelper.prototype.getBase64 = function(filePath, callback) {
        var that = this;
        var uid_getBase64 = cef.message.createGuid() + '@getBase64';
        var uid_getBase64_content = cef.message.createGuid() + '@getBase64_content';
        cef.message.setMessageCallback(uid_getBase64, function(data) {
            cef.message.removeMessageCallback(uid_getBase64);
            //if (callback) {
            //callback.apply(that, [data]);
            //}
        });
        cef.message.setMessageCallback(uid_getBase64_content, function(data) {
            cef.message.removeMessageCallback(uid_getBase64_content);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        var filePathJson = { "filepath": filePath, "base64_callback": uid_getBase64_content };
        cef.message.sendMessage(uid_getBase64, 'FileHelper', 'getbase64', JSON.stringify(filePathJson));
    }
    FileHelper.prototype.writefile = function(filePath, content, callback) {
        var that = this;
        var uid_writefile = cef.message.createGuid() + '@writefile';
        cef.message.setMessageCallback(uid_writefile, function(data) {
            cef.message.removeMessageCallback(uid_writefile);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        var filePathJson = {
            "filepath": filePath,
            "content": content
        };
        cef.message.sendMessage(uid_writefile, 'FileHelper', 'writefile', JSON.stringify(filePathJson));
    }
    FileHelper.prototype.writeFileWithBinary = function(filePath, content, callback) {
        var that = this;
        var uid_writefile_binary = that.__uid + '@writefileWithBinary';
        cef.message.setMessageCallback(uid_writefile_binary, function(data) {
            cef.message.removeMessageCallback(uid_writefile_binary);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        var filePathJson = {
            "filepath": filePath,
            "content": content
        };
        cef.message.sendMessage(uid_writefile_binary, 'FileHelper', 'writeFileWithBinary', JSON.stringify(filePathJson));
    }
    FileHelper.prototype.getMd5 = function(filePath, callback) {
        var that = this;
        var uid_getmd5 = cef.message.createGuid() + '@getmd5';
        cef.message.setMessageCallback(uid_getmd5, function(data) {
            cef.message.removeMessageCallback(uid_getmd5);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        var filePathJson = {
            "filepath": filePath
        };
        cef.message.sendMessage(uid_getmd5, 'FileHelper', 'getmd5', JSON.stringify(filePathJson));
    }
    FileHelper.prototype.getAliyunMd5 = function(filePath, callback) {
        var that = this;
        var uid_getAliyunMd5 = cef.message.createGuid() + '@getAliyunMd5';
        cef.message.setMessageCallback(uid_getAliyunMd5, function(data) {
            cef.message.removeMessageCallback(uid_getAliyunMd5);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        var filePathJson = {
            "filepath": filePath
        };
        cef.message.sendMessage(uid_getAliyunMd5, 'FileHelper', 'aliyun_oss_md5', JSON.stringify(filePathJson));
    }
    FileHelper.prototype.getNctCom = function(filePath, callback) {
        var that = this;
        var uid_getnct = cef.message.createGuid() + '@getnct';
        cef.message.setMessageCallback(uid_getnct, function(data) {
            cef.message.removeMessageCallback(uid_getnct);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(uid_getnct, 'FileHelper', 'ncttools', '');
    }
    FileHelper.prototype.openBrowseDialog = function(callback) {
        var that = this;
        var uid_openBrowseDialog = cef.message.createGuid() + '@openBrowseDialog';
        cef.message.setMessageCallback(uid_openBrowseDialog, function(data) {
            cef.message.removeMessageCallback(uid_openBrowseDialog);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(uid_openBrowseDialog, 'FileHelper', 'openBrowseDialog', '');
    }
    FileHelper.prototype.copyFileOrDirectory = function(param, callback) {
        var that = this;
        var uid_copyFileOrDirectory = cef.message.createGuid() + '@copyFileOrDirectory';
        cef.message.setMessageCallback(uid_copyFileOrDirectory, function(data) {
            cef.message.removeMessageCallback(uid_copyFileOrDirectory);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(uid_copyFileOrDirectory, 'FileHelper', 'copyFileOrDirectory', JSON.stringify(param));
    }
    FileHelper.prototype.__onError = function(msg) {
        console.error('FileHelper/onError,error:%s', msg);
    }
    FileHelper.prototype.__onRecieve = function(msg) {
        console.log('FileHelper/onRecieve,message:%s', msg);
    }
    return FileHelper;

})();