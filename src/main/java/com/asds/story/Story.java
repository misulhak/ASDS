package com.asds.story;

import com.asds.user.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "artworks") // 설계서에 따라 테이블명은 artworks로 매핑
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Story {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(length = 36, updatable = false, nullable = false)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user; // 작가님

    private String title;          // AI가 최종 생성한 제목
    private String topic;          // 핵심 소재 (예: 마법 지팡이)
    private String theme;          // 테마 (예: 숲속, 우주)

    @Column(columnDefinition = "TEXT")
    private String characterDesc;  // 주인공 묘사 (AI 일관성용)

    private String imageUrl;       // 대표 썸네일

    @Builder.Default
    private String status = "writing"; // writing / completed

    @Builder.Default
    private Boolean isPublic = true;

    @Builder.Default
    private Integer likeCount = 0;

    @Builder.Default
    private Integer reportCount = 0;

    private LocalDateTime createdAt;
    private LocalDateTime completedAt;
    private LocalDateTime updatedAt;

    // 한 동화에 속한 여러 페이지들
    @OneToMany(mappedBy = "artwork", cascade = CascadeType.ALL)
    @Builder.Default
    private List<StoryPage> pages = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
}