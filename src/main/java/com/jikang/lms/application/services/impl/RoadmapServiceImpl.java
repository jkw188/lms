package com.jikang.lms.application.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jikang.lms.application.services.RoadmapService;
import com.jikang.lms.domain.dto.RoadmapDto;
import com.jikang.lms.domain.entities.RoadmapEntity;
import com.jikang.lms.exceptions.ResourceNotFoundException;
import com.jikang.lms.mappers.Mapper;
import com.jikang.lms.repositories.RoadmapRepository;

@Service
@Transactional
public class RoadmapServiceImpl implements RoadmapService {

    private final RoadmapRepository roadmapRepository;
    private final Mapper<RoadmapEntity, RoadmapDto> roadmapMapper;

    public RoadmapServiceImpl(
            RoadmapRepository roadmapRepository,
            Mapper<RoadmapEntity, RoadmapDto> roadmapMapper) {
        this.roadmapRepository = roadmapRepository;
        this.roadmapMapper = roadmapMapper;
    }

    @Override
    public RoadmapDto save(UUID id, RoadmapDto roadmapDto) {
        roadmapDto.setId(id);
        RoadmapEntity entity = roadmapMapper.mapFrom(roadmapDto);
        RoadmapEntity saved = roadmapRepository.save(entity);
        return roadmapMapper.mapTo(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoadmapDto> findAll() {
        return roadmapRepository.findAll().stream()
                .map(roadmapMapper::mapTo)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RoadmapDto> findAll(Pageable pageable) {
        return roadmapRepository.findAll(pageable).map(roadmapMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RoadmapDto> findOne(UUID id) {
        return roadmapRepository.findById(id).map(roadmapMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean exists(UUID id) {
        return roadmapRepository.existsById(id);
    }

    @Override
    public RoadmapDto partialUpdate(UUID id, RoadmapDto roadmapDto) {
        return roadmapRepository.findById(id).map(existing -> {
            Optional.ofNullable(roadmapDto.getTitle()).ifPresent(existing::setTitle);
            Optional.ofNullable(roadmapDto.getDescription()).ifPresent(existing::setDescription);
            Optional.ofNullable(roadmapDto.getIsVisible()).ifPresent(existing::setIsVisible);
            RoadmapEntity updated = roadmapRepository.save(existing);
            return roadmapMapper.mapTo(updated);
        }).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy lộ trình học với ID: " + id));
    }

    @Override
    public void delete(UUID id) {
        if (!roadmapRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không thể xóa. Không tìm thấy lộ trình học ID: " + id);
        }
        roadmapRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoadmapDto> getVisibleRoadmapsByClass(UUID classId) {
        // Tối ưu hiệu suất: EntityGraph đã được định nghĩa trong RoadmapRepository
        // giúp load kèm Lessons trong 1 query duy nhất.
        return roadmapRepository.findByClassroom_IdAndIsVisibleTrue(classId).stream()
                .map(roadmapMapper::mapTo)
                .collect(Collectors.toList());
    }
}