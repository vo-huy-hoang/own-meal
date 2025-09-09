package com.example.own_meal.service;

import com.example.own_meal.dto.FoodAllDto;
import com.example.own_meal.dto.FoodDetailDto;
import com.example.own_meal.dto.MyFoodDto;
import com.example.own_meal.dto.MyFoodShowAllDto;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface IFoodService {
    List<FoodAllDto> showFoodAllDto();
    List<MyFoodShowAllDto> showMyFoodAllDto();

    FoodDetailDto findFoodDetailById(Integer foodId);

    String addMyFood(MyFoodDto myFoodDto, Authentication authentication);

    String updateMyFood(Integer foodId, MyFoodDto myFoodDto, Authentication authentication);

    String deleteMyFood(Integer foodId, Authentication authentication);

    String deleteRecentFood(Integer foodId, Authentication authentication);
}
