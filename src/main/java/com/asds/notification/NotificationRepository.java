package com.asds.notification;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, String> {

    // String userId -> Long userId로 변경
    List<Notification> findByUserIdOrderByCreatedAtDesc(String userId);

    // 안 읽은 알림 개수 조회 (String -> Long)
    long countByUserIdAndIsReadFalse(String userId);
}