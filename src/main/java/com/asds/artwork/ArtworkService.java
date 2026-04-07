package com.asds.artwork;

import com.asds.admin.ReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ArtworkService {

    private final ArtworkRepository artworkRepository;
    private final LikeRepository likeRepository;
    private final ReportRepository reportRepository;

    // 좋아요 확인 로직 수정
    public boolean isLikedByUser(String userId, String artworkId) {
        // Long.parseLong 제거!
        return likeRepository.existsByUserIdAndArtworkId(userId, artworkId);
    }

    // 신고 여부 확인 로직 (이미 잘 되어 있네요!)
    public boolean isReportedByUser(String userId, String artworkId) {
        return reportRepository.existsByReporterIdAndArtworkId(userId, artworkId);
    }

    // TODO: 나머지 로직(getArtwork, explore 등) 구현
}