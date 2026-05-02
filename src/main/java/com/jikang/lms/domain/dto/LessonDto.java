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
public class LessonDto {
    private UUID id;
    private UUID roadmapId;
    private String type; // e.g., LIVE, RECORDED
    private String title;
    private Integer orderIndex;
    private LocalDateTime scheduledDate;
    private String status;
}

