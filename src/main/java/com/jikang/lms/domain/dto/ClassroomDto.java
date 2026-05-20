package com.jikang.lms.domain.dto;

import java.io.Serializable;
import java.math.BigDecimal;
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
public class ClassroomDto implements Serializable {
    private UUID id;
    private String name;
    private String subject;
    private UUID teacherId;
    private BigDecimal feePerSession; // Use BigDecimal for currency/money
    private String inviteCode;
    private String status; // e.g., ACTIVE, ARCHIVED
    private LocalDateTime deletedAt;
    private LocalDateTime createdAt;
}

