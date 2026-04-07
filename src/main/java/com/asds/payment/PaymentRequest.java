package com.asds.payment;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class PaymentRequest {
    private Long userId;        // User ID는 Long!
    private String impUid;      // 아임포트 고유 번호
    private String merchantUid; // 주문 번호
    private String packageName; // 상품명
    private Integer tokenAmount;// 충전될 토큰 수
    private Integer amount;     // 결제 금액
    private String payMethod;   // 결제 수단
}