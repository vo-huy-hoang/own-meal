package com.example.own_meal.controller;

import com.example.own_meal.dto.FoodAllDto;
import com.example.own_meal.dto.FoodDetailDto;
import com.example.own_meal.dto.MyFoodDto;
import com.example.own_meal.dto.MyFoodShowAllDto;
import com.example.own_meal.service.IFoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/foods")
public class FoodController {
    @Autowired
    private IFoodService foodService;

    @GetMapping("/recent/all")
    public ResponseEntity<List<FoodAllDto>> showRecentFoodAllDto() {
        List<FoodAllDto> foodAllDtoList = foodService.showFoodAllDto();
        return new ResponseEntity<>(foodAllDtoList, HttpStatus.OK);
    }
    @GetMapping("/all")
    public ResponseEntity<List<FoodAllDto>> showFoodAllDto() {
        List<FoodAllDto> foodAllDtoList = foodService.showFoodAllDto();
        return new ResponseEntity<>(foodAllDtoList, HttpStatus.OK);
    }
    @GetMapping("/my-food/all")
    public ResponseEntity<List<MyFoodShowAllDto>> showMyFoodAllDto() {
        List<MyFoodShowAllDto> myFoodShowAllDtoList = foodService.showMyFoodAllDto();
        return new ResponseEntity<>(myFoodShowAllDtoList, HttpStatus.OK);
    }
    @GetMapping("/detail/{foodId}")
    public ResponseEntity<FoodDetailDto> showFoodDetailFood(@PathVariable("foodId") Integer foodId) {
        FoodDetailDto foodDetail = foodService.findFoodDetailById(foodId);
        if (foodDetail != null) {
            return new ResponseEntity<>(foodDetail, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @PostMapping("/add/my-food")
    public ResponseEntity<String> addMyFood(@RequestBody MyFoodDto myFoodDto, Authentication authentication) {
        try {
            String result = foodService.addMyFood(myFoodDto, authentication);
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error while create my food: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
    @PutMapping("/update/my-food/{foodId}")
    public ResponseEntity<String> updateMyFood(@PathVariable("foodId") Integer foodId, @RequestBody MyFoodDto myFoodDto, Authentication authentication) {
        try {
            String result = foodService.updateMyFood(foodId, myFoodDto, authentication);
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error while update my food: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
    @DeleteMapping("/delete/my-food/{foodId}")
    public ResponseEntity<String> deleteMyFood(@PathVariable("foodId") Integer foodId, Authentication authentication) {
        try {
            String result = foodService.deleteMyFood(foodId, authentication);
            return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error while delete my food: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
    @DeleteMapping("/delete/recent-food/{foodId}")
    public ResponseEntity<String> deleteRecentFood(@PathVariable("foodId") Integer foodId, Authentication authentication) {
        try {
            String result = foodService.deleteMyFood(foodId, authentication);
            return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error while delete my food: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
}
