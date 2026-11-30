var QtiLogger = (function () {
    
    function QtiLogger() {
        this.level = QtiLogger.logLevels.debug;
    }
    
    //设置等级
    QtiLogger.prototype.setLevel = function (level) {
        this.level = level;
    };
    
    //debug
    QtiLogger.prototype.debug = function (format, args) {
        if (this.level <= QtiLogger.logLevels.debug) {
            var message = String.format.apply(this, arguments);
            console.log('【DEBUG】 :: ' + message);
        }
    };
    
    //info
    QtiLogger.prototype.info = function (format, args) {
        if (this.level <= QtiLogger.logLevels.INFO) {
            var message = String.format.apply(this, arguments);
            console.log('【 INFO】 :: ' + message);
        }
    };
    
    //warn
    QtiLogger.prototype.warn = function (format, args) {
        if (this.level <= QtiLogger.logLevels.WARN) {
            var message = String.format.apply(this, arguments);
            console.log('【 WARN】 :: ' + message);
        }
    };
    
    //error
    QtiLogger.prototype.error = function (format, args) {
        if (this.level <= QtiLogger.logLevels.ERROR) {
            var message = String.format.apply(this, arguments);
            console.log('【ERROR】 :: ' + message);
        }
    };
    
    //other
    QtiLogger.prototype.other = function (format, args) {
        if (this.level <= QtiLogger.logLevels.OTHER) {
            var message = String.format.apply(this, arguments);
            console.log('【OTHER】 :: ' + message);
        }
    };
    
    QtiLogger.logLevels = {
        debug: 0,
        INFO: 2,
        WARN: 4,
        ERROR: 6,
        OTHER: 8
    };
    
    return new QtiLogger();
})();