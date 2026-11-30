/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import com.google.common.base.Predicate;
import com.google.common.collect.Maps;
import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.FileUtils;
import com.iflytek.utp.commons.util.StringUtils;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.io.IOUtils;
import org.apache.http.Consts;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.config.Registry;
import org.apache.http.config.RegistryBuilder;
import org.apache.http.conn.socket.ConnectionSocketFactory;
import org.apache.http.conn.socket.PlainConnectionSocketFactory;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.entity.mime.content.FileBody;
import org.apache.http.entity.mime.content.StringBody;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.ssl.SSLContextBuilder;
import org.apache.http.ssl.SSLContexts;
import org.apache.http.util.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HttpUtil {
    private static final Logger LOGGER = LoggerFactory.getLogger(HttpUtil.class);
    public static final ContentType TEXT_PLAIN = ContentType.create("text/plain", StandardCharsets.UTF_8);
    private static PoolingHttpClientConnectionManager cm = null;

    private static void config(HttpRequestBase httpRequestBase) {
        RequestConfig requestConfig = RequestConfig.custom().setConnectionRequestTimeout(300000).setConnectTimeout(300000).setSocketTimeout(300000).build();
        httpRequestBase.setConfig(requestConfig);
    }

    public static String httpGet(String url) {
        HttpGet httpGet = new HttpGet(url);
        HttpUtil.config(httpGet);
        return HttpUtil.doHttp(httpGet);
    }

    public static void httpGet(String url, String filepath) throws IOException {
        CloseableHttpClient httpClient = HttpClients.custom().setConnectionManager(cm).build();
        HttpGet httpGet = new HttpGet(url);
        HttpUtil.config(httpGet);
        FileOutputStream fileout = null;
        CloseableHttpResponse response = null;
        try {
            response = httpClient.execute(httpGet);
            HttpEntity entity = response.getEntity();
            InputStream is = entity.getContent();
            if (StringUtils.isBlank(filepath)) {
                throw new BusinessError("\u4e0b\u8f7d\u8def\u5f84\u4e3a\u7a7a\uff01");
            }
            File file = new File(filepath);
            file.getParentFile().mkdirs();
            fileout = new FileOutputStream(file);
            IOUtils.copy(is, (OutputStream)fileout);
        }
        catch (Throwable e) {
            try {
                HttpUtil.handlerException(e, url, response);
                throw new RuntimeException(e);
            }
            catch (Throwable throwable) {
                HttpUtil.close(response, fileout);
                throw throwable;
            }
        }
        HttpUtil.close(response, fileout);
    }

    public static boolean httpGetFileIfPresent(String url, String filepath) throws IOException {
        boolean bl;
        CloseableHttpResponse response;
        FileOutputStream fileout;
        block6: {
            if (StringUtils.isBlank(filepath)) {
                throw new BusinessError("\u4e0b\u8f7d\u8def\u5f84\u4e3a\u7a7a\uff01");
            }
            CloseableHttpClient httpClient = HttpClients.custom().setConnectionManager(cm).build();
            HttpGet httpGet = new HttpGet(url);
            HttpUtil.config(httpGet);
            fileout = null;
            response = null;
            response = httpClient.execute(httpGet);
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode >= 200 && statusCode < 300) break block6;
            LOGGER.warn("httpGetFileIfPresent \u8d44\u6e90\u4e0d\u53ef\u7528\uff0c\u54cd\u5e94\u7801={}, filepath={}", (Object)statusCode, (Object)filepath);
            EntityUtils.consume(response.getEntity());
            boolean bl2 = false;
            HttpUtil.close(response, fileout);
            return bl2;
        }
        try {
            HttpEntity entity = response.getEntity();
            InputStream is = entity.getContent();
            File file = new File(filepath);
            file.getParentFile().mkdirs();
            fileout = new FileOutputStream(file);
            IOUtils.copy(is, (OutputStream)fileout);
            bl = true;
        }
        catch (Throwable e) {
            try {
                int queryIndex = url.indexOf(63);
                HttpUtil.handlerException(e, queryIndex < 0 ? url : url.substring(0, queryIndex), response);
                throw new RuntimeException(e);
            }
            catch (Throwable throwable) {
                HttpUtil.close(response, fileout);
                throw throwable;
            }
        }
        HttpUtil.close(response, fileout);
        return bl;
    }

    public static void httpGetFile(String url, Map<String, Object> headers, String filepath) throws IOException {
        CloseableHttpClient httpClient = HttpClients.custom().setConnectionManager(cm).build();
        HttpGet httpGet = new HttpGet(url);
        HttpUtil.config(httpGet);
        for (Map.Entry<String, Object> param : headers.entrySet()) {
            httpGet.addHeader(param.getKey(), String.valueOf(param.getValue()));
        }
        FileOutputStream fileout = null;
        CloseableHttpResponse response = null;
        try {
            response = httpClient.execute(httpGet);
            HttpEntity entity = response.getEntity();
            InputStream is = entity.getContent();
            if (StringUtils.isBlank(filepath)) {
                throw new BusinessError("\u4e0b\u8f7d\u8def\u5f84\u4e3a\u7a7a\uff01");
            }
            File file = new File(filepath);
            file.getParentFile().mkdirs();
            fileout = new FileOutputStream(file);
            IOUtils.copy(is, (OutputStream)fileout);
        }
        catch (Throwable e) {
            try {
                HttpUtil.handlerException(e, url, response);
                throw new RuntimeException(e);
            }
            catch (Throwable throwable) {
                HttpUtil.close(response, fileout);
                throw throwable;
            }
        }
        HttpUtil.close(response, fileout);
    }

    public static String httpGet(String url, Map<String, Object> params) throws Exception {
        List<NameValuePair> pairs = HttpUtil.covertParams2NVPS(params);
        URIBuilder ub = new URIBuilder();
        ub.setPath(url);
        ub.setParameters(pairs);
        HttpGet httpGet = new HttpGet(ub.build());
        HttpUtil.config(httpGet);
        return HttpUtil.doHttp(httpGet);
    }

    public static String httpGet(String url, Map<String, Object> headers, Map<String, Object> params) throws Exception {
        List<NameValuePair> pairs = HttpUtil.covertParams2NVPS(params);
        URIBuilder ub = new URIBuilder();
        ub.setPath(url);
        ub.setParameters(pairs);
        HttpGet httpGet = new HttpGet(ub.build());
        HttpUtil.config(httpGet);
        for (Map.Entry<String, Object> param : headers.entrySet()) {
            httpGet.addHeader(param.getKey(), String.valueOf(param.getValue()));
        }
        return HttpUtil.doHttp(httpGet);
    }

    public static InputStream httpGet(Map<String, Object> params, String url) throws IOException {
        List<NameValuePair> pairs = HttpUtil.covertParams2NVPS(params);
        String format = URLEncodedUtils.format(pairs, "UTF-8");
        String httpUrl = HttpUtil.getUrl(url);
        HttpGet request = new HttpGet(httpUrl + "?" + format);
        CloseableHttpClient httpClient = HttpClients.custom().setConnectionManager(cm).build();
        CloseableHttpResponse response = httpClient.execute(request);
        int statusCode = response.getStatusLine().getStatusCode();
        if (statusCode != 200) {
            throw new FileNotFoundException("\u6587\u4ef6\u4e0d\u5b58\u5728");
        }
        return response.getEntity().getContent();
    }

    public static String httpPost(String url) throws Exception {
        HttpPost httpPost = new HttpPost(url);
        HttpUtil.config(httpPost);
        return HttpUtil.doHttp(httpPost);
    }

    public static String httpPost(String url, Map<String, Object> params) throws Exception {
        List<NameValuePair> pairs = HttpUtil.covertParams2NVPS(params);
        HttpPost httpPost = new HttpPost(url);
        HttpUtil.config(httpPost);
        httpPost.setEntity(new UrlEncodedFormEntity(pairs, StandardCharsets.UTF_8.name()));
        return HttpUtil.doHttp(httpPost);
    }

    public static String httpPost(String url, Map<String, Object> headers, Map<String, Object> params) throws UnsupportedEncodingException {
        List<NameValuePair> pairs = HttpUtil.covertParams2NVPS(params);
        HttpPost httpPost = new HttpPost(url);
        HttpUtil.config(httpPost);
        httpPost.setEntity(new UrlEncodedFormEntity(pairs, StandardCharsets.UTF_8.name()));
        for (Map.Entry<String, Object> param : headers.entrySet()) {
            httpPost.addHeader(param.getKey(), String.valueOf(param.getValue()));
        }
        return HttpUtil.doHttp(httpPost);
    }

    public static String httpPostForm(String url, String pathName) throws FileNotFoundException {
        return HttpUtil.httpPostForm(url, "media", pathName, null);
    }

    public static String httpPostForm(String url, File file) throws FileNotFoundException {
        return HttpUtil.httpPostForm(url, "media", file, null);
    }

    public static String httpPostForm(String url, String name, String pathName, Map<String, Object> map) throws FileNotFoundException {
        File file = new File(pathName);
        if (!file.isFile() || !file.exists()) {
            throw new FileNotFoundException("HttpClient Post/Form\u6a21\u62df\u8868\u5355\u8bf7\u6c42\u7684\u6587\u4ef6\u540d\u4e0d\u5408\u6cd5\u6216\u6587\u4ef6\u4e0d\u5b58\u5728");
        }
        return HttpUtil.httpPostForm(url, name, file, map);
    }

    public static String httpPostForm(String url, String name, File file, Map<String, Object> map) throws FileNotFoundException {
        String fileName = file.getName();
        return HttpUtil.httpPostForm(url, name, file, fileName, map);
    }

    public static String httpPostForm(String url, String name, File file, String fileName, Map<String, Object> map) {
        String httpUrl = HttpUtil.getUrl(url);
        HttpPost httppost = new HttpPost(httpUrl);
        httppost.setHeader("Accept-Encoding", "identity");
        HttpUtil.config(httppost);
        MultipartEntityBuilder builder = MultipartEntityBuilder.create().setCharset(StandardCharsets.UTF_8).setLaxMode();
        if (file.exists() && file.isFile()) {
            builder.addPart("file", new FileBody(file));
        }
        if (MapUtils.isNotEmpty(map)) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry.getValue() == null) continue;
                builder.addPart(entry.getKey(), new StringBody(entry.getValue().toString(), ContentType.create("text/plain", Consts.UTF_8)));
            }
        }
        HttpEntity entity = builder.build();
        httppost.setEntity(entity);
        String content = HttpUtil.doHttp(httppost);
        LOGGER.warn("http respose:{}", (Object)content);
        return content;
    }

    public static String httpPostJson(String url, String param) {
        HttpPost httpPost = new HttpPost(url);
        HttpUtil.config(httpPost);
        httpPost.addHeader("Content-Type", "application/json; charset=UTF-8");
        httpPost.setEntity(new StringEntity(param, StandardCharsets.UTF_8.name()));
        return HttpUtil.doHttp(httpPost);
    }

    public static String httpPostXml(String url, String param) {
        HttpPost httpPost = new HttpPost(url);
        HttpUtil.config(httpPost);
        httpPost.addHeader("Content-Type", "application/xml; charset=UTF-8");
        httpPost.setEntity(new StringEntity(param, StandardCharsets.UTF_8.name()));
        return HttpUtil.doHttp(httpPost);
    }

    public static String httpsPost(String url, String param, String path, String password) throws Exception {
        HttpPost httpPost = new HttpPost(url);
        HttpUtil.config(httpPost);
        httpPost.setEntity(new StringEntity(param, StandardCharsets.UTF_8.name()));
        return HttpUtil.doHttps(httpPost, path, password);
    }

    public static String httpsPostXml(String url, String param, String path, String password) throws Exception {
        HttpPost httpPost = new HttpPost(url);
        HttpUtil.config(httpPost);
        httpPost.addHeader("Content-Type", "application/xml; charset=UTF-8");
        httpPost.setEntity(new StringEntity(param, StandardCharsets.UTF_8.name()));
        return HttpUtil.doHttps(httpPost, path, password);
    }

    public static String getQueryStr(Map<String, Object> params) {
        return URLEncodedUtils.format(HttpUtil.covertParams2NVPS(params), StandardCharsets.UTF_8.name());
    }

    public static String getQueryStr(Object bean) throws Exception {
        Map<String, Object> map = PropertyUtils.describe(bean);
        map = Maps.filterEntries(map, new Predicate<Map.Entry<String, Object>>(){

            @Override
            public boolean apply(Map.Entry<String, Object> input) {
                return !input.getKey().equals("class") && input.getValue() != null;
            }
        });
        return URLEncodedUtils.format(HttpUtil.covertParams2NVPS(map), StandardCharsets.UTF_8.name());
    }

    public static <T> T parseNVPS2Bean(String queryStr, Class<T> clazz) throws Exception {
        List<NameValuePair> list = URLEncodedUtils.parse(queryStr, StandardCharsets.UTF_8);
        HashMap<String, String> rsMap = new HashMap<String, String>();
        for (NameValuePair nvp : list) {
            rsMap.put(nvp.getName(), nvp.getValue());
        }
        T t = clazz.newInstance();
        BeanUtils.populate(t, rsMap);
        return t;
    }

    public static String covertParams2QueryStr(Map<String, Object> params) {
        List<NameValuePair> pairs = HttpUtil.covertParams2NVPS(params);
        return URLEncodedUtils.format(pairs, StandardCharsets.UTF_8.name());
    }

    public static List<NameValuePair> covertParams2NVPS(Map<String, Object> params) {
        ArrayList<NameValuePair> pairs = new ArrayList<NameValuePair>();
        for (Map.Entry<String, Object> param : params.entrySet()) {
            pairs.add(new BasicNameValuePair(param.getKey(), String.valueOf(param.getValue())));
        }
        return pairs;
    }

    private static String doHttp(HttpRequestBase request) {
        CloseableHttpClient httpClient = HttpClients.custom().setConnectionManager(cm).build();
        return HttpUtil.doRequest(httpClient, request);
    }

    private static String doHttps(HttpRequestBase request, String path, String password) throws Exception {
        SSLConnectionSocketFactory csf = HttpUtil.getSSLFactory(path, password);
        CloseableHttpClient httpClient = HttpClients.custom().setSSLSocketFactory(csf).build();
        return HttpUtil.doRequest(httpClient, request);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static SSLConnectionSocketFactory getSSLFactory(String path, String password) throws Exception {
        KeyStore keyStore = KeyStore.getInstance("PKCS12");
        try (FileInputStream input = new FileInputStream(new File(path));){
            keyStore.load(input, password.toCharArray());
        }
        SSLContext sslContext = SSLContexts.custom().loadKeyMaterial(keyStore, password.toCharArray()).build();
        SSLConnectionSocketFactory sslCsf = new SSLConnectionSocketFactory(sslContext, new String[]{"SSLv2Hello", "SSLv3", "TLSv1", "TLSv1.2"}, null, SSLConnectionSocketFactory.getDefaultHostnameVerifier());
        return sslCsf;
    }

    private static SSLConnectionSocketFactory getSSLFactory() throws Exception {
        SSLContextBuilder sslBuilder = new SSLContextBuilder().loadTrustMaterial(null, (chain, authType) -> true);
        SSLContext sslContext = sslBuilder.build();
        SSLConnectionSocketFactory sslCsf = new SSLConnectionSocketFactory(sslContext, new String[]{"SSLv2Hello", "SSLv3", "TLSv1", "TLSv1.2"}, null, (HostnameVerifier)NoopHostnameVerifier.INSTANCE);
        return sslCsf;
    }

    private static Registry<ConnectionSocketFactory> getRegistry() {
        Registry<PlainConnectionSocketFactory> registry = null;
        try {
            registry = RegistryBuilder.create().register("http", new PlainConnectionSocketFactory()).register("https", (PlainConnectionSocketFactory)((Object)HttpUtil.getSSLFactory())).build();
        }
        catch (Exception e) {
            LOGGER.error("\u83b7\u53d6 HTTPClient\u6ce8\u518c\u5668\u5931\u8d25");
        }
        return registry;
    }

    /*
     * Loose catch block
     */
    private static String doRequest(CloseableHttpClient httpClient, HttpRequestBase request) {
        String result = null;
        CloseableHttpResponse response = null;
        String url = request.getURI().toString();
        try {
            response = httpClient.execute(request);
            HttpEntity entity = response.getEntity();
            result = EntityUtils.toString(entity, StandardCharsets.UTF_8.name());
            EntityUtils.consume(entity);
        }
        catch (IOException e) {
            HttpUtil.handlerException(e, url, response);
            HttpUtil.close(response);
        }
        catch (Throwable e2) {
            HttpUtil.handlerException(e2, url, response);
            throw new RuntimeException(e2);
            {
                catch (Throwable throwable) {
                    HttpUtil.close(response);
                    throw throwable;
                }
            }
        }
        HttpUtil.close(response);
        return result;
    }

    public static String sendHttpPost(String httpUrl, Map<String, String> maps, File file) {
        HttpPost httpPost = new HttpPost(httpUrl);
        HttpUtil.config(httpPost);
        MultipartEntityBuilder meBuilder = MultipartEntityBuilder.create();
        for (Map.Entry<String, String> entry : maps.entrySet()) {
            meBuilder.addPart(entry.getKey(), new StringBody(entry.getValue(), ContentType.create("text/plain", Consts.UTF_8)));
        }
        meBuilder.addPart("file", new FileBody(file));
        HttpEntity reqEntity = meBuilder.build();
        httpPost.setEntity(reqEntity);
        return HttpUtil.doHttp(httpPost);
    }

    private static String getUrl(String url) {
        return url.startsWith("http://") ? url : "http://" + url;
    }

    /*
     * Loose catch block
     */
    public static String doPost(String url, Map<String, String> param) {
        CloseableHttpClient httpClient = HttpClients.createDefault();
        CloseableHttpResponse response = null;
        String resultString = "";
        try {
            HttpPost httpPost = new HttpPost(url);
            if (param != null) {
                ArrayList<BasicNameValuePair> paramList = new ArrayList<BasicNameValuePair>();
                for (String key : param.keySet()) {
                    paramList.add(new BasicNameValuePair(key, param.get(key)));
                }
                UrlEncodedFormEntity entity = new UrlEncodedFormEntity((List<? extends NameValuePair>)paramList);
                httpPost.setEntity(entity);
            }
            response = httpClient.execute(httpPost);
            resultString = EntityUtils.toString(response.getEntity(), "utf-8");
        }
        catch (Exception e) {
            HttpUtil.handlerException(e, url, response);
            HttpUtil.close(response);
        }
        catch (Throwable e2) {
            HttpUtil.handlerException(e2, url, response);
            throw new RuntimeException(e2);
            {
                catch (Throwable throwable) {
                    HttpUtil.close(response);
                    throw throwable;
                }
            }
        }
        HttpUtil.close(response);
        return resultString;
    }

    /*
     * Loose catch block
     */
    public static void doPostStream(String url, Map<String, String> param, String fileName) {
        CloseableHttpClient httpClient = HttpClients.createDefault();
        CloseableHttpResponse response = null;
        InputStream inputStream = null;
        try {
            HttpPost httpPost = new HttpPost(url);
            if (param != null) {
                ArrayList<BasicNameValuePair> paramList = new ArrayList<BasicNameValuePair>();
                for (String key : param.keySet()) {
                    paramList.add(new BasicNameValuePair(key, param.get(key)));
                }
                UrlEncodedFormEntity entity = new UrlEncodedFormEntity((List<? extends NameValuePair>)paramList);
                httpPost.setEntity(entity);
            }
            response = httpClient.execute(httpPost);
            inputStream = response.getEntity().getContent();
            FileUtils.copyInputStreamToFile(inputStream, new File(Constants.ResourceContants.RESOURCES_TEMP + File.separator + fileName));
        }
        catch (Exception e) {
            HttpUtil.handlerException(e, url, response);
            HttpUtil.close(response, inputStream);
        }
        catch (Throwable e2) {
            HttpUtil.handlerException(e2, url, response);
            throw new RuntimeException(e2);
            {
                catch (Throwable throwable) {
                    HttpUtil.close(response, inputStream);
                    throw throwable;
                }
            }
        }
        HttpUtil.close(response, inputStream);
    }

    /*
     * Loose catch block
     */
    public static String doPostJson(String url, String json) {
        CloseableHttpClient httpClient = HttpClients.createDefault();
        CloseableHttpResponse response = null;
        String resultString = "";
        try {
            HttpPost httpPost = new HttpPost(url);
            StringEntity entity = new StringEntity(json, ContentType.APPLICATION_JSON);
            httpPost.setEntity(entity);
            response = httpClient.execute(httpPost);
            resultString = EntityUtils.toString(response.getEntity(), "utf-8");
        }
        catch (Exception e) {
            HttpUtil.handlerException(e, url, response);
            HttpUtil.close(response);
        }
        catch (Throwable e2) {
            HttpUtil.handlerException(e2, url, response);
            throw new RuntimeException(e2);
            {
                catch (Throwable throwable) {
                    HttpUtil.close(response);
                    throw throwable;
                }
            }
        }
        HttpUtil.close(response);
        return resultString;
    }

    /*
     * Loose catch block
     */
    public static String doPostJson(String url, String json, Map<String, Object> headers) {
        CloseableHttpClient httpClient = HttpClients.createDefault();
        CloseableHttpResponse response = null;
        String resultString = "";
        try {
            HttpPost httpPost = new HttpPost(url);
            for (Map.Entry<String, Object> param : headers.entrySet()) {
                httpPost.addHeader(param.getKey(), String.valueOf(param.getValue()));
            }
            StringEntity entity = new StringEntity(json, ContentType.APPLICATION_JSON);
            httpPost.setEntity(entity);
            response = httpClient.execute(httpPost);
            resultString = EntityUtils.toString(response.getEntity(), "utf-8");
        }
        catch (Exception e) {
            HttpUtil.handlerException(e, url, response);
            HttpUtil.close(response);
        }
        catch (Throwable e2) {
            HttpUtil.handlerException(e2, url, response);
            throw new RuntimeException(e2);
            {
                catch (Throwable throwable) {
                    HttpUtil.close(response);
                    throw throwable;
                }
            }
        }
        HttpUtil.close(response);
        return resultString;
    }

    /*
     * Loose catch block
     */
    public static void doPostJsonStream(String url, String json, String zipFileName) {
        CloseableHttpClient httpClient = HttpClients.createDefault();
        CloseableHttpResponse response = null;
        InputStream inputStream = null;
        try {
            HttpPost httpPost = new HttpPost(url);
            StringEntity entity = new StringEntity(json, ContentType.APPLICATION_JSON);
            httpPost.setEntity(entity);
            response = httpClient.execute(httpPost);
            inputStream = response.getEntity().getContent();
            FileUtils.copyInputStreamToFile(inputStream, new File(zipFileName));
        }
        catch (Exception e) {
            HttpUtil.handlerException(e, url, response);
            HttpUtil.close(response, inputStream);
        }
        catch (Throwable e2) {
            HttpUtil.handlerException(e2, url, response);
            throw new RuntimeException(e2);
            {
                catch (Throwable throwable) {
                    HttpUtil.close(response, inputStream);
                    throw throwable;
                }
            }
        }
        HttpUtil.close(response, inputStream);
    }

    public static void handlerException(Throwable e, String url, HttpResponse response) {
        HttpUtil.handlerException(e, url, response, null);
    }

    public static void handlerException(Throwable e, String url, HttpResponse response, String paramBody) {
        String responseCode = response == null ? null : String.valueOf(response.getStatusLine());
        String msg = "Http\u8bf7\u6c42\u5f02\u5e38, url:" + url + ", responseCode:" + responseCode + ", error:" + e.getMessage();
        if (paramBody != null) {
            msg = msg + "\nparamBody:" + paramBody;
        }
        LOGGER.error(msg, e);
    }

    public static void close(Closeable ... closeables) {
        if (closeables == null) {
            return;
        }
        int length = closeables.length;
        for (int i = 0; i < length; ++i) {
            try {
                if (closeables[i] == null) continue;
                closeables[i].close();
                continue;
            }
            catch (Throwable e) {
                LOGGER.warn("Closeable close exception. " + e.getMessage(), e);
            }
        }
    }

    static {
        cm = new PoolingHttpClientConnectionManager(HttpUtil.getRegistry());
        cm.setMaxTotal(200);
        cm.setDefaultMaxPerRoute(5);
    }
}

