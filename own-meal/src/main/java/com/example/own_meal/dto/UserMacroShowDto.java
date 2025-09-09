package com.example.own_meal.dto;

import com.example.own_meal.enums.DietType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class UserMacroShowDto {
    private Integer id;
    private Integer caloriesIndex;
    private DietType dietType;
    private Integer carbPercent;
    private Integer proteinPercent;
    private Integer fatPercent;
    private Integer carbIndex;
    private Integer proteinIndex;
    private Integer fatIndex;
    private Integer waterTargetMl;
    private Integer mealNumber;
}