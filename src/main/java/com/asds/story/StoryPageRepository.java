package com.asds.story;

import com.asds.artwork.Artwork;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StoryPageRepository extends JpaRepository<StoryPage, String> {

    // 1. Artwork 객체를 넘겨서 페이지 번호 순으로 정렬해 가져오기 (에러 36번 해결)
    List<StoryPage> findByArtworkOrderByPageNumberAsc(Artwork artwork);

    // 2. Artwork에 연결된 페이지가 총 몇 개인지 세기 (에러 111번 해결)
    long countByArtwork(Artwork artwork);
}