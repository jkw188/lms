package com.jikang.lms.application.services;

import java.util.UUID;

import com.jikang.lms.domain.dto.ProfileDto;
import com.jikang.lms.domain.dto.UserDto;

public interface UserService {
    
    // Đăng ký người dùng mới
    // Throws: UserAlreadyExistsException nếu email đã tồn tại
    UserDto registerUser(UserDto userDto);

    // Lấy thông tin User (Người dùng) kèm theo Caching (Bộ nhớ đệm) để tăng tốc độ truy xuất
    // Throws: ResourceNotFoundException nếu không tìm thấy
    UserDto getUserById(UUID userId);

    UserDto getUserByEmail(String email);

    // Cập nhật Profile (Hồ sơ). Cần tuân thủ Single Responsibility Principle (Nguyên lý Đơn trách nhiệm)
    ProfileDto updateProfile(UUID userId, ProfileDto profileDto);
}