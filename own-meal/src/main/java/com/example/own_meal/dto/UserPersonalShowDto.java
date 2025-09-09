package com.example.own_meal.dto;

import com.example.own_meal.enums.HeightUnit;
import com.example.own_meal.enums.UserGoal;
import com.example.own_meal.enums.WeightUnit;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserPersonalShowDto {
    private Integer userId;
    private Boolean gender;
    private Integer age;
    private Double height;
    private HeightUnit heightUnit;
    private Double weight;
    private WeightUnit weightUnit;
    private UserGoal userGoal;
    private Integer bodyFat;
    private Double activityLevel;
    private Integer bmrIndex;
    private Integer bmiIndex;
    private Integer caloriesIndex;
}