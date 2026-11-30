var waveForm = (function () {
    function waveForm(options) {
        this.canvas = document.getElementById(options.domId);
        this.point_array = [];
        this.point_cusor = 0;
        this.WaveColor = '#87CEFF';
        this.__paintBackground();
        this.__paintBackgroundLines();
        // 缓存wave数据
        this.cacheArr = [];
        this.cacheIndex = 0;
    }

    waveForm.prototype.__paintBackground = function () {
        console.log('__paintBackground');
        var canvasWidth, canvasHeight, ctx;
        canvasWidth = this.canvas.width;
        canvasHeight = this.canvas.height;
        ctx = this.canvas.getContext('2d');
        ctx.beginPath();
        ctx.clearRect(0, 0, canvasWidth, canvasHeight);
        ctx.fillStyle = '#000';
        ctx.fillRect(0, 0, canvasWidth, canvasHeight);
        ctx.closePath();
        ctx.stroke();
        ctx.restore();
    }

    waveForm.prototype.__paintBackgroundLines = function () {
        console.log('__paintBackgroundLines');
        var width = this.canvas.width;
        var height = this.canvas.height;
        var ctx = this.canvas.getContext('2d');

        ctx.beginPath();
        for (var i = 0; i <= width; i = i + 10) {
            ctx.moveTo(i, 0);
            ctx.lineTo(i, height);
        }
        for (var i = 0; i <= height; i = i + 11) {
            ctx.moveTo(0, i);
            ctx.lineTo(width, i);
        }

        ctx.lineWidth = 0.3;
        ctx.strokeStyle = "#00FF00";
        ctx.stroke();

        ctx.beginPath();
        ctx.moveTo(0, height / 2);
        ctx.lineTo(width, height / 2);
        ctx.lineWidth = 0.2;
        ctx.strokeStyle = "#3300FF";
        ctx.stroke();
        ctx.closePath();
        this.bgImg = ctx.getImageData(0, 0, width, height);
    }

    waveForm.prototype.__clearWaveForm = function () {
        console.log("__clearWaveForm");
        this.point_array = [];
        this.point_cusor = 0;

        var width = this.canvas.width;
        var height = this.canvas.height;
        var ctx = this.canvas.getContext('2d');
        ctx.clearRect(0, 0, width, height);
        ctx.putImageData(this.bgImg, 0, 0);
        // 重置缓存数据
        this.cacheArr = [];
        this.cacheIndex = 0;
    }

    waveForm.prototype.__setCacheWave = function (data, all) {
        // 获取缓存数据
        this.cacheArr.push(data);
        if (this.cacheArr.length == 1) {
            this.__onWaveformCache(this.cacheArr[0], all);
        }
    }

    waveForm.prototype.__onWaveformCache = function (data, all) {
        var that = this;
        var point_array_str = data.split("|");
        for (var i = 0; i < point_array_str.length; i++) {
            var p = parseInt(point_array_str[i]);
            if (!p) {
                p = Math.random() * 10;
            }
            var point = parseInt(p) / 2 / -32767 + 0.5;
            this.point_array.push(point);
        }
        if (this.point_array.length > this.point_cusor + 1) {
            var width = this.canvas.width;
            var height = this.canvas.height;
            var ctx = this.canvas.getContext('2d');
            var length = 10000; // 时间(秒数) * 1000
            if (all) {
                length = all * 1000;
            }
            var width_rate = width / length;
            var begin_index = 0;

            ctx.beginPath();
            ctx.strokeStyle = this.WaveColor;
            ctx.lineWidth = 1;
            if (length == 0) {
                ctx.stroke();
                return;
            }
            var xPoint = 0;
            var yPoint = 0;
            for (var i = this.point_cusor; i < this.point_array.length; i += 1) {
                xPoint = i * width_rate;
                yPoint = this.point_array[i + begin_index] * height;
                ctx.moveTo(xPoint, height / 2);
                ctx.lineTo(xPoint, yPoint);
                // console.log(xPoint, yPoint);
                ctx.closePath();
                ctx.stroke();
                ctx.restore();
            }

            this.point_cusor = this.point_array.length;
        }
        this.cacheIndex++;
        if (this.cacheArr[this.cacheIndex]) {
            // 缓存数据中还有数据则继续执行
            this.__onWaveformCache(this.cacheArr[this.cacheIndex], all);
        }else if (this.cacheArr.length > 0) {
            // 绘制速度先于插入数据, 但是还没有录音结束, 等待100毫秒再执行
            this.__onWaveformCacheInterval(that.cacheArr, that.cacheIndex, all);
        }
    }

    waveForm.prototype.__onWaveformCacheInterval = function (arr, index, all) {
        var that = this;
        setTimeout(function(){
            if (arr[index]) {
                that.__onWaveformCache(arr[index], all);
            }else {
                that.__onWaveformCacheInterval(arr, index, all)
            }
        }, 100)
    }

    waveForm.prototype.__onWaveform = function (data, all) {
        var point_array_str = data.split("|");
        for (var i = 0; i < point_array_str.length; i++) {
            var p = parseInt(point_array_str[i]);
            if (!p) {
                p = Math.random() * 10;
            }
            var point = parseInt(p) / 2 / -32767 + 0.5;
            this.point_array.push(point);
        }
        if (this.point_array.length > this.point_cusor + 1) {
            var width = this.canvas.width;
            var height = this.canvas.height;
            var ctx = this.canvas.getContext('2d');
            var length = 10000; // 时间(秒数) * 1000
            if (all) {
                length = all * 1000;
            }
            var width_rate = width / length;
            var begin_index = 0;

            ctx.beginPath();
            ctx.strokeStyle = this.WaveColor;
            ctx.lineWidth = 1;
            if (length == 0) {
                ctx.stroke();
                return;
            }
            var xPoint = 0;
            var yPoint = 0;
            for (var i = this.point_cusor; i < this.point_array.length; i += 1) {
                xPoint = i * width_rate;
                yPoint = this.point_array[i + begin_index] * height;
                ctx.moveTo(xPoint, height / 2);
                ctx.lineTo(xPoint, yPoint);
                // console.log(xPoint, yPoint);
                ctx.closePath();
                ctx.stroke();
                ctx.restore();
            }

            this.point_cusor = this.point_array.length;
        }
    }

    return waveForm;
})()