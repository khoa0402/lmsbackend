package com.lms.dto;

import com.lms.entity.Notification;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotificationDTO {
    private Long id;
    private Long recipientId;
    private Long senderId;
    private String senderName;
    private String title;
    private String message;
    private String url;
    private boolean isRead;
    private LocalDateTime createdAt;
    private String type;

    public Notification toEntity(){
        return new Notification(id, recipientId, senderId, senderName, title, message, url, isRead, createdAt, type);
    }
}
