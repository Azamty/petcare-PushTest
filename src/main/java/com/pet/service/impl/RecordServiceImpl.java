package com.pet.service.impl;

import com.pet.mapper.DoctorMapper;
import com.pet.mapper.PetMapper;
import com.pet.mapper.RecordMapper;
import com.pet.pojo.Record;
import com.pet.service.RecordService;
import com.pet.util.CurrentHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecordServiceImpl implements RecordService {

    @Autowired
    private RecordMapper recordMapper;

    @Autowired
    private PetMapper petMapper;

    @Autowired
    private DoctorMapper doctorMapper;

    @Override
    public List<Record> list() {
        Integer userId = CurrentHolder.getCurrentId();
        List<Record> list = recordMapper.list(userId);
        //填充petName, doctorName
        for (Record record : list) {
            record.setPetName(petMapper.getNameById(record.getPetId()));
            record.setDoctorName(doctorMapper.getNameById(record.getDoctorId()));
        }



        return list;
    }
}
