// 上传答卷包
// 答卷md5检测
// 过程中上传
// 考试结束上传
// 上传前置校验 完整性 & AQC
// 生成xml --- 对应json

var resultObj;

function getVoiceAqcResult(fileList, callback) {
    if (!fileList || !(fileList instanceof Array)) return callback();

    var tempList = JSON.stringify(fileList);
    tempList = JSON.parse(tempList);
    var ps = [];
    tempList.forEach(function (item, index) {
        var voicePath = GETPATH_ANSWER() + item.name;
        var p = new Promise(function (resolve, reject) {
            ExamCefPln.initSnd(function (pln) {
                // AQC检测
                pln.startAQCWavFile({
                    wavPath: voicePath,
                    type: EXAM_SPEECHPATTERN.Pattern == 1 || SS_CLIENT_TYPE_DATA != 'Win32' ? "aqc":"aqc40"
                }, function (data) {
                    // 添加对应的aqc检测值
                    item.value = EXAM_SPEECHPATTERN.Pattern == 1 || SS_CLIENT_TYPE_DATA != 'Win32' ? adapterAQC(data) : adapterAQC4(data);
                    resolve(data);
                })
            })
        })
        ps.push(p);
    });
    var aqcTimeOutLock = false; // 默认开启false
    setTimeout(function() {
        if (aqcTimeOutLock) return;
        aqcTimeOutLock = true;
        console.log("执行AQC超时30s");
        callback(true);
    }, 30000);
    Promise.all(ps).then(function (result) {
        if (aqcTimeOutLock) return;
        aqcTimeOutLock = true;
        console.log('aqc原始数据', result);
        resultObj = {};
        // TODO 待优化
        tempList.forEach(function (item, index) {
            resultObj[item.name] = item;
        })
        console.log('tempList', tempList);
        var aqcresult = EXAM_SPEECHPATTERN.Pattern == 1 || SS_CLIENT_TYPE_DATA != 'Win32' ? checkMKAQC(tempList, function () {}) : checkAQC4(result);
        callback(aqcresult);
    }).catch(function (err) {
        if (aqcTimeOutLock) return;
        aqcTimeOutLock = true;
        console.log('获取voice的AQC结果失败', err);
        callback();
    })
}

// 格式化原始数据
function adapterAQC(aqcData) {
    var result;
    if (!aqcData) return result;
    result = [];
    try {
        var itemData = JSON.parse(JSON.parse(aqcData).data);
        itemData.forEach(function (item, index) {
            result.push(parseInt(item.nExcepCode));
        });
    } catch (error) {
        // 空文件aqc返回数据异常
        console.log('格式化数据出错' + error)
        result = '';
    }
    return result;
}
function adapterAQC4(aqcData){
    console.log(' ===== 答卷包音质校验4.0 ===== ');
    var result="";
    if (!aqcData) return result;
    console.log(aqcData);
    aqcData = JSON.parse(aqcData);
    if (aqcData.data == null || aqcData.data == '' || aqcData.data == undefined) {
        result = '';
    }else{
        result = aqcData.data;
    }
    return result;
}

