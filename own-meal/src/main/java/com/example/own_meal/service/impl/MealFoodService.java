package com.example.own_meal.service.impl;

import com.example.own_meal.dto.MealFoodAddDto;
import com.example.own_meal.dto.MealFoodShowDto;
import com.example.own_meal.model.Food;
import com.example.own_meal.model.Meal;
import com.example.own_meal.model.MealFood;
import com.example.own_meal.model.User;
import com.example.own_meal.repository.FoodRepository;
import com.example.own_meal.repository.MealFoodRepository;
import com.example.own_meal.repository.MealRepository;
import com.example.own_meal.repository.UserRepository;
import com.example.own_meal.service.IMealFoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
public class MealFoodService implements IMealFoodService {
    @Autowired
    private MealFoodRepository mealFoodRepository;
    @Autowired
    private MealRepository mealRepository;
    @Autowired
    private FoodRepository foodRepository;
    @Autowired
    private UserRepository userRepository;

    @Override
    public String addMealFood(Integer mealId, Integer foodId, MealFoodAddDto mealFoodAddDto, Authentication authentication) {
        User user = userRepository.show(authentication.getName());
        Meal meal = mealRepository.findById(mealId).orElse(null);
        if (meal == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Package not found with id " + mealId);
        }
        Food food = foodRepository.findById(foodId).orElse(null);
        if (food == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Package not found with id " + foodId);
        }
        food.setCreatedBy(user);
        food.setSize(mealFoodAddDto.getSize());
        int calories = food.getCarb() + food.getProtein() + food.getFat();
        food.setCalories(calories);
        foodRepository.save(food);
        MealFood mealFood = new MealFood();
        mealFood.setMeal(meal);
        mealFood.setFood(food);
        mealFoodRepository.save(mealFood);

        // 4. Tính tổng C, P, F và calories cho cả Meal
        List<MealFood> all = mealFoodRepository.findAllByMeal_Id(mealId);
        int totalCarb    = all.stream().mapToInt(mf -> mf.getFood().getCarb()).sum();
        int totalProtein= all.stream().mapToInt(mf -> mf.getFood().getProtein()).sum();
        int totalFat     = all.stream().mapToInt(mf -> mf.getFood().getFat()).sum();
        int totalCalories     = totalCarb + totalProtein + totalFat;

        // 5. Cập nhật lại Meal
        meal.setCarb(totalCarb);
        meal.setProtein(totalProtein);
        meal.setFat(totalFat);
        meal.setCalories(totalCalories);
        int targetCalories = user.getCaloriesIndex() * meal.getPercentCalories() / 100;
        meal.setTargetCalories(targetCalories);
        mealRepository.save(meal);
        return "Meal food added successfully!";
    }

//    @Override
//    public List<MealFoodShowDto> showMealFood(Integer mealId, LocalDate mealDate) {
////        LocalDate today = LocalDate.now();  // Lấy ngày hiện tại
//        List<MealFoodShowDto> mealFoodShowDtoList = mealFoodRepository.showMealFood(mealId, mealDate);
//        if (mealFoodShowDtoList.isEmpty()) {
//            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No food found for this meal");
//        }
//        return mealFoodShowDtoList;
//    }
}
