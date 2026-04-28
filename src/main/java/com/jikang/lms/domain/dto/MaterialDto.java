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

    private LessonDto lesson; // Thuộc bài học nào

    private String driveFileId; // ID file Google Drive

    private String type; // Loại tài liệu (PDF, DOC...)
}