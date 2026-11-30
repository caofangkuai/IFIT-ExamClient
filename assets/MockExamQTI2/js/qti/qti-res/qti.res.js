var Interface = function (name, methods) {
    if (arguments.length != 2) {
        throw new Error('2个参数需要');
    }
    this.name = name;
    this.methods = [];
    for (var i = 0; i < methods.length; i++) {
        if (typeof methods[i] !== 'string') {
            throw new Error('方法名称应该是字符串');
        }
        this.methods.push(methods[i]);
    }
}
Interface.ensureImplements = function (object) {
    if (arguments.length < 2) {
        throw new Error('arguments at lest 2');
    }
    for (var i = 1; i < arguments.length; i++) {
        var interfacetmp = arguments[i];
        if (interfacetmp.constructor !== Interface) {
            throw new Error('not Interface');
        }
        for (j = 0; j < interfacetmp.methods.length; j++) {
            var method = interfacetmp.methods[j];
            if (!object[method] || typeof object[method] != 'function') {
                throw new Error(method + '没有实现接口方法');
            }
        }
    }
}

/**
 * 接口列表
 * load：加载试卷静态资源文件
 * getResumeInfo：返回断点续考的信息
 * getResourcePath：获取支援你路径
 * getAnswerPath：返回录音文件路径
 * saveAnswer：保存答案
 * getRandomInfo：获取乱序信息
 * saveRandomInfo：保存乱序信息
 * getAnswerWovName：获取答题文件命名规则
 */
var QTIResource = new Interface('QTIResource', ['load', 'getResumeInfo', 'getResourcePath', 'getAnswerPath', 'saveAnswer', 'saveRandomInfo']);