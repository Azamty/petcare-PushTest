package com.pet.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Appointment {

    private Integer id;
    private Integer userId;
    private Integer petId;
    private Integer doctorId;

    private String doctorName;

    private String deptName;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate apptDate;
    private String apptTime;
    private Integer status;
    private LocalDateTime createTime;


    private String username;
    private String petName;

}
