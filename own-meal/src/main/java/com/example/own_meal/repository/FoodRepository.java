package com.example.own_meal.repository;

import com.example.own_meal.dto.FoodAllDto;
import com.example.own_meal.dto.FoodDetailDto;
import com.example.own_meal.dto.MyFoodShowAllDto;
import com.example.own_meal.dto.UserPersonalShowDto;
import com.example.own_meal.model.Food;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FoodRepository extends JpaRepository<Food, Integer> {
    @Query(value = "SELECT new com.example.own_meal.dto.FoodAllDto(f.id, f.name, f.size, f.carb, f.protein, f.fat, f.calories) from Food as f")
    List<FoodAllDto> showFoodAllDto();
    @Query(value = "SELECT new com.example.own_meal.dto.MyFoodShowAllDto(f.id, f.avatar,f.name, f.size, f.carb, f.protein, f.fat, f.calories) from Food as f")
    List<MyFoodShowAllDto> showMyFoodAllDto();
    @Query("SELECT new com.example.own_meal.dto.FoodDetailDto(f.id, f.avatar, f.name, f.ratingIndex, f.verify, " +
            "f.protein, f.fat, f.satFat, f.unSatFat, f.transFat, f.carb, f.sugar, f.fiber, f.salt, f.potassium, " +
            "f.calcium, f.iron, f.vitaminA, f.vitaminC, f.sodium, f.calories, f.size) " +
            "FROM Food f WHERE f.id = :foodId")
    FoodDetailDto findFoodDetailById(@Param("foodId") Integer foodId);


}