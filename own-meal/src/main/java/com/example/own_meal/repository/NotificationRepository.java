package com.example.own_meal.repository;

import com.example.own_meal.dto.NotificationShowDto;
import com.example.own_meal.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Integer> {
    @Query("SELECT new com.example.own_meal.dto.NotificationShowDto(n.id, n.title, n.description, n.isRead, n.createAt) FROM Notification n JOIN User u ON n.user.id = u.id WHERE u.username = :username")
    List<NotificationShowDto> findNotificationShowDto(@Param("username") String username);
}