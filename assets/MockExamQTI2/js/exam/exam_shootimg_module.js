var Kodak = (function () {
    // 功能简述：
    // 1.开启摄像（重启摄像设备）
    // 2.关闭摄像
    // 3.进行抓拍(间隔时间/单次拍照/尺寸/拍照逻辑 -- )
    // 4.人脸识别
    // 5.存储照片
    // 6.上传照片
    function Kodak() {
        this.videoEle; // 页面video标签实例
        // video相关配置信息 id className showFlag
        this.videoConfig = {
            idName: 'shootVideoEle', // 默认标签id
            className: 'shootVideo', // 默认样式类名
            wdith: 400, // 视频宽度
            height: 300, // 视频高度
            showFlag: false, // 默认不展示video
        }
        this.camera; // 视频流实例对象(关闭摄像设备)
        this.videoStatus; // 页面video异常状态 // close/open/error
        this.VIDEO_STATUS = {
            open: 'open',
            close: 'close',
            error: 'error'
        }
        // 抓拍图片配置
        this.capturePicName = 'testPic'; // 抓拍照片命名
        this.capturePicWidth = 225; // 抓拍照片宽度(单位px) 默认400px
        this.capturePicHeight = 300; // 抓拍照片高度(单位px) 默认300px
        this.capturePicSize = 100; // 抓拍照片文件大小 默认200KB

        // 人脸识别配置
        this.faceCheckFlag = true;
        // 人脸识别插件
        this.facePln;
        // 当前抓拍人脸识别特征值fea
        this.curFaceFea;
        // 当前抓拍人脸质量分数
        this.curFaceQualityMaxScore = 0;
        // 抓拍策略相关配置
        this.capturePlanCountsMax = 10; // 抓拍次数
        this.capturePlanTimes = 3; // 抓拍时间间隔（单位 s）

        // 文件插件
        this.filePln;
        
        // 最终生成图片
        this.finalPicBase64;

        // 抓拍完毕执行方法
        this.captureEndFn;

        // 抓拍上传队列
        this.captureUploadQueue = [];

        // 抓拍照片信息map
        this.captureUploadMap = {};
    }

    // Events业务关联事件可改写逻辑加入业务逻辑
    Kodak.prototype._configOpsEvents = function (data) {
        // 自定义相关配置
        console.log('=== _configOps events ===', data);

    }

    // 初始化人脸识别插件
    Kodak.prototype._initFacePlnEvents = function (callback) {
        var _this = this;
        console.log('=== _initFacePln events ===');
        ExamCefPln.initFace(function(pln) {
            _this.facePln = pln;
            if (callback)
                callback();
        })
    }

    // 初始化图片文件生成
    Kodak.prototype._initFilePlnEvents = function (callback) {
        var _this = this;
        console.log('=== _initFilePln events ===');
        ExamCefPln.initFile(function(pln) {
            _this.filePln = pln;
            if (callback)
                callback();
        })
    }

    // 注销人脸识别插件
    Kodak.prototype._unInitFacePlnEvents = function (callback) {
        var _this = this;
        // 注册强制注销事件
        window.onbeforeunload = function () {
            if (_this.facePln)
                _this.facePln.IFRUnInit();
                _this.facePln = null;
        }
    }

    // 上传考中抓拍照片
    Kodak.prototype._UploadImageEvents = function () {
        var _this = this;
        // 队列上传完毕结束上传
        if (this.captureUploadQueue.length == 0) return console.log('当前暂无需要上传文件');
        console.log(this.captureUploadQueue)
        console.log('=== 开始抓拍照片上传 ===');
        ExamCefPln.initHttp(function (pln) {
            pln.upload_result_callback = function(result) {
                console.log('=== 上传照片回调 ===');
                console.log(result);
                result = typeof result == 'string' ? JSON.parse(result) : result;
                if (result.code == 1000 && result.data != 1) {
                    // 当前照片校验身份异常
                    // 过程中记录异常信息不更新状态，考试结束后再判断更新状态（六题中异常大于2题即为异常，>40%）
                    STU_AUTHFLAGMAP[_this.capturePicName] = 2;
                }else {
                    // 校验身份正常
                    STU_AUTHFLAGMAP[_this.capturePicName] = 1;
                }
            }
            pln.upload({
                "appType": "default",
                "url": SS_CLIENT_INFOS_DATA.BaseUrl + "/monitor/uploadExamPhoto",
                "localFile": GETPATH_ANSWER() + _this.captureUploadQueue[0],
                "timeout": "60",
                "connecttimeout": "30",
                "retrycount": "3",
                "taskId": SS_EXAM_INFOS_DATA.taskId + '',
                "examineeId": SS_STU_INFOS_DATA.examineeId + '',
                "batchNum": SS_STU_INFOS_DATA.batchNum + '',
                "fileName": _this.captureUploadQueue[0],
                "feature": _this.captureUploadMap[_this.captureUploadQueue[0]],
                "ecpKey": SS_CLIENT_INFOS_DATA.Mac
            }, function (result) {
                console.log('上传抓拍照片结果', result);
                result = typeof result == 'string' ? JSON.parse(result) : result;
                if (result.rncode == 0) {
                    // 成功
                    console.log(' ===== 上传成功 ===== ');

                    // 删除队列中上传成功文件
                    _this.captureUploadQueue.shift();

                } else {
                    // 失败
                    console.log(' ===== 上传文件失败 ===== ');
                }
                // 继续执行上传队列
                _this._UploadImageEvents();
            })
        })
    }

    // 初始化配置
    Kodak.prototype.init = function (callback) {
        // config && init
        var _this = this;
        this._configOpsEvents(); // 执行
        // 判断是否需要人脸识别
        if (_this.faceCheckFlag) {
            // 初始化人脸识别插件
            _this._initFacePlnEvents(function () {
                // 初始化视频video元素
                _this.initVideoEle();
                // 打开设备
                _this.openVideo(callback);
            })
        }else {
            // 初始化视频video元素
            _this.initVideoEle();
            // 打开设备
            _this.openVideo(callback);
        }
    }

    // 新建页面视频标签
    Kodak.prototype.initVideoEle = function () {
        // 页面插入video标签, 为后期播放摄像视频流做准备
        var _this = this;
        // 新建video 准备抓拍
        if (!this.videoEle) {
            this.videoEle = document.createElement('video');
            this.videoEle.width = this.videoConfig.width;
            this.videoEle.height = this.videoConfig.height;
            this.videoEle.id = this.videoConfig.idName || '';
            this.videoEle.className = this.videoConfig.className || '';
            this.videoEle.style.display = this.videoConfig.showFlag ? 'block' : 'none';
            var pageBody = document.getElementsByTagName('body')[0];
            pageBody.appendChild(this.videoEle);
        }
        this.videoStatus = this.VIDEO_STATUS.close;
    }

    // 打开摄像设备
    Kodak.prototype.openVideo = function (callback) {
        var _this = this;
        if (!navigator.webkitGetUserMedia) {
            // 不支持多媒体设备
            this.videoStatus = this.VIDEO_STATUS.error;
            if (callback) {
                callback();
            }
            return;
        }
        navigator.webkitGetUserMedia({
            video: true,
            audio: false
        }, function (stream) {
            console.log('摄像头参数', stream, stream.getTracks().length);
            if (stream.getTracks().length <= 0) {
                // 摄像设备连接异常
                console.log('摄像头连接异常，请重新连接');
                _this.videoStatus = _this.VIDEO_STATUS.error;
                return
            }
            _this.camera = typeof stream.stop === 'function' ? stream : (stream.getTracks()[0] || stream.getTracks()[1]);
            // stream音视频流
            _this.videoEle.src = window.URL.createObjectURL(stream) || window.webkitURL.createObjectURL(stream);
            stream.onended = function (error) {
                // 摄像设备关闭
                console.log('摄像设备关闭onended:', error);
                _this.videoStatus = _this.VIDEO_STATUS.close;
            };
            stream.onactive = function (data) {
                console.log("onactive:" + data);
            };
            stream.oninactive = function (data) {
                console.log("oninactive:" + data);
            };
            stream.onremovetrack = function (data) {
                console.log("onremovetrack:" + data);
            };
            stream.onaddtrack = function (data) {
                console.log("onaddtrack:" + data);
            };
            // 释放内存stream对象
            URL.revokeObjectURL(stream);
            _this.videoEle.play();
            _this.videoEle.oncanplay = function () {
                // 打开摄像设备
                console.log('打开摄像设备')
                _this.videoStatus = _this.VIDEO_STATUS.open;
                if (callback) {
                    callback();
                }
            };
        }, function (error) {
            console.error('打开摄像头失败', error);
            _this.videoStatus = _this.VIDEO_STATUS.error;
        });
    }

    // 抓拍单张图片
    Kodak.prototype.captureAlonePic = function (callback) {
        var _this = this;
        // 新建缓存画板temp
        var canvasTemp = document.createElement('canvas');
        canvasTemp.width = this.videoConfig.wdith;
        canvasTemp.height = this.videoConfig.height;
        var contextTemp = canvasTemp.getContext('2d');
        // 抓拍视频图像, 将当前video图像转换至tempCanvas
        contextTemp.drawImage(this.videoEle, 0, 0, canvasTemp.width, canvasTemp.height);

        // 截取图片尺寸
        var canvasWidth = this.capturePicWidth;
        var canvasHeight = this.capturePicHeight;
        var sliceX = (this.videoConfig.wdith - canvasWidth) / 2;
        var sliceY = (this.videoConfig.height - canvasHeight) / 2;

        var canvas = document.createElement('canvas');
        canvas.width = canvasWidth;
        canvas.height = canvasHeight;
        var context = canvas.getContext('2d');
        // 截取最终图片数据
        var imgSrc = contextTemp.getImageData(sliceX, sliceY, canvasWidth, canvasHeight);
        context.putImageData(imgSrc, 0, 0, 0, 0, canvasWidth, canvasHeight);
        // 高质量图片
        var currentBase64 = canvas.toDataURL('image/jpeg', 1);
        var currentBase64Size = this.getBase64Size(currentBase64);
        if (currentBase64Size > this.capturePicSize) {
            // 不符合压缩比例, 重新计算压缩质量
            currentBase64 = canvas.toDataURL('image/jpeg', this.capturePicSize/currentBase64Size);
        }
        if (this.faceCheckFlag) {
            // 需进行人脸对比
            this.faceCheckAlone(currentBase64, function (faceFeaParams, base64) {
                _this.faceQualityCompare(faceFeaParams, base64, function () {
                    if (callback)
                        callback();
                })
            });
        } else {
            // 无需进行人脸对比
            // console.log('============>照片base64', currentBase64);
            this.finalPicBase64 = currentBase64;
            if (callback)
                callback();
        }
    }

    // getBase64Size
    Kodak.prototype.getBase64Size = function (base64) {
        var base64Str = base64.replace('data:image/jpeg;base64,','');
        var fileLength = parseInt(base64Str.length - (base64Str.length / 8) * 2);
        var size = (fileLength / 1024).toFixed(2);
        return size;
    }

    // 人脸对比
    Kodak.prototype.faceCheckAlone = function (picBase64, callback) {
        var _this = this;
        if (!picBase64) {
            console.log('校验参数有误');
            return;
        }
        if (!this.facePln) {
            // 人脸识别引擎异常
            console.log('人脸识别引擎异常');
            return;
        }
        var params_pic = {
            "type": 1,
            "picValue": picBase64,
            "picWidth": this.capturePicWidth,
            "picHeight": this.capturePicHeight,
        }
        // 获取照片特征值以及质量信息
        this.facePln.IFRVGetFea(params_pic, function (faceData) {
            // console.log(faceData)
            var faceObj = JSON.parse(faceData);
            callback(faceObj, picBase64);
        });
    }

    // 人脸识别质量对比策略
    Kodak.prototype.faceQualityCompare = function (feaParams, currentBase64, callback) {
        var _this = this;

        if (feaParams.flag == 0) {
            // 格式化 %
            // var score = parseFloat(scoreObj.data * 100).toFixed(2) + '%';
            console.log("当前图片质量");
            console.log(feaParams.Quality);
            if (_this.curFaceQualityMaxScore < parseFloat(feaParams.Quality)) {
                // 更高质量图片替换
                _this.curFaceQualityMaxScore = parseFloat(feaParams.Quality);
                _this.curFaceFea = feaParams.data
                _this.finalPicBase64 = currentBase64;
            }
        } else {
            console.log('人脸识别引擎对比异常: 获取特征值异常');
            if (!_this.finalPicBase64) {
                _this.finalPicBase64 = currentBase64;
            }
        }
        if (callback)
            callback();
    }

    // 抓拍策略
    Kodak.prototype.capturePlan = function (count) {
        var _this = this;
        console.log('***************START capturePlan***************', count)
        setTimeout(function () {
            _this.captureAlonePic(function () {
                count++;
                if (count < _this.capturePlanCountsMax) {
                    _this.capturePlan(count);
                } else {
                    // 存储最终图片
                    _this.writePicFile();
                }
            });
        }, _this.capturePlanTimes * 1000)
    }

    // 存储本地抓拍最终图片文件
    Kodak.prototype.writePicFile = function () {
        var _this = this;
        console.log('存储最终图片', this.finalPicBase64, this.curFaceQualityMaxScore);
        this._initFilePlnEvents(function() {
            var imgName = _this.capturePicName + '.jpg'
            _this.filePln.writeFileWithBinary(GETPATH_ANSWER() + imgName, _this.finalPicBase64, function () {
                console.log('生成图片完毕!!!', GETPATH_ANSWER() + imgName);
                if (_this.captureUploadQueue.indexOf(imgName) == -1) {
                    _this.captureUploadQueue.push(imgName);
                    _this.captureUploadMap[imgName] = _this.curFaceFea;
                }
                if (_this.captureEndFn) {
                    _this.captureEndFn();
                }
                // 启动上传
                _this._UploadImageEvents();
            })
        })
    }

    // 关闭摄像设备
    Kodak.prototype.stopCamera = function () {
        var _this = this;
        _this.faceInitStatus = false;
        // if (_this.facePln)
            // _this.facePln.IFRUnInit();

        if (_this.camera)
            _this.camera.stop();
    }

    // 正式考试考中抓拍
    Kodak.prototype.captureStart = function (name, faceCheckFlag, endCallback) {
        var _this = this;
        console.log(this.videoStatus)
        if (this.videoStatus != this.VIDEO_STATUS.open) return console.log('摄像设备异常, 无法进行抓拍');
        // 抓拍照片名称
        this.capturePicName = name;
        // 是否启动人脸识别
        this.faceCheckFlag = faceCheckFlag || false;
        
        // 抓拍后执行callback
        if (endCallback && endCallback.constructor === Function) this.captureEndFn = endCallback;

        // 开始抓拍
        if (!this.faceCheckFlag) {
            // 简单抓拍(不执行人脸识别)
            this.captureAlonePic(function () {
                _this.writePicFile();
            })
        } else {
            // 重置生成图片base64值
            this.finalPicBase64 = null;
            // 重置识别分数
            this.curFaceQualityMaxScore = 0;
            // 重置抓拍特征值
            this.curFaceFea = null;
            // 启用人脸识别抓拍
            this.capturePlan(0)
        }
    }

    return new Kodak();
})();