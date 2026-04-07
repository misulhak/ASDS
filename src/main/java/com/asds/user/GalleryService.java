package com.asds.user;

import com.asds.story.Story;
import com.asds.story.StoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GalleryService {

    private final StoryRepository storyRepository;

    // 1. 내가 만든 동화 목록 조회 (내 책장)
    public List<Story> getMyStories(String userId) {
        return storyRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    // 2. 다른 사람들에게 공개된 동화 목록 조회 (모두의 책장)
    public List<Story> getPublicStories() {
        return storyRepository.findByIsPublicTrueAndStatusOrderByCreatedAtDesc("completed");
    }
}