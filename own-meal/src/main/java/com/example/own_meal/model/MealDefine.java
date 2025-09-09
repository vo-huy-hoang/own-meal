package com.example.own_meal.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "meal-define")
public class MealDefine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    @Column(name = "meal_name", nullable = false, length = 100)
    private String mealName;
    @Column(name = "meal_time", nullable = false, length = 20)
    private LocalTime mealTime;
    @Column(name = "percent_calories", nullable = false)
    private Integer percentCalories;
}
