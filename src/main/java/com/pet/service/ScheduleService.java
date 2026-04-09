package com.pet.service;

import com.pet.pojo.DoctorSchedule;

import java.util.List;

public interface ScheduleService {
    List<DoctorSchedule> list();

    void saveOrUpdate(DoctorSchedule schedule);

    boolean removeById(Long id);

}
