package com.jikang.lms.application.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jikang.lms.application.services.UserService;
import com.jikang.lms.domain.dto.ProfileDto;
import com.jikang.lms.domain.dto.UserDto;
import com.jikang.lms.domain.entities.ProfileEntity;
import com.jikang.lms.domain.entities.UserEntity;
import com.jikang.lms.exceptions.ResourceNotFoundException;
import com.jikang.lms.mappers.Mapper;
import com.jikang.lms.repositories.ProfileRepository;
import com.jikang.lms.repositories.UserRepository;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final Mapper<UserEntity, UserDto> userMapper;
    private final Mapper<ProfileEntity, ProfileDto> profileMapper;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(
            UserRepository userRepository,
            ProfileRepository profileRepository,
            Mapper<UserEntity, UserDto> userMapper,
            Mapper<ProfileEntity, ProfileDto> profileMapper, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
        this.userMapper = userMapper;
        this.profileMapper = profileMapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDto save(UUID id, UserDto userDto) {
        userDto.setId(id);
        UserEntity userEntity = userMapper.mapFrom(userDto);
        UserEntity savedUser = userRepository.save(userEntity);
        return userMapper.mapTo(savedUser);
    }

    @Override
    @Transactional(readOnly = true) // Performance: Tránh lock database khi chỉ đọc
    public List<UserDto> findAll() {
        return userRepository.findAll().stream()
                .map(userMapper::mapTo)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserDto> findAll(Pageable pageable) {
        return userRepository.findAll(pageable).map(userMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<UserDto> findOne(UUID id) {
        return userRepository.findById(id).map(userMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean exists(UUID id) {
        return userRepository.existsById(id);
    }

    @Override
    public UserDto partialUpdate(UUID id, UserDto userDto) {
        return userRepository.findById(id).map(existingUser -> {
            Optional.ofNullable(userDto.getEmail()).ifPresent(existingUser::setEmail);
            Optional.ofNullable(userDto.getPasswordHash()).ifPresent(existingUser::setPasswordHash);
            Optional.ofNullable(userDto.getRole()).ifPresent(existingUser::setRole);
            UserEntity updatedUser = userRepository.save(existingUser);
            return userMapper.mapTo(updatedUser);
        }).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy người dùng với ID: " + id));
    }

    @Override
    public void delete(UUID id) {
        // Error Handling: Ném lỗi nếu không tồn tại
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không thể xóa. Không tìm thấy người dùng với ID: " + id);
        }
        userRepository.deleteById(id);
    }

    @Override
    public UserDto registerUser(UserDto userDto) {
        if (userRepository.existsByEmail(userDto.getEmail())) {
            throw new IllegalArgumentException("Email này đã tồn tại trong hệ thống: " + userDto.getEmail());
        }

        if (userDto.getId() == null) {
            userDto.setId(UUID.randomUUID());
        }

        String encodedPassword = passwordEncoder.encode(userDto.getPasswordHash());
        userDto.setPasswordHash(encodedPassword);

        UserEntity userEntity = userMapper.mapFrom(userDto);

        // Khởi tạo Profile và gán ngược lại cho user (quan hệ 2 chiêu)
        ProfileEntity profileEntity = ProfileEntity.builder()
                .user(userEntity)
                .fullName("New Member")
                .build();
        userEntity.setProfile(profileEntity);

        UserEntity savedUser = userRepository.save(userEntity);

        return userMapper.mapTo(savedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public UserDto getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .map(userMapper::mapTo)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy người dùng với Email: " + email));
    }
}