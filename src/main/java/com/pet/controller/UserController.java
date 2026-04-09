package com.pet.controller;


import com.pet.exception.BusinessException;
import com.pet.pojo.LoginInfo;
import com.pet.pojo.Result;
import com.pet.pojo.User;
import com.pet.service.Userservice;
import com.pet.util.CurrentHolder;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private Userservice userservice;

    @PostMapping("/login")
    public Result login(@RequestBody User user, HttpServletResponse response) {
        log.info("用户登录:{}", user);
        LoginInfo info = userservice.login(user);
        if (info != null) {
            response.setHeader("token", info.getToken());
            log.info("用户令牌：{}", info.getToken());
            return Result.success(info);
        }
        return Result.error("用户名或密码错误");
    }

    @PostMapping("/register")
    public Result register(@RequestBody User user) throws BusinessException {
        log.info("用户注册:{}", user);
        userservice.register(user);
        return Result.success();
    }

}
