package com.jikang.lms.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jikang.lms.domain.entities.GradeEntity;

@Repository
public interface  GradeRepository extends JpaRepository<GradeEntity, UUID> {
    List<GradeEntity> findByStudent_IdAndAssessment_Classroom_Id(UUID studentId, UUID classId);
    List<GradeEntity> findByAssessment_Id(UUID assessmentId);
}
