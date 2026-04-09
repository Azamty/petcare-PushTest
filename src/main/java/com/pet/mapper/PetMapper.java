package com.pet.mapper;

import com.pet.pojo.Pet;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface PetMapper {

    @Select("select * from pet where user_id=#{userId}")
    List<Pet> list(Integer userId);

    @Insert("insert into pet(user_id,name,type,breed,age,gender,weight) values(#{userId},#{name},#{type},#{breed},#{age},#{gender},#{weight})")
    void add(Pet pet);

    @Select("select name from pet where id=#{petId}")
    String getNameById(Integer petId);

    @Select("select * from pet where id=#{id}")
    Pet detail(Integer id);

    void update(Pet pet);
}
