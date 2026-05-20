package com.jikang.lms.application.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jikang.lms.application.services.ModuleService;
import com.jikang.lms.domain.dto.ModuleDto;
import com.jikang.lms.domain.entities.ModuleEntity;
import com.jikang.lms.exceptions.ResourceNotFoundException;
import com.jikang.lms.mappers.Mapper;
import com.jikang.lms.repositories.ModuleRepository;

@Service
@Transactional
public class ModuleServiceImpl implements ModuleService {

    private final ModuleRepository moduleRepository;
    private final Mapper<ModuleEntity, ModuleDto> moduleMapper;

    public ModuleServiceImpl(
            ModuleRepository moduleRepository,
            Mapper<ModuleEntity, ModuleDto> moduleMapper) {
        this.moduleRepository = moduleRepository;
        this.moduleMapper = moduleMapper;
    }

    @Override
    public ModuleDto createUpdateModule(UUID id, ModuleDto moduleDto) {
        moduleDto.setId(id);
        ModuleEntity entity = moduleMapper.mapFrom(moduleDto);
        ModuleEntity saved = moduleRepository.save(entity);
        return moduleMapper.mapTo(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ModuleDto> findAll() {
        return moduleRepository.findAll().stream()
                .map(moduleMapper::mapTo)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ModuleDto> findAll(Pageable pageable) {
        return moduleRepository.findAll(pageable).map(moduleMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ModuleDto> findOne(UUID id) {
        return moduleRepository.findById(id).map(moduleMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isExists(UUID id) {
        return moduleRepository.existsById(id);
    }

    @Override
    public ModuleDto partialUpdate(UUID id, ModuleDto moduleDto) {
        return moduleRepository.findById(id).map(existing -> {
            Optional.ofNullable(moduleDto.getTitle()).ifPresent(existing::setTitle);
            Optional.ofNullable(moduleDto.getOrderIndex()).ifPresent(existing::setOrderIndex);
            ModuleEntity updated = moduleRepository.save(existing);
            return moduleMapper.mapTo(updated);
        }).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy học phần (module) với ID: " + id));
    }

    @Override
    public void delete(UUID id) {
        if (!moduleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không thể xóa. Không tìm thấy học phần ID: " + id);
        }
        
        // Error Handling: Có thể cần kiểm tra xem Module có chứa Material (tài liệu) nào không.
        // Để tuân thủ chặt chẽ, ta có thể inject MaterialRepository để kiểm tra hoặc bắt DataIntegrityViolationException.
        
        moduleRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ModuleDto> getModulesByLesson(UUID lessonId) {
        // Sorting process in DB instead of RAM
        return moduleRepository.findByLessonIdOrderByOrderIndexAsc(lessonId).stream()
                .map(moduleMapper::mapTo)
                .collect(Collectors.toList());
    }
}