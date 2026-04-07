package com.asds.payment;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, String> {
    // 주문 번호로 결제 내역을 찾아 검증할 때 사용합니다.
    Payment findByMerchantUid(String merchantUid);
}