package com.jikang.lms.application.services;

import java.util.List;
import java.util.UUID;

import com.jikang.lms.domain.dto.LessonDto;

public interface LessonService {
    LessonDto createLesson(LessonDto lessonDto);
    
    // Sắp xếp thứ tự (order_index) để đảm bảo trình tự học tập hợp lý
    List<LessonDto> getLessonsByRoadmap(UUID roadmapId);
}