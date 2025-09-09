package com.example.own_meal.repository;

import com.example.own_meal.dto.UserMacroShowDto;
import com.example.own_meal.dto.UserPersonalShowDto;
import com.example.own_meal.dto.UserSettingDto;
import com.example.own_meal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findByUsername(String username);

    User findByEmail(String email);

    @Query(value = "select u.* from users as u where (:username = '' or :username is null or (u.username = :username))", nativeQuery = true)
    User show(@Param("username") String username);

    @Query(value = "SELECT new com.example.own_meal.dto.UserPersonalShowDto(u.id, u.gender, u.age, u.height, u.heightUnit, wl.weight, wl.weightUnit, u.userGoal, u.bodyFat, u.activityLevel, u.bmrIndex, u.bmiIndex, u.caloriesIndex) from User u left join u.weightLogs wl WHERE u.username = :username order by wl.logDate desc limit 1")
    UserPersonalShowDto showUserPersonal(@Param("username") String username);

    @Query("SELECT new com.example.own_meal.dto.UserMacroShowDto(u.id, u.caloriesIndex, u.dietType, u.carbPercent, u.proteinPercent, u.fatPercent, u.carbIndex, u.proteinIndex, u.fatIndex, u.waterTargetMl, u.mealNumber ) FROM User as u WHERE u.username = :username")
    UserMacroShowDto getUserMacroShowDetails(@Param("username") String username);

    @Query("SELECT new com.example.own_meal.dto.UserSettingDto(u.id, u.email, u.username, u.avatar, u.notification) FROM User AS u WHERE u.username = :username")
    UserSettingDto getUserSettingDetails(@Param("username") String username);
}