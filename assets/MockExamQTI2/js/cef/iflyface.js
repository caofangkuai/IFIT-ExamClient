var IFLYFace = (function () {

    function IFLYFace(options) {

    }

    IFLYFace.prototype.IFRInit = function(params, callback) {
        console.log('faceinit 初始化');
        var that = this;
		var uid_Init = cef.message.createGuid() + '@IFRInit';
        cef.message.setMessageCallback(uid_Init, function (data) {
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(uid_Init, 'iflyface', 'Init', JSON.stringify(params));
    };	
    IFLYFace.prototype.IFRUnInit = function(callback) {
        var that = this;
		var uid_UnInit = cef.message.createGuid() + '@IFRUnInit';
        cef.message.setMessageCallback(uid_UnInit, function (data) {
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(uid_UnInit, 'iflyface', 'UnInit', '');
    };
	IFLYFace.prototype.IFRVGetFea =function(params, callback){
        var that = this;
		var uid_VGetFea = cef.message.createGuid() + '@IFRVGetFea';
        cef.message.setMessageCallback(uid_VGetFea, function (data) {
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(uid_VGetFea, 'iflyface', 'ifrGetfea', JSON.stringify(params));	
	};
	IFLYFace.prototype.IFRCompare = function(params, callback){
		var uid_IFRCompare = cef.message.createGuid() + '@IFRCompare';
        cef.message.setMessageCallback(uid_IFRCompare, function (data) {
            if (callback) {
                callback.apply(this, [data]);
            }
        });
        cef.message.sendMessage(uid_IFRCompare, 'iflyface', 'ifrComp', JSON.stringify(params));	
	};
    return IFLYFace;
})()