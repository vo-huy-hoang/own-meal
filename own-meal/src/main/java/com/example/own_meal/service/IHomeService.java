package com.example.own_meal.service;

import org.springframework.security.core.Authentication;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface IHomeService {
    Map<String, List<?>> showMealHome(Authentication authentication, LocalDate date);
}
