package com.example.own_meal.controller;

import com.example.own_meal.dto.NotificationCreateDto;
import com.example.own_meal.dto.NotificationShowDto;
import com.example.own_meal.service.INotificationService;
import com.example.own_meal.service.impl.KafkaProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
public class NotificationController {
    @Autowired
    private KafkaProducer kafkaProducer;
    @Autowired
    private INotificationService notificationService;

    @PostMapping("/send")
    public void sendMessage(@RequestBody NotificationCreateDto notificationCreateDto) {
        kafkaProducer.sendNotification(notificationCreateDto);
    }
    @GetMapping("/showAll")
    public ResponseEntity<List<NotificationShowDto>> showAllNotifications(Authentication authentication) {
        List<NotificationShowDto> notificationShowDtoList = notificationService.showNotificationShowDto(authentication.getName());
        return new ResponseEntity<>(notificationShowDtoList, HttpStatus.OK);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteNotification(@PathVariable("id") Integer id, Authentication authentication) {
        try {
            notificationService.deleteNotification(id, authentication);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>("Error while delete notification: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
}
