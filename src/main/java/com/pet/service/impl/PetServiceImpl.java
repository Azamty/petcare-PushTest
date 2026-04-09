package com.pet.service.impl;

import com.pet.mapper.PetMapper;
import com.pet.pojo.Pet;
import com.pet.service.PetService;
import com.pet.util.CurrentHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetServiceImpl implements PetService {

    @Autowired
    private PetMapper petMapper;

    @Override
    public List<Pet> list() {
        Integer userId = CurrentHolder.getCurrentId();
        return petMapper.list(userId);
    }

    @Override
    public void add(Pet pet) {
        Integer userId = CurrentHolder.getCurrentId();
        pet.setUserId(userId);
        petMapper.add(pet);
    }

    @Override
    public Pet detail(Integer id) {
        return petMapper.detail(id);
    }

    @Override
    public void update(Pet pet) {
        petMapper.update(pet);
    }
}
