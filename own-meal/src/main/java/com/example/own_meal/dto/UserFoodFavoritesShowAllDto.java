package com.example.own_meal.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserFoodFavoritesShowAllDto {
    private Integer id;
    private String name;
    private Integer size = 100;
    private Integer carb;
    private Integer protein;
    private Integer fat;
    private Integer calories;
}
