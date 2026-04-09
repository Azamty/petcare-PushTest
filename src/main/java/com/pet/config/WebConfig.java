package com.pet.config;

import com.pet.interceptor.TokenInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Autowired
    private TokenInterceptor tokenInterceptor;


    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(tokenInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/",
                        "/admin.html",
                        "/login.html",      // 登录页
                        "/register.html",   // 注册页
                        "/index.html",      // 首页（必须放行，让JS加载后去请求API）
                        "/booking.html",    // 其他页面
                        "/pets.html",
                        "/records.html",
                        "/schedule.html",
                        "/js/**",           // JS文件
                        "/css/**",          // CSS文件
                        "/images/**",       // 图片
                        "/api/user/login",  // 登录接口
                        "/api/user/register", // 注册接口
                        "/favicon.ico",
                        "/error",
                        "/.well-known/**"
                );
    }
}
