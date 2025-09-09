package com.example.own_meal.service;

import com.example.own_meal.dto.MealFoodAddDto;
import com.example.own_meal.dto.MealFoodShowDto;
import org.springframework.security.core.Authentication;

import java.time.LocalDate;
import java.util.List;

public interface IMealFoodService {
    String addMealFood(Integer mealId, Integer foodId, MealFoodAddDto mealFoodAddDto, Authentication authentication);

//    List<MealFoodShowDto> showMealFood(Integer mealId, LocalDate mealDate);
}
