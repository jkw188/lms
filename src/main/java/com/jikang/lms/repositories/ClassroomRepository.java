package com.jikang.lms.repositories;

import java.util.UUID;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.jikang.lms.domain.entities.ClassroomEntity;

@Repository
public interface ClassroomRepository extends CrudRepository<ClassroomEntity, UUID>, PagingAndSortingRepository<ClassroomEntity, UUID> {
    
}
