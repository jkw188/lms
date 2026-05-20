package com.jikang.lms.application.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.jikang.lms.domain.dto.GradeDto;

public interface GradeService {
    GradeDto save(UUID id, GradeDto gradeDto);
    List<GradeDto> findAll();
    Page<GradeDto> findAll(Pageable pageable);
    Optional<GradeDto> findOne(UUID id);
    boolean exists(UUID id);
    GradeDto partialUpdate(UUID id, GradeDto gradeDto);
    void delete(UUID id);

    // Error Handling: Throws InvalidEnrollmentException if student not in class
    GradeDto recordGrade(GradeDto gradeDto);
    
    // Performance: Use @EntityGraph to prevent N+1 queries when fetching related Assessment/Student
    List<GradeDto> getStudentGradesInClass(UUID studentId, UUID classId);
    List<GradeDto> getGradesByAssessment(UUID assessmentId);
}