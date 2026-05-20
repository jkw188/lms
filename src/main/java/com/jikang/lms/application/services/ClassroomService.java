package com.jikang.lms.application.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.jikang.lms.domain.dto.ClassroomDto;

public interface ClassroomService {
    ClassroomDto save(UUID id, ClassroomDto classroomDto);
    List<ClassroomDto> findAll();
    Page<ClassroomDto> findAll(Pageable pageable);
    Optional<ClassroomDto> findOne(UUID id);
    boolean exists(UUID id);
    ClassroomDto partialUpdate(UUID id, ClassroomDto classroomDto);
    
    // Clean Architecture: Soft delete is preferred for data integrity
    void delete(UUID id); 

    // --- Domain Specific Methods ---
    ClassroomDto createClassroom(ClassroomDto classroomDto, UUID teacherId);
    Page<ClassroomDto> getAllActiveClassrooms(Pageable pageable);
    void archiveClassroom(UUID classId); // Soft Delete strategy
}