// 可进行aqc相关策略逻辑
var aqcFlag;
function checkMKAQC(data, callback) {
    console.log(' ===== 模考答卷包音质校验 ===== ');
    var checkAQCStatus = true; // 默认音质检测合格
    // 音质检测项枚举值
    var aqcErrCode = {
        noVoice: 1003, // 无语音，无法根据valueA和valueB判断，一般是没有录音或没有切出来vad的数据
        cutVoice: 1004, //截幅，valueB/100 > aqc_max_cut_rate
        lowVoice: 1005, //音量小，valueA < aqc_min_speech_energy
        lowSnr: 1008, //低信噪比，valueB < aqc_min_snr 或valueA < 100（考后）  valueA < 0（考中），目前valueA的检测门限没有在配置文件中
        noVoice2: 1009, //无人声，比较复杂，判断条件未完全在各输出值中显示，仅从valueA和valueB无法判断，一般是valueA或valueB较小时，认为是无人声
        lowNoise: 1011, //降噪，valueA < -804或valueB < -4099，考中需要另外满足1012-valueA > 2300或1013-valueA > 7500
        notKnow: 1012, //可懂度低，valueA > aqc_average_active_state_num_thr
        noise: 1013, //纯噪声：考后valueA>7500，考中valueA > 7500且1012-valueA > 1000，或valueA > 9000
    }
    var commonErrCount = 0;
    data.forEach(function (item, index) {
        if (item.type == 'read_chapter' && (item.value.indexOf(1003) != -1 || item.value.indexOf(1009) != -1)) {
            checkAQCStatus = false;
        }
        if (item.value.indexOf(1003) != -1 || item.value.indexOf(1004) != -1 || item.value.indexOf(1005) != -1 || item.value.indexOf(1008) != -1) {
            commonErrCount++;
        }
    })
    if (commonErrCount == data.length) {
        checkAQCStatus = false;
    }
    return checkAQCStatus;
}
function checkAQC(data, callback) {
    console.log(' ===== 答卷包音质校验 ===== ');
    var checkAQCStatus = true; // 默认音质检测合格
    // 音质检测项枚举值
    var aqcErrCode = {
        noVoice: 1003, // 无语音，无法根据valueA和valueB判断，一般是没有录音或没有切出来vad的数据
        cutVoice: 1004, //截幅，valueB/100 > aqc_max_cut_rate
        lowVoice: 1005, //音量小，valueA < aqc_min_speech_energy
        lowSnr: 1008, //低信噪比，valueB < aqc_min_snr 或valueA < 100（考后）  valueA < 0（考中），目前valueA的检测门限没有在配置文件中
        noVoice2: 1009, //无人声，比较复杂，判断条件未完全在各输出值中显示，仅从valueA和valueB无法判断，一般是valueA或valueB较小时，认为是无人声
        lowNoise: 1011, //降噪，valueA < -804或valueB < -4099，考中需要另外满足1012-valueA > 2300或1013-valueA > 7500
        notKnow: 1012, //可懂度低，valueA > aqc_average_active_state_num_thr
        noise: 1013, //纯噪声：考后valueA>7500，考中valueA > 7500且1012-valueA > 1000，或valueA > 9000
    }
    // 按type分类
    // 初始化formatData格式
    var formatData = {
        topic: {
            value: [],
            counts: 0
        },
        read_chapter: {
            value: [],
            counts: 0
        },
        simple_expression: {
            value: [],
            counts: 0
        }
    };
    var simple_expression_Counts = 0;
    data.forEach(function (item, index) {
        if (item.type == 'simple_expression' && (item.value.indexOf(1003) != -1 ||
                item.value.indexOf(1012) != -1 || item.value.indexOf(1013) != -1 || item.value.indexOf(1014) != -1)) {
            simple_expression_Counts++;
        }
        // 将同类型题的AQC状态码合并并记录该类型有多少题
        if (!formatData[item.type]) {
            formatData[item.type] = {};
            formatData[item.type].value = item.value;
            formatData[item.type].counts = 1;
        } else {
            formatData[item.type].value = formatData[item.type].value.concat(item.value);
            formatData[item.type].counts++;
        }
    })
    console.log('格式化 ===>', formatData);
    // formatData = {
    //     "read_chapter": {
    //         "value": [1000, 1000, 1000, 1000, 1000, 1000, 1000, 1000, 1000, 1000, 1013],
    //         "counts": 1
    //     },
    //     "topic": {
    //         "value": [1000, 1000, 1000, 1000, 1000, 1008, 1000, 1000, 1000, 1000, 1013, 1003, 1000, 1000, 1000, 1000, 1000, 1000, 1000, 1000, 1000, 1000],
    //         "counts": 2
    //     },
    //     "simple_expression": {
    //         "value": [1000, 1000, 1000, 1000, 1000, 1000, 1000, 1000, 1000, 1000, 1013],
    //         "counts": 1
    //     }
    // }

    // read_chapter   topic    simple_expression
    // PlanA
    // PR和PF小题(read_chapter/topic)出现1003,1014异常
    if (formatData.read_chapter.value.indexOf(1003) != -1 ||
        formatData.read_chapter.value.indexOf(1014) != -1 ||
        formatData.topic.value.indexOf(1003) != -1 ||
        formatData.topic.value.indexOf(1014) != -1) {
        checkAQCStatus = false;
    }
    // PlanB
    // PR和PF小题(read_chapter/topic)出现1012,1013异常;UF(simple_expression)题必须有至少一个异常
    var planB_step1 = false;
    var planB_step2 = false;
    var planB_step3 = false;
    if (formatData.read_chapter.value.indexOf(1012) != -1 ||
        formatData.read_chapter.value.indexOf(1013) != -1 ||
        formatData.topic.value.indexOf(1012) != -1 ||
        formatData.topic.value.indexOf(1013) != -1) {
        planB_step1 = true;
    }
    if (formatData.simple_expression.value.indexOf(1003) != -1 ||
        formatData.simple_expression.value.indexOf(1012) != -1 ||
        formatData.simple_expression.value.indexOf(1013) != -1 ||
        formatData.simple_expression.value.indexOf(1014) != -1) {
        planB_step2 = true;
    }
    if (formatData.simple_expression.value.indexOf(1003) != -1 ||
        formatData.simple_expression.value.indexOf(1014) != -1) {
        planB_step3 = true;
    }
    if (planB_step1 && planB_step2 && planB_step3) {
        checkAQCStatus = false;
    }
    //PlanC
    // UF题出现至少50%异常
    if ((formatData.simple_expression.value.indexOf(1003) != -1 || formatData.simple_expression.value.indexOf(
        1014) != -1) && simple_expression_Counts >= formatData.simple_expression.counts / 2) {
        checkAQCStatus = false;
    }
    // formatData.simple_expression.value.reduce(function(i,j,m,n){return j=='1003'? i+1:i+0},0);
    return checkAQCStatus;
}
function checkAQC4(data){
    var aqcStatus = true;
    var aqcLimit = parseFloat(EXAM_SPEECHPATTERN.ErrorLevel);
    for(var i=0;i<data.length;i++){
        var item = data[i];
        if(!!item){
            var itemAqcResult = JSON.parse(item)
            // 特殊处理音质异常错误, 直接考试失败, aqcStatus=''
            if (itemAqcResult.data == null || itemAqcResult.data == '' || itemAqcResult.data == undefined) {
                aqcStatus = '';
                break;
            }else{
                var itemAqc = parseFloat(itemAqcResult.data);
                if(itemAqc > aqcLimit){
                    aqcStatus = false;
                    break;
                }
            }
        }
    }
    return aqcStatus;
}
// 完整性校验
function checkComplete(fileList, callback) {
    console.log(' ===== 答卷包完整性校验 ===== ');
    var completeStatus = true; // 默认校验完整性成功 
    if (!fileList || !(fileList instanceof Array)) {
        completeStatus = false;
        callback(completeStatus);
    }
    if(fileList.length == 0){
        callback(true);
    }
    var ps = [];
    fileList.forEach(function (item, index) {
        var voicePath = GETPATH_ANSWER() + item.name;
        var p = new Promise(function (resolve, reject) {
            ExamCefPln.initShell(function (pln) {
                // 文件是否存在检测
                pln.ExistFileOrFolder({
                    'destPath': voicePath
                }, function (data) {
                    resolve(data);
                })
            })
        })
        ps.push(p);
    });
    Promise.all(ps).then(function (result) {
        console.log('完整性校验结果', result);
        result.forEach(function (item, index) {
            var itemObj = JSON.parse(item);
            if (!itemObj.result) {
                console.log('未找到该文件' + itemObj.path);
                completeStatus = false;
            }
        })
        callback(completeStatus);
    }).catch(function (err) {
        console.log('校验完整性失败', err);
        completeStatus = false;
        callback(completeStatus);
    })
}

