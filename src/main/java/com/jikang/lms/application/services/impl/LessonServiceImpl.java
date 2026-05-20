package com.jikang.lms.application.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jikang.lms.application.services.LessonService;
import com.jikang.lms.domain.dto.LessonDto;
import com.jikang.lms.domain.entities.LessonEntity;
import com.jikang.lms.exceptions.ResourceNotFoundException;
import com.jikang.lms.mappers.Mapper;
import com.jikang.lms.repositories.LessonRepository;

@Service
@Transactional
public class LessonServiceImpl implements LessonService {

    private final LessonRepository lessonRepository;
    private final Mapper<LessonEntity, LessonDto> lessonMapper;

    public LessonServiceImpl(
            LessonRepository lessonRepository,
            Mapper<LessonEntity, LessonDto> lessonMapper) {
        this.lessonRepository = lessonRepository;
        this.lessonMapper = lessonMapper;
    }

    @Override
    public LessonDto save(UUID id, LessonDto lessonDto) {
        lessonDto.setId(id);
        LessonEntity entity = lessonMapper.mapFrom(lessonDto);
        LessonEntity saved = lessonRepository.save(entity);
        return lessonMapper.mapTo(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LessonDto> findAll() {
        return lessonRepository.findAll().stream()
                .map(lessonMapper::mapTo)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<LessonDto> findAll(Pageable pageable) {
        return lessonRepository.findAll(pageable).map(lessonMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<LessonDto> findOne(UUID id) {
        return lessonRepository.findById(id).map(lessonMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean exists(UUID id) {
        return lessonRepository.existsById(id);
    }

    @Override
    public LessonDto partialUpdate(UUID id, LessonDto lessonDto) {
        return lessonRepository.findById(id).map(existing -> {
            Optional.ofNullable(lessonDto.getType()).ifPresent(existing::setType);
            Optional.ofNullable(lessonDto.getTitle()).ifPresent(existing::setTitle);
            Optional.ofNullable(lessonDto.getOrderIndex()).ifPresent(existing::setOrderIndex);
            Optional.ofNullable(lessonDto.getScheduledDate()).ifPresent(existing::setScheduledDate);
            Optional.ofNullable(lessonDto.getStatus()).ifPresent(existing::setStatus);
            LessonEntity updated = lessonRepository.save(existing);
            return lessonMapper.mapTo(updated);
        }).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy bài học với ID: " + id));
    }

    @Override
    public void delete(UUID id) {
        if (!lessonRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không thể xóa. Không tìm thấy bài học ID: " + id);
        }
        lessonRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LessonDto> getLessonsByRoadmap(UUID roadmapId) {
        // Tối ưu DB: Repository đã được gắn OrderByOrderIndexAsc giúp trả về list đã sắp xếp
        return lessonRepository.findByRoadmapIdOrderByOrderIndexAsc(roadmapId).stream()
                .map(lessonMapper::mapTo)
                .collect(Collectors.toList());
    }
}