package com.example.own_meal.service.impl;

import com.example.own_meal.repository.OtpRepository;
import com.example.own_meal.service.IOtpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OtpService implements IOtpService {
    @Autowired
    private OtpRepository otpRepository;


}
