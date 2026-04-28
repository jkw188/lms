package com.jikang.lms.domain.dto;

import java.time.LocalDate;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileDto {
    
    private UUID id; // ID này trùng với User ID
    
    private String fullName; // Họ và tên
    
    private LocalDate dob; // Ngày sinh
    
    private String degree; // Bằng cấp
    
    private String hometown; // Quê quán
}