package com.jikang.lms.application.services;

import java.util.List;
import java.util.UUID;

import com.jikang.lms.domain.dto.RoadmapDto;

public interface RoadmapService {
    RoadmapDto createRoadmap(RoadmapDto roadmapDto);
    
    // Chỉ trả về các Roadmap được phép hiển thị (isVisible = true)
    List<RoadmapDto> getVisibleRoadmapsByClass(UUID classId);
}