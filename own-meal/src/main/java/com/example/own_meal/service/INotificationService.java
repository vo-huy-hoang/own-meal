package com.example.own_meal.service;

import com.example.own_meal.dto.NotificationShowDto;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface INotificationService {
    List<NotificationShowDto> showNotificationShowDto(String username);

    void deleteNotification(Integer id, Authentication authentication);
}
