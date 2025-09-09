package com.example.own_meal.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserSettingDto {
    private Integer userId;
    private String email;
    private String username;
    private String avatar;
    private Boolean notification = true;
}
