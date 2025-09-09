package com.example.own_meal.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MealShowAllDto {
    private Integer mealFoodId; // ID của MealFood
    private Integer mealId;
    private Integer foodId;
    private String foodName;
    private Integer size;
    private Integer carbFood;
    private Integer proteinFood;
    private Integer fatFood;
    private Integer foodCalories;
}
