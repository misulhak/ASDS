package com.asds.story;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name = "story_options")
@Getter @Setter  // @Setter가 있으니 에러 103번(setSelected)이 해결됩니다!
@NoArgsConstructor @AllArgsConstructor
@Builder
public class StoryOption {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(length = 36, updatable = false, nullable = false)
    private String id;

    // 1. 필드명을 page에서 storyPage로 변경 (에러 82, 120번 해결)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "page_id", nullable = false)
    private StoryPage storyPage;

    @Column(nullable = false)
    private String optionText;

    // 2. 서비스 코드에서 selectedOption.setSelected(true)를 쓰기 위해 Setter가 필요합니다.
    @Builder.Default
    private Boolean isSelected = false;

    private String nextPageId;

    // 이 메서드를 명시적으로 넣어주면 서비스 코드의 setSelected(true)가 더 확실히 작동합니다.
    public void setSelected(Boolean selected) {
        this.isSelected = selected;
    }
}