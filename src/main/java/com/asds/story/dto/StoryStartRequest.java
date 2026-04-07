package com.asds.story.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@ToString
public class StoryStartRequest {
    private String name;        // 주인공 이름
    private String personality; // 주인공 성격 (용감한, 다정한 등)
}