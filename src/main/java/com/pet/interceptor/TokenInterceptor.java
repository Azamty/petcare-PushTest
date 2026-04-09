package com.pet.interceptor;

import com.pet.pojo.CurrentUserInfo;
import com.pet.util.CurrentHolder;
import com.pet.util.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Slf4j
@Component
public class TokenInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader("token");
        String requestURI = request.getRequestURI();

        //判断token是否存在,如果不存在，说明用户没有登录，返回错误信息(响应401状态码)
        if (token == null || token.isEmpty()) {

            log.info("请求路径:{} ,令牌为空,响应401", requestURI);

            response.setStatus(401);
            return false;
        }

        //如果token存在，校验令牌，失败返回错误信息(响应401状态码)
        try {
            Claims claims = JwtUtils.parseJWT(token);
            Integer id = Integer.valueOf(claims.get("id").toString());
            String  username = claims.get("username").toString();
            CurrentHolder.setCurrentId(new CurrentUserInfo(id,username));
            log.info("令牌合法,用户:{},id:{}", username,id);
            log.info("token:{}", token);
        }catch (Exception e){
            log.info("令牌非法,响应401");
            response.setStatus(401);
            return false;
        }

        //校验通过，放行
        log.info("令牌合法,放行");
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        CurrentHolder.remove();
    }
}
