package com.example.own_meal.repository;

import com.example.own_meal.dto.MealFoodShowDto;
import com.example.own_meal.model.MealFood;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface MealFoodRepository extends JpaRepository<MealFood, Integer> {
//    @Query(value = "SELECT new com.example.own_meal.dto.MealFoodShowDto(mf.id, m.id, f.id, f.name, f.size, f.carb, f.protein, f.fat, f.calories, m.mealDate) FROM Meal m LEFT JOIN m.mealFoods mf LEFT JOIN mf.food f WHERE m.mealDate = :mealDate")
//    List<MealFoodShowDto> showMealFood(@Param("mealDate") LocalDate mealDate);
//    @Query(value = "SELECT new com.example.own_meal.dto.MealFoodShowDto(m.id, m.mealDate, mf.id, f.id, f.name, f.size, f.carb, f.protein, f.fat, f.calories, m.mealDate) FROM Meal m LEFT JOIN m.mealFoods mf LEFT JOIN mf.food f WHERE m.mealDate = :mealDate")
//    List<MealFoodShowDto> showMealFood(@Param("mealDate") LocalDate mealDate);
    @Query(value = "SELECT new com.example.own_meal.dto.MealFoodShowDto(mf.id, f.id, f.name, f.size, f.carb, f.protein, f.fat, f.calories, m.mealDate) from MealFood mf JOIN mf.meal m JOIN mf.food f WHERE m.mealDate = :date")
    List<MealFoodShowDto> showMealFood(@Param("mealDate") LocalDate date);

    List<MealFood> findAllByMeal_Id(Integer mealId);

    @Query("select count(mf.id) from MealFood mf " +
            "where mf.meal.user.username = :username and mf.meal.mealDate = :date")
    int countMealFoodByUserAndDate(@Param("username") String username, @Param("date") LocalDate date);
}