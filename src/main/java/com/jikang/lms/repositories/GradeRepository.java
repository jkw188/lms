package com.jikang.lms.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jikang.lms.domain.entities.GradeEntity;

@Repository
public interface  GradeRepository extends JpaRepository<GradeEntity, UUID> {
    
}
