package com.example.own_meal.repository;

import com.example.own_meal.dto.WeightLogShowAllDto;
import com.example.own_meal.model.WeightLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface WeightLogRepository extends JpaRepository<WeightLog, Integer> {
    @Query("SELECT new com.example.own_meal.dto.WeightLogShowAllDto(w.id, w.weight) FROM WeightLog w join User u on w.user.id = u.id WHERE u.username = :username ORDER BY w.logDate DESC")
    List<WeightLogShowAllDto> showAllWeightLogsByUsername(String username);
}