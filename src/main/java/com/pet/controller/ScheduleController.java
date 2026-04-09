package com.pet.controller;

import com.pet.pojo.DoctorSchedule;
import com.pet.pojo.Result;
import com.pet.service.ScheduleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/schedule")
public class ScheduleController {

    @Autowired
    private ScheduleService scheduleService;


    @GetMapping("/list")
    public Result list() {
        log.info("查询所有排班信息");
        return Result.success(scheduleService.list());
    }
    @PostMapping("/add")
    public Result add(@RequestBody DoctorSchedule schedule) {
        log.info("新增/更新排班: {}", schedule);

        // 1. 基本校验
        if (schedule.getDoctorId() == null || schedule.getWorkDate() == null) {
            return Result.error("医生ID或日期不能为空");
        }
        scheduleService.saveOrUpdate(schedule);
        return Result.success();
    }

    // 删除排班接口
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        log.info("管理员删除排班记录, id: {}", id);

        // 调用 Service 执行删除
        boolean success = scheduleService.removeById(id);

        if (success) {
            return Result.success();
        } else {
            return Result.error("删除失败，记录可能不存在");
        }
    }

}
