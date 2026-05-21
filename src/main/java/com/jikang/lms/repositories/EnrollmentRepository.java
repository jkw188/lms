package com.jikang.lms.repositories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jikang.lms.domain.entities.EnrollmentEntity;

@Repository
public interface EnrollmentRepository extends JpaRepository<EnrollmentEntity, UUID> {
    
    // Check if a student is already in a class
    boolean existsByClassroom_IdAndStudent_Id(UUID classroomId, UUID studentId);

    // Get all students in a class with Pagination
    Page<EnrollmentEntity> findByClassroom_IdAndStatus(UUID classroomId, String status, Pageable pageable);
    
    Optional<EnrollmentEntity> findByClassroom_IdAndStudent_Id(UUID classroomId, UUID studentId);

    Page<EnrollmentEntity> findByStudent_Id(UUID studentId, Pageable pageable);
}