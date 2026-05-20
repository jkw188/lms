package com.jikang.lms.application.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.jikang.lms.domain.dto.LessonDto;

public interface LessonService {
    LessonDto save(UUID id, LessonDto lessonDto);
    List<LessonDto> findAll();
    Page<LessonDto> findAll(Pageable pageable);
    Optional<LessonDto> findOne(UUID id);
    boolean exists(UUID id);
    LessonDto partialUpdate(UUID id, LessonDto lessonDto);
    void delete(UUID id);

    // Performance: Query optimization using 'ORDER BY order_index ASC' in DB layer
    List<LessonDto> getLessonsByRoadmap(UUID roadmapId);
}

