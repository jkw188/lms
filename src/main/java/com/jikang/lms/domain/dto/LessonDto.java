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
public class LessonDto {

    private UUID id;

    private ClassroomDto classroom; 

    private String type; // Loại bài học (VIDEO, QUIZ)

    private Integer orderIndex; // Thứ tự bài học

    private Boolean isCompleted; // Trạng thái hoàn thành
}