// 上传答卷包
/**
 * aqcSwitch(默认false) -- aqc检测
 * compelteSwitch(默认false) -- 完整性检测
 * finalSwitch(默认false) -- 过程中(false) or 结束(true)
 */
function uploadAnswer(fileList, answerJson, aqcSwitch, compelteSwitch, finalSwitch, callback) {
    if (!fileList) return callback()

    aqcSwitch = aqcSwitch || false;
    compelteSwitch = compelteSwitch || false;
    finalSwitch = finalSwitch || false; // 答题完成上传 or 过程中上传
    async.waterfall([function (flowBack) {
        // 完整性检测
        if (!compelteSwitch) {
            // 无需完整性校验
            return flowBack(null, {
                flag: true,
                msg: '跳过完整性校验'
            })
        }
        checkComplete(fileList, function (result) {
            if (result) {
                // 完整性校验成功
                flowBack(null, {
                    flag: true,
                    msg: '完整性校验通过'
                })
            } else {
                // 完整性校验失败
                flowBack(null, {
                    flag: false,
                    msg: '完整性校验不通过'
                })
            }
        })
    }, function (temp, flowBack) {
        // 前置完整性校验未通过 直接失败
        if (!temp.flag) {
            // 考试失败
            location.href = 'exam_end.html';
            return;
        };
        // aqc音质检测
        if (!aqcSwitch) {
            // 无需aqc检测
            aqcFlag = true;
            return flowBack(null, {
                flag: true,
                msg: '跳过AQC音质检测'
            })
        }

        getVoiceAqcResult(fileList, function (data) {
            if(data){
                aqcFlag=true;
                // AQC检测通过
                flowBack(null, {
                    flag: true,
                    msg: 'AQC检测通过'
                });
            }else if(''=== data){
                //语音文件可能损坏
                location.href = 'exam_end.html';
                return;
            }else{
                aqcFlag=false;
                // AQC检测不通过
                flowBack(null, {
                    flag: false,
                    msg: 'AQC检测不通过'
                });
            }
        })

    }], function (err, result) {
        console.log(err, result);
        // 前置检测结束
        // 生成本地xml文件
        jsonToXmlEvents(answerJson, result.flag, finalSwitch, function (toxmlResult) {
            uploadZipEvents(finalSwitch, callback);
        })
    })
}

