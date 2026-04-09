package com.pet.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorQueryParam {

    private Integer page = 1;
    private Integer pageSize = 10;

    private String name;       // 模糊搜索
    private String department; // 科室筛选

}
