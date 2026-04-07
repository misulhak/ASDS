package com.asds.artwork;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/artworks")
@RequiredArgsConstructor
public class ArtworkController {

    private final ArtworkService artworkService;

    // 1. 전체 동화 목록 조회 (탐색 페이지)
    @GetMapping("/explore")
    public ResponseEntity<?> exploreArtworks() {
        // 아직 Service에 explore 메서드가 없다면 임시 메시지를 반환합니다.
        return ResponseEntity.ok("동화 목록을 불러오는 중입니다. 곧 예쁜 그림들이 나타날 거예요!");
    }

    // 2. 특정 동화 상세 조회
    @GetMapping("/{artworkId}")
    public ResponseEntity<?> getArtwork(@PathVariable String artworkId) {
        // Service의 getArtwork 메서드를 호출하도록 구현하세요.
        return ResponseEntity.ok(artworkId + "번 동화의 상세 정보입니다.");
    }

    // 3. 좋아요 누르기
    @PostMapping("/{artworkId}/like")
    public ResponseEntity<Void> toggleLike(
            @PathVariable String artworkId,
            @RequestParam String userId) {
        // artworkService.toggleLike(userId, artworkId); // 나중에 구현
        return ResponseEntity.ok().build();
    }
}