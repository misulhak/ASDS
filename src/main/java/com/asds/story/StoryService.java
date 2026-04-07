package com.asds.story;

import com.asds.artwork.Artwork;
import com.asds.artwork.ArtworkRepository;
import com.asds.common.exception.CustomException;
import com.asds.story.dto.StoryResponse; // AI 응답 DTO 경로 확인 필요
import com.asds.story.dto.StoryStartRequest;
import com.asds.user.User;
import com.asds.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StoryService {

    private final ArtworkRepository artworkRepository;
    private final StoryPageRepository storyPageRepository;
    private final StoryOptionRepository storyOptionRepository;
    private final UserRepository userRepository;
    private final StoryAiService storyAiService;

    /**
     * 1. 현재 진행 중인 동화 상세 조회
     */
    public StoryResponse getActiveStory(String id) {
        Artwork artwork = artworkRepository.findById(id)
                .orElseThrow(() -> new CustomException(HttpStatus.NOT_FOUND, "STORY_NOT_FOUND", "동화를 찾을 수 없습니다"));

        // 페이지 번호 순으로 정렬하여 마지막 페이지 가져오기
        List<StoryPage> pages = storyPageRepository.findByArtworkOrderByPageNumberAsc(artwork);
        StoryPage lastPage = pages.isEmpty() ? null : pages.get(pages.size() - 1);

        return StoryResponse.from(artwork, lastPage);
    }

    /**
     * 2. 동화 세션 시작 (이미지 생성 추가)
     */
    @Transactional
    public StoryResponse startStory(StoryStartRequest request) {
        String tempUserId = "test-user-id";
        User user = userRepository.findById(tempUserId)
                .orElseThrow(() -> new CustomException(HttpStatus.NOT_FOUND, "USER_NOT_FOUND", "유저를 찾을 수 없습니다"));

        if (user.getTokenBalance() <= 0) {
            throw new CustomException(HttpStatus.BAD_REQUEST, "LACK_OF_TOKEN", "사용 가능한 마법 토큰이 부족해요!");
        }
        user.setTokenBalance(user.getTokenBalance() - 1);

        // 텍스트 생성
        var aiResponse = storyAiService.generateFirstPage(request.getName(), request.getPersonality());

        // [추가] 이미지 생성 ★
        // AI가 준 imagePrompt를 사용하여 DALL-E 3로 삽화를 그립니다.
        String imageUrl = storyAiService.generateIllustration(aiResponse.imagePrompt());

        // 1) Artwork 생성 및 저장
        Artwork artwork = Artwork.builder()
                .user(user)
                .title(aiResponse.title())
                .theme(request.getPersonality())
                .topic(request.getName())
                .characterDesc(aiResponse.characterDesc())
                .status("writing")
                .imageUrl(imageUrl) // 대표 이미지로 설정
                .build();
        Artwork savedArtwork = artworkRepository.saveAndFlush(artwork);

        // 2) 첫 페이지 생성 및 저장 (이미지 URL 포함)
        StoryPage firstPage = StoryPage.builder()
                .artwork(savedArtwork)
                .pageNumber(1)
                .content(aiResponse.pageContent())
                .imagePrompt(aiResponse.imagePrompt())
                .imageUrl(imageUrl) // [추가] 페이지별 삽화 저장
                .build();
        storyPageRepository.saveAndFlush(firstPage);

        // 3) 선택지 저장
        List<StoryOption> options = aiResponse.options().stream()
                .map(text -> StoryOption.builder()
                        .storyPage(firstPage)
                        .optionText(text)
                        .build())
                .collect(Collectors.toList());
        storyOptionRepository.saveAll(options);
        storyOptionRepository.flush();

        return StoryResponse.from(savedArtwork, firstPage, options);
    }

    /**
     * 3. 다음 페이지 생성 (이미지 생성 추가)
     */
    @Transactional
    public StoryResponse generateNextPage(String artworkId, String optionId) {
        Artwork artwork = artworkRepository.findById(artworkId)
                .orElseThrow(() -> new CustomException(HttpStatus.NOT_FOUND, "ARTWORK_NOT_FOUND", "동화 정보를 찾을 수 없습니다."));

        StoryOption selectedOption = storyOptionRepository.findById(optionId)
                .orElseThrow(() -> new CustomException(HttpStatus.NOT_FOUND, "OPTION_NOT_FOUND", "선택된 마법 옵션을 찾을 수 없습니다."));

        selectedOption.setSelected(true);

        // 다음 장면 텍스트 생성
        var aiResponse = storyAiService.generateNextScene(artwork.getCharacterDesc(), selectedOption.getOptionText());

        // [추가] 다음 장면 이미지 생성 ★
        String imageUrl = storyAiService.generateIllustration(aiResponse.imagePrompt());

        // 새로운 페이지 저장 (이미지 URL 포함)
        StoryPage nextPage = StoryPage.builder()
                .artwork(artwork)
                .pageNumber((int) (storyPageRepository.countByArtwork(artwork) + 1))
                .content(aiResponse.pageContent())
                .imagePrompt(aiResponse.imagePrompt())
                .imageUrl(imageUrl) // [추가]
                .build();
        storyPageRepository.saveAndFlush(nextPage);

        // 새로운 선택지 저장
        List<StoryOption> nextOptions = aiResponse.options().stream()
                .map(text -> StoryOption.builder()
                        .storyPage(nextPage)
                        .optionText(text)
                        .build())
                .collect(Collectors.toList());
        storyOptionRepository.saveAll(nextOptions);
        storyOptionRepository.flush();

        return StoryResponse.from(artwork, nextPage, nextOptions);
    }
}