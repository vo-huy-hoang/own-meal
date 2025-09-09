package com.example.own_meal.service;

import com.example.own_meal.dto.WaterLogCreateDto;
import com.example.own_meal.dto.WaterLogShowDto;
import org.springframework.security.core.Authentication;

import java.time.LocalDate;

public interface IWaterLogService {
    String addWaterLog (WaterLogCreateDto waterLogCreateDto, Authentication authentication);

    int upWaterLog(int amountMl);

    WaterLogShowDto getWaterLogShowDto(Authentication authentication, LocalDate logTime);
}
