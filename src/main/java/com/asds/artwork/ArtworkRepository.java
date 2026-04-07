package com.asds.artwork;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArtworkRepository extends JpaRepository<Artwork, String> {
    // 필요한 경우 유저별 동화 목록 조회 같은 메서드를 추가할 수 있습니다.
}