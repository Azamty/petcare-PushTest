package com.pet.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
public class LoginFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        //1.获取请求路径
        String requestURI = request.getRequestURI();

        //2.判断请求路径是否为登录路径,如果路径中包含 /login 则放行
        if (requestURI.contains("/login")) {
            log.info("登录请求，放行...");
            filterChain.doFilter(request, response);
            return;
        }

    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}
