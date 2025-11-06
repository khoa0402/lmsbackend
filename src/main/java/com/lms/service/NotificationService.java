package com.lms.service;

import com.lms.dto.NotificationDTO;
import java.util.List;

public interface NotificationService {
    NotificationDTO createNotification(NotificationDTO dto);
    List<NotificationDTO> getNotificationsByRecipient(Long recipientId);
    void markAsRead(Long notificationId);
    void markAllAsReadForRecipient(Long recipientId);
    long countUnread(Long recipientId);
    List<NotificationDTO> getManagerNotifications(Long managerId);
    List<NotificationDTO> getEmployeeNotifications(Long employeeId);
}
