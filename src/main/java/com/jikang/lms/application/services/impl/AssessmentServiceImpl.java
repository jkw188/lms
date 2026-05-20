package com.jikang.lms.application.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jikang.lms.application.services.AssessmentService;
import com.jikang.lms.domain.dto.AssessmentDto;
import com.jikang.lms.domain.entities.AssessmentEntity;
import com.jikang.lms.exceptions.ResourceNotFoundException;
import com.jikang.lms.mappers.Mapper;
import com.jikang.lms.repositories.AssessmentRepository;

@Service
@Transactional
public class AssessmentServiceImpl implements AssessmentService {

    private final AssessmentRepository assessmentRepository;
    private final Mapper<AssessmentEntity, AssessmentDto> assessmentMapper;

    public AssessmentServiceImpl(
            AssessmentRepository assessmentRepository,
            Mapper<AssessmentEntity, AssessmentDto> assessmentMapper) {
        this.assessmentRepository = assessmentRepository;
        this.assessmentMapper = assessmentMapper;
    }

    @Override
    public AssessmentDto save(UUID id, AssessmentDto assessmentDto) {
        assessmentDto.setId(id);
        AssessmentEntity entity = assessmentMapper.mapFrom(assessmentDto);
        AssessmentEntity saved = assessmentRepository.save(entity);
        return assessmentMapper.mapTo(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AssessmentDto> findAll() {
        return assessmentRepository.findAll().stream()
                .map(assessmentMapper::mapTo)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AssessmentDto> findAll(Pageable pageable) {
        return assessmentRepository.findAll(pageable).map(assessmentMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AssessmentDto> findOne(UUID id) {
        return assessmentRepository.findById(id).map(assessmentMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean exists(UUID id) {
        return assessmentRepository.existsById(id);
    }

    @Override
    public AssessmentDto partialUpdate(UUID id, AssessmentDto assessmentDto) {
        return assessmentRepository.findById(id).map(existing -> {
            Optional.ofNullable(assessmentDto.getTitle()).ifPresent(existing::setTitle);
            Optional.ofNullable(assessmentDto.getWeightMultiplier()).ifPresent(existing::setWeightMultiplier);
            Optional.ofNullable(assessmentDto.getType()).ifPresent(existing::setType);
            
            AssessmentEntity updated = assessmentRepository.save(existing);
            return assessmentMapper.mapTo(updated);
        }).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy bài đánh giá với ID: " + id));
    }

    @Override
    public void delete(UUID id) {
        if (!assessmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không thể xóa. Không tìm thấy bài đánh giá ID: " + id);
        }
        assessmentRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AssessmentDto> getAssessmentsByClassroom(UUID classId) {
        return assessmentRepository.findByClassroom_Id(classId).stream()
                .map(assessmentMapper::mapTo)
                .collect(Collectors.toList());
    }
}