/**
 *编辑json数据(考生信息&作答信息)
 *转写对应xml字符串
 *写入对应path目录下的xml文件
 *answerJson 答案数据 通过外部传入
 *aqcflag 音质检测结果
 *finalSwitch 是否为过程中上传
 */
function jsonToXmlEvents(answerJson, aqcflag, finalSwitch, callback) {
    console.log(' ===== 生成本地xml文件 ===== ');
    var answerObj = {};
    var answers = {}; // 作答
    var examinee = {}; // 考生
    var examinfo = {}; // 考试
    // 作答信息
    answers.answers = {};
    if (answerJson) {
        var question = [];
        for (var key in answerJson) {
            var sourceItemObj = answerJson[key];
            sourceItemObj = typeof sourceItemObj == 'string' ? JSON.parse(sourceItemObj) : sourceItemObj;
            var itemObj = {};
            // "serialNum": "",
            // "type": "listen",
            // "category": "read",
            // "value": "1"
            itemObj._id = key; // 小题编号
            itemObj._sectiontitle = sourceItemObj.title || ''; // 题型名称
            itemObj._type = sourceItemObj.type || ''; // 小题类型
            itemObj._serialNum = sourceItemObj.serialNum || ''; // 小题归属层级编号
            itemObj._category = sourceItemObj.category || ''; // category
            itemObj.__cdata = sourceItemObj.value;
            // 判断当前是否为录音题
            if (itemObj._type == 'oral' && resultObj) {
                itemObj._aqccode = JSON.stringify(resultObj[sourceItemObj.value].value);
            }
            question.push(itemObj)
        }
        answers.answers.question = question;
    }
    answerObj.answersheet = answers;
    // 考生信息
    examinee.batchCode = SS_STU_INFOS_DATA.batchNum || ''; // 场次编号
    examinee.examineeid = SS_STU_INFOS_DATA.examineeId || ''; // 准考证号码
    examinee.examroom = SS_EXAM_INFOS_DATA.examRoomName || ''; // 考场名称
    examinee.name = SS_STU_INFOS_DATA.examineeName || ''; // 姓名
    examinee.papercode = SS_STU_INFOS_DATA.paperCode || ''; // 试卷编号
    examinee.planname = SS_EXAM_INFOS_DATA.planName || ''; // 计划名称
    examinee.primitivepapercode = SS_STU_INFOS_DATA.primitiveCode || ''; // 试卷编号 ???
    examinee.seatcode = SS_EXAM_INFOS_DATA.ecpId || ''; // 座位号
    examinee.taskid = SS_EXAM_INFOS_DATA.taskId || ''; // 任务编号
    examinee.taskname = SS_EXAM_INFOS_DATA.taskName || ''; // 任务名称
    examinee.venuecode = SS_EXAM_INFOS_DATA.venueCode || ''; // 考点编码
    examinee.venuename = SS_EXAM_INFOS_DATA.venueName || ''; // 考点名称
    answerObj.examinee = examinee;
    // 考试信息
    examinfo.begintime = sessionStorage.getItem(SS_EXAM_BEGINTIME); // 考试开始时间
    examinfo.endtime = sessionStorage.getItem(SS_EXAM_ENDTIME); // 考试结束时间
    examinfo.headphone = ''; // 耳机序列号
    examinfo.ip = SS_CLIENT_INFOS_DATA.IP || ''; // 考试机ip地址
    examinfo.lastposition = sessionStorage.getItem('QTI_PAGE'); // 断点续考进度
    examinfo.randominfo = sessionStorage.getItem('QTI_RANDOMINFO'); // 小题乱序记录
    // examinfo.speechlevel = ''; // 音质检测级别 (0 / 9 状态整合至status)
    examinfo.status = 0; // 考试状态   0 // 考试未完成(默认)   1 // 音质检测未通过   2 // 考试完成
    // 1    音质检测不通过
    // 2    音质检测通过 并且 最终上传finalSwitch=true
    if (!aqcflag) {
        examinfo.status = 1;
    } else if (aqcflag && finalSwitch) {
        examinfo.status = 2;
    }
    examinfo.version = SS_CLIENT_INFOS_DATA.version || ''; // 考试版本号
    answerObj.examinfo = examinfo;

    var examinationObj = {};
    examinationObj.examination = answerObj;
    // json to xml
    var x = new X2JS();
    var answerXml = x.js2xml(examinationObj);
    console.log('格式化后生成xml', examinationObj, answerXml);
    ExamCefPln.initFile(function (pln) {
        pln.writefile(GETPATH_ANSWER() + SS_STU_INFOS_DATA.examineeId + '.xml', answerXml, function (result) {
            if (callback)
                callback(result);
        })
    })
}

