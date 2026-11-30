var iframe = document.getElementById('iframe-report');
var loading = document.getElementById('page-loading');
var defaultReport = document.getElementById('default-report');
var defaultTip = document.getElementById('default-tip');
var iframeLoaded = false;

function showIframe() {
    if (loading) loading.style.display = 'none';
    if (iframe) iframe.style.display = 'block';
}

function showDefaultReport() {
    if (iframe) iframe.style.display = 'none';
    if (loading) loading.style.display = 'none';
    if (defaultReport) defaultReport.style.display = 'flex';
}

function setIframeUrl() {
    if (iframeLoaded) return;
    CEFWrapper.GetReportUrlByEcpKey("",function (result) {
        if (!result) {
            console.error("获取Url失败");
            showDefaultReport();
            return;
        }
        // 设置超时检测
        const timeout = setTimeout(() => {
            console.error("iframe加载超时");
            defaultTip.textContent = "请检查网络连接";
            showDefaultReport();
        }, 40000); // 40秒超时
        //设置iframe的src属性
        iframe.addEventListener('load', function() {
            console.log('iframe.contentDocument;', iframe.contentDocument);
            // 加载成功
            try {
                if (iframe.contentDocument.title) {
                    clearTimeout(timeout);
                    showIframe();
                }
            } catch (error) {
                console.error("iframe加载失败", error);
                clearTimeout(timeout);
                defaultTip.textContent = "请检查网络连接";
                showDefaultReport();
            }
        }, { once: true });
        iframe.src = result;
        iframeLoaded = true; 
        console.log('setIframeUrl', result);
    });
}

setIframeUrl();