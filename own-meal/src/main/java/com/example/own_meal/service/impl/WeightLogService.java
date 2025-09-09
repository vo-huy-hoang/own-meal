package com.example.own_meal.service.impl;

import com.example.own_meal.dto.WeightLogCreateDto;
import com.example.own_meal.dto.WeightLogShowAllDto;
import com.example.own_meal.model.WeightLog;
import com.example.own_meal.repository.WeightLogRepository;
import com.example.own_meal.service.IWeightLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class WeightLogService implements IWeightLogService {
    @Autowired
    private WeightLogRepository weightLogRepository;

    @Override
    public String addWeightLog(WeightLogCreateDto weightLogCreateDto) {
        WeightLog weightLog = new WeightLog();
        weightLog.setWeight(weightLogCreateDto.getWeight());
        weightLog.setWeightUnit(weightLogCreateDto.getWeightUnit());
        weightLog.setLogDate(LocalDate.now());
        weightLogRepository.save(weightLog);
        return "Weight log added successfully!";
    }

    @Override
    public List<WeightLogShowAllDto> showAllWeightLogsByUsername(Authentication authentication) {
        return weightLogRepository.showAllWeightLogsByUsername(authentication.getName());
    }
}
