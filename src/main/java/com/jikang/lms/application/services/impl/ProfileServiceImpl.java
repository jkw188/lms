package com.jikang.lms.application.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jikang.lms.application.services.ProfileService;
import com.jikang.lms.domain.dto.ProfileDto;
import com.jikang.lms.domain.entities.ProfileEntity;
import com.jikang.lms.exceptions.ResourceNotFoundException;
import com.jikang.lms.mappers.Mapper;
import com.jikang.lms.repositories.ProfileRepository;

@Service
@Transactional
public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepository profileRepository;
    private final Mapper<ProfileEntity, ProfileDto> profileMapper;

    // Tiêm các phụ thuộc
    public ProfileServiceImpl(
            ProfileRepository profileRepository,
            Mapper<ProfileEntity, ProfileDto> profileMapper) {
        this.profileRepository = profileRepository;
        this.profileMapper = profileMapper;
    }

    // Lưu profile
    @Override
    public ProfileDto save(UUID userId, ProfileDto profileDto) {
        profileDto.setUserId(userId);
        ProfileEntity profileEntity = profileMapper.mapFrom(profileDto);
        ProfileEntity savedProfile = profileRepository.save(profileEntity);
        return profileMapper.mapTo(savedProfile);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProfileDto> findAll() {
        return profileRepository.findAll().stream()
                .map(profileMapper::mapTo)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProfileDto> findAll(Pageable pageable) {
        return profileRepository.findAll(pageable).map(profileMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProfileDto> findOne(UUID userId) {
        return profileRepository.findById(userId).map(profileMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean exists(UUID userId) {
        return profileRepository.existsById(userId);
    }

    @Override
    public ProfileDto partialUpdate(UUID userId, ProfileDto profileDto) {
        return profileRepository.findById(userId).map(existingProfile -> {
            Optional.ofNullable(profileDto.getFullName()).ifPresent(existingProfile::setFullName);
            Optional.ofNullable(profileDto.getDob()).ifPresent(existingProfile::setDob);
            Optional.ofNullable(profileDto.getDegree()).ifPresent(existingProfile::setDegree);
            Optional.ofNullable(profileDto.getHometown()).ifPresent(existingProfile::setHometown);
            Optional.ofNullable(profileDto.getAvatarUrl()).ifPresent(existingProfile::setAvatarUrl);
            ProfileEntity updated = profileRepository.save(existingProfile);
            return profileMapper.mapTo(updated);
        }).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hồ sơ cá nhân cho ID: " + userId));
    }

    @Override
    public void delete(UUID userId) {
        if (!profileRepository.existsById(userId)) {
            throw new ResourceNotFoundException("Không thể xóa. Không tìm thấy hồ sơ cá nhân cho ID: " + userId);
        }
        profileRepository.deleteById(userId);
    }
}