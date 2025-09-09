package com.example.own_meal.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MealFoodItemDto {
    private Integer mealFoodId;
    private Integer foodId;
    private String name;
    private Integer size;
    private Integer carb;
    private Integer protein;
    private Integer fat;
    private Integer calories;
}
