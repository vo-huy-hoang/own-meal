package com.example.own_meal.controller;

import com.example.own_meal.dto.WeightLogCreateDto;
import com.example.own_meal.dto.WeightLogShowAllDto;
import com.example.own_meal.service.IWeightLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/weight-logs")
public class WeightLogController {
    @Autowired
    private IWeightLogService weightLogService;

    @PostMapping("/add")
    public String addWeightLog(WeightLogCreateDto weightLogCreateDto) {
        return weightLogService.addWeightLog(weightLogCreateDto);
    }

    @GetMapping("/show-all")
    public ResponseEntity<List<WeightLogShowAllDto>> showAllWeightLogs(Authentication authentication) {
        List<WeightLogShowAllDto> weightLogs = weightLogService.showAllWeightLogsByUsername(authentication);
        if (weightLogs.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(weightLogs);
    }
}
