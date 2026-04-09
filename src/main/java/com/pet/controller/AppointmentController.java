package com.pet.controller;

import com.pet.pojo.Appointment;
import com.pet.pojo.AppointmentQueryParam;
import com.pet.pojo.CurrentUserInfo;
import com.pet.pojo.Result;
import com.pet.service.AppointmentService;
import com.pet.util.CurrentHolder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/appointment")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @GetMapping("/next")
    public Result next() {
        log.info("下一个预约");
        Appointment next = appointmentService.next();
        return Result.success(next);
    }


    @PostMapping("/add")
    public Result add(@RequestBody Appointment appointment) {

        log.info("添加预约:{}", appointment);
        appointmentService.add(appointment);
        return Result.success();
    }

    @GetMapping("/list")
    public Result list(AppointmentQueryParam param) {
        CurrentUserInfo currentUser = CurrentHolder.getCurrent();
        if ("admin".equals(currentUser.getUsername())) {
            log.info("分页查询：{}",param);
            param.setUserId(null);
        } else {
            param.setUserId(currentUser.getId());
        }
        return Result.success(appointmentService.page(param));
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        log.info("管理员删除/取消预约记录, id: {}", id);
        appointmentService.deleteById(id);
        return Result.success();
    }

}
