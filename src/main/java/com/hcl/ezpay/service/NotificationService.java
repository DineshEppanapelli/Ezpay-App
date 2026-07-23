package com.hcl.ezpay.service;
 
import java.util.List;
 
import com.hcl.ezpay.entity.NotificationEntity;
 
public interface NotificationService {
 
    NotificationEntity saveNotification(String userId, String message);
 
    List<NotificationEntity> getNotificationsByUserId(String userId);
 
    void markAsRead(Long notificationId);
 
}