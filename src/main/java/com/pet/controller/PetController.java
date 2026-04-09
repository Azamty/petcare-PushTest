package com.pet.controller;

import com.pet.pojo.Pet;
import com.pet.pojo.Result;
import com.pet.service.PetService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/pet")
public class PetController {

    @Autowired
    private PetService petService;

    @GetMapping("/list")
    public Result list() {
        log.info("查询该用户所有宠物");
        return Result.success(petService.list());
    }

    @PostMapping("/add")
    public Result add(@RequestBody Pet pet) {
        log.info("添加宠物:{}", pet);
        petService.add(pet);
        return Result.success();
    }

    @GetMapping("/detail")
    public Result detail(@RequestParam Integer id) {
        log.info("根据宠物id：{}查询宠物", id);
        return Result.success(petService.detail(id));
    }

    @PostMapping("/update")
    public Result update(@RequestBody Pet pet) {
        log.info("更新宠物:{}", pet);
        petService.update(pet);
        return Result.success();
    }

}
