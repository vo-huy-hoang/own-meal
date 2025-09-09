package com.example.own_meal.service.impl;

import com.example.own_meal.model.Notification;
import com.example.own_meal.model.User;
import com.example.own_meal.repository.MealRepository;
import com.example.own_meal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {
    @Autowired
    private NotificationService notificationService;

    @KafkaListener(topics = "notification-topic", groupId = "group_id")
    public void listenNotification(String message) {
        // Xử lý thông báo nhận được từ Kafka
        System.out.println("Received Notification: " + message);

        // Lưu vào cơ sở dữ liệu
        Notification notification = new Notification();
        notification.setTitle("Meal Time Alert");
        notification.setDescription(message);
        notificationService.saveNotification(notification);
    }
}
