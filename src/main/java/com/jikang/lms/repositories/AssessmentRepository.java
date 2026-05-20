package com.jikang.lms.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jikang.lms.domain.entities.AssessmentEntity;

@Repository
public interface AssessmentRepository extends JpaRepository<AssessmentEntity, UUID> {
    List<AssessmentEntity> findByClassroom_Id(UUID classId);
}
