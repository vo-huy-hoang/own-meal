package com.example.own_meal.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MealDTO {
    private String mealName;  // Tên bữa ăn (Breakfast, Lunch, ...)
    private LocalTime mealTime;  // Thời gian bữa ăn (hh:mm)
    private Integer percentCalories;  // Phần trăm calo cho bữa ăn này
}
