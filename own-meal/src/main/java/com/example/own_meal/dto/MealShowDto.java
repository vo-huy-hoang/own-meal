package com.example.own_meal.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MealShowDto {
    private Integer id;
    private String mealName;  // Tên bữa ăn (Breakfast, Lunch, ...)
    private LocalTime mealTime;  // Thời gian bữa ăn (hh:mm)
    private Integer percentCalories;  // Phần trăm calo cho bữa ăn này

    public MealShowDto(Integer id, String mealName) {
        this.id = id;
        this.mealName = mealName;
    }
}
