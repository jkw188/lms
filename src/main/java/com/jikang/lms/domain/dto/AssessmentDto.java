package com.jikang.lms.domain.dto;

import java.math.BigDecimal;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssessmentDto {
    private UUID id;
    private UUID classId;
    private String title;
    private BigDecimal weightMultiplier; // e.g., 0.2 for 20%
    private String type; // e.g., QUIZ, MIDTERM, FINAL
}