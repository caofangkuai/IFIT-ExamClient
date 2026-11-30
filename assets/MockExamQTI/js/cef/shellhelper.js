var ShellHelper = (function () {

    function ShellHelper(options) {
        //私有回调的id
        this.__uid = cef.message.createGuid();
        this.__uid_error = this.__uid + '@error';
        this.__uid_init = this.__uid + '@init';
        this.__uid_destroy = this.__uid + '@destroy';

        //传入参数
        this.domId = options.domId || '';
        this.init_callback = options.init_callback || this.__onInit;
        this.error_callback = options.error_callback || this.__onError;
        this.destroy_callback = options.destroy_callback || this.__onDestroy;
    }

    //初始化, init_callback优先于options中的回调设置
    ShellHelper.prototype.init = function (init_callback) {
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
        cef.message.sendMessage(that.__uid_init, 'ShellHelper', 'init', JSON.stringify(data));
    };

    // getconfig
    ShellHelper.prototype.GetConfig = function (callback) {
        console.log('getconfig /执行了.');
        var that = this;
        var uid_getconfig = that.__uid + '@getconfig';
        cef.message.setMessageCallback(uid_getconfig, function (data) {
            cef.message.removeMessageCallback(uid_getconfig);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(uid_getconfig, 'ShellHelper', 'getconfig', '');
    };

    // getroomid
    ShellHelper.prototype.GetRoomId = function (callback) {
        console.log('getroomid /执行了.');
        var that = this;
        var uid_getroomid = cef.message.createGuid() + '@getroomid';
        cef.message.setMessageCallback(uid_getroomid, function (data) {
            cef.message.removeMessageCallback(uid_getroomid);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(uid_getroomid, 'ShellHelper', 'getroomid', '');
    };

    // exectue command
    ShellHelper.prototype.ExecCmd = function (cmdStr, callback) {
        console.log('execCmd /执行了.');
        var that = this;
        var uid_execCmd = that.__uid + '@execcmd';
        cef.message.setMessageCallback(uid_execCmd, function (data) {
            cef.message.removeMessageCallback(uid_execCmd);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        var cmdJson = {
            "cmd": cmdStr
        };
        cef.message.sendMessage(uid_execCmd, 'ShellHelper', 'executecmd', JSON.stringify(cmdJson));
    };

    //executeexe
    ShellHelper.prototype.ExecuteExe = function (cmdStr, waitexit, isshow, callback) {
        var that = this;
        var uid_executeexe = that.__uid + '@executeexe';
        cef.message.setMessageCallback(uid_executeexe, function (data) {
            cef.message.removeMessageCallback(uid_executeexe);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        var cmdJson = { cmdline: cmdStr, waitexit: waitexit, isshow: isshow };
        cef.message.sendMessage(uid_executeexe, 'ShellHelper', 'executeexe', JSON.stringify(cmdJson));
    };

    ShellHelper.prototype.CheckAudio = function (cmdStr, callback) {
        console.log('CheckAudio /执行了.');
        var that = this;
        var uid_CheckAudio = that.__uid + '@CheckAudio';
        cef.message.setMessageCallback(uid_CheckAudio, function (data) {
            cef.message.removeMessageCallback(uid_CheckAudio);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(uid_CheckAudio, 'ShellHelper', 'checkaudio', '');
    };

    ShellHelper.prototype.CheckAdapter = function (cmdStr, callback) {
        console.log('CheckAdapter /执行了.');
        var that = this;
        var uid_CheckAdapter = that.__uid + '@CheckAdapter';
        cef.message.setMessageCallback(uid_CheckAdapter, function (data) {
            cef.message.removeMessageCallback(uid_CheckAdapter);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(uid_CheckAdapter, 'ShellHelper', 'checkadapter', '');
    };

    //设置音量
    //0-录音，1-放音
    ShellHelper.prototype.SetVol = function (volume, type, callback) {
        var that = this;
        var data = {
            'type': type,
            'volume': volume
        };
        var __uid_setvol = cef.message.createGuid() + '@SetVol';
        cef.message.setMessageCallback(__uid_setvol, function (data) {
            cef.message.removeMessageCallback(__uid_setvol);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(__uid_setvol, 'ShellHelper', 'setvolume', JSON.stringify(data));
    };

    //获取音量
    //0-录音，1-放音
    ShellHelper.prototype.GetVol = function (type, callback) {
        var that = this;
        var data = {
            'type': type
        };
        var __uid_getvol = cef.message.createGuid() + '@GetVol';
        cef.message.setMessageCallback(__uid_getvol, function (data) {
            cef.message.removeMessageCallback(__uid_getvol);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(__uid_getvol, 'ShellHelper', 'getvolume', JSON.stringify(data));
    };

    ShellHelper.prototype.SetMute = function (bmute, type, callback) {
        var that = this;
        var data = {
            'type': type,
            'mute': bmute
        };
        var __uid_setmute = cef.message.createGuid() + '@SetMute';
        cef.message.setMessageCallback(__uid_setmute, function (data) {
            cef.message.removeMessageCallback(__uid_setmute);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(__uid_setmute, 'ShellHelper', 'setmute', JSON.stringify(data));
    };

    ShellHelper.prototype.GetMute = function (type, callback) {
        var that = this;
        var data = {
            'type': type
        };
        var __uid_getmute = cef.message.createGuid() + '@GetMute';
        cef.message.setMessageCallback(__uid_getmute, function (data) {
            cef.message.removeMessageCallback(__uid_getmute);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(__uid_getmute, 'ShellHelper', 'getmute', JSON.stringify(data));
    };

    ShellHelper.prototype.ExistFileOrFolder = function (params, callback) {
        console.log('ExistFileOrFolder /执行了.');
        var that = this;
        // var uid_ExistFileOrFolder = that.__uid + '@ExistFileOrFolder';
        var uid_ExistFileOrFolder = cef.message.createGuid() + '@ExistFileOrFolder';
        cef.message.setMessageCallback(uid_ExistFileOrFolder, function (data) {
            cef.message.removeMessageCallback(uid_ExistFileOrFolder);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(uid_ExistFileOrFolder, 'ShellHelper', 'existfolder', JSON.stringify(params));
    };

    ShellHelper.prototype.CreateFolder = function (params, callback) {
        console.log('CreateFolder /执行了.');
        var that = this;
        var uid_createfolder = that.__uid + '@createfolder';
        cef.message.setMessageCallback(uid_createfolder, function (data) {
            cef.message.removeMessageCallback(uid_createfolder);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(uid_createfolder, 'ShellHelper', 'createfolder', JSON.stringify(params));
    };

    ShellHelper.prototype.RenameFolder = function (params, callback) {
        console.log('RenameFolder /执行了.');
        var that = this;
        var uid_renamefolder = that.__uid + '@renamefolder';
        cef.message.setMessageCallback(uid_renamefolder, function (data) {
            cef.message.removeMessageCallback(uid_renamefolder);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(uid_renamefolder, 'ShellHelper', 'renamefolder', JSON.stringify(params));
    };

    ShellHelper.prototype.DeleteFileOrFolder = function (params, callback) {
        console.log('DeleteFileOrFolder /执行了.');
        var that = this;
        var uid_deleteFileOrfolder = that.__uid + '@deleteFileOrfolder';
        cef.message.setMessageCallback(uid_deleteFileOrfolder, function (data) {
            cef.message.removeMessageCallback(uid_deleteFileOrfolder);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(uid_deleteFileOrfolder, 'ShellHelper', 'deletefileorfolder', JSON.stringify(params));
    };

    ShellHelper.prototype.DeleteFiles = function (params, callback) {
        console.log('DeleteFiles /执行了.');
        var that = this;
        var uid_deleteFiles = that.__uid + '@deleteFiles';
        cef.message.setMessageCallback(uid_deleteFiles, function (data) {
            cef.message.removeMessageCallback(uid_deleteFiles);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(uid_deleteFiles, 'ShellHelper', 'deletefiles', JSON.stringify(params));
    };

    // error callback
    ShellHelper.prototype.__onError = function (msg) {
        console.error('ShellHelper/onError,error:%s', msg);
    };

    ShellHelper.prototype.GetPcInfo = function (params, callback) {
        console.log('GetPcInfo /执行了.');
		var that = this;
		var uid_getpcinfo = cef.message.createGuid() + '@getPcInfo';
		cef.message.setMessageCallback(uid_getpcinfo, function (data) {
            cef.message.removeMessageCallback(uid_getpcinfo);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(uid_getpcinfo, 'ShellHelper', 'getpcinfo', params);
    };
    
    return ShellHelper;
})();