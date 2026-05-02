package com.jikang.lms.domain.entities;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name="action_plans")
public class ActionPlanEntity {

    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="teacher_id", nullable=false)
    private UserEntity teacher;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="class_id", nullable=false)
    private ClassroomEntity classroom;

    @Column(nullable=false, length=200)
    private String title; // Mục tiêu (Ví dụ: Hoàn thành 4 đề thi)

    @Column(name="target_quantity")
    private Integer targetQuantity; 

    @Column(length=50)
    private String unit; // Ví dụ: "đề thi", "bài tập"

    @Column(name="is_achieved", nullable=false)
    private boolean isAchieved;
}