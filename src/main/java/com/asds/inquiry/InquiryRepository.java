package com.asds.inquiry;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InquiryRepository extends JpaRepository<Inquiry, String> {
    // 특정 사용자의 문의 내역 최신순 조회
    List<Inquiry> findByUserIdOrderByCreatedAtDesc(String userId);

    // 처리 상태별 조회 (관리자용)
    List<Inquiry> findByStatus(String status);
}