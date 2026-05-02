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
public class MaterialDto {
    private UUID id;
    private UUID moduleId;
    private String driveFileId;
    private String name;
    private String type; // e.g., PDF, VIDEO, LINK
}