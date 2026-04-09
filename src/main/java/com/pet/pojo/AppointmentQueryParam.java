package com.pet.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentQueryParam {

    private Integer page = 1;
    private Integer pageSize = 10;
    private Integer userId;
    private String doctorName;
    private String date;

}
