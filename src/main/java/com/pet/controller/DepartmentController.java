package com.pet.controller;

import com.pet.mapper.DepartmentMapper;
import com.pet.pojo.Department;
import com.pet.pojo.Result;
import com.pet.service.DoctorService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/department")
public class DepartmentController {

    @Autowired
    private DepartmentMapper departmentMapper;

    // 获取所有科室名单
    @GetMapping("/list")
    public Result list() {
        return Result.success(departmentMapper.findAll());
    }

    // 快捷添加新科室
    @PostMapping("/add")
    public Result add(@RequestBody Department department) {
        try {
            departmentMapper.insert(department);
            return Result.success();
        } catch (Exception e) {
            return Result.error("科室已存在或添加失败");
        }
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        departmentMapper.deleteById(id);
        return Result.success();
    }

}
