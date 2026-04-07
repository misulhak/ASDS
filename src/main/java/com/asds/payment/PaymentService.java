package com.asds.payment;

import com.asds.user.User;
import com.asds.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;
    private final TokenLogRepository tokenLogRepository;

    @Transactional
    public void completePayment(PaymentRequest request) {
        // 1. 유저 ID가 String이므로 String.valueOf 사용 (잘하셨어요!)
        User user = userRepository.findById(String.valueOf(request.getUserId()))
                .orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다."));

        // 2. 결제 정보 저장
        Payment payment = Payment.builder()
                .id(UUID.randomUUID().toString())
                .user(user)
                .impUid(request.getImpUid())
                .merchantUid(request.getMerchantUid())
                .packageName(request.getPackageName())
                .tokenAmount(request.getTokenAmount())
                .amount(request.getAmount())
                .payMethod(request.getPayMethod())
                .paidAt(LocalDateTime.now())
                .build();

        paymentRepository.save(payment);

        // 3. 유저 토큰 업데이트 (User 엔티티의 필드명 tokenBalance에 맞춤)
        // Integer를 int로 다룰 때 null 체크가 필요할 수 있으나, 기본값이 3이므로 바로 사용합니다.
        int oldBalance = user.getTokenBalance();
        user.setTokenBalance(oldBalance + request.getTokenAmount());

        // 4. 토큰 로그 남기기
        TokenLog log = TokenLog.builder()
                .id(UUID.randomUUID().toString())
                .user(user)
                .amount(request.getTokenAmount())
                .balanceAfter(user.getTokenBalance()) // 업데이트된 잔액 반영
                .type("CHARGE")
                .reason("포인트 상품 구매: " + request.getPackageName())
                .referenceId(request.getMerchantUid())
                .createdAt(LocalDateTime.now())
                .build();

        tokenLogRepository.save(log);
    }
}