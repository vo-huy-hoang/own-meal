package com.example.own_meal.repository;

import com.example.own_meal.dto.MealShowAllDto;
import com.example.own_meal.dto.MealShowDto;
import com.example.own_meal.dto.MealUserDto;
import com.example.own_meal.model.Meal;
import com.example.own_meal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MealRepository extends JpaRepository<Meal, Integer> {
    List<Meal> findByUserAndMealDate(User user, LocalDate date);

    @Query("SELECT new com.example.own_meal.dto.MealUserDto(" +
            "CAST(SUM(m.calories) AS int) AS totalCaloriesAllMeal, " +
            "u.caloriesIndex, " +
            "CAST(SUM(m.carb) AS int) AS totalCarbAllMeal, " +
            "CAST(SUM(m.protein) AS int) AS totalProteinAllMeal, " +
            "CAST(SUM(m.fat) AS int) AS totalFatAllMeal, " +
            "u.carbIndex, " +
            "u.proteinIndex, " +
            "u.fatIndex) " +
            "FROM Meal m JOIN User u on m.user.id = u.id WHERE u.username = :username AND m.mealDate = :mealDate")
    MealUserDto findMealByUsernameAndDate(@Param("username") String username, @Param("mealDate") LocalDate mealDate);

    @Query("SELECT new com.example.own_meal.dto.MealShowAllDto(mf.id, m.id, f.id, f.name, f.size, f.carb, f.protein, f.fat, f.calories) FROM MealFood mf join Food f ON mf.food.id = f.id join Meal m ON mf.meal.id = m.id join User u on m.user.id = u.id WHERE m.mealDate = :mealDate AND u = :user")
    List<MealShowAllDto> findALlMealByUserAndDate(User user, LocalDate mealDate);

    @Query("SELECT new com.example.own_meal.dto.MealShowDto(m.id, m.mealName, m.mealTime, m.percentCalories) FROM Meal m JOIN User u ON m.user.id = u.id WHERE u.username = :username")
    List<MealShowDto> findMealShowMacro(@Param("username") String username);
    @Query("SELECT new com.example.own_meal.dto.MealShowDto(m.id, m.mealName) FROM Meal m JOIN User u ON m.user.id = u.id WHERE u.username = :username AND m.mealDate = :mealDate")
    List<MealShowDto> findMealShowHome(@Param("username") String username, @Param("mealDate") LocalDate mealDate);
    void deleteByUserAndMealDate(User user, LocalDate date);
}