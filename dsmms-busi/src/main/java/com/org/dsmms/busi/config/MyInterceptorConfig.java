package com.org.dsmms.busi.config;

import com.org.dsmms.busi.common.service.IInterLogService;
import com.org.dsmms.busi.interceptor.MyInterceptor;
import com.org.dsmms.busi.interceptor.TranSettleInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @author 不知名小卒
 * @create 2023-09-21 11:06
 * @Describe
 */
@Configuration
public class MyInterceptorConfig implements WebMvcConfigurer {
    @Bean
    public MyInterceptor getMyInterceptor() {
        return new MyInterceptor();
    }

    @Bean
    public TranSettleInterceptor getTranSettleInterceptor() {
        return new TranSettleInterceptor();
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        //添加MyInterceptor到注册机里面，该拦截器拦截外部访问分组器请求
        registry.addInterceptor(getMyInterceptor()).addPathPatterns("/invokeGroup/*")
                .excludePathPatterns("");
        registry.addInterceptor(getTranSettleInterceptor()).addPathPatterns("/transPd/settle/*")
                .excludePathPatterns("");
    }

}
