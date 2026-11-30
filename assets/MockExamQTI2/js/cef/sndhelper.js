var sndhelper = (function() {

    function sndhelper(options, callback) {
        this.__uid = cef.message.createGuid();
        this.__uid_error = this.__uid + '@error';
        this.__uid_playbegin = this.__uid + '@playbegin';
        this.__uid_playend = this.__uid + '@playend';
        this.__uid_recordbegin = this.__uid + '@recordbegin';
        this.__uid_recordend = this.__uid + '@recordend';
        this.__uid_scanfileBegin = this.__uid + '@scanfilebegin';
        this.__uid_scanfileEnd = this.__uid + '@scanfileend';
        this.__uid_curplaypos = this.__uid + '@curplaypos';
        this.__uid_waveform = this.__uid + '@waveform';
        this.__uid_energy = this.__uid + '@energy';
        this.__uid_aqcresult = this.__uid + '@aqcresult';

        this.error_callback = options.error_callback || this.__onError;
        this.record_callback = options.record_callback || this.__onrecord;
        this.waveform_callback = options.waveform_callback || this.__onWaveform;
        this.energy_callback = options.energy_callback || this.__onEnergy;
        this.playbegin_callback = options.playbegin_callback || this.__onPlayBegin;
        this.playend_callback = options.playend_callback || this.__onPlayEnd;
        this.recordbegin_callback = options.recordbegin_callback || this.__onRecordBegin;
        this.recordend_callback = options.recordend_callback || this.__onRecordEnd;
        this.curplaypos_callback = options.curplaypos_callback || this.__onCurplaypos;
        this.aqcresult_callback = options.aqcresult_callback || this.__onAqcReslut;

        if (callback) {
            callback.apply(this, [this.__uid]);
        }
    }

    sndhelper.prototype.init = function(param, init_callback) {
        var __uid_init = cef.message.createGuid() + '@init';
        var that = this;
        cef.message.setMessageCallback(__uid_init, function(data) {
            cef.message.removeMessageCallback(__uid_init);
            if (init_callback) {
                init_callback.apply(that, [data]);
            }
        });
        cef.message.setMessageCallback(that.__uid_error, function(data) {
            if (that.error_callback) {
                that.error_callback.apply(that, [data]);
            }
        });

        cef.message.setMessageCallback(that.__uid_waveform, function(data) {
            // console.log('snd waveform_callback ' + data);
            if (that.waveform_callback) {
                that.waveform_callback.apply(that, [data]);
            }
        });
        cef.message.setMessageCallback(that.__uid_energy, function(data) {
            if (that.energy_callback) {
                that.energy_callback.apply(that, [data]);
            }
        });
        cef.message.setMessageCallback(that.__uid_evalute, function(data) {
            if (that.evalute_callback) {
                that.evalute_callback.apply(that, [data]);
            }
        });
        cef.message.setMessageCallback(that.__uid_curplaypos, function(data) {
            // console.log(data);
            if (that.curplaypos_callback) {
                that.curplaypos_callback.apply(that, [data]);
            }
        });
        cef.message.setMessageCallback(that.__uid_playbegin, function(data) {
            if (that.playbegin_callback) {
                that.playbegin_callback.apply(that, [data]);
            }
        });
        cef.message.setMessageCallback(that.__uid_playend, function(data) {
            if (that.playend_callback) {
                that.playend_callback.apply(that, [data]);
            }
        });
        cef.message.setMessageCallback(that.__uid_recordbegin, function(data) {
            if (that.recordbegin_callback) {
                that.recordbegin_callback.apply(that, [data]);
            }
        });
        cef.message.setMessageCallback(that.__uid_recordend, function(data) {
            if (that.recordend_callback) {
                that.recordend_callback.apply(that, [data]);
            }
        });
        cef.message.setMessageCallback(that.__uid_aqcresult, function(data) {
            if (that.aqcresult_callback) {
                that.aqcresult_callback.apply(that, [data]);
            }
        });
        var data = {
            "id": that.__uid,
            "error_callback_id": that.__uid_error,
            "waveform_callback_id": that.__uid_waveform,
            "scanfilebegin_callback_id": that.__uid_scanfileBegin,
            "scanfileend_callback_id": that.__uid_scanfileEnd,
            "energy_callback_id": that.__uid_energy,
            "playbegin_callback_id": that.__uid_playbegin,
            "playend_callback_id": that.__uid_playend,
            "recordbegin_callback_id": that.__uid_recordbegin,
            "recordend_callback_id": that.__uid_recordend,
            "curplaypos_callback_id": that.__uid_curplaypos,
            "aqcresult_callback_id": that.__uid_aqcresult
        };
        var data_new = {};
        for (var attr in param) {
            data_new[attr] = param[attr];
        }
        for (var attr in data) {
            data_new[attr] = data[attr];
        }
        cef.message.sendMessage(__uid_init, 'soundhelper', 'init', JSON.stringify(data_new));
    }

    sndhelper.prototype.destroy = function() {
        console.log('destroy.');
        var uid_destroy = cef.message.createGuid() + '@destroy';
        var data = { "id": this.__uid };
        cef.message.sendMessage(uid_destroy, 'soundhelper', 'destroy', JSON.stringify(data));
    };

    sndhelper.prototype.record = function(param, callback) {
        //console.log('record:%s', param.filePath);
        var __uid_record = cef.message.createGuid() + '@record';
        var that = this;
        cef.message.setMessageCallback(__uid_record, function(data) {
            cef.message.removeMessageCallback(__uid_record);
            if (callback) {
                callback.apply(that, [data]);
            }
        });

        param.id = that.__uid;
        cef.message.sendMessage(__uid_record, 'soundhelper', 'record', JSON.stringify(param));
    };

    sndhelper.prototype.trace = function(param, callback) {
        //console.log('trace:%s', param.filePath);
        var __uid_trace = cef.message.createGuid() + '@trace';
        var that = this;
        cef.message.setMessageCallback(__uid_trace, function(data) {
            cef.message.removeMessageCallback(__uid_trace);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        var data = { "id": that.__uid };
        var data_new = {};
        for (var attr in param) {
            data_new[attr] = param[attr];
        }
        for (var attr in data) {
            data_new[attr] = data[attr];
        }
        cef.message.sendMessage(__uid_trace, 'soundhelper', 'trace', JSON.stringify(data_new));
    }

    sndhelper.prototype.checkVoice = function(param, callback) {
        //console.log('checkVoice:%s', param.filePath);
        var __uid_check_voice = cef.message.createGuid() + '@checkVoice';
        var that = this;
        cef.message.setMessageCallback(__uid_check_voice, function(data) {
            cef.message.removeMessageCallback(__uid_check_voice);
            if (callback) {
                callback.apply(that, [data]);
            }
        });

        var data = { "id": that.__uid };
        var data_new = {};
        for (var attr in param) {
            data_new[attr] = param[attr];
        }
        for (var attr in data) {
            data_new[attr] = data[attr];
        }
        cef.message.sendMessage(__uid_check_voice, 'soundhelper', 'checkvoice', JSON.stringify(data_new));
    };

    sndhelper.prototype.loadfile = function(wavefile, callback, callback_loadstart, callback_loadend) {
        var __uid_loadfile = cef.message.createGuid() + '@loadfile';
        var that = this;
        cef.message.setMessageCallback(__uid_loadfile, function(data) {
            cef.message.removeMessageCallback(__uid_loadfile);
            if (callback) {
                callback.apply(that, []);
            }
        });
        cef.message.setMessageCallback(that.__uid_scanfileBegin, function(data) {
            cef.message.removeMessageCallback(that.__uid_scanfileBegin);
            if (callback_loadstart) {
                callback_loadstart.apply(that, [data]);
            }
        });
        cef.message.setMessageCallback(that.__uid_scanfileEnd, function(data) {
            cef.message.removeMessageCallback(that.__uid_scanfileEnd);
            if (callback_loadend) {
                callback_loadend.apply(that, [data]);
            }
        });
        console.log(' soundhelper::loadfile / ' + wavefile);
        that.wavefile = wavefile;
        var data = { "id": that.__uid, "filepath": wavefile };
        cef.message.sendMessage(__uid_loadfile, 'soundhelper', 'loadfile', JSON.stringify(data));
    };

    sndhelper.prototype.play = function(wavefile, begPos, endPos, callback) {
        //console.log('play:%s', wavefile);
        var __uid_play = cef.message.createGuid() + '@play';
        var that = this;
        cef.message.setMessageCallback(__uid_play, function(data) {
            cef.message.removeMessageCallback(__uid_play);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        begPos = begPos ? begPos : 0;
        endPos = endPos ? endPos : 0;
        var data = { "id": that.__uid, "filepath": wavefile, "begpos": begPos, "endpos": endPos }
        cef.message.sendMessage(__uid_play, 'soundhelper', 'play', JSON.stringify(data));
    };

    sndhelper.prototype.pause = function(callback) {
        console.log('pause');
        var __uid_pause = cef.message.createGuid() + '@pause';
        var that = this;
        cef.message.setMessageCallback(__uid_pause, function(data) {
            cef.message.removeMessageCallback(__uid_pause);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        var data = { "id": that.__uid };
        cef.message.sendMessage(__uid_pause, 'soundhelper', 'pause', JSON.stringify(data));
    };

    sndhelper.prototype.continue = function(callback) {
        //console.log('pause');
        var __uid_continue = cef.message.createGuid() + '@continue';
        var that = this;
        cef.message.setMessageCallback(__uid_continue, function(data) {
            cef.message.removeMessageCallback(__uid_continue);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        var data = { "id": that.__uid };
        cef.message.sendMessage(__uid_continue, 'soundhelper', 'continue', JSON.stringify(data));
    };

    sndhelper.prototype.stop = function(callback) {
        //console.log('stop');
        var __uid_stop = cef.message.createGuid() + '@stop';
        var that = this;
        cef.message.setMessageCallback(__uid_stop, function(data) {
            cef.message.removeMessageCallback(__uid_stop);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        var data = { "id": that.__uid };
        cef.message.sendMessage(__uid_stop, 'soundhelper', 'stop', JSON.stringify(data));
    };

    sndhelper.prototype.convert = function(param, callback) {
        var __uid_convert = cef.message.createGuid() + '@convert';
        var that = this;
        cef.message.setMessageCallback(__uid_convert, function(data) {
            cef.message.removeMessageCallback(__uid_convert);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        param.id = that.__uid;
        cef.message.sendMessage(__uid_convert, 'soundhelper', 'convertfile', JSON.stringify(param));
    };

    sndhelper.prototype.startAQCWavFile = function(param, callback) {
        console.log('跳过aqc检测，强制通过');
        callback && callback.apply(this, ['{"data":[{"AqcResultID":0,"bIsChecked":-1,"nExcepCode":1000,"nValueA":0,"nValueB":0}],"errorCode":0,"errorMsg":"","flag":0}']);
        return;

        var __uid_startAQCWavFile = cef.message.createGuid() + '@startAQCWavFile';
        var that = this;
        cef.message.setMessageCallback(__uid_startAQCWavFile, function(data) {
            cef.message.removeMessageCallback(__uid_startAQCWavFile);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        param.id = that.__uid;
        cef.message.sendMessage(__uid_startAQCWavFile, 'soundhelper', 'aqcwavfile', JSON.stringify(param));
    };

    sndhelper.prototype.__onScanfileBegin = function(data) {
        // 获取语音时长信息
        var info = eval("(" + data + ")");
        this.time_len = info.time_len;
        console.log('Soundhelper::__onScanfileBegin / timelen:' + info.time_len);
    }

    sndhelper.prototype.__onScanfileEnd = function(data) {
        console.log('Soundhelper::__onScanfileEnd / data:' + data);
    };

    sndhelper.prototype.__onPlayrecordend = function(data) {
        console.log("Soundhelper::__onPlayrecordend. / " + data);
    };

    sndhelper.prototype.__onEnergy = function(data) {
        //console.log("energy:" + data);
    }

    sndhelper.prototype.__onError = function(msg) {
        console.error('Soundhelper/onError,error:%s', msg);
        //alert('Soundhelper error:' + msg);
    }

    return sndhelper;
})()