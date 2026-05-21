// File: src/test/java/com/jikang/lms/application/services/UserServiceImplTest.java

package com.jikang.lms.application.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.jikang.lms.application.services.impl.UserServiceImpl;
import com.jikang.lms.domain.dto.UserDto;
import com.jikang.lms.domain.entities.UserEntity;
import com.jikang.lms.mappers.Mapper;
import com.jikang.lms.repositories.ProfileRepository;
import com.jikang.lms.repositories.UserRepository;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock private UserRepository userRepository;
    @Mock private ProfileRepository profileRepository;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private Mapper<UserEntity, UserDto> userMapper;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void registerUser_ShouldHashPassword_WhenEmailIsUnique() {
        // Arrange (Chuẩn bị dữ liệu)
        UserDto inputDto = new UserDto();
        inputDto.setEmail("test@gmail.com");
        inputDto.setPasswordHash("rawPassword");

        when(userRepository.existsByEmail("test@gmail.com")).thenReturn(false);
        when(passwordEncoder.encode("rawPassword")).thenReturn("hashedPassword123");
        
        UserEntity mappedEntity = new UserEntity();
        when(userMapper.mapFrom(inputDto)).thenReturn(mappedEntity);
        when(userRepository.save(any(UserEntity.class))).thenReturn(mappedEntity);
        when(userMapper.mapTo(mappedEntity)).thenReturn(inputDto);

        // Act (Thực thi)
        UserDto result = userService.registerUser(inputDto);

        // Assert (Kiểm chứng)
        verify(passwordEncoder).encode("rawPassword"); // Đảm bảo hàm mã hóa được gọi
        assertEquals("hashedPassword123", inputDto.getPasswordHash()); // Đảm bảo DTO đã bị đổi pass thành hash
    }
}