package com.jikang.lms.application.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.jikang.lms.domain.dto.AssessmentDto;

public interface AssessmentService {
    AssessmentDto save(UUID id, AssessmentDto assessmentDto);
    List<AssessmentDto> findAll();
    Page<AssessmentDto> findAll(Pageable pageable);
    Optional<AssessmentDto> findOne(UUID id);
    boolean exists(UUID id);
    AssessmentDto partialUpdate(UUID id, AssessmentDto assessmentDto);
    void delete(UUID id);

    List<AssessmentDto> getAssessmentsByClassroom(UUID classId);
}
