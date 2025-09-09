package com.example.own_meal.repository;

import com.example.own_meal.model.Meal;
import com.example.own_meal.model.MealDefine;
import com.example.own_meal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface MealDefineRepository extends JpaRepository<MealDefine, Integer> {
    List<MealDefine> findByUser(User user);
    void deleteByUser(User user);

    User user(User user);
}