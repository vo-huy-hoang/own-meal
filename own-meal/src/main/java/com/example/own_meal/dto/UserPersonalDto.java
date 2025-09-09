package com.example.own_meal.dto;

import com.example.own_meal.enums.HeightUnit;
import com.example.own_meal.enums.UserGoal;
import com.example.own_meal.enums.WeightUnit;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UserPersonalDto {
    private Boolean gender;
    private Integer age;
    private Double height;
    private HeightUnit heightUnit;
    private UserGoal userGoal;
    private Integer bodyFat;
    private Double activityLevel;
    private Double weight;
    private WeightUnit weightUnit;
}
