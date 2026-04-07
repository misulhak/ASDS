package com.asds.user;

import com.asds.story.Story;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gallery")
@RequiredArgsConstructor
public class GalleryController {

    private final GalleryService galleryService;

    // 내 책장 조회
    @GetMapping("/my/{userId}")
    public ResponseEntity<List<Story>> getMyStories(@PathVariable String userId) {
        return ResponseEntity.ok(galleryService.getMyStories(userId));
    }

    // 모두의 책장 조회
    @GetMapping("/public")
    public ResponseEntity<List<Story>> getPublicStories() {
        return ResponseEntity.ok(galleryService.getPublicStories());
    }
}