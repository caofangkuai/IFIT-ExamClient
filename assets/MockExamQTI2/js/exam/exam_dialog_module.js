var ExamMessageBox = (function () {

    function ExamMessageBox() {
        this.dialogFlag = false;
    }

    // 初始化mask
    ExamMessageBox.prototype._initMessageBox = function() {
        this.dialogFlag = true;
        if ($('.pop-wrap').length > 0) return;
        $('body').append('<div class="pop-wrap">');
    }

    // 关闭 dialog
    ExamMessageBox.prototype._closeDialog = function() {
        this.dialogFlag = false;
        $('.pop-wrap').remove();
    }

    ExamMessageBox.prototype._toast = function(msg, time) {
        if (!msg) return;
        // 默认3s消失
        time = time || 3000;
        var toastHtml = $('<div class="pop-toast">'+ msg +'</div>');
        $('body').append(toastHtml);
        setTimeout(function() {
            toastHtml.hide();
        }, time);
    }

    ExamMessageBox.prototype._message = function(msg, time) {
        if (!msg) return;
        // 默认3s消失
        time = time || 3000;
        var messageHtml = $('<div class="pop-message"><i class="iconfont icontixing"></i><span>' + msg + '</span></div>');
        $('body').append(messageHtml);
        setTimeout(function() {
            messageHtml.hide();
        }, time);
    }

    ExamMessageBox.prototype._tips = function(msg) {
        var _this = this;
        if (!msg || _this.dialogFlag) return;
        _this._initMessageBox();

        var dialogHtml = '<div class="pop-dialog">';
        dialogHtml += '<div class="pop-header">';
        dialogHtml += '<span>提示</span>';
        dialogHtml += '</div>';
        dialogHtml += '<div class="pop-content"><div class="pop-tips">';
        dialogHtml += '<i class="iconfont icontixing"></i><span>'+ msg +'</span>';
        dialogHtml += '</div></div>';
        dialogHtml += '</div>';
        $('.pop-wrap').append(dialogHtml);
    }

    ExamMessageBox.prototype._dialog = function(msg, handle) {
        var _this = this;
        if (!msg || _this.dialogFlag) return;
        _this._initMessageBox();

        var dialogHtml = '<div class="pop-dialog">';
        dialogHtml += '<div class="pop-header">';
        dialogHtml += '<span>提示</span>';
        // dialogHtml += '<button class="pop-close" id="closeBtn"><i class="iconfont iconguanbi"></i></button>';
        dialogHtml += '</div>';
        dialogHtml += '<div class="pop-content"><div class="pop-tips">';
        dialogHtml += '<i class="iconfont icontixing"></i><span>'+ msg +'</span>';
        dialogHtml += '</div></div>';
        dialogHtml += '<div class="pop-btn"><button class="btn-normal btn-primary" id="dialogBtn">确定</button></div>';
        dialogHtml += '</div>';
        $('.pop-wrap').append(dialogHtml);

        // 关闭弹框
        // $('#closeBtn').on('click', function() {
        //     _this._closeDialog();
        // });
        // 确认按钮
        $('#dialogBtn').on('click', function() {
            if (handle)
                handle();
            _this._closeDialog();
        });
    }

    ExamMessageBox.prototype._confirm = function(msg, confirm_handle, cancel_handle) {
        var _this = this;
        if (!msg || _this.dialogFlag) return;
        this._initMessageBox();

        var dialogHtml = '<div class="pop-dialog">';
        dialogHtml += '<div class="pop-header">';
        dialogHtml += '<span>提示</span>';
        // dialogHtml += '<button class="pop-close" id="closeBtn"><i class="iconfont iconguanbi"></i></button>';
        dialogHtml += '</div>';
        dialogHtml += '<div class="pop-content"><div class="pop-tips">';
        dialogHtml += '<i class="iconfont icontixing"></i><span>'+ msg +'</span>';
        dialogHtml += '</div>';
        dialogHtml += '<p class="tip-text">点击<span class="color-blue">【确定】</span>完成试音，等待考试正式开始</p>';
        dialogHtml += '<p class="tip-text">点击<span class="color-blue">【取消】</span>可返回重新试音</p>';
        dialogHtml += '</div>';
        dialogHtml += '<div class="pop-btn">';
        dialogHtml += '<button class="btn-normal" id="cancelBtn">取消</button>';
        dialogHtml += '<button class="btn-normal btn-primary" id="confirmBtn">确定</button>';
        dialogHtml += '</div></div>';
        $('.pop-wrap').append(dialogHtml);

        // 关闭弹框
        // $('#closeBtn').on('click', function() {
        //     _this._closeDialog();
        // });
        // 取消
        $('#cancelBtn').on('click', function() {
            if (cancel_handle)
                cancel_handle();
            _this._closeDialog();
        });
        // 确认
        $('#confirmBtn').on('click', function() {
            if (confirm_handle)
                confirm_handle();
            _this._closeDialog();
        });
    }

    return new ExamMessageBox();
})();