package com.example.own_meal.service.impl;

import com.example.own_meal.dto.WaterLogCreateDto;
import com.example.own_meal.dto.WaterLogShowDto;
import com.example.own_meal.model.User;
import com.example.own_meal.model.WaterLog;
import com.example.own_meal.repository.UserRepository;
import com.example.own_meal.repository.WaterLogRepository;
import com.example.own_meal.service.IWaterLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class WaterLogService implements IWaterLogService {
    @Autowired
    private WaterLogRepository waterLogRepository;
    @Autowired
    private UserRepository userRepository;

    @Override
    public String addWaterLog(WaterLogCreateDto waterLogCreateDto, Authentication authentication) {
        User user = userRepository.show(authentication.getName());
        if (user == null) {
            return "User not found";
        }
        WaterLog waterLog = new WaterLog();
        waterLog.setUser(user);
        waterLog.setAmountMl(waterLogCreateDto.getAmountMl());
        waterLog.setLogTime(LocalDate.now());
        waterLogRepository.save(waterLog);
        return "Success create water log";
    }

    @Override
    public int upWaterLog(int amountMl) {
//        WaterLog waterLog = waterLogRepository.findByLogTime(LocalDateTime.now());
        WaterLog waterLog = new WaterLog ();
        waterLog.setAmountMl(waterLog.getAmountMl() + amountMl);
        waterLogRepository.save(waterLog);
        return waterLog.getAmountMl();
    }

    @Override
    public WaterLogShowDto getWaterLogShowDto(Authentication authentication, LocalDate logTime) {
        User user = userRepository.show(authentication.getName());
        if (user == null) {
            return null; // or throw an exception
        }
        return waterLogRepository.findWaterLogShowDto(user, logTime);
    }
}
