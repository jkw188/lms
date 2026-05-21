package com.jikang.lms.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jikang.lms.domain.entities.MaterialEntity;

@Repository
public interface MaterialRepository extends JpaRepository<MaterialEntity, UUID> {
    
    // Lấy tất cả tài liệu thuộc về một bài học cụ thể
    List<MaterialEntity> findByModule_Id(UUID moduleId);
}