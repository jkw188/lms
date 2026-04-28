package com.jikang.lms.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.jikang.lms.domain.entities.LessonEntity;

@Repository
public interface LessonRepository extends CrudRepository<LessonEntity, UUID> {
    
    // Lấy tất cả bài học của một lớp và sắp xếp tăng dần theo Order Index
    List<LessonEntity> findAllByClassroom_IdOrderByOrderIndexAsc(UUID classId);
}