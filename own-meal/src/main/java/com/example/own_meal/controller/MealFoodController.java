package com.example.own_meal.controller;

import com.example.own_meal.dto.MealFoodAddDto;
import com.example.own_meal.dto.MealFoodShowDto;
import com.example.own_meal.service.IMealFoodService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/meal-foods")
public class MealFoodController {
    @Autowired
    private IMealFoodService mealFoodService;

    @PostMapping("/add")
    public ResponseEntity<String> addMealFood(@RequestParam("mealId") Integer mealId, @RequestParam("foodId") Integer foodId, @RequestBody MealFoodAddDto mealFoodAddDto, Authentication authentication) {
        try {
            String result = mealFoodService.addMealFood(mealId, foodId, mealFoodAddDto, authentication);
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error while editing macro info: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
//    @GetMapping("/show")
//    public ResponseEntity<List<MealFoodShowDto>> showMealFood(@RequestParam("mealId") Integer mealId, @RequestParam("mealDate") LocalDate mealDate) {
//        try {
//            return new ResponseEntity<>(mealFoodService.showMealFood(mealId, mealDate), HttpStatus.OK);
//        } catch (Exception e) {
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
//    }
}
