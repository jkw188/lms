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

    // Thay vì gọi cả ClassroomDto (có thể gây nặng payload), ta có thể chỉ cần ID
    // Nhưng để nhất quán với thiết kế của bạn, tôi để ClassroomDto
    private ClassroomDto classroom; 

    private String title; // Tiêu đề lộ trình

    private Boolean isVisible; // Trạng thái hiển thị
}