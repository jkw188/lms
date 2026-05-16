package com.jikang.lms.application.services;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.jikang.lms.domain.dto.EnrollmentDto;

public interface EnrollmentService {
    
    // Học sinh tham gia bằng Invite Code (Mã mời)
    // Throws: InvalidInviteCodeException, ResourceNotFoundException
    EnrollmentDto enrollWithCode(UUID studentId, String inviteCode);

    // Lấy danh sách lớp của học sinh. 
    // Performance: Dùng @EntityGraph ở Repository để giải quyết N+1 query problem (Vấn đề truy vấn N+1)
    Page<EnrollmentDto> getStudentEnrollments(UUID studentId, Pageable pageable);

    // Lấy danh sách học sinh của một lớp
    Page<EnrollmentDto> getClassroomStudents(UUID classId, Pageable pageable);

    // Cập nhật trạng thái (VD: Từ ACTIVE sang DROPPED)
    void updateEnrollmentStatus(UUID enrollmentId, String status);
}