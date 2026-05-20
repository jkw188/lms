package com.jikang.lms.application.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.jikang.lms.domain.dto.RoadmapDto;

public interface RoadmapService {
    RoadmapDto save(UUID id, RoadmapDto roadmapDto);
    List<RoadmapDto> findAll();
    Page<RoadmapDto> findAll(Pageable pageable);
    Optional<RoadmapDto> findOne(UUID id);
    boolean exists(UUID id);
    RoadmapDto partialUpdate(UUID id, RoadmapDto roadmapDto);
    void delete(UUID id);

    List<RoadmapDto> getVisibleRoadmapsByClass(UUID classId);
}

