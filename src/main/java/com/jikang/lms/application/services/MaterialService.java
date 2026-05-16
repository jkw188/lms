package com.jikang.lms.application.services;

import java.util.List;
import java.util.UUID;

import com.jikang.lms.domain.dto.MaterialDto;

public interface MaterialService {
    // Tương tác với Google Drive API (nếu cần) ở lớp Implementation (Triển khai)
    MaterialDto addMaterialToModule(MaterialDto materialDto);
    
    // Performance: Catch kết quả theo lessonId vì tài liệu hiếm khi thay đổi liên tục
    List<MaterialDto> getMaterialsByLesson(UUID lessonId);
    
    void removeMaterial(UUID materialId);
}