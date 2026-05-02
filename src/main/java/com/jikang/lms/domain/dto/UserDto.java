package com.jikang.lms.domain.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {
    private UUID id;
    private String email;
    private String passwordHash;
    private String role; // e.g., TEACHER, STUDENT
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}