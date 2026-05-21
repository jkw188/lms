package com.jikang.lms.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jikang.lms.domain.entities.RoadmapEntity;

@Repository
public interface RoadmapRepository extends JpaRepository<RoadmapEntity, UUID> {
    
    // Performance: Use EntityGraph to fetch Lessons alongside the Roadmap in 1 query
    @EntityGraph(attributePaths = {"lessons"})
    List<RoadmapEntity> findByClassroom_IdAndIsVisibleTrue(UUID classroomId);
}