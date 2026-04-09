package com.pet.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.pet.mapper.DoctorMapper;
import com.pet.mapper.ScheduleMapper;
import com.pet.pojo.Doctor;
import com.pet.pojo.DoctorQueryParam;
import com.pet.pojo.PageResult;
import com.pet.service.DoctorService;
import com.pet.service.ScheduleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorMapper doctorMapper;

    @Autowired
    private ScheduleMapper scheduleMapper;

    @Override
    public List<Doctor> available(String department, LocalDate date) {

        return doctorMapper.available(department, date);
    }

    @Override
    public List<String> getAllDepartments() {
        return doctorMapper.findAllDepartments();
    }

    @Override
    public PageResult<Doctor> page(DoctorQueryParam param) {
        PageHelper.startPage(param.getPage(), param.getPageSize());

        List<Doctor> list = doctorMapper.list(param);
        Page<Doctor> p = (Page<Doctor>) list;
        return new PageResult<Doctor>(p.getTotal(), p.getResult());
    }

    @Override
    public void deleteById(Long id) {
        doctorMapper.deleteById(id);
        //如果是离职（status=0），清理该未来排班

        log.info("医生离职，正在自动清理未来排班记录。医生ID: {}", id);
        scheduleMapper.deleteFutureSchedules(id);

    }

    @Override
    @Transactional
    public void updateStatus(Long id, Integer status) {
        doctorMapper.updateStatus(id, status);
        //log.info("\n\n\n\n\n\n\n\n修改医生状态, id:{}, status:{}\n\n\n\n\n\n", id, status);


    }

    @Override
    public void save(Doctor doctor) {
        doctorMapper.save(doctor);
    }

    @Override
    public void update(Doctor doctor) {
        doctorMapper.update(doctor);
    }
}
