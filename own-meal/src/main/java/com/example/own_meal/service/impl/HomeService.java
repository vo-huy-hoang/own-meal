package com.example.own_meal.service.impl;

import com.example.own_meal.dto.MealFoodShowDto;
import com.example.own_meal.dto.MealShowDto;
import com.example.own_meal.model.Meal;
import com.example.own_meal.model.MealDefine;
import com.example.own_meal.model.User;
import com.example.own_meal.repository.MealDefineRepository;
import com.example.own_meal.repository.MealFoodRepository;
import com.example.own_meal.repository.MealRepository;
import com.example.own_meal.repository.UserRepository;
import com.example.own_meal.service.IHomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class HomeService implements IHomeService {
    @Autowired
    private MealRepository mealRepository;
    @Autowired
    private MealFoodRepository mealFoodRepository;
    @Autowired
    private MealDefineRepository mealDefineRepository;
    @Autowired
    private UserRepository userRepository;

    @Override
    public Map<String, List<?>> showMealHome(Authentication authentication, LocalDate date) {
        Map<String, List<?>> response = new HashMap<>();

        User user = userRepository.show(authentication.getName());

        List<Meal> existing = mealRepository.findByUserAndMealDate(user, date);
        int has = mealFoodRepository.countMealFoodByUserAndDate(authentication.getName(), date);
        if (has > 0) {
            List<MealFoodShowDto> mealFoodShowDtoList = mealFoodRepository.showMealFood(date);
            response.put("mealFoodShowDtoList", mealFoodShowDtoList);
            return response;
        } else {
            if (existing.isEmpty()) {
                List<MealDefine> mealDefineList = mealDefineRepository.findByUser(user);
                response.put("mealDefineList", mealDefineList);
                return response;
            } else {
                List<MealShowDto> mealShowDtoList = mealRepository.findMealShowHome(authentication.getName(), date);
                response.put("mealShowDtoList", mealShowDtoList);
                return response;
            }
        }
    }
}
