package com.jikang.lms.application.services;

import java.util.List;
import java.util.UUID;

import com.jikang.lms.domain.dto.AssessmentDto;

public interface AssessmentService {
    
    AssessmentDto createAssessment(AssessmentDto assessmentDto);

    // Lấy danh sách các bài kiểm tra của một lớp học
    List<AssessmentDto> getAssessmentsByClassroom(UUID classId);

    AssessmentDto getAssessmentById(UUID assessmentId);

    // Cập nhật hệ số điểm (weight_multiplier) hoặc loại bài kiểm tra (type)
    AssessmentDto updateAssessment(UUID assessmentId, AssessmentDto assessmentDto);
}