package com.pet.controller;

import com.pet.pojo.Result;
import com.pet.service.RecordService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/record")
public class RecordController {

    @Autowired
    private RecordService recordService;

    @GetMapping("/list")
    public Result list() {
        log.info("查询所有病例");
        return Result.success(recordService.list());
    }

}
