package com.jikang.lms.application.services.impl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jikang.lms.application.services.GradeService;
import com.jikang.lms.domain.dto.GradeDto;
import com.jikang.lms.domain.entities.AssessmentEntity;
import com.jikang.lms.domain.entities.GradeEntity;
import com.jikang.lms.exceptions.ResourceNotFoundException;
import com.jikang.lms.mappers.Mapper;
import com.jikang.lms.repositories.AssessmentRepository;
import com.jikang.lms.repositories.EnrollmentRepository;
import com.jikang.lms.repositories.GradeRepository;
import com.jikang.lms.repositories.UserRepository;

@Service
@Transactional
public class GradeServiceImpl implements GradeService {

    private final GradeRepository gradeRepository;
    private final AssessmentRepository assessmentRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final UserRepository userRepository;
    private final Mapper<GradeEntity, GradeDto> gradeMapper;

    public GradeServiceImpl(
            GradeRepository gradeRepository,
            AssessmentRepository assessmentRepository,
            EnrollmentRepository enrollmentRepository,
            UserRepository userRepository,
            Mapper<GradeEntity, GradeDto> gradeMapper) {
        this.gradeRepository = gradeRepository;
        this.assessmentRepository = assessmentRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.userRepository = userRepository;
        this.gradeMapper = gradeMapper;
    }

    @Override
    public GradeDto save(UUID id, GradeDto gradeDto) {
        gradeDto.setId(id);
        GradeEntity entity = gradeMapper.mapFrom(gradeDto);
        GradeEntity saved = gradeRepository.save(entity);
        return gradeMapper.mapTo(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<GradeDto> findAll() {
        return gradeRepository.findAll().stream()
                .map(gradeMapper::mapTo)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<GradeDto> findAll(Pageable pageable) {
        return gradeRepository.findAll(pageable).map(gradeMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<GradeDto> findOne(UUID id) {
        return gradeRepository.findById(id).map(gradeMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean exists(UUID id) {
        return gradeRepository.existsById(id);
    }

    @Override
    public GradeDto partialUpdate(UUID id, GradeDto gradeDto) {
        return gradeRepository.findById(id).map(existing -> {
            Optional.ofNullable(gradeDto.getScore()).ifPresent(score -> 
                existing.setScore(BigDecimal.valueOf(score))
            );
            GradeEntity updated = gradeRepository.save(existing);
            return gradeMapper.mapTo(updated);
        }).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy điểm số với ID: " + id));
    }

    @Override
    public void delete(UUID id) {
        if (!gradeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không thể xóa. Không tìm thấy điểm số ID: " + id);
        }
        gradeRepository.deleteById(id);
    }

    @Override
    public GradeDto recordGrade(GradeDto gradeDto) {
        // 1. Kiểm tra bài kiểm tra (Assessment)
        AssessmentEntity assessment = assessmentRepository.findById(gradeDto.getAssessmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy bài kiểm tra ID: " + gradeDto.getAssessmentId()));
        
        // 2. Kiểm tra học sinh có thuộc lớp của bài kiểm tra này không (Business Logic)
        UUID classId = assessment.getClassroom().getId();
        boolean isEnrolled = enrollmentRepository.existsByClassroom_IdAndStudent_Id(classId, gradeDto.getStudentId());
        
        if (!isEnrolled) {
            throw new IllegalArgumentException("Học sinh này không tham gia lớp học có bài kiểm tra này.");
        }

        // 3. Tiến hành lưu điểm
        GradeEntity gradeEntity = gradeMapper.mapFrom(gradeDto);
        // Gán cứng thời gian chấm điểm (gradedAt) nếu chưa có
        if (gradeEntity.getGradedAt() == null) {
            gradeEntity.setGradedAt(LocalDateTime.now());
        }
        
        GradeEntity saved = gradeRepository.save(gradeEntity);
        return gradeMapper.mapTo(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<GradeDto> getStudentGradesInClass(UUID studentId, UUID classId) {
        return gradeRepository.findByStudent_IdAndAssessment_Classroom_Id(studentId, classId).stream()
                .map(gradeMapper::mapTo)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<GradeDto> getGradesByAssessment(UUID assessmentId) {
        return gradeRepository.findByAssessment_Id(assessmentId).stream()
                .map(gradeMapper::mapTo)
                .collect(Collectors.toList());
    }
}