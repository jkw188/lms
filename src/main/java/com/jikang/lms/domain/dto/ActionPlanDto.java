package com.jikang.lms.domain.dto;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActionPlanDto {
    private UUID id;
    private UUID teacherId;
    private UUID classId;
    private String title;
    private Integer targetQuantity;
    private String unit; // e.g., STUDENTS, SESSIONS
    private Boolean isAchieved;
}