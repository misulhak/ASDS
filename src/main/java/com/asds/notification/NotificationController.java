package com.asds.notification;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    // 1. 내 알림 목록 가져오기 (Long -> String)
    @GetMapping
    public ResponseEntity<List<NotificationResponse>> getNotifications(@RequestParam String userId) {
        List<NotificationResponse> notifications = notificationService.getNotifications(userId);
        return ResponseEntity.ok(notifications);
    }

    // 2. 알림 모두 읽음 처리 (Long -> String)
    @PostMapping("/read-all")
    public ResponseEntity<Void> readAll(@RequestParam String userId) {
        notificationService.readAllNotifications(userId);
        return ResponseEntity.noContent().build();
    }

    // 3. 안 읽은 알림 개수 확인 (Long -> String)
    @GetMapping("/unread-count")
    public ResponseEntity<Long> getUnreadCount(@RequestParam String userId) {
        long count = notificationService.getUnreadCount(userId);
        return ResponseEntity.ok(count);
    }
}