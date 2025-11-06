package com.lms.service;

import com.lms.dto.NotificationDTO;
import com.lms.entity.Notification;
import com.lms.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    @Override
    public NotificationDTO createNotification(NotificationDTO dto) {
        Notification n = new Notification();
        n.setRecipientId(dto.getRecipientId());
        n.setSenderId(dto.getSenderId());
        n.setSenderName(dto.getSenderName());
        n.setTitle(dto.getTitle());
        n.setMessage(dto.getMessage());
        n.setUrl(dto.getUrl());
        n.setRead(dto.isRead());
        n.setCreatedAt(dto.getCreatedAt() == null ? java.time.LocalDateTime.now() : dto.getCreatedAt());
        n.setType(dto.getType());
        return notificationRepository.save(n).toDTO();
    }

    @Override
    public List<NotificationDTO> getNotificationsByRecipient(Long recipientId) {
        return notificationRepository.findAllByRecipientIdOrderByCreatedAtDesc(recipientId)
                .stream().map(n -> n.toDTO()).collect(Collectors.toList());
    }

    @Override
    public void markAsRead(Long notificationId) {
        Notification n = notificationRepository.findById(notificationId).orElse(null);
        if(n != null && !n.isRead()){
            n.setRead(true);
            notificationRepository.save(n);
        }
    }

    @Override
    public void markAllAsReadForRecipient(Long recipientId) {
        notificationRepository.findAllByRecipientIdOrderByCreatedAtDesc(recipientId)
                .stream().filter(n -> !n.isRead()).forEach(n -> {
                    n.setRead(true);
                    notificationRepository.save(n);
                });
    }

    @Override
    public long countUnread(Long recipientId) {
        return notificationRepository.countByRecipientIdAndIsReadFalse(recipientId);
    }

    @Override
    public List<NotificationDTO> getManagerNotifications(Long managerId) {
        return notificationRepository.findByRecipientIdAndType(managerId, "LEAVE_REQUEST_NEW")
                .stream().map(Notification::toDTO).toList();
    }

    @Override
    public List<NotificationDTO> getEmployeeNotifications(Long employeeId) {
        return notificationRepository.findByRecipientIdAndTypeIn(employeeId,
                        List.of("LEAVE_REQUEST_APPROVED", "LEAVE_REQUEST_REJECTED"))
                .stream().map(Notification::toDTO).toList();
    }
}
