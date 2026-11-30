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
        fileHelper.readfile(file, function(data) {
            content = JSON.parse(data).data;
            callback(content);
        });
    }

    QTIResourceProxy.prototype.getResumeInfo = function(callback) {
        callback("");
    }

    QTIResourceProxy.prototype.getResourcePath = function(relativePath) {
        return FilePath.combine(this.paperRoot, relativePath);
    }

    QTIResourceProxy.prototype.getAnswerPath = function(relativePath) {
        return FilePath.combine(this.answerRoot, relativePath);
    }

    QTIResourceProxy.prototype.saveAnswer = function(answers, callback) {
        console.log('保存答案--------------------------' + JSON.stringify(answers));
        if (callback) callback();
    }

    return new QTIResourceProxy();

})();