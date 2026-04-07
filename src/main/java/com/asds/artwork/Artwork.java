package com.asds.artwork;

import com.asds.common.BaseTimeEntity;
import com.asds.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "artworks")
@Getter @Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Artwork extends BaseTimeEntity {

    @Id
    @Column(length = 36)
    @Builder.Default
    private String id = UUID.randomUUID().toString();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(length = 100)
    private String title; // AI가 최종 생성한 제목

    @Column(length = 100)
    private String topic; // 핵심 소재 (예: 마법 지팡이)

    @Column(length = 50)
    private String theme; // 테마 (예: 숲속, 우주)

    @Column(columnDefinition = "TEXT")
    private String characterDesc; // AI 일관성 유지를 위한 주인공 묘사

    @Column(columnDefinition = "TEXT")
    private String imageUrl; // 대표 썸네일 (1페이지 이미지)

    @Builder.Default
    @Column(length = 20)
    private String status = "writing"; // writing / completed

    @Builder.Default
    private boolean isPublic = true;

    @Builder.Default
    private int likeCount = 0;

    @Builder.Default
    private int reportCount = 0;

    private LocalDateTime completedAt;
}