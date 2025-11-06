package com.lms.api;

import com.lms.dto.NotificationDTO;
import com.lms.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/notifications")
@CrossOrigin
public class NotificationAPI {

    @Autowired
    private NotificationService notificationService;

    @GetMapping("/user/{recipientId}")
    public ResponseEntity<List<NotificationDTO>> getNotifications(@PathVariable Long recipientId){
        return ResponseEntity.ok(notificationService.getNotificationsByRecipient(recipientId));
    }

    @GetMapping("/user/{recipientId}/unread-count")
    public ResponseEntity<Long> getUnreadCount(@PathVariable Long recipientId){
        return ResponseEntity.ok(notificationService.countUnread(recipientId));
    }

    @PutMapping("/read/{notificationId}")
    public ResponseEntity<Void> markAsRead(@PathVariable Long notificationId){
        notificationService.markAsRead(notificationId);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/read-all/{recipientId}")
    public ResponseEntity<Void> markAllAsRead(@PathVariable Long recipientId){
        notificationService.markAllAsReadForRecipient(recipientId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/")
    public ResponseEntity<NotificationDTO> create(@RequestBody NotificationDTO dto){
        return ResponseEntity.ok(notificationService.createNotification(dto));
    }

    @GetMapping("/manager/{managerId}")
    public ResponseEntity<List<NotificationDTO>> getManagerNotifications(@PathVariable Long managerId) {
        return ResponseEntity.ok(notificationService.getManagerNotifications(managerId));
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<NotificationDTO>> getEmployeeNotifications(@PathVariable Long employeeId) {
        return ResponseEntity.ok(notificationService.getEmployeeNotifications(employeeId));
    }

}
