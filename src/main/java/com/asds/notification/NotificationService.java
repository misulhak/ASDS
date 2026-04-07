package com.asds.notification;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class NotificationService {

    private final NotificationRepository notificationRepository;

    // 1. 알림 목록 조회 (Long -> String)
    public List<NotificationResponse> getNotifications(String userId) {
        return notificationRepository.findByUserIdOrderByCreatedAtDesc(userId).stream()
                .map(n -> NotificationResponse.builder()
                        .id(n.getId())
                        .type(n.getType())
                        .actorName(n.getActor().getNickname())
                        .storyTitle(n.getStory() != null ? n.getStory().getTitle() : null)
                        .isRead(n.getIsRead())
                        .createdAt(n.getCreatedAt())
                        .build())
                .collect(Collectors.toList());
    }

    // 2. 안 읽은 알림 개수 (Long -> String)
    public long getUnreadCount(String userId) {
        // 이 메서드도 Repository에 String 파라미터로 정의되어 있어야 합니다!
        return notificationRepository.countByUserIdAndIsReadFalse(userId);
    }

    // 3. 모든 알림 읽음 처리 (Long -> String)
    @Transactional
    public void readAllNotifications(String userId) {
        List<Notification> notifications = notificationRepository.findByUserIdOrderByCreatedAtDesc(userId);
        notifications.forEach(n -> n.setIsRead(true));
    }
}