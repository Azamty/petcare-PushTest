package com.pet.service;

import com.pet.pojo.Pet;

import java.util.List;

public interface PetService {
    List<Pet> list();

    void add(Pet pet);

    Pet detail(Integer id);

    void update(Pet pet);
}
