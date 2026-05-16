package com.jikang.lms.application.services;

import java.util.List;
import java.util.UUID;

import com.jikang.lms.domain.dto.ModuleDto;

public interface ModuleService {
    
    ModuleDto createModule(ModuleDto moduleDto);

    // Performance: Truy xuất danh sách Module theo Lesson cần được sắp xếp (ORDER BY order_index ASC) trực tiếp từ database (qua Repository)
    // để tránh việc load toàn bộ ra RAM rồi mới sort bằng code Java.
    List<ModuleDto> getModulesByLesson(UUID lessonId);

    ModuleDto updateModule(UUID moduleId, ModuleDto moduleDto);

    // Error Handling: Nếu xóa một Module đang chứa Material (Tài liệu), cần throw ResourceInUseException (Ngoại lệ tài nguyên đang được sử dụng)
    // hoặc triển khai Cascade Delete (Xóa lan truyền).
    void deleteModule(UUID moduleId);
}