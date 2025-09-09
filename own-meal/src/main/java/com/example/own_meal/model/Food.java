package com.example.own_meal.model;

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
@Table(name = "foods")
public class Food {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String avatar;

    @Column(unique = true)
    private String name;

    private Integer ratingIndex;

    private Boolean verify = false; // default: false

    // dinh dưỡng / 100g
    private Integer protein;
    private Integer fat;
    private Integer satFat;
    private Integer unSatFat;
    private Integer transFat;
    private Integer carb;
    private Integer sugar;
    private Integer fiber;
    private Integer salt;
    private Integer potassium;
    private Integer calcium;
    private Integer iron;
    private Integer vitaminA;
    private Integer vitaminC;
    private Integer sodium;
    private Integer calories;
    private Integer size = 100;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User createdBy; // null = hệ thống
    @JsonIgnore
    @OneToMany(mappedBy = "food", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MealFood> mealFoods;
    @JsonIgnore
    @OneToMany(mappedBy = "food", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<FoodSearchHistory> foodSearchHistories;
    @JsonIgnore
    @OneToMany(mappedBy = "food", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UserFoodFavorite> userFoodFavorites;
}
