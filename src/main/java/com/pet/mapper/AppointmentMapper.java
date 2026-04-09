package com.pet.mapper;

import com.pet.pojo.Appointment;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface AppointmentMapper {

    List<Appointment> list(Integer userId);


    void add(Appointment appointment);

    Appointment selectNext(Integer userId);

    @Delete("DELETE FROM appointment WHERE id = #{id}")
    void deleteById(Long id);
}
