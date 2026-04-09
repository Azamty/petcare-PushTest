package com.pet.service;

import com.pet.pojo.Doctor;
import com.pet.pojo.DoctorQueryParam;
import com.pet.pojo.PageResult;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface DoctorService {
    List<Doctor> available(String department, LocalDate date);

    List<String> getAllDepartments();

    PageResult<Doctor> page(DoctorQueryParam param);

    void deleteById(Long id);

    void updateStatus(Long id, Integer status);

    void save(Doctor doctor);

    void update(Doctor doctor);
}
