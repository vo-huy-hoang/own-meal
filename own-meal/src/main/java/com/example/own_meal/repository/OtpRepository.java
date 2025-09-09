package com.example.own_meal.repository;

import com.example.own_meal.model.Otp;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OtpRepository extends JpaRepository<Otp, Integer> {
//    Otp findByOtpCode(String code);
    Otp findByEmailAndOtpCode(String email, String otpCode);
}