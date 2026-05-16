package com.jikang.lms.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jikang.lms.domain.entities.LessonEntity;

@Repository
public interface LessonRepository extends JpaRepository<LessonEntity, UUID> {
    // Order by index to maintain sequence
    List<LessonEntity> findByRoadmapIdOrderByOrderIndexAsc(UUID roadmapId);
}