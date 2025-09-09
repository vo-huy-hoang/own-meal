package com.example.own_meal.repository;

import com.example.own_meal.dto.WaterLogShowDto;
import com.example.own_meal.model.User;
import com.example.own_meal.model.WaterLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;

public interface WaterLogRepository extends JpaRepository<WaterLog, Integer> {
    WaterLog findById(int id);
    WaterLog findByLogTime(LocalDateTime logTime);

    @Query (value = "SELECT new com.example.own_meal.dto.WaterLogShowDto(w.id, w.amountMl, u.waterTargetMl) FROM WaterLog w JOIN User u ON w.user.id = u.id WHERE u = :user AND w.amountMl <= u.waterTargetMl AND w.logTime = :logTime")
    WaterLogShowDto findWaterLogShowDto(@Param("user") User user, @Param("logTime") LocalDate logTime);
}