package com.jikang.lms.domain.entities;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "profiles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileEntity {
    
    @Id
    @Column(name = "user_id")
    private UUID id; // Primary key

    // MapsId tells JPA to use the UserEntity's ID as this entity's ID
    @OneToOne(fetch = FetchType.LAZY)
    @MapsId 
    @JoinColumn(name = "user_id")
    private UserEntity user; // Quan hệ 1-1 với UserEntity

    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    @Column(name = "dob")
    private LocalDate dob; // Ngày sinh

    @Column(length = 100)
    private String degree; // Bằng cấp

    @Column(length = 100)
    private String hometown; // Quê quán
}