package com.example.own_meal.controller;

import com.example.own_meal.dto.MealDTO;
import com.example.own_meal.dto.MealShowAllDto;
import com.example.own_meal.dto.MealShowDto;
import com.example.own_meal.service.IMealService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/meals")
public class MealController {
    @Autowired
    private IMealService mealService;

    @PostMapping("/create-update")
    public ResponseEntity<String> createAndUpdateMeals(@RequestBody List<MealDTO> mealDTOList, Authentication authentication) {
        try {
            String result = mealService.createAndUpdateMeals(mealDTOList, authentication);
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error while creating or updating meals: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/show-all/{mealDate}")
    public ResponseEntity<List<MealShowAllDto>> showAllMeals(Authentication authentication, @PathVariable("mealDate") LocalDate mealDate) {
        try {
            return new ResponseEntity<>(mealService.getALlMealByUserAndDate(authentication, mealDate), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>( HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/macro")
    public ResponseEntity<List<MealShowDto>> showMealMacro(Authentication authentication) {
        try {
            return new ResponseEntity<>(mealService.showMealMacro(authentication.getName()), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/home")
    public ResponseEntity<List<MealShowDto>> showMealHome(Authentication authentication, @RequestParam("mealDate") LocalDate mealDate) {
        try {
            return new ResponseEntity<>(mealService.showMealHome(authentication.getName(), mealDate), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
