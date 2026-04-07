package com.asds.inquiry;

import com.asds.user.User;
import com.asds.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InquiryService {

    private final InquiryRepository inquiryRepository;
    private final UserRepository userRepository;

    @Transactional
    public void createInquiry(InquiryRequest request) {
        // 1. request.getUserId()가 Long이라면 String.valueOf()로 감싸줘야 합니다.
        // 만약 InquiryRequest의 userId 필드 자체를 String으로 바꿨다면 그대로 두셔도 됩니다.
        User user = userRepository.findById(String.valueOf(request.getUserId()))
                .orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다."));

        Inquiry inquiry = Inquiry.builder()
                .id(UUID.randomUUID().toString())
                .user(user)
                .email(request.getEmail())
                .category(request.getCategory())
                .title(request.getTitle())
                .content(request.getContent())
                .attachmentUrl(request.getAttachmentUrl())
                .status("pending")
                .build();

        inquiryRepository.save(inquiry);
    }

    // 2. 파라미터 타입을 Long에서 String으로 변경
    public List<Inquiry> getInquiriesByUserId(String userId) {
        return inquiryRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }
}