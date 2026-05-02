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
public class GradeDto {
    private UUID id;
    private UUID assessmentId;
    private UUID studentId;
    private Double score;
    private LocalDateTime gradedAt;
}