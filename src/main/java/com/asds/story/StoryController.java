package com.asds.story;

import com.asds.story.dto.StoryResponse;
import com.asds.story.dto.StoryStartRequest; // 아까 만든 DTO 임포트!
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/stories")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class StoryController {

    private final StoryService storyService;

    // 1. 동화 세션 시작 (아동이 정한 주인공 설정 반영)
    @PostMapping("/start")
    public ResponseEntity<StoryResponse> startStory(@RequestBody StoryStartRequest request) {
        // 프론트에서 넘어온 { name, personality }가 잘 찍히는지 확인!
        log.info("새로운 동화 시작 요청 - 이름: {}, 성격: {}", request.getName(), request.getPersonality());

        // 서비스에서 주인공 설정을 받아 첫 장면을 생성하도록 호출
        // (서비스 로직에 request를 넘겨주도록 수정)
        return ResponseEntity.ok(storyService.startStory(request));
    }

    // 2. 현재 진행 중인 동화 데이터 조회
    @GetMapping("/{id}/active")
    public ResponseEntity<StoryResponse> getActiveStory(@PathVariable String id) {
        return ResponseEntity.ok(storyService.getActiveStory(id));
    }

    // 3. 선택지 클릭 -> 다음 페이지 생성
    @PostMapping("/{id}/select")
    public ResponseEntity<StoryResponse> selectOption(
            @PathVariable String id,
            @RequestParam String optionId) {
        return ResponseEntity.ok(storyService.generateNextPage(id, optionId));
    }

    // 4. 동화 완성 처리
    @PutMapping("/{id}/complete")
    public ResponseEntity<?> completeStory(@PathVariable String id) {
        // storyService.finishStory(id); // 서비스에 메서드 구현 후 주석 해제하세요!
        return ResponseEntity.ok().build();
    }
}