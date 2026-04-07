package com.asds.user;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // 1. 유저 정보 조회 (동화 작성자 정보 등을 가져올 때 필요)
    @GetMapping("/{userId}")
    public ResponseEntity<User> getUser(@PathVariable String userId) {
        User user = userService.getUser(userId);
        return ResponseEntity.ok(user);
    }

    // 2. 특정 유저의 동화 목록 조회 (동화가 뜨는지 확인하는 핵심!)
    @GetMapping("/{userId}/artworks")
    public ResponseEntity<?> getUserArtworks(@PathVariable String userId) {
        // 이 부분은 ArtworkService에서 가져와야 할 수도 있지만,
        // 우선 에러가 안 나게 빈 리스트나 유저 정보를 반환하게 설정하세요.
        return ResponseEntity.ok("유저 " + userId + "의 동화 목록을 불러오는 중입니다.");
    }

    // 3. 팔로우 토글
    @PostMapping("/{followingId}/follow")
    public ResponseEntity<Void> toggleFollow(
            @RequestParam String followerId,
            @PathVariable String followingId) {
        userService.toggleFollow(followerId, followingId);
        return ResponseEntity.ok().build();
    }
}