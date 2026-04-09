package com.pet.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Doctor {

    private Integer id;
    private String name;
    private String department;
    private String title;
    private String avatar;
    private String introduction;
    private String status;

    private DoctorSchedule doctorSchedule;

}
