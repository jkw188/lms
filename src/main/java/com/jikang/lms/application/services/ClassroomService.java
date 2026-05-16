package com.jikang.lms.application.services;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.jikang.lms.domain.dto.ClassroomDto;

public interface ClassroomService {
    
    ClassroomDto createClassroom(ClassroomDto classroomDto, UUID teacherId);

    // Caching (Bộ nhớ đệm): Thông tin lớp học ít thay đổi, nên dùng @Cacheable ở phần Impl (Triển khai)
    ClassroomDto getClassroomById(UUID classId);

    // Pagination (Phân trang): Sử dụng Pageable để tránh query toàn bộ database, giảm tải RAM
    Page<ClassroomDto> getAllActiveClassrooms(Pageable pageable);

    ClassroomDto updateClassroom(UUID classId, ClassroomDto classroomDto);

    // Soft Delete (Xóa mềm): Cập nhật deleted_at thay vì xóa cứng (Hard delete) để giữ Data Integrity (Toàn vẹn dữ liệu)
    void archiveClassroom(UUID classId);
}