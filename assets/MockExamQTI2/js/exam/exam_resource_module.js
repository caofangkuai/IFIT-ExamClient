var fileHelper = new FileHelper({
    init_callback: function(data) {
        console.log('FileHelper.init_callback', data);
    },
    destroy_callback: function(data) {
        console.log('FileHelper.destroy_callback', data);
    },
    error_callback: function(data) {
        console.log('FileHelper.error_callback', data);
    },
});

fileHelper.init({}, function(data) {
    console.log(data);
    console.log("FileHelper init completed!");
});

var QTIResource = (function() {
    function QTIResourceProxy() {
        Interface.ensureImplements(this, QTIResource);
    }

    QTIResourceProxy.prototype.load = function(file, callback) {
        console.log(' %c ============== >>> load <<< ==============' + file, 'color: blue;');
        fileHelper.readfile(file, function(data) {
            if(EXAMCLIENT_TYPE == 1){
                content = JSON.parse(data).data;
            }else{
                content = data;
            }
            callback(content);
        });
    }

    QTIResourceProxy.prototype.getResumeInfo = function(callback) {
        console.log(' %c ============== >>> getResumeInfo <<< ==============', 'color: blue;');
        callback('');
    }

    QTIResourceProxy.prototype.getResourcePath = function(relativePath) {
        console.log(' %c ============== >>> getResourcePath <<< ==============' + relativePath, 'color: blue;');
        return FilePath.combine(this.paperRoot, relativePath);
    }

    QTIResourceProxy.prototype.getAnswerPath = function(relativePath) {
        console.log(' %c ============== >>> relativePath <<< ==============' + relativePath, 'color: blue;');
        return FilePath.combine(this.answerRoot, relativePath);
    }

    QTIResourceProxy.prototype.saveAnswer = function(answers, callback) {
        console.log(' %c -------->>> 保存答案 <<<--------' + JSON.stringify(answers), 'color: green;');
        if (callback) callback();
    }

    QTIResourceProxy.prototype.getRandomInfo = function() {
        var randomInfo = QTIEngine.randomInfo || '';
        console.log('获取乱序信息--------------------------' + JSON.stringify(randomInfo));
        return randomInfo;
    }

    QTIResourceProxy.prototype.saveRandomInfo = function(randomInfo, callback) {
        console.log('保存乱序信息--------------------------' + JSON.stringify(randomInfo));
        if (callback) callback();
    }

    QTIResourceProxy.prototype.getAnswerWovName = function(pprcode, fileAttr) {
        pprcode = pprcode || '';
        fileAttr = fileAttr || '';
        if (!pprcode || !fileAttr) console.warn('录音文件参数缺失');
        var id = SS_STU_INFOS_DATA ? SS_STU_INFOS_DATA.examineeId : '';
        var primitivepapercode = SS_STU_INFOS_DATA ? SS_STU_INFOS_DATA.primitiveCode : '';
        // 答题录音命名规则 考生号@sg9t00_pprcode原始试卷编号_responseTagfileAttr  responseTagfileAttr=00@录音id.wov
        var answerWovName = id + '@sg9t00_' + pprcode + primitivepapercode + '_' + fileAttr;
        return answerWovName;
    }

    return new QTIResourceProxy();

})();