package com.example.own_meal.repository;

import com.example.own_meal.dto.FoodAllDto;
import com.example.own_meal.dto.UserFoodFavoritesShowAllDto;
import com.example.own_meal.model.Food;
import com.example.own_meal.model.User;
import com.example.own_meal.model.UserFoodFavorite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UserFoodFavoriteRepository extends JpaRepository<UserFoodFavorite, Integer> {
    Boolean existsByUserAndFood(User user, Food food);
    @Query(value = "SELECT new com.example.own_meal.dto.UserFoodFavoritesShowAllDto(f.id, f.name, f.size, f.carb, f.protein, f.fat, f.calories) from Food as f")
    List<UserFoodFavoritesShowAllDto> showUserFoodFavorites();
}