package com.pet.service;

import com.pet.pojo.Appointment;
import com.pet.pojo.AppointmentQueryParam;
import com.pet.pojo.PageResult;

public interface AppointmentService {
    Appointment next();

    void add(Appointment appointment);

    PageResult<Appointment> page(AppointmentQueryParam param);

    void deleteById(Long id);
}
