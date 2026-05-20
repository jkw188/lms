package com.jikang.lms.application.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.jikang.lms.domain.dto.MaterialDto;

public interface MaterialService {
    MaterialDto save(UUID id, MaterialDto materialDto);
    List<MaterialDto> findAll();
    Page<MaterialDto> findAll(Pageable pageable);
    Optional<MaterialDto> findOne(UUID id);
    boolean exists(UUID id);
    MaterialDto partialUpdate(UUID id, MaterialDto materialDto);
    void delete(UUID id);

    MaterialDto addMaterialToModule(MaterialDto materialDto);
    // Performance: Consider @Cacheable for materials as they rarely change
    List<MaterialDto> getMaterialsByLesson(UUID lessonId);
}