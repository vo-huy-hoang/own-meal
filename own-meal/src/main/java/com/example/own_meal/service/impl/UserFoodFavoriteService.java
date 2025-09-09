package com.example.own_meal.service.impl;

import com.example.own_meal.dto.UserFoodFavoritesShowAllDto;
import com.example.own_meal.model.Food;
import com.example.own_meal.model.User;
import com.example.own_meal.model.UserFoodFavorite;
import com.example.own_meal.repository.FoodRepository;
import com.example.own_meal.repository.UserFoodFavoriteRepository;
import com.example.own_meal.repository.UserRepository;
import com.example.own_meal.service.IUserFoodFavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserFoodFavoriteService implements IUserFoodFavoriteService {
    @Autowired
    private UserFoodFavoriteRepository userFoodFavoriteRepository;
    @Autowired
    private FoodRepository foodRepository;
    @Autowired
    private UserRepository userRepository;

    @Override
    public List<UserFoodFavoritesShowAllDto> showUserFoodFavorites() {
        return userFoodFavoriteRepository.showUserFoodFavorites();
    }

    @Override
    public String addFoodToFavorites(Integer foodId, Authentication authentication) {
        User user = userRepository.show(authentication.getName());
        if (user == null) {
            return "User not found";
        }
        Food food = foodRepository.findById(foodId).orElse(null);
        if (food == null) {
            return "Food not found";
        }
        if (userFoodFavoriteRepository.existsByUserAndFood(user, food)) {
            return "Bạn đã yêu thích món này rồi.";
        }
        food.setRatingIndex(food.getRatingIndex() + 1);
        UserFoodFavorite userFoodFavorite = new UserFoodFavorite();
        userFoodFavorite.setUser(user);
        userFoodFavorite.setFood(food);
        userFoodFavoriteRepository.save(userFoodFavorite);
        return "Food added to favorites successfully";
    }

    @Override
    public String removeFoodToFavorites(Integer foodId, Authentication authentication) {
        User user = userRepository.show(authentication.getName());
        if (user == null) {
            return "User not found";
        }
        Food food = foodRepository.findById(foodId).orElse(null);
        if (food == null) {
            return "Food not found";
        }
        food.setRatingIndex(food.getRatingIndex() - 1);
        UserFoodFavorite userFoodFavorite = new UserFoodFavorite();
        userFoodFavorite.setUser(user);
        userFoodFavorite.setFood(food);
        userFoodFavoriteRepository.delete(userFoodFavorite);
        return "Food remove to favorites successfully";
    }
}
