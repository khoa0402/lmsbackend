package com.lms.entity;


import com.lms.dto.NotificationDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long recipientId;
    private Long senderId;
    private String senderName;
    private String title;

    @Column(length = 2000)
    private String message;

    private String url;
    private boolean isRead = false;
    private LocalDateTime createdAt = LocalDateTime.now();
    private String type;

    public NotificationDTO toDTO(){
        return new NotificationDTO(id, recipientId, senderId, senderName, title, message, url, isRead, createdAt, type);
    }
}
