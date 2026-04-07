package com.asds.admin;

import com.asds.payment.TokenLogRepository;
import com.asds.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final ReportRepository reportRepository;
    private final UserRepository userRepository; // 이제 이 친구가 com.asds.user 쪽을 바라보게 됩니다.
    private final TokenLogRepository tokenLogRepository;

    // TODO: getReports, resolveReport, getUsers, suspendUser, grantTokens
}