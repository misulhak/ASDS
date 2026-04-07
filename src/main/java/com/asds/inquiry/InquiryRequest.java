package com.asds.inquiry;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class InquiryRequest {
    private Long userId;
    private String email;
    private String category;
    private String title;
    private String content;
    private String attachmentUrl;
}