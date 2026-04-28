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
public class EnrollmentDto {

    private UUID id;

    private ClassroomDto classroom; // Lớp học được đăng ký

    private UserDto student; // Học sinh

    private LocalDateTime enrolledAt; // Thời gian đăng ký

    private Double totalGrade; // Điểm tổng kết
}