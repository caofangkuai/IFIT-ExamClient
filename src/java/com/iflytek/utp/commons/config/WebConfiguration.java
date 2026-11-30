/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.config;

import com.iflytek.utp.commons.handler.SingleParamResolver;
import com.iflytek.utp.commons.handler.TokenInterceptor;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfiguration
implements WebMvcConfigurer {
    @Autowired
    private TokenInterceptor tokenInterceptor;

    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory();
        requestFactory.setBufferRequestBody(false);
        requestFactory.setConnectTimeout(150000);
        requestFactory.setReadTimeout(150000);
        return new RestTemplate(requestFactory);
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**").allowedHeaders("*").allowedMethods("*").allowedOrigins("*").allowCredentials(true);
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        ArrayList<String> excludePath = new ArrayList<String>();
        excludePath.add("/login/checkLogin");
        excludePath.add("/login/getImageCode");
        excludePath.add("/login/getManagerCenter");
        excludePath.add("/login/getServerAddress");
        excludePath.add("/login/saveServerAddress");
        excludePath.add("/monitor/getDefaultPage");
        excludePath.add("/monitor/exportBatchReportPdf");
        excludePath.add("/monitor/uploadRecoverAnswer");
        excludePath.add("/monitor/cleanHistory");
        excludePath.add("/socket.io/**");
        excludePath.add("/client/**");
        excludePath.add("/examinee/login");
        excludePath.add("/examinee/requestLogin");
        excludePath.add("/examinee/getPaperMD5");
        excludePath.add("/examinee/getPaperMD5");
        excludePath.add("/examinee/uploadAnswer");
        excludePath.add("/examinee/uploadResumeAnswer");
        excludePath.add("/examinee/verifyAnswer");
        excludePath.add("/environmentCheck/checkSystem");
        excludePath.add("/index");
        excludePath.add("/mklogin/checkUpdate");
        excludePath.add("/mklogin/initConfigInfo");
        excludePath.add("/mklogin/setLoginToken");
        excludePath.add("/mklogin/getSerRequestToken");
        excludePath.add("/mkdongle/checkDongle");
        excludePath.add("/mkdongle/checkOnlyDongle");
        excludePath.add("/mkdongle/setActCode");
        excludePath.add("/mklogin/setServeConfigInfo");
        excludePath.add("/mklogin/jumpWebUrl");
        excludePath.add("/mklogin/syncConfigServerTime");
        excludePath.add("/swagger-ui.html");
        excludePath.add("/swagger-resources/**");
        excludePath.add("/error");
        excludePath.add("/webjars/**");
        excludePath.add("/");
        excludePath.add("/index.html");
        excludePath.add("/static/**");
        excludePath.add("/deploy/**");
        excludePath.add("/monitor/getIpAndPort");
        excludePath.add("/environmentCheck/addCheckData");
        excludePath.add("/login/checkUTM57Login");
        excludePath.add("/task/exportAnswerPackage");
        registry.addInterceptor(this.tokenInterceptor).addPathPatterns("/**").excludePathPatterns(excludePath);
        WebMvcConfigurer.super.addInterceptors(registry);
    }

    @Override
    public void addArgumentResolvers(List<HandlerMethodArgumentResolver> argumentResolvers) {
        argumentResolvers.add(new SingleParamResolver());
    }
}