/**
 *压缩答卷文件zip
 *计算本地md5值
 * 上传答卷包
 */
function uploadZipEvents(urlSwitch, callback) {
    var zipPath = GETPATH_ANSWERZIP();
    //var zipPassword = SS_STU_INFOS_DATA.answerPassword;
    var zipPassword = 'dssxbwjls6b6s6h'; // 模拟
    // var zipPassword = '9ac17a362cfa4f8e90586f43b68b3713'; // 正式
    var zipMd5;
    var zipFilePaths = SS_CLIENT_TYPE_DATA == 'Win32'? [GETPATH_ANSWER() + '*'] : GETPATH_ANSWER() + '*';
    async.waterfall([function (flowBack) {
        // 压缩文件
        console.log(' ===== 压缩本地zip文件 ===== ');
        ExamCefPln.initZip(function (pln) {
            pln.zip({
                zipFile: zipPath, //压缩的文件名
                filePaths: zipFilePaths, //待压缩的答卷包
                recurse: true, //默认空
                passWord: zipPassword,
            }, function (data) {
                if (data != 0) {
                    // 答卷包压缩失败
                    console.log(' ===== 答卷包压缩失败 ===== ');
                    flowBack(null, {
                        flag: false,
                        msg: '答卷包压缩失败'
                    })
                } else {
                    console.log(' ===== 答卷包压缩成功 ===== ');
                    flowBack(null, {
                        flag: true,
                        msg: '答卷包压缩成功'
                    })
                }
            })
        })
    }, function (temp, flowBack) {
        if (!temp.flag) {
            flowBack(null, temp);
            return;
        }
        console.log(' ===== 计算答卷包MD5值 ===== ');
        ExamCefPln.initFile(function (pln) {
            pln.getMd5(zipPath, function (md5) {
                if (md5) {
                    console.log(' ===== 答卷包MD5值 ===== >>> ' + md5);
                    // 获取md5值
                    zipMd5 = md5;
                    flowBack(null, {
                        flag: true,
                        msg: '成功计算zip md5'
                    })
                } else {
                    console.log(' ===== 计算答卷包MD5值失败 ===== /// ' + md5);
                    flowBack(null, {
                        flag: false,
                        msg: '计算zipMd5失败'
                    })
                }
            })
        })
    }], function (err, result) {
        if (!result.flag) {
            console.log(result.msg);
            callback(false);
            return;
        }
        if(EXAMCLIENT_TYPE == 1){
            console.log('local exprience end');
            callback(true);
            return;
        }
        console.log(' ===== 上传本地文件 ===== ');
        // 上传文件
        if (urlSwitch) {
            // 最终答卷上传
            var url = SS_CLIENT_INFOS_DATA.BaseUrl + "/examinee/uploadAnswer";
            console.log('最终答卷上传...' + url);
        } else {
            // 过程中临时上传
            var url = SS_CLIENT_INFOS_DATA.BaseUrl + "/examinee/uploadResumeAnswer";
            console.log('过程答卷上传...' + url);
        }

        ExamCefPln.initHttp(function (pln) {
            var serverFlag; // 服务响应
            var serverCode; // 服务响应code
            var httpFlag; // http插件响应
            var callbackFlag = true; // 回调是否可执行

            // 服务响应
            pln.upload_result_callback = function(data) {
                console.log('当前答卷上传upload_result_callback =>');
                console.log(data);
                var res = typeof data == 'string' ? JSON.parse(data) : data;
                serverCode = res.code;
                if (serverCode && serverCode == 1000) {
                    serverFlag = true;
                }else {
                    serverFlag = false;
                }
                if (serverFlag == true && httpFlag == true && callbackFlag) {
                    callbackFlag = false;
                    if (callback)
                        callback(true)
                }else if ((serverFlag == false || httpFlag == false) && callbackFlag) {
                    callbackFlag = false;
                    if (callback)
                        callback(false, serverCode)
                }else {
                    console.log('not upload_result_callback');
                }
            }

            // 开始启用插件上传
            pln.upload({
                "appType": "default",
                "url": url,
                "localFile": zipPath,
                "checksum": zipMd5.toLowerCase(), // md5值
                "timeout": "60",
                "connecttimeout": "30",
                "retrycount": "3",
                "taskId": SS_EXAM_INFOS_DATA.taskId + '',
                "examineeId": SS_STU_INFOS_DATA.examineeId + '',
                "batchNum": SS_STU_INFOS_DATA.batchNum + '',
                "uploadFlag": "0" // 正常上传答卷包
            }, function (result) {
                console.log('httppln上传答卷包结果');
                console.log(result);
                result = typeof result == 'string' ? JSON.parse(result) : result;
                if (result.rncode == 0) {
                    // 成功
                    console.log(' ===== 上传文件成功 ===== ');
                    httpFlag = true;
                } else {
                    // 失败
                    console.log(' ===== 上传文件失败 ===== ');
                    httpFlag = false;
                }
                if (serverFlag == true && httpFlag == true && callbackFlag) {
                    callbackFlag = false;
                    if (callback)
                        callback(true)
                }else if ((serverFlag == false || httpFlag == false) && callbackFlag) {
                    callbackFlag = false;
                    if (callback)
                        callback(false, serverCode)
                }else {
                    console.log('not httpupload');
                }
            })
        })

    })
}