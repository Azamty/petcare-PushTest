package com.pet.service.impl;

import com.pet.mapper.ScheduleMapper;
import com.pet.pojo.DoctorSchedule;
import com.pet.service.ScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScheduleServiceImpl implements ScheduleService {

    @Autowired
    private ScheduleMapper scheduleMapper;

    @Override
    public List<DoctorSchedule> list() {
        return scheduleMapper.list();
    }

    @Override
    public void saveOrUpdate(DoctorSchedule schedule) {
        scheduleMapper.upsert(schedule);
    }

    @Override
    public boolean removeById(Long id) {
        int rows = scheduleMapper.deleteById(id);
        return rows > 0;
    }

}
