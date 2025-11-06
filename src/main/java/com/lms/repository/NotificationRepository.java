package com.lms.repository;

import com.lms.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findAllByRecipientIdOrderByCreatedAtDesc(Long recipientId);
    long countByRecipientIdAndIsReadFalse(Long recipientId);
    List<Notification> findByRecipientIdAndType(Long recipientId, String type);
    List<Notification> findByRecipientIdAndTypeIn(Long recipientId, List<String> types);

}
