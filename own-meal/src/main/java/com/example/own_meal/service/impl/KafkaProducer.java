package com.example.own_meal.service.impl;

import com.example.own_meal.dto.NotificationCreateDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;

    private static final String TOPIC = "meal-notification";
    @Autowired
    public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendNotification(NotificationCreateDto notificationCreateDto) {
        // Gửi thông báo dưới dạng JSON string đến Kafka topic
        kafkaTemplate.send("notification-topic", notificationCreateDto.toString());
    }
}
