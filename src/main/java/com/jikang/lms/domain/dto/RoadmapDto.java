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
public class RoadmapDto {
    private UUID id;
    private UUID classId;
    private String title;
    private String description;
    private Boolean isVisible;
}

