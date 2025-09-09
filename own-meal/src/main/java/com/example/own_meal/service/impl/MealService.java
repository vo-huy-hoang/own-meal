package com.example.own_meal.service.impl;

import com.example.own_meal.dto.*;
import com.example.own_meal.model.Meal;
import com.example.own_meal.model.MealDefine;
import com.example.own_meal.model.User;
import com.example.own_meal.repository.MealDefineRepository;
import com.example.own_meal.repository.MealRepository;
import com.example.own_meal.repository.UserRepository;
import com.example.own_meal.service.IMealService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class MealService implements IMealService {
    @Autowired
    private MealRepository mealRepository;
    @Autowired
    private MealDefineRepository mealDefineRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private KafkaProducer kafkaProducer;

    @Override
    public int calculateTotalCarbForUserOnDate(LocalDate date, Authentication authentication) {
        // Lấy tất cả các meal của user trong ngày
        String loggedInEmail = authentication.getName();
        User user = userRepository.findByEmail(loggedInEmail);
        if (user == null) {
            throw new EntityNotFoundException("User not found with email: " + loggedInEmail);
        }
        List<Meal> meals = mealRepository.findByUserAndMealDate(user, date);

        // Tính tổng Carb cho tất cả các meal
        int totalCarb = 0;
        for (Meal meal : meals) {
            int mealCarb = meal.getMealFoods().stream()
                    .mapToInt(mealFood -> mealFood.getFood().getCarb())
                    .sum();
            totalCarb += mealCarb;
        }
        return totalCarb;
    }

    @Override
    public MealUserDto getMealsByUserAndDate(LocalDate mealDate, Authentication authentication) {
        String username = authentication.getName();
        return mealRepository.findMealByUsernameAndDate(username, mealDate);
    }

    @Override
    public List<MealShowAllDto> getALlMealByUserAndDate(Authentication authentication, LocalDate mealDate) {
        User user = userRepository.show(authentication.getName());
        return mealRepository.findALlMealByUserAndDate(user, mealDate);
    }

    @Override
    public List<MealShowDto> showMealMacro(String username) {
        return mealRepository.findMealShowMacro(username);
    }

    @Override
    public List<MealShowDto> showMealHome(String username, LocalDate mealDate) {
        return mealRepository.findMealShowHome(username, mealDate);
    }

    // Hàm kiểm tra các bữa ăn đã qua 15 phút và gửi thông báo
    @Scheduled(fixedRate = 60000)  // Kiểm tra mỗi phút
    public void checkMealsAndSendNotification() {
//        LocalDateTime now = LocalDateTime.now();

        // Lấy tất cả các bữa ăn trong ngày có mealTime đã qua 15 phút
        List<Meal> meals = mealRepository.findAll();
        LocalTime now = LocalTime.now();

        for (Meal meal : meals) {
            if (meal.getMealTime().getMinute() == 15 && meal.getMealTime().getHour() == now.getHour()) {
                String message = "It's time for your meal: " + meal.getMealName();
                NotificationCreateDto notificationCreateDto = new NotificationCreateDto(
                        "Meal Time Alert",
                        message,
                        false,
                        LocalDateTime.now()
                );
                kafkaProducer.sendNotification(notificationCreateDto);
            }
        }
    }
    @Override
    @Transactional
    public String createAndUpdateMeals(List<MealDTO> mealDTOList, Authentication authentication) {
        User user = userRepository.show(authentication.getName());
        if (user == null) {
            throw new EntityNotFoundException("User not found with email: " + authentication.getName());
        }

        LocalDate today = LocalDate.now();
        List<Meal> existing = mealRepository.findByUserAndMealDate(user, today);
        if (!existing.isEmpty()) {
            // xoá hết nếu đã có dữ liệu cũ
            mealRepository.deleteByUserAndMealDate(user, today);
        }
        List<MealDefine> existingDefines = mealDefineRepository.findByUser(user);
        if (!existingDefines.isEmpty()) {
            mealDefineRepository.deleteByUser(user);
        }

        for (MealDTO dto : mealDTOList) {
            Meal meal = new Meal();
            MealDefine mealDefine = new MealDefine();
            applyDtoToMeal(meal, mealDefine, dto, user);
            mealRepository.save(meal);
            mealDefineRepository.save(mealDefine);
        }
        return "Meals created successfully!";
    }

    private void applyDtoToMeal(Meal meal, MealDefine mealDefine, MealDTO dto, User user) {
        meal.setUser(user);
        meal.setMealName(dto.getMealName());
        meal.setPercentCalories(dto.getPercentCalories());
        meal.setMealTime(dto.getMealTime());
        meal.setMealDate(LocalDate.now());

        mealDefine.setUser(user);
        mealDefine.setMealName(dto.getMealName());
        mealDefine.setPercentCalories(dto.getPercentCalories());
        mealDefine.setMealTime(dto.getMealTime());

        int totalCal = user.getCaloriesIndex();
        int pct = meal.getPercentCalories();
        int calories = totalCal * pct / 100;
        meal.setCalories(calories);
        meal.setTargetCalories(totalCal * pct / 100);
        // Dùng chỉ số gram đã lưu trong user để tính:
        meal.setProtein(user.getProteinGram() * pct / 400);
        meal.setFat(user.getFatGram()         * pct / 400);
        meal.setCarb(user.getCarbGram()       * pct / 400);
    }

//    // Gửi thông báo chỉ một lần nếu chưa gửi
//    private void sendNotificationOnce(Meal meal) {
//        // Kiểm tra nếu thông báo đã được gửi trước đó cho bữa ăn này
//        // (Có thể thêm một trường trong cơ sở dữ liệu để kiểm tra đã gửi thông báo hay chưa)
//
//        // Ví dụ gửi thông báo
//        String notificationMessage = "Meal " + meal.getMealName() + " for " + meal.getUser().getUsername() + " is past due by more than 15 minutes.";
//        kafkaProducer.sendNotification(notificationMessage);
//    }
}
