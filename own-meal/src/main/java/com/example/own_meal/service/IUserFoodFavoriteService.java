package com.example.own_meal.service;

import com.example.own_meal.dto.UserFoodFavoritesShowAllDto;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface IUserFoodFavoriteService {
    List<UserFoodFavoritesShowAllDto> showUserFoodFavorites();

    String addFoodToFavorites(Integer foodId, Authentication authentication);

    String removeFoodToFavorites(Integer foodId, Authentication authentication);
}
