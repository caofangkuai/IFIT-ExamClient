
var HttpHelper = (function () {

    function HttpHelper(options) {
        //私有回调的id
        this.__uid = cef.message.createGuid();
        this.__uid_error = this.__uid + '@error';
        this.__uid_init = this.__uid + '@init';
        this.__uid_destroy = this.__uid + '@destroy';
		this.__uid_upload_result = this.__uid + '@uploadresult';
		this.__uid_download_result = this.__uid + '@downloadpresult';
		this.__uid_httpload_progress = this.__uid + '@httploadprogress';
		
        //传入参数
        this.domId = options.domId || '';
        this.init_callback = options.init_callback || this.__onInit;
        this.error_callback = options.error_callback || this.__onError;
		this.destroy_callback = options.destroy_callback || this.__onDestroy;
		this.httpload_progress_callback = options.httpload_progress_callback || this.__onHttploadProgress;
		this.upload_result_callback = options.upload_result_callback || this.__onUploadResult;
		this.download_result_callback = options.download_result_callback || this.__onDownloadResult;
    }

    //初始化, init_callback优先于options中的回调设置
    HttpHelper.prototype.init = function (params, init_callback) {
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
		
		//上传下载进度回调
		cef.message.setMessageCallback(that.__uid_httpload_progress, function (data) {
            if (that.httpload_progress_callback) {
                that.httpload_progress_callback.apply(that, [data]);
            }
        });
		//上传结果回调
		cef.message.setMessageCallback(that.__uid_upload_result, function (data) {
            if (that.upload_result_callback) {
                that.upload_result_callback.apply(that, [data]);
            }
        });
		//下载结果回调
		cef.message.setMessageCallback(that.__uid_download_result, function (data) {
            if (that.download_result_callback) {
                that.download_result_callback.apply(that, [data]);
            }
        });		
        //调用初始化
        var data = { 
			"id": that.__uid,
            "error_callback_id": that.__uid_error,
			"httpload_progress_callback_id":that.__uid_httpload_progress,
			"upload_callback_id": that.__uid_upload_result,
			"download_callback_id": that.__uid_download_result
        };
		var data_new ={};
		for(var attr in params){
			data_new[attr]=params[attr];
		}
		for(var attr in data){
			data_new[attr]=data[attr];
		}
        cef.message.sendMessage(that.__uid_init, 'HttpHelper', 'init', JSON.stringify(data_new));
    };
    // upload
    HttpHelper.prototype.upload = function (params, callback) {
        console.log('upload /execute.');
		var that = this;
		var uid_upload = cef.message.createGuid() + '@upload';
		cef.message.setMessageCallback(uid_upload, function (data) {
            cef.message.removeMessageCallback(uid_upload);
            if (callback) {
                callback.apply(that, [data]);
            }
        });

        cef.message.sendMessage(uid_upload, 'HttpHelper', 'upload', JSON.stringify(params));
    };
    // download
    HttpHelper.prototype.download = function (params, callback) {
        console.log('download /execute.');
        var that = this;
		var uid_download = cef.message.createGuid() + '@download';
		cef.message.setMessageCallback(uid_download, function (data) {
            cef.message.removeMessageCallback(uid_download);
            if (callback) {
                callback.apply(that, [data]);
            }
        });
        cef.message.sendMessage(uid_download, 'HttpHelper', 'download', JSON.stringify(params));
    };
	
	HttpHelper.prototype.__onHttploadProgress = function(data){
		//console.log('HttpHelper/__onHttploadProgress,data:%s', data);
	};
	
    // error callback
    HttpHelper.prototype.__onError = function (msg) {
        console.error('HttpHelper/onError,error:%s', msg);
        //alert('HttpHelper error:' + msg);
    };
	
    // recieve callback
    HttpHelper.prototype.__onRecieve = function (msg) {
        console.log('HttpHelper/onRecieve,message:%s', msg);
    };
    return HttpHelper;
})();