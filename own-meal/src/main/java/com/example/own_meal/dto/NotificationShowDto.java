package com.example.own_meal.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class NotificationShowDto {
    private Integer id;
    private String title;
    private String description;
    private Boolean isRead;
    private LocalDateTime createAt;
}
