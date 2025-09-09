package com.example.own_meal.service.impl;

import com.example.own_meal.dto.FoodAllDto;
import com.example.own_meal.dto.FoodDetailDto;
import com.example.own_meal.dto.MyFoodDto;
import com.example.own_meal.dto.MyFoodShowAllDto;
import com.example.own_meal.model.Food;
import com.example.own_meal.model.User;
import com.example.own_meal.repository.FoodRepository;
import com.example.own_meal.repository.UserRepository;
import com.example.own_meal.service.IFoodService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodService implements IFoodService {
    @Autowired
    private FoodRepository foodRepository;
    @Autowired
    private UserRepository userRepository;

    @Override
    public List<FoodAllDto> showFoodAllDto() {
        return foodRepository.showFoodAllDto();
    }

    @Override
    public List<MyFoodShowAllDto> showMyFoodAllDto() {
        return foodRepository.showMyFoodAllDto();
    }

    @Override
    public FoodDetailDto findFoodDetailById(Integer foodId) {
        return foodRepository.findFoodDetailById(foodId);
    }
    public void createAndUpdateMyFood(Food food, MyFoodDto myFoodDto) {
        // Kiểm tra trước nếu có vấn đề với việc sao chép các thuộc tính.
        try {
            BeanUtils.copyProperties(myFoodDto, food);
            foodRepository.save(food);  // Lưu food vào repository
        } catch (Exception e) {
            throw new RuntimeException("Error copying properties or saving food", e);
        }
    }
    // Phương thức hỗ trợ để lấy User từ Authentication
    private User getAuthenticatedUser(Authentication authentication) {
        User user = userRepository.show(authentication.getName());
        if (user == null) {
            throw new RuntimeException("User not found");  // Thông báo lỗi nếu người dùng không tồn tại
        }
        return user;
    }

    @Override
    public String addMyFood(MyFoodDto myFoodDto, Authentication authentication) {
        User user = getAuthenticatedUser(authentication);  // Sử dụng phương thức hỗ trợ
        Food food = new Food();
        food.setCreatedBy(user);
        createAndUpdateMyFood(food, myFoodDto);
        return "My food create successfully!";
    }

    @Override
    public String updateMyFood(Integer foodId, MyFoodDto myFoodDto, Authentication authentication) {
        User user = getAuthenticatedUser(authentication);  // Sử dụng phương thức hỗ trợ
        Food food = foodRepository.findById(foodId).orElse(null);
        if (food == null) {
            throw new RuntimeException("Food not found");  // Thông báo lỗi nếu món ăn không tồn tại
        }
        food.setCreatedBy(user);
        createAndUpdateMyFood(food, myFoodDto);
        return "My food update successfully!";
    }

    public void deleteFood (Integer foodId, Authentication authentication) {
        User user = getAuthenticatedUser(authentication);  // Sử dụng phương thức hỗ trợ
        Food food = foodRepository.findById(foodId).orElse(null);
        if (food == null) {
            throw new RuntimeException("Food not found");  // Thông báo lỗi nếu món ăn không tồn tại
        }
        if (!food.getCreatedBy().getId().equals(user.getId())) {
            throw new RuntimeException("You do not have permission to delete this food");  // Thông báo lỗi nếu người dùng không có quyền xóa
        }
        foodRepository.delete(food);
    }

    @Override
    public String deleteMyFood(Integer foodId, Authentication authentication) {
        deleteFood(foodId, authentication);  // Gọi phương thức deleteFood để thực hiện xóa
        return "My food deleted successfully!";
    }
    @Override
    public String deleteRecentFood(Integer foodId, Authentication authentication) {
        deleteFood(foodId, authentication);  // Gọi phương thức deleteFood để thực hiện xóa
        return "Recent food deleted successfully!";
    }
}
