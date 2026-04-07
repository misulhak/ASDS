package com.asds.user;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.asds.artwork.ArtworkRepository;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final ArtworkRepository artworkRepository;
    private final FollowRepository followRepository;

    // 1. 유저 정보 조회
    public User getUser(String userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // 2. 팔로우 토글
    @Transactional
    public void toggleFollow(String followerId, String followingId) {
        // existsBy... 메서드가 Repository에 String 타입으로 정의되어 있어야 합니다.
        if (followRepository.existsByFollowerIdAndFollowingId(followerId, followingId)) {
            // TODO: FollowRepository에 deleteByFollowerIdAndFollowingId(String, String) 정의 후 주석 해제하세요.
            // followRepository.deleteByFollowerIdAndFollowingId(followerId, followingId);
        } else {
            // Follow 엔티티 구조에 맞는 생성이 필요합니다. 우선 빌드를 위해 기본 생성자 사용 예시입니다.
            Follow follow = new Follow();
            // follow.setFollowerId(followerId); // 엔티티 구조에 따라 적절히 세팅하세요.
            followRepository.save(follow);
        }
    }

    // 3. 내 정보 수정 (컴파일 에러 방지를 위해 일단 전체 주석 처리)
    /*
    public void updateMe(String userId, Object request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        // UserUpdateRequest 클래스와 User 엔티티 내 update 메서드 구현 후 주석을 해제하세요.
    }
    */
}