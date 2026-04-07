package com.asds.story;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StoryOptionRepository extends JpaRepository<StoryOption, String> {
}