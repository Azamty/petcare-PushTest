package com.pet.controller;

import com.pet.pojo.Appointment;
import com.pet.pojo.Doctor;
import com.pet.pojo.DoctorQueryParam;
import com.pet.pojo.Result;
import com.pet.service.AppointmentService;
import com.pet.service.DoctorService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/doctor")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private AppointmentService appointmentService;

    @GetMapping("/available")
    public Result available(@RequestParam String department,
                            @RequestParam  @DateTimeFormat(pattern = "yyyy-MM-dd")LocalDate date) {

        log.info("查询可预约的医生, 科室: {}, 日期: {}", department, date);
        List<Doctor> doctorList = doctorService.available(department,date);
        return Result.success(doctorList);
    }

    //分页查询医生列表
    @GetMapping("/list")
    public Result list(DoctorQueryParam param) {
        log.info("分页查询：{}", param);
        return Result.success(doctorService.page( param));
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        log.info("管理员删除医生, id: {}", id);
        doctorService.deleteById(id);
        return Result.success();
    }

    @PutMapping("/{id}/status/{status}")
    public Result updateStatus(@PathVariable Long id, @PathVariable Integer status) {
        log.info("修改医生状态, id:{}, status:{}", id, status);
        doctorService.updateStatus(id, status);
        return Result.success();
    }

    @PostMapping("/add")
    public Result add(@RequestBody Doctor doctor) {
        log.info("管理员添加医生: {}", doctor);
        if (doctor.getAvatar() == null || doctor.getAvatar().isEmpty()) {
            doctor.setAvatar("images/default-doctor.png");
        }
        doctorService.save(doctor);
        return Result.success();
    }
    @PutMapping("/update")
    public Result update(@RequestBody Doctor doctor) {
        log.info("修改医生信息: {}", doctor);
        if (doctor.getId() == null) return Result.error("医生ID不能为空");
        doctorService.update(doctor);
        return Result.success();
    }

}
