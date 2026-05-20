package com.jikang.lms.application.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jikang.lms.application.services.MaterialService;
import com.jikang.lms.domain.dto.MaterialDto;
import com.jikang.lms.domain.entities.MaterialEntity;
import com.jikang.lms.domain.entities.ModuleEntity;
import com.jikang.lms.exceptions.ResourceNotFoundException;
import com.jikang.lms.mappers.Mapper;
import com.jikang.lms.repositories.MaterialRepository;
import com.jikang.lms.repositories.ModuleRepository;

@Service
@Transactional
public class MaterialServiceImpl implements MaterialService {

    private final MaterialRepository materialRepository;
    private final ModuleRepository moduleRepository;
    private final Mapper<MaterialEntity, MaterialDto> materialMapper;

    public MaterialServiceImpl(
            MaterialRepository materialRepository,
            ModuleRepository moduleRepository,
            Mapper<MaterialEntity, MaterialDto> materialMapper) {
        this.materialRepository = materialRepository;
        this.moduleRepository = moduleRepository;
        this.materialMapper = materialMapper;
    }

    @Override
    public MaterialDto save(UUID id, MaterialDto materialDto) {
        materialDto.setId(id);
        MaterialEntity entity = materialMapper.mapFrom(materialDto);
        MaterialEntity saved = materialRepository.save(entity);
        return materialMapper.mapTo(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MaterialDto> findAll() {
        return ((List<MaterialEntity>) materialRepository.findAll()).stream()
                .map(materialMapper::mapTo)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<MaterialDto> findAll(Pageable pageable) {
        return materialRepository.findAll(pageable).map(materialMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MaterialDto> findOne(UUID id) {
        return materialRepository.findById(id).map(materialMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean exists(UUID id) {
        return materialRepository.existsById(id);
    }

    @Override
    public MaterialDto partialUpdate(UUID id, MaterialDto materialDto) {
        return materialRepository.findById(id).map(existing -> {
            Optional.ofNullable(materialDto.getDriveFileId()).ifPresent(existing::setDriveFileId);
            Optional.ofNullable(materialDto.getName()).ifPresent(existing::setName);
            Optional.ofNullable(materialDto.getType()).ifPresent(existing::setType);
            MaterialEntity updated = materialRepository.save(existing);
            return materialMapper.mapTo(updated);
        }).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy tài liệu với ID: " + id));
    }

    @Override
    public void delete(UUID id) {
        if (!materialRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không thể xóa. Không tìm thấy tài liệu ID: " + id);
        }
        materialRepository.deleteById(id);
    }

    @Override
    public MaterialDto addMaterialToModule(MaterialDto materialDto) {
        // Logic kiểm tra Module phải tồn tại trước khi nhúng (embed) material vào
        ModuleEntity moduleEntity = moduleRepository.findById(materialDto.getModuleId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy Học phần (Module) ID: " + materialDto.getModuleId()));

        MaterialEntity entity = materialMapper.mapFrom(materialDto);
        entity.setModule(moduleEntity); // Link quan hệ ManyToOne
        
        MaterialEntity saved = materialRepository.save(entity);
        return materialMapper.mapTo(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MaterialDto> getMaterialsByLesson(UUID lessonId) {
        // Đã có sẵn hàm custom trong MaterialRepository
        return materialRepository.findByLesson_Id(lessonId).stream()
                .map(materialMapper::mapTo)
                .collect(Collectors.toList());
    }
}