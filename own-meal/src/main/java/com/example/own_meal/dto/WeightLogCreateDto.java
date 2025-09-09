package com.example.own_meal.dto;

import com.example.own_meal.enums.WeightUnit;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class WeightLogCreateDto {
    private Double weight;
    private WeightUnit weightUnit;
}
