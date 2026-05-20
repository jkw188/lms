package com.jikang.lms.application.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.jikang.lms.domain.dto.EnrollmentDto;

public interface EnrollmentService {
    EnrollmentDto save(UUID id, EnrollmentDto enrollmentDto);
    List<EnrollmentDto> findAll();
    Page<EnrollmentDto> findAll(Pageable pageable);
    Optional<EnrollmentDto> findOne(UUID id);
    boolean exists(UUID id);
    EnrollmentDto partialUpdate(UUID id, EnrollmentDto enrollmentDto);
    void delete(UUID id);

    // --- Domain Specific Methods ---
    // Error Handling: Throws InvalidInviteCodeException
    EnrollmentDto enrollWithCode(UUID studentId, String inviteCode); 
    Page<EnrollmentDto> getStudentEnrollments(UUID studentId, Pageable pageable);
    Page<EnrollmentDto> getClassroomStudents(UUID classId, Pageable pageable);
    void updateEnrollmentStatus(UUID enrollmentId, String status);
}