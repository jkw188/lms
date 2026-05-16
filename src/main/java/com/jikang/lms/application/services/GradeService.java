package com.jikang.lms.application.services;

import java.util.List;
import java.util.UUID;

import com.jikang.lms.domain.dto.GradeDto;

public interface GradeService {
    
    // Nhập điểm cho học sinh
    // Error Handling: Cần kiểm tra xem học sinh (studentId) có thực sự thuộc lớp học (classId) của bài kiểm tra đó không.
    // Throws: InvalidEnrollmentException (Ngoại lệ: Học sinh chưa tham gia lớp)
    GradeDto recordGrade(GradeDto gradeDto);

    // Lấy bảng điểm của MỘT học sinh trong MỘT lớp học cụ thể (Join với Assessment để lọc theo classId)
    // Cần dùng @EntityGraph hoặc JPQL (Java Persistence Query Language) fetch JOIN để tránh N+1.
    List<GradeDto> getStudentGradesInClass(UUID studentId, UUID classId);

    // Lấy toàn bộ điểm của một bài kiểm tra (Dùng cho giáo viên xem phổ điểm lớp)
    List<GradeDto> getGradesByAssessment(UUID assessmentId);
}