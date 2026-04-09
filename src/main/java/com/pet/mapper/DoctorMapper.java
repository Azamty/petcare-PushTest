package com.pet.mapper;

import com.pet.pojo.Doctor;
import com.pet.pojo.DoctorQueryParam;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface DoctorMapper {
    List<Doctor> available(String department, LocalDate date);

    @Select("select name from doctor where id = #{doctorId}")
    String getNameById(Integer doctorId);

    @Select("SELECT DISTINCT department FROM doctor")
    List<String> findAllDepartments();

    List<Doctor> list(DoctorQueryParam param);

    @Delete(" UPDATE doctor SET status = 0 WHERE id = #{id}")
    void deleteById(Long id);

    @Update("UPDATE doctor SET status = #{status} WHERE id = #{id}")
    void updateStatus(Long id, Integer status);

    void save(Doctor doctor);

    void update(Doctor doctor);
}
