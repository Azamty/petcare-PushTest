package com.pet.mapper;

import com.pet.pojo.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    @Select("select * from user where (username=#{username} or email=#{username}) and password=#{password}")
    User login(User user);

    @Insert("insert into user(username,password,email,phone) values(#{username},#{password},#{email},#{phone})")
    void register(User user);

    @Select("select * from user where username=#{username}")
    User findByUsername(String username);

    @Select("select * from user where phone= #{phone}")
    User findByEmail(String email);

    @Select("select * from user where phone= #{phone}")
    User findByPhone(String phone);
}
