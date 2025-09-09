package com.example.own_meal.service.impl;

import com.example.own_meal.dto.*;
import com.example.own_meal.enums.DietType;
import com.example.own_meal.enums.HeightUnit;
import com.example.own_meal.enums.UserGoal;
import com.example.own_meal.model.User;
import com.example.own_meal.model.WeightLog;
import com.example.own_meal.repository.MealRepository;
import com.example.own_meal.repository.UserRepository;
import com.example.own_meal.repository.WeightLogRepository;
import com.example.own_meal.service.IUserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class UserService implements IUserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private WeightLogRepository weightLogRepository;

    @Override
    public User show(String username) {
        return userRepository.show(username);
    }

    public void createAndUpdateUserPersonal(User user, UserPersonalDto userPersonalDto) {
        BeanUtils.copyProperties(userPersonalDto, user);

        WeightLog weightLog = new WeightLog();
        weightLog.setUser(user);
        weightLog.setWeight(userPersonalDto.getWeight());
        weightLog.setWeightUnit(userPersonalDto.getWeightUnit());
        weightLog.setLogDate(LocalDate.now());
        weightLogRepository.save(weightLog);

        Double weight = userPersonalDto.getWeight();
        Double height = userPersonalDto.getHeight();
        HeightUnit heightUnit = userPersonalDto.getHeightUnit(); // Đảm bảo lấy đúng HeightUnit
        // Tính toán BMI và BMR
        Double bmi = calculateBMI(weight, height, heightUnit);
        Double bmr = calculateBMR(userPersonalDto.getGender(), userPersonalDto.getWeight(), userPersonalDto.getHeight(), userPersonalDto.getAge(), userPersonalDto.getBodyFat());
        // Tính TDEE (Lượng calo cần thiết)
        Double activityLevel = userPersonalDto.getActivityLevel(); // Lấy activity level từ DTO
        Integer calories = calculateTDEE(bmr, activityLevel, userPersonalDto.getUserGoal());
        // Cập nhật lại BMI, BMR, Calories cho User
        user.setBmiIndex(bmi.intValue());
        user.setBmrIndex(bmr.intValue());
        user.setCaloriesIndex(calories);
        userRepository.save(user);
    }
    // Phương thức tính BMI
    private Double calculateBMI(Double weight, Double height, HeightUnit heightUnit) {
        if (weight == null || height == null || height == 0) {
            throw new IllegalArgumentException("Weight and height must be provided for BMI calculation.");
        }
        // Chuyển chiều cao sang mét sử dụng enum
        Double heightInM = heightUnit.toMeters(height);
        // Tính BMI
        return weight / (heightInM * heightInM);
    }
    // Phương thức tính BMR
    private Double calculateBMR(Boolean gender, Double weight, Double height, Integer age, Integer bodyFat) {
        if (gender == null || weight == null || height == null || age == null) {
            throw new IllegalArgumentException("All parameters must be provided for BMR calculation.");
        }
        double lbm = weight * (1 - bodyFat) / 100; // Lấy LBM từ Body Fat
        if (gender) {
            // BMR for male
            return 88.362 + (13.397 * lbm) + (4.799 * height) - (5.677 * age);
        } else {
            // BMR for female
            return 447.593 + (9.247 * lbm) + (3.098 * height) - (4.330 * age);
        }
    }
    // Phương thức tính Calories
    private Integer calculateTDEE(Double bmr, Double activityLevel, UserGoal userGoal) {
        if (bmr == null || activityLevel == null) {
            throw new IllegalArgumentException("BMR and Activity Level must be provided for TDEE calculation.");
        }

        // Tính TDEE
        double Calories = bmr * activityLevel;

        // Điều chỉnh theo mục tiêu của người dùng
        if (userGoal == UserGoal.GAIN_WEIGHT) {
            Calories += 500; // Thêm 500 calo nếu mục tiêu là tăng cân
        } else if (userGoal == UserGoal.LOSE_WEIGHT) {
            Calories -= 500; // Trừ 500 calo nếu mục tiêu là giảm cân
        }

        return (int) Calories; // Trả về TDEE dưới dạng số nguyên
    }

    @Override
    public String addUserPersonal(UserPersonalDto userPersonalDto, Authentication authentication) {
        User user = userRepository.show(authentication.getName());
        createAndUpdateUserPersonal(user, userPersonalDto);
        return "User personal information create successfully!";
    }

    @Override
    public String updateUserPersonal(UserPersonalDto userPersonalDto, Authentication authentication) {
        User user = userRepository.show(authentication.getName());
        createAndUpdateUserPersonal(user, userPersonalDto);
        return "User personal information update successfully!";
    }
    public void createAndUpdateUserMacro(User user, UserMacroDto userMacroDto) {
        BeanUtils.copyProperties(userMacroDto, user);
        // Lưu thông tin bữa ăn
        int proteinPercent, fatPercent, carbPercent;
        int totalCalories = user.getCaloriesIndex(); // Tổng calo bữa ăn
        DietType dietType = user.getDietType(); // Lấy DietType của người dùng
        switch (dietType) {
            case BALANCED:
                proteinPercent = 20;
                fatPercent = 30;
                carbPercent = 50;
                break;
            case HIGH_PROTEIN:
                proteinPercent = 30;
                fatPercent = 30;
                carbPercent = 40;
                break;
            case LOW_CARB:
                proteinPercent = 40;
                fatPercent = 35;
                carbPercent = 25;
                break;
            case LOW_FAT:
                proteinPercent = 25;
                fatPercent = 15;
                carbPercent = 60;
                break;
            case HIGH_CARB:
                proteinPercent = 15;
                fatPercent = 20;
                carbPercent = 65;
                break;
            case CUSTOM:
                // Xử lý với chế độ ăn CUSTOM nếu có logic riêng
                // Lấy tỉ lệ do người dùng nhập
                proteinPercent = userMacroDto.getProteinPercent();
                fatPercent     = userMacroDto.getFatPercent();
                carbPercent    = userMacroDto.getCarbPercent();
                // Kiểm tra tổng phải bằng 100
                int sum = proteinPercent + fatPercent + carbPercent;
                if (sum != 100) {
                    throw new IllegalArgumentException(
                            "Tổng phần trăm CUSTOM must be 100, but was: " + sum
                    );
                }
                break;
            default:
                throw new IllegalStateException("Unsupported diet type: " + dietType);
        }
        user.setProteinPercent(proteinPercent);
        user.setFatPercent(fatPercent);
        user.setCarbPercent(carbPercent);

        int carbIndex = (totalCalories * carbPercent) / 100;
        int proteinIndex = (totalCalories * proteinPercent) / 100;
        int fatIndex = (totalCalories * fatPercent) / 100;
        user.setCarbIndex(carbIndex);
        user.setProteinIndex(proteinIndex);
        user.setFatIndex(fatIndex);

        int carbGram = carbIndex / 4; // Mỗi gram protein có 4 calo
        int proteinGram = proteinIndex / 4; // Mỗi gram protein có 4 calo
        int fatGram = fatIndex / 9; // Mỗi gram fat có 9 calo
        user.setCarbGram(carbGram);
        user.setProteinGram(proteinGram);
        user.setFatGram(fatGram);

        userRepository.save(user);
    }

    @Override
    public String addUserMacro(UserMacroDto userMacroDto, Authentication authentication) {
        User user = userRepository.show(authentication.getName());
        createAndUpdateUserMacro(user, userMacroDto);
        return "Diet information saved successfully!";
    }

    @Override
    public String updateUserMacro(UserMacroDto userMacroDto, Authentication authentication) {
        User user = userRepository.show(authentication.getName());
        createAndUpdateUserMacro(user, userMacroDto);
        return "Diet information edit successfully!";
    }

    @Override
    public UserPersonalShowDto showUserPersonal(String username) {
        return userRepository.showUserPersonal(username);
    }
    @Override
    public UserMacroShowDto showUserMacro(String username) {
        return userRepository.getUserMacroShowDetails(username);
    }

    @Override
    public UserSettingDto getUserSettingDetails(Authentication authentication) {
        return userRepository.getUserSettingDetails(authentication.getName());
    }

    @Override
    public UserSettingEditDto edit(UserSettingEditDto userSettingEditDto, Authentication authentication) {
        User user = userRepository.findByUsername(authentication.getName());
        if (user == null) {
            throw new IllegalArgumentException("User not found with username: " + authentication.getName());
        }
        // Cập nhật thông tin người dùng từ DTO
        BeanUtils.copyProperties(userSettingEditDto, user);
        // Lưu thay đổi vào cơ sở dữ liệu
        userRepository.save(user);
        return userSettingEditDto;
    }
}
