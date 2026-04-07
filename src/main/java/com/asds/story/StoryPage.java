package com.asds.story;

import com.asds.artwork.Artwork; // Artwork 임포트 추가!
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "story_pages")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class StoryPage {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(length = 36, updatable = false, nullable = false)
    private String id;

    // 1. 타입을 Story에서 Artwork로 변경 (중요!)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "artwork_id", nullable = false)
    private Artwork artwork;

    @Column(nullable = false)
    private Integer pageNumber;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    @Column(length = 512)
    private String imageUrl;

    @Column(columnDefinition = "TEXT")
    private String imagePrompt;

    // 2. mappedBy 대상을 "storyPage"로 변경 (StoryOption 필드명과 일치시켜야 함)
    @OneToMany(mappedBy = "storyPage", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<StoryOption> options = new ArrayList<>();

    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}