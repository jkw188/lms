package com.jikang.lms.repositories;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.jikang.lms.domain.entities.EnrollmentEntity;

@Repository
public interface EnrollmentRepository extends CrudRepository<EnrollmentEntity, UUID>, PagingAndSortingRepository<EnrollmentEntity, UUID> {
    
    // Lấy danh sách đăng ký của một học sinh (Kèm theo phân trang)
    // @EntityGraph giúp gộp câu lệnh JOIN để lấy luôn thông tin Classroom chỉ trong 1 query (Tối ưu hiệu suất)
    @EntityGraph(attributePaths = {"classroom"})
    Page<EnrollmentEntity> findByStudent_Id(UUID studentId, Pageable pageable);

    // Lấy danh sách học sinh của một lớp học (Kèm theo phân trang)
    @EntityGraph(attributePaths = {"student"})
    Page<EnrollmentEntity> findByClassroom_Id(UUID classId, Pageable pageable);
}