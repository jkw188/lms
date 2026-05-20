package com.jikang.lms.application.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.jikang.lms.domain.dto.UserDto;

public interface UserService {
    // --- Standard Template Methods ---
    UserDto save(UUID id, UserDto userDto);
    List<UserDto> findAll();
    Page<UserDto> findAll(Pageable pageable); // Performance: Use pagination for large datasets
    Optional<UserDto> findOne(UUID id); // Performance: Consider @Cacheable here
    boolean exists(UUID id);
    UserDto partialUpdate(UUID id, UserDto userDto);
    void delete(UUID id); // Error Handling: Throws ResourceInUseException if user has active classes

    // --- Domain Specific Methods ---
    // Error Handling: Throws UserAlreadyExistsException if email exists
    UserDto registerUser(UserDto userDto); 
    UserDto getUserByEmail(String email);
}
