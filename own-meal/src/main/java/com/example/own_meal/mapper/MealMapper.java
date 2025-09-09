package com.example.own_meal.mapper;

import com.example.own_meal.dto.MealUserDto;
import com.example.own_meal.model.Meal;
import com.example.own_meal.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MealMapper {

    MealMapper INSTANCE = Mappers.getMapper(MealMapper.class);

    // Ánh xạ từ Meal và User sang MealUserDto
//    @Mapping(source = "meal.calories", target = "totalCaloriesAllMeal")
//    @Mapping(source = "meal.carb", target = "totalCarbAllMeal")
//    @Mapping(source = "meal.protein", target = "totalProteinAllMeal")
//    @Mapping(source = "meal.fat", target = "totalFatAllMeal")
//    @Mapping(source = "user.caloriesIndex", target = "caloriesIndex")
//    @Mapping(source = "user.carbIndex", target = "carbIndex")
//    @Mapping(source = "user.proteinIndex", target = "proteinIndex")
//    @Mapping(source = "user.fatIndex", target = "fatIndex")
//    MealUserDto toMealUserDto(Meal meal, User user);

    // Nếu cần ánh xạ từ danh sách Meal sang MealUserDto (dùng khi bạn có danh sách Meal)
//    List<MealUserDto> toMealUserDtos(List<Meal> meals);
}
