package com.jikang.lms.repositories;

import java.util.UUID;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.jikang.lms.domain.entities.ProfileEntity;

@Repository
public interface ProfileRepository extends CrudRepository<ProfileEntity, UUID> {
    
}