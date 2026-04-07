package com.asds.story.dto;

import com.asds.artwork.Artwork;
import com.asds.story.StoryPage;
import com.asds.story.StoryOption; // StoryOption 임포트 잊지 마세요!
import lombok.*;
import java.util.List;
import java.util.stream.Collectors;

@Getter @Builder
@AllArgsConstructor @NoArgsConstructor
public class StoryResponse {
    private String storyId;
    private String title;
    private Integer currentPageNumber;
    private String content;
    private String imageUrl;
    private List<OptionResponse> options;

    @Getter @Builder
    @AllArgsConstructor @NoArgsConstructor
    public static class OptionResponse {
        private String optionId;
        private String optionText;
    }

    // [기존 메서드] - 혹시 다른 곳에서 쓸 수도 있으니 유지합니다.
    public static StoryResponse from(Artwork artwork, StoryPage page) {
        if (page == null) {
            return StoryResponse.builder()
                    .storyId(artwork.getId())
                    .title(artwork.getTitle())
                    .build();
        }
        return from(artwork, page, page.getOptions()); // 아래 새로 만든 메서드를 호출하게 연결
    }

    // [새로 추가할 메서드] - 서비스에서 options를 직접 넘겨줄 때 사용합니다 ★
    public static StoryResponse from(Artwork artwork, StoryPage page, List<StoryOption> options) {
        return StoryResponse.builder()
                .storyId(artwork.getId())
                .title(artwork.getTitle())
                .currentPageNumber(page.getPageNumber())
                .content(page.getContent())
                .imageUrl(page.getImageUrl())
                .options(options == null ? List.of() : options.stream()
                        .map(opt -> OptionResponse.builder()
                                .optionId(opt.getId())
                                .optionText(opt.getOptionText())
                                .build())
                        .collect(Collectors.toList()))
                .build();
    }
}