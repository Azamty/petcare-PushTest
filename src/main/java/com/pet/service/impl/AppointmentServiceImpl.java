package com.pet.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.pet.mapper.AppointmentMapper;
import com.pet.mapper.DoctorMapper;
import com.pet.pojo.Appointment;
import com.pet.pojo.AppointmentQueryParam;
import com.pet.pojo.PageResult;
import com.pet.service.AppointmentService;
import com.pet.util.CurrentHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private AppointmentMapper appointmentMapper;

    @Autowired
    private DoctorMapper doctorMapper;

    @Override
    public Appointment next() {
        Integer userId = CurrentHolder.getCurrentId();
        Appointment appt = appointmentMapper.selectNext(userId);

        return appt;

    }

    @Override
    public void add(Appointment appointment) {
        appointment.setUserId(CurrentHolder.getCurrentId());
        appointment.setCreateTime(LocalDateTime.now());
        appointment.setStatus(0);
        appointmentMapper.add(appointment);

    }

    @Override
    public PageResult<Appointment> page(AppointmentQueryParam param) {
        PageHelper.startPage(param.getPage(), param.getPageSize());

        List<Appointment> list = appointmentMapper.list(param.getUserId());
        Page<Appointment> p = (Page<Appointment>) list;
        return new PageResult<Appointment>(p.getTotal(),p.getResult());
    }

    @Override
    public void deleteById(Long id) {
        appointmentMapper.deleteById(id);
    }
}
