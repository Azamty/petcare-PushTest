package com.pet.service.impl;

import com.pet.exception.BusinessException;
import com.pet.mapper.UserMapper;
import com.pet.pojo.LoginInfo;
import com.pet.pojo.User;
import com.pet.service.Userservice;
import com.pet.util.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
public class UserServiceImpl implements Userservice {

    @Autowired
    UserMapper userMapper;

    @Override
    public LoginInfo login(User user) {
        User login =  userMapper.login(user);
        if (login != null ){
            log.info("用户登录成功：{}",login);
            //生成登录令牌
            Map<String, Object> claims = new HashMap<String, Object>();
            claims.put("id",login.getId());
            claims.put("username",login.getUsername());
            String role = "admin".equals(login.getUsername()) ? "admin" : "user";

            String jwt = JwtUtils.generateJwt(claims);
            return new LoginInfo(login.getId(),login.getUsername(),jwt);

        }
        return null;
    }

    @Override
    public void register(User user) throws BusinessException {
        if (user.getPhone().isEmpty()||!isValidPhone(user.getPhone())){
            throw new BusinessException("手机号格式错误");
        }
        if ("admin".equals(user.getUsername())) {
            throw new BusinessException("非法操作：不能注册管理员账号");
        }
        userMapper.register(user);
    }
    private boolean isValidPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        return phone.matches("^1[3-9]\\d{9}$");
    }
}
