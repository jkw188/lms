package com.jikang.lms.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jikang.lms.domain.entities.ActionPlanEntity;

@Repository
public interface ActionPlanRepository extends JpaRepository<ActionPlanEntity, UUID> {
    
    // Lấy kế hoạch hành động của một giáo viên cụ thể
    List<ActionPlanEntity> findByTeacher_Id(UUID teacherId);
    
    // Lấy kế hoạch hành động áp dụng cho một lớp học cụ thể
    List<ActionPlanEntity> findByClassroom_Id(UUID classId);
}