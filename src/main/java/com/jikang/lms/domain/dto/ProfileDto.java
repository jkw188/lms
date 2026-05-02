package com.jikang.lms.domain.dto;

import java.time.LocalDate;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileDto {
    private UUID userId; // Acts as the ID
    private String fullName;
    private LocalDate dob;
    private String degree;
    private String hometown;
    private String avatarUrl;
}