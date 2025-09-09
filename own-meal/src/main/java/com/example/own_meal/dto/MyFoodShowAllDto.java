package com.example.own_meal.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MyFoodShowAllDto {
    private Integer id;
    private String avatar;
    private String name;
    private Integer size = 100;
    private Integer carb;
    private Integer protein;
    private Integer fat;
    private Integer calories;
}
