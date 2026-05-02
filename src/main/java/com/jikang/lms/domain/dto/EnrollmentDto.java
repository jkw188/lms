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
public class EnrollmentDto {
    private UUID id;
    private UUID classId;
    private UUID studentId;
    private String status; // e.g., PENDING, APPROVED, DROPPED
    private LocalDateTime enrolledAt;
}