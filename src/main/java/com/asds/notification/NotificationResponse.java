package com.asds.notification;

import lombok.Builder;
import lombok.Getter;
import java.time.LocalDateTime;

@Getter
@Builder
public class NotificationResponse {
    private String id;
    private String type;
    private String actorName;    // 알림 보낸 사람 이름
    private String storyTitle;   // 관련 동화 제목 (있을 경우)
    private Boolean isRead;
    private LocalDateTime createdAt;
}