package com.jikang.lms.repositories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.jikang.lms.domain.entities.ClassroomEntity;

@Repository
public interface ClassroomRepository extends JpaRepository<ClassroomEntity, UUID> {

    // Query Optimization: Only fetch ACTIVE classes (Soft Delete pattern)
    @Query("SELECT c FROM ClassroomEntity c WHERE c.teacher.id = :teacherId AND c.deletedAt IS NULL AND c.status = 'ACTIVE'")
    Page<ClassroomEntity> findActiveClassesByTeacher(@Param("teacherId") UUID teacherId, Pageable pageable);

    // Join Fetch to avoid N+1 if you need the Teacher's profile when loading a class
    @Query("SELECT c FROM ClassroomEntity c JOIN FETCH c.teacher t WHERE c.id = :id AND c.deletedAt IS NULL")
    Optional<ClassroomEntity> findByIdWithTeacher(@Param("id") UUID id);
    
    Optional<ClassroomEntity> findByInviteCode(String inviteCode);
}