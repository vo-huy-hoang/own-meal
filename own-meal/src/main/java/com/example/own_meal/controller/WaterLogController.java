package com.example.own_meal.controller;

import com.example.own_meal.dto.WaterLogCreateDto;
import com.example.own_meal.dto.WaterLogShowDto;
import com.example.own_meal.service.IWaterLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/water-logs")
public class WaterLogController {
    @Autowired
    private IWaterLogService waterLogService;

    @PostMapping("/add")
    public ResponseEntity<String> addWaterLog(@RequestBody WaterLogCreateDto waterLogCreateDto, Authentication authentication) {
        try {
            String result = waterLogService.addWaterLog(waterLogCreateDto, authentication);
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error while creating water log: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/up")
    public ResponseEntity<Integer> upWaterLog(@RequestParam("amountMl") Integer amountMl) {
        try {
            int updatedAmount = waterLogService.upWaterLog(amountMl);
            return new ResponseEntity<>(updatedAmount, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/show")
    public ResponseEntity<WaterLogShowDto> getWaterLogShowDto(Authentication authentication, @RequestParam("logTime") LocalDate logTime) {
        try {
            WaterLogShowDto waterLogShowDto = waterLogService.getWaterLogShowDto(authentication, logTime);
            if (waterLogShowDto != null) {
                return new ResponseEntity<>(waterLogShowDto, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
