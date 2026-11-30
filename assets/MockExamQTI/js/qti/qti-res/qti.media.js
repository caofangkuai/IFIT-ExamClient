var QtiMedia = (function () {

    function QtiMedia() {
        this.sndUtil = null;
        this.QtiMediaAct; // 当前执行的act
        this.sndErrorStatus;
        this.waitTime; // 等待倒计时
        this.waitUtil = new Hashtable();
        this.playUtil = new Hashtable();
        this.playPos; // 播放进度
        this.recordUtil = new Hashtable();
        // 初始化snd插件
        this.initSndUtil();
    }

    //事件，供外部注册关联
    QtiMedia.prototype.events = {
        onCountDown: function (count, userData) {
            console.log('events.onCountDown:' + count + userData);
        },
        /**进度 */
        onProgress: function (progress, userData) {
            console.log('events.onProgress:' + progress + userData);
        },
        onShowTitle: function (title) {
            console.log('events.onShowTitle:' + title);
        },
        onWaitEnd: function () {
            console.log('events.onWaitEnd');
        },
        onVideoEnd: function () {
            console.log('events.onVideoEnd');
        },
        /**音量 */
        onEnergy: function (energy) {
            //console.log('UiEvents.onEnergy:' + energy);
        },
        onWaveform: function (value) {
            //console.log('UiEvents.onWaveform:' + value);
        },
        onPlayBegin: function (data, audioFileName) {
            console.log('UiEvents.onPlayBegin:' + data);
        },
        onPlayEnd: function (data, audioFileName) {
            console.log('UiEvents.onPlayEnd:' + data);
        },
        onRecordBegin: function (data, audioFileName) {
            console.log('UiEvents.onRecordBegin:' + data);
        },
        onRecordEnd: function (data, audioFileName) {
            console.log('UiEvents.onRecordEnd:' + data);
        },
        onRecordError: function (data, audioFileName) {
            console.log('UiEvents.onRecordError:' + data);
        },
        onCheckAQC: function (data, audioFileName) {
            console.log('UiEvents.onCheckAQC:' + data);
        },
        /**错误 */
        onError: function (error) {
            console.error(error);
        }
    }

    /**
     *等待
     */
    QtiMedia.prototype.wait = function (identifier, waitTitle, waitTime, descOrder, showProgress, userData, onWaitBegin, onWaitDec, onWaitEnd) {
        var that = this;
        waitTitle=waitTitle||'';
        if (that.events.onShowTitle) that.events.onShowTitle(waitTitle, userData);
        //开始倒计时等待
        var currentWaitTime = waitTime; //只有在只等待时，不反馈进度

        if (onWaitBegin) {
            onWaitBegin.call(that);
        }
        // 降序时，第一次显示总的倒计时
        if (showProgress && that.events.onCountDown && descOrder) that.events.onCountDown(currentWaitTime, userData);

        var waitIntervalSartTime = new Date().getTime();
        var waitIntervalSpace = 1000;

        // 存储等待时长默认值
        that.waitUtil.add(identifier + '_time', currentWaitTime);

        var waitInterval = setInterval(function () {
            // 优化定时器精度
            var waitIntervalCurrentTime = new Date().getTime();
            // 差值计算
            waitIntervalSpace = 1000 - (waitIntervalCurrentTime - waitIntervalSartTime - 1000);
            waitIntervalSpace = waitIntervalSpace < 0? 500 : (waitIntervalSpace > 1000? 1000 : waitIntervalSpace);
            // if (waitIntervalSpace != 1000) {
            //     console.log('精度误差值 ========================================================' + waitIntervalSpace);
            // }
            waitIntervalSartTime = waitIntervalCurrentTime;

            currentWaitTime--;

            // 存储waitAction等待时间
            // hash需要先remove再add
            that.waitUtil.remove(identifier + '_time');
            that.waitUtil.add(identifier + '_time', currentWaitTime);

            if (that.events.onProgress) that.events.onProgress((waitTime - currentWaitTime) / waitTime, userData);
            // 降序
            if (showProgress && that.events.onCountDown && descOrder) that.events.onCountDown(currentWaitTime, userData);
            // 升序
            if (showProgress && that.events.onCountDown && !descOrder) that.events.onCountDown(waitTime - currentWaitTime, userData);
            if (onWaitDec) onWaitDec.call(that, [currentWaitTime]);

            //结束
            if (currentWaitTime <= 0) {
                clearInterval(waitInterval);
                that.waitUtil.remove(identifier + '_interval');
                that.waitUtil.remove(identifier + '_arguments');
                that.waitUtil.remove(identifier + '_time');
                if (onWaitEnd) {
                    onWaitEnd.call(that);
                }
            }
        }, waitIntervalSpace);

        // 存储计时器对象
        that.waitUtil.add(identifier + '_interval', waitInterval);
        // 存储当前WaitAction对应参数
        that.waitUtil.add(identifier + '_arguments', arguments);
    };

    QtiMedia.prototype.stopWait = function (identifier, onStopped) {
        var that = this;
        that.events.onWaitEnd();
        if (that.waitUtil.items(identifier + '_interval')) {
            clearInterval(that.waitUtil.items(identifier + '_interval'));
            that.waitUtil.remove(identifier + '_interval');
            that.waitUtil.remove(identifier + '_arguments');
            that.waitUtil.remove(identifier + '_time');
            if (onStopped) {
                onStopped.call(that);
            }
        }
    };

    QtiMedia.prototype.pauseWait = function (identifier, onStopped) {
        var that = this;
        if (that.waitUtil.items(identifier + '_interval')) {
            clearInterval(that.waitUtil.items(identifier + '_interval'));
        }
    };

    QtiMedia.prototype.continueWait = function (identifier, onStopped) {
        var that = this;
        if (that.waitUtil.items(identifier + '_interval')) {
            // 继续倒计时
            var currentArguments = that.waitUtil.items(identifier + '_arguments');
            currentArguments = typeof currentArguments == 'string' ? JSON.parse(currentArguments) : currentArguments;
            // 更新断点等待时间
            currentArguments[2] = that.waitUtil.items(identifier + '_time');
            // 继续wait流程
            that.waitUtil.remove(identifier + '_interval');
            that.waitUtil.remove(identifier + '_arguments');
            that.waitUtil.remove(identifier + '_time');
            that.wait.apply(that, currentArguments);
        }
    };

    /**
     * 播放视频
     * @param playId
     * @param audioFile
     * @param successcallback
     * @param errorcallback
     */
    QtiMedia.prototype.playVideo = function (playerId, title, video, volume, showDisplay, showCountDown, onPlayBegin, onPlayEnd) {
        var that = this;
        title=title||'';
        if (that.events.onShowTitle) that.events.onShowTitle(title);

        if (volume != 0) {
            volume = volume || 1.0;
        }
        var player = document.getElementById(playerId);
        if (player) {
            if (showDisplay == "false") {
                player.style.display = "none";
            }
            player.src = QTIResource.getResourcePath(video);
            player.oncanplay = function () {
                // 四舍五入播放时间
                var time = Math.round(player.duration);
                player.play();
                player.volume = volume;
                if (showCountDown == "false") {

                } else {
                    if (waitVideo) {
                        clearInterval(waitVideo);
                    }
                    that.events.onCountDown(time);
                    var waitVideo = setInterval(function () {
                        time--;
                        if (time < 0) {
                            clearInterval(waitVideo);
                            return;
                        }
                        that.events.onCountDown(time);

                    }, 1000);
                }
                if (onPlayBegin) {
                    onPlayBegin.call();
                }
            }
            player.onended = function () {
                if (onPlayEnd) {
                    // 播放结束清空计时器
                    that.events.onCountDown('');
                    onPlayEnd.call();
                }
            }
        }
    }

    QtiMedia.prototype.stopVideo = function () {
        var that = this;
        that.events.onVideoEnd();
    }

    QtiMedia.prototype.initSndUtil = function (callback) {
        var that = this;
        that.sndUtil = new sndhelper({
            error_callback: function (data) {
                // console.error(data);
                that.events.onError(data);
            },
            energy_callback: function (data) {
                // console.log(data);
                that.events.onEnergy(data);
            },
            recordbegin_callback: function (data) {
                //console.log('recordbegin_callback: ' + data);
                //waveForm.clearWaveForm();
                if (that.__onRecordBegin) {
                    that.__onRecordBegin.call(that);
                }
                //waveForm.clearWaveForm();
                that.events.onRecordBegin(data, that.currentRecordFile);
            },
            recordend_callback: function (data) {
                console.log('recordend_callback: ' + data);
                if (that.__onRecordEnd) {
                    that.__onRecordEnd.call(that);
                }
                that.events.onRecordEnd(data, that.currentRecordFile);
            },
            playbegin_callback: function (data) {
                // console.log('playbegin_callback: ' + data);
                //data={"time_len":81}
                var data = JSON.parse(data);
                if (that.__onplayBegin) {
                    that.__onplayBegin(Math.floor(data["time_len"] / 10));
                }
                // that.currentAudioTime = Math.floor(data["time_len"] / 10);
                that.currentAudioTime = data["time_len"];
                that.events.onPlayBegin(data);
            },
            playend_callback: function (data) {
                //console.log('playend_callback: ' + data);
                if (that.__onplayEnd) {
                    that.__onplayEnd(data);
                }
                that.events.onPlayEnd(data);
            },
            waveform_callback: function (data) {
                //console.log('waveform_callback: ' + data);
                // waveForm.onWaveform(data);
                that.events.onWaveform(data);
            },
            aqcresult_callback: function (data) {
                console.log('aqcresult_callback: ' + data);
                // AQC音质检查策略
                that.events.onCheckAQC(data, that.currentRecordFile);
            }
        });
        that.sndUtil.init({
            "option": "clearandnew"
        }, function (data) {
            console.log('sndUtil init completed: ' + data);
            if (callback)
                callback();
        });
    };


    /**
     * 播放音频
     * @param playId
     * @param audioFile
     * @param successcallback
     * @param errorcallback
     */
    QtiMedia.prototype.playSound = function (identifier, title, audioFile, onPlayBegin, onPlayEnd, beginPos) {
        var that = this;
        that.__onplayBegin = onPlayBegin;
        that.__onplayEnd = onPlayEnd;
        title=title||'';
        if (that.events.onShowTitle) that.events.onShowTitle(title);

        if (!beginPos) {
            var begin = 0;
            var end = 0;
        } else {
            var begin = Math.floor(beginPos);
            var end = that.currentAudioTime;
        }
        // 修复播放异常问题0507(开始时间大于总时长异常)
        if (begin >= end) {
            begin = (end - 1) < 0? 0 : (end - 1); 
        }
        that.sndUtil.play(QTIResource.getResourcePath(audioFile), begin, end, function (data) {
            console.log('QtiMedia.prototype.playSound:', audioFile, ',data:', data);
        });
        that.sndUtil.curplaypos_callback = function (pos) {
            // console.log('curplaypos_callback', pos);
            that.playPos = pos;
            that.playUtil.add(identifier + '_pos', true);
        }
        that.playUtil.add(identifier + '_arguments', arguments);
    };

    /**
     *停止播放
     * @param playId
     */
    QtiMedia.prototype.stopPlay = function (identifier, onplayEnd) {
        var that = this;
        that.__onplayEnd = onplayEnd;

        //sndutil
        that.sndUtil.stop(function (data) {});
        that.playUtil.remove(identifier + '_arguments');
    };

    QtiMedia.prototype.pausePlay = function (identifier, callback) {
        var that = this;
        if (!that.sndErrorStatus) {
            // aqi常规暂停
            that.sndUtil.pause(function (data) {
                console.log('QtiMedia.prototype.pausePlay :' + data);
            });
        } else {
            // 异常模拟暂停
            that.sndUtil.playend_callback = null;
        }
    };
    QtiMedia.prototype.continuePlay = function (identifier, callback) {
        var that = this; 
        if (!that.sndErrorStatus) {
            // qti常规恢复
            this.sndUtil.continue(function (data) {
                console.log('QtiMedia.prototype.continuePlay :' + data);
            });
        } else if (that.playUtil.items(identifier + '_arguments')) {
            // 继续放音
            var currentArguments = that.playUtil.items(identifier + '_arguments');
            var currentPos = that.playPos;
            currentArguments = typeof currentArguments == 'string' ? JSON.parse(currentArguments) : currentArguments;
            // 更新断点播放进度
            currentArguments[5] = that.playUtil.items(identifier + '_pos') ? (currentPos * that.currentAudioTime) : 0;
            that.playUtil.remove(identifier + '_arguments');
            that.playSound.apply(that, currentArguments);
        } 
    };

    /**
     *录音
     * @param recordId
     * @param audioTime
     * @param audioFile
     * @param key
     * @param ppr
     */
    QtiMedia.prototype.record = function (identifier, title, audioTime, audioFile, recordBegin, recordEnd) {
        console.log('QtiMedia.prototype.record:' + audioFile);
        var that = this;

        that.recordAllTime = audioTime;

        that.__onRecordBegin = recordBegin;
        that.__onRecordEnd = recordEnd;
        title = title ||'';
        if (that.events.onShowTitle) that.events.onShowTitle(title);

        var param_record = {
            "filePath": QTIResource.getAnswerPath(audioFile),
            "recordTime": audioTime * 10
        };

        that.sndUtil.record(param_record, function (data) {
            console.log('QtiMedia.prototype.record:' + data);
        });
    };

    /**
     *停止录音
     * @param recordId
     */
    QtiMedia.prototype.stopRecord = function (identifier, stoppedCallback) {
        var that = this;

        that.__onRecordEnd = stoppedCallback;
        that.sndUtil.stop(function (data) {
            console.log('QtiMedia.prototype.stopRecord :' + data);
        });
    };

    QtiMedia.prototype.pauseRecord = function (identifier, callback) {
        var that = this;
        if (!that.sndErrorStatus) {
            // aqi常规暂停
            that.sndUtil.pause(function (data) {
                console.log('QtiMedia.prototype.pauseRecord :' + data);
                callback();
            });
        } else {
            // 异常模拟暂停
            that.events.onRecordError();
            callback();
        }

    };

    QtiMedia.prototype.continueRecord = function (identifier, callback) {
        this.sndUtil.continue(function (data) {
            console.log('QtiMedia.prototype.continueRecord :' + data);
            callback();
        });
    };

    return new QtiMedia();
})();