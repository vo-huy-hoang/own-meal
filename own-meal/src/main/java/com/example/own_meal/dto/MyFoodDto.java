package com.example.own_meal.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MyFoodDto {
    private String avatar;
    private String name;
    private Integer protein;
    private Integer fat;
    private Integer satFat;
    private Integer unSatFat;
    private Integer transFat;
    private Integer carb;
    private Integer sugar;
    private Integer fiber;
    private Integer salt;
    private Integer potassium;
    private Integer calcium;
    private Integer iron;
    private Integer vitaminA;
    private Integer vitaminC;
    private Integer sodium;
    private Integer calories;
    private Integer size = 100;
}
