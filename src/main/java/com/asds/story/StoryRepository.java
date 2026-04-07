package com.asds.story;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StoryRepository extends JpaRepository<Story, String> {

    // 1. 특정 작가님(유저)의 모든 동화 목록 조회
    List<Story> findByUserIdOrderByCreatedAtDesc(String userId);

    // 2. 내 책장용: 상태별(writing/completed) 동화 조회
    List<Story> findByUserIdAndStatusOrderByCreatedAtDesc(String userId, String status);

    // 3. 탐색 피드용: 공개된 완성작만 최신순으로 조회
    List<Story> findByIsPublicTrueAndStatusOrderByCreatedAtDesc(String status);

    // StoryRepository.java 에 추가
    List<Story> findByTitleContainingAndIsPublicTrueAndStatus(String title, String status);
}