package com.example.own_meal.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MealFoodShowDto {
    private Integer mealFoodId; // ID của MealFood
    private Integer foodId;
    private String foodName;
    private Integer size;
    private Integer carbFood;
    private Integer proteinFood;
    private Integer fatFood;
    private Integer foodCalories;
    private LocalDate date;
//    private Integer mealId;
//    private LocalDate mealDate;
//    private List<MealFoodItemDto> items;
}
