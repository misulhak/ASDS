package com.asds.search;

import com.asds.story.Story;
import com.asds.story.StoryRepository;
import com.asds.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SearchService {

    private final StoryRepository storyRepository; // 수정: StoryRepository 사용
    private final UserRepository userRepository;

    // 동화 제목으로 검색 (공개된 동화 중 완료된 것만)
    public List<Story> searchStories(String keyword) {
        // StoryRepository에 findByTitleContaining 메서드를 추가해야 합니다!
        return storyRepository.findByTitleContainingAndIsPublicTrueAndStatus(keyword, "completed");
    }
}