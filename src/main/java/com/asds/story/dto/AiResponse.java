package com.asds.story.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record AiResponse(
        String title,
        String pageContent,
        List<String> options,
        String imagePrompt,
        String characterDesc
) {
    // Jackson이 레코드를 잘 이해하도록 생성자에 어노테이션을 붙여줍니다.
    @JsonCreator
    public AiResponse(
            @JsonProperty("title") String title,
            @JsonProperty("pageContent") String pageContent,
            @JsonProperty("options") List<String> options,
            @JsonProperty("imagePrompt") String imagePrompt,
            @JsonProperty("characterDesc") String characterDesc) {
        this.title = title;
        this.pageContent = pageContent;
        this.options = options;
        this.imagePrompt = imagePrompt;
        this.characterDesc = characterDesc;
    }
}