package com.jikang.lms.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.jikang.lms.domain.entities.RoadmapEntity;

@Repository
public interface RoadmapRepository extends CrudRepository<RoadmapEntity, UUID> {
    
    // Lấy danh sách lộ trình của một lớp học, chỉ lấy những lộ trình được phép hiển thị (isVisible = true)
    List<RoadmapEntity> findByClassroom_IdAndIsVisibleTrue(UUID classId);
}