package com.jikang.lms.application.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.jikang.lms.domain.dto.ModuleDto;

public interface ModuleService {
    ModuleDto createUpdateModule(UUID id, ModuleDto moduleDto);
    List<ModuleDto> findAll();
    Page<ModuleDto> findAll(Pageable pageable);
    Optional<ModuleDto> findOne(UUID id);
    boolean isExists(UUID id);
    ModuleDto partialUpdate(UUID id, ModuleDto moduleDto);
    
    // Error Handling: Throw ResourceInUseException if module contains materials
    void delete(UUID id); 

    List<ModuleDto> getModulesByLesson(UUID lessonId);
}