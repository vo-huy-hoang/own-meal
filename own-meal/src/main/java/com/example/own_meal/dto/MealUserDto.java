package com.example.own_meal.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MealUserDto {
    private Integer totalCaloriesAllMeal;
    private Integer caloriesUser;
    private Integer totalCarbsAllMeal;
    private Integer totalProteinAllMeal;
    private Integer totalFatAllMeal;
    private Integer carbsUser;
    private Integer proteinUser;
    private Integer fatUser;
}
