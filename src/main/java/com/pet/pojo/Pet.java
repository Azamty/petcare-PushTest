package com.pet.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Pet {

    private Integer id;
    private Integer userId;
    private String name;
    private String type;
    private String breed;
    private Integer age;
    private String gender;
    private Double weight;
    private String imgUrl;

}
