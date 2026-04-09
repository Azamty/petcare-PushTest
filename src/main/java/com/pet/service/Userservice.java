package com.pet.service;

import com.pet.exception.BusinessException;
import com.pet.pojo.LoginInfo;
import com.pet.pojo.User;

public interface Userservice {
    LoginInfo login(User user);

    void register(User user) throws BusinessException;
}
