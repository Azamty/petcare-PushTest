package com.pet.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Record {

    private Integer id;

    private Integer petId;
    private String petName;

    private Integer doctorId;
    private String doctorName;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime visitDate;
    private String diagnosis;
    private String treatment;
    private String prescription;
}
