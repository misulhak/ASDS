package com.asds.inquiry;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inquiries")
@RequiredArgsConstructor
public class InquiryController {

    private final InquiryService inquiryService;

    // 1. 문의사항 등록
    @PostMapping
    public ResponseEntity<String> createInquiry(@RequestBody InquiryRequest request) {
        inquiryService.createInquiry(request);
        return ResponseEntity.ok("문의가 성공적으로 접수되었습니다.");
    }

    // 2. 내 문의 내역 목록 조회
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Inquiry>> getMyInquiries(@PathVariable String userId) { // Long -> String으로 변경!
        return ResponseEntity.ok(inquiryService.getInquiriesByUserId(userId));
    }
}