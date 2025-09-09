package com.example.own_meal.service;

import com.example.own_meal.dto.WeightLogCreateDto;
import com.example.own_meal.dto.WeightLogShowAllDto;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface IWeightLogService {
    String addWeightLog(WeightLogCreateDto weightLogCreateDto);
    List<WeightLogShowAllDto> showAllWeightLogsByUsername(Authentication authentication);
}
