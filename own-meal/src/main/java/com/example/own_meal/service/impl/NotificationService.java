package com.example.own_meal.service.impl;

import com.example.own_meal.dto.NotificationShowDto;
import com.example.own_meal.model.Notification;
import com.example.own_meal.model.User;
import com.example.own_meal.repository.NotificationRepository;
import com.example.own_meal.repository.UserRepository;
import com.example.own_meal.service.INotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService implements INotificationService {

    @Autowired
    private NotificationRepository notificationRepository;
    @Autowired
    private UserRepository userRepository;

    public void saveNotification(Notification notification) {
        notificationRepository.save(notification);
    }

    @Override
    public List<NotificationShowDto> showNotificationShowDto(String username) {
        return notificationRepository.findNotificationShowDto(username);
    }
    private User loadCurrentUser(Authentication authentication) {
        User user = userRepository.show(authentication.getName());
        if (user == null) {
            throw new RuntimeException("User not found");
        }
        return user;
    }

    @Override
    public void deleteNotification(Integer id, Authentication authentication) {
        User user = loadCurrentUser(authentication);
        Notification notification = notificationRepository.findById(id).orElse(null);
        if (notification == null || !notification.getUser().equals(user)) {
            throw new RuntimeException("Notification not found or does not belong to the user");
        }
        notificationRepository.delete(notification);
    }
    public String changeNotificationStatus(Integer id, Authentication authentication) {
        User user = loadCurrentUser(authentication);
        Notification notification = notificationRepository.findById(id).orElse(null);
        if (notification == null || !notification.getUser().equals(user)) {
            throw new RuntimeException("Notification not found or does not belong to the user");
        }
        notification.setIsRead(true);  // Đánh dấu thông báo là đã đọc
        notificationRepository.save(notification);
        return "Notification status changed successfully";
    }

//    // Hàm để tạo và lưu thông báo
//    public Notification createNotification(NotificationCreateDto notificationCreateDto, Authentication authentication) {
//        User user = userRepository.show(authentication.getName());
//        Notification notification = new Notification();
//        notification.setTitle(notificationCreateDto.getTitle());
//        notification.setDescription(notificationCreateDto.getDescription());
//        notification.setIsRead(false);  // Mặc định thông báo chưa đọc
//        notification.setCreateAt(LocalDateTime.now());
//        notification.setUser(user);  // Liên kết thông báo với người dùng
//
//        return notificationRepository.save(notification); // Lưu vào cơ sở dữ liệu
//    }
//    // Phương thức gửi thông báo và lưu vào cơ sở dữ liệu
//    public void sendNotificationOnce(Meal meal, Authentication authentication) {
//        // Gửi thông báo qua Kafka (có thể là bất kỳ cơ chế nào bạn dùng)
//        String message = "It's time for your meal: " + meal.getMealName() + " at " + meal.getMealTime();
//        kafkaTemplate.send("meal-notifications", message);  // Đưa thông báo vào Kafka
//
//        // Lấy thông tin người dùng từ Meal
//        User user =
//
//
//
//        // Lưu thông báo vào cơ sở dữ liệu
//        notificationRepository.save(notification);
//    }
}
