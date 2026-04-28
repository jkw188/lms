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

    private UserDto teacher; // Giáo viên tạo kế hoạch

    private ClassroomDto classroom; // Lớp học áp dụng

    private Integer targetQuantity; // Số lượng mục tiêu

    private String unit; // Đơn vị đo lường
}