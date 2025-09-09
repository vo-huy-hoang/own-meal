package com.example.own_meal.controller;

import com.example.own_meal.dto.MealFoodShowDto;
import com.example.own_meal.dto.MealShowAllDto;
import com.example.own_meal.dto.MealUserDto;
import com.example.own_meal.model.User;
import com.example.own_meal.service.IHomeService;
import com.example.own_meal.service.IMealFoodService;
import com.example.own_meal.service.IMealService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping ("/home")
public class HomeController {
    @Autowired
    private IMealService mealService;
    @Autowired
    private IMealFoodService mealFoodService;
    @Autowired
    private IHomeService homeService;

    @GetMapping("/total-carb")
    public ResponseEntity<Integer> getTotalCarb(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date, Authentication authentication) {
        int result = mealService.calculateTotalCarbForUserOnDate(date, authentication);
        return ResponseEntity.ok(result);
    }
    @GetMapping("/dashboard")
    public ResponseEntity<MealUserDto> getDashboard(@RequestParam("mealDate") LocalDate mealDate, Authentication authentication) {
        MealUserDto mealUserDto = mealService.getMealsByUserAndDate(mealDate, authentication);
        return new ResponseEntity<>(mealUserDto, HttpStatus.OK);
    }
//    @GetMapping("/show/{mealId}")
//    public ResponseEntity<List<MealFoodShowDto>> showMealFood(@PathVariable("mealId") Integer mealId) {
//        try {
//            return new ResponseEntity<>(mealFoodService.showMealFood(mealId), HttpStatus.OK);
//        } catch (Exception e) {
//            return new ResponseEntity<>( HttpStatus.NOT_FOUND);
//        }
//    }
    @GetMapping("/show-all-meals")
    public ResponseEntity<List<MealShowAllDto>> showAllMeals(Authentication authentication, LocalDate mealDate) {
        try {
            return new ResponseEntity<>(mealService.getALlMealByUserAndDate(authentication, mealDate), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>( HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/get-meals-users")
    public ResponseEntity<Map<String, List<?>>> getLists(Authentication authentication, @RequestParam("date") LocalDate date) {
        Map<String, List<?>> response = homeService.showMealHome(authentication, date);  // Gọi service để lấy dữ liệu
        return ResponseEntity.ok(response);  // Trả về ResponseEntity chứa dữ liệu
    }
}
