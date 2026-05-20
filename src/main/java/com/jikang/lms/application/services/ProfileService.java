package com.jikang.lms.application.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.jikang.lms.domain.dto.ProfileDto;

public interface ProfileService {
    ProfileDto save(UUID userId, ProfileDto profileDto);
    List<ProfileDto> findAll();
    Page<ProfileDto> findAll(Pageable pageable);
    Optional<ProfileDto> findOne(UUID userId);
    boolean exists(UUID userId);
    ProfileDto partialUpdate(UUID userId, ProfileDto profileDto);
    void delete(UUID userId);
}