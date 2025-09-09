package com.example.own_meal.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class WaterLogShowDto {
    private Integer id;
    private Integer amountMl;
    private Integer waterTargetMl;
}
