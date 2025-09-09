package com.example.own_meal.dto;

import com.example.own_meal.enums.DietType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserMacroDto {
    private Integer caloriesTarget;  // Tổng số calo cần
    private DietType dietType;  // Loại chế độ ăn (Enum)
    private Integer carbPercent;  // Tỉ lệ carb
    private Integer proteinPercent;  // Tỉ lệ protein
    private Integer fatPercent;  // Tỉ lệ chất béo
    private Integer waterTargetMl;  // Mục tiêu nước (ml)
    private Integer mealNumber;
    private List<MealDTO> meals;  // Danh sách các bữa ăn
}
