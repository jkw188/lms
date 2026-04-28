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
public class ClassroomDto {

    private UUID id;

    private String name;

    private String subject;

    private UserDto teacher; // Giáo viên giảng dạy

    private String status;

    private LocalDateTime deletedAt;
}