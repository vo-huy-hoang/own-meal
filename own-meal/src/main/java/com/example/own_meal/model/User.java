package com.example.own_meal.model;

import com.example.own_meal.enums.DietType;
import com.example.own_meal.enums.HeightUnit;
import com.example.own_meal.enums.Theme;
import com.example.own_meal.enums.UserGoal;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String avatar;
    private Boolean gender;
    private Integer age;
    private String name;

    @Column(unique = true)
    private String username;

    @Column(unique = true)
    private String email;

    private String password;

    private Boolean notification = true;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Theme theme = Theme.LIGHT;

    private Double height;

    @Enumerated(EnumType.STRING)
    private HeightUnit heightUnit;

    @Enumerated(EnumType.STRING)
    private UserGoal userGoal;

    private Integer bodyFat;

    private Double activityLevel;

    private Integer bmrIndex;

    private Integer bmiIndex;

    private Integer caloriesIndex;

    @Enumerated(EnumType.STRING)
    private DietType dietType;

    private Integer carbGram;
    private Integer proteinGram;
    private Integer fatGram;

    private Integer carbPercent;

    private Integer proteinPercent;

    private Integer fatPercent;

    private Integer carbIndex;

    private Integer proteinIndex;

    private Integer fatIndex;

    private Integer waterTargetMl = 0;
    private Integer mealNumber = 3;
    private Boolean notificationEnabled;

    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Meal> meals;
    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MealDefine> mealDefines;
    @JsonIgnore
    @OneToMany(mappedBy = "createdBy", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Food> foods;
    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Notification> notifications;
    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<FoodSearchHistory> foodSearchHistories;
    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UserFoodFavorite> userFoodFavorites;
    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<WaterLog> waterLogs;
    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<WeightLog> weightLogs;

    public User(String email, String password) {
        this.email = email;
        this.password = password;
    }
}

