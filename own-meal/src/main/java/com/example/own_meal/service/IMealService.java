package com.example.own_meal.service;

import com.example.own_meal.dto.MealDTO;
import com.example.own_meal.dto.MealShowAllDto;
import com.example.own_meal.dto.MealShowDto;
import com.example.own_meal.dto.MealUserDto;
import com.example.own_meal.model.User;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.Authentication;

import java.time.LocalDate;
import java.util.List;

public interface IMealService {
    int calculateTotalCarbForUserOnDate(LocalDate date, Authentication authentication);

    MealUserDto getMealsByUserAndDate(LocalDate mealDate, Authentication authentication);
    List<MealShowAllDto> getALlMealByUserAndDate(Authentication authentication, LocalDate mealDate);
    List<MealShowDto> showMealMacro(String username);
    List<MealShowDto> showMealHome(String username, LocalDate mealDate);

    String createAndUpdateMeals(List<MealDTO> mealDTOList, Authentication authentication);

}
