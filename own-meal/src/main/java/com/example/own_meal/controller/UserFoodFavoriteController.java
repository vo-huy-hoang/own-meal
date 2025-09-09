package com.example.own_meal.controller;

import com.example.own_meal.dto.UserFoodFavoritesShowAllDto;
import com.example.own_meal.service.IUserFoodFavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user-food-favorites")
public class UserFoodFavoriteController {
    @Autowired
    private IUserFoodFavoriteService userFoodFavoriteService;

    @GetMapping("/show-all")
    public ResponseEntity<List<UserFoodFavoritesShowAllDto>> showUserFoodFavorites() {
        List<UserFoodFavoritesShowAllDto> userFoodFavoritesShowAllDtoList = userFoodFavoriteService.showUserFoodFavorites();
        return new ResponseEntity<>(userFoodFavoritesShowAllDtoList, HttpStatus.OK);
    }

    @PostMapping("/add/{foodId}")
    public ResponseEntity<String> addFoodToFavorites(@PathVariable("foodId") Integer foodId, Authentication authentication) {
        try {
            String result = userFoodFavoriteService.addFoodToFavorites(foodId, authentication);
            return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error while add food to favorites: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
    @DeleteMapping("/remove/{foodId}")
    public ResponseEntity<String> removeFoodToFavorites(@PathVariable("foodId") Integer foodId, Authentication authentication) {
        try {
            String result = userFoodFavoriteService.removeFoodToFavorites(foodId, authentication);
            return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error while remove food to favorites: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
}
