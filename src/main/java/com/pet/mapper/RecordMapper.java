package com.pet.mapper;

import com.pet.pojo.Record;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface RecordMapper {

    @Select("select r.*   from medical_record r " +
            "left join pet p on r.pet_id = p.id   " +
            "left join user u on p.user_id = u.id " +
            "where u.id = #{userId}")
    List<Record> list(Integer userId);

}
