package com.example.own_meal.repository;

import com.example.own_meal.model.FoodSearchHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodSearchHistoryRepository extends JpaRepository<FoodSearchHistory, Integer> {
}