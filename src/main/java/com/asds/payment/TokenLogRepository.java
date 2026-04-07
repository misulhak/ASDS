package com.asds.payment;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TokenLogRepository extends JpaRepository<TokenLog, String> {
    // 특정 유저의 토큰 사용 내역 최신순 조회
    List<TokenLog> findByUserIdOrderByCreatedAtDesc(String userId);
}