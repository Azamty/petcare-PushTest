package com.pet.mapper;

import com.pet.pojo.DoctorSchedule;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ScheduleMapper {


    List<DoctorSchedule> list();

    void upsert(DoctorSchedule schedule);

    @Delete(" DELETE FROM doctor_schedule WHERE id = #{id}")
    int deleteById(Long id);

    @Delete("DELETE FROM doctor_schedule WHERE doctor_id = #{doctorId} AND work_date >= CURDATE()")
    void deleteFutureSchedules(Long id);
}
