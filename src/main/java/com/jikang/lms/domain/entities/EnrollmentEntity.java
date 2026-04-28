package com.jikang.lms.domain.entities;

import java.time.LocalDateTime;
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
@Table(name="enrollments")
public class EnrollmentEntity {

    @Id
    private UUID id;

    // Many Enrollments belong to One Classroom
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="class_id", nullable=false)
    private ClassroomEntity classroom; // Lớp học

    // Many Enrollments belong to One Student
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="student_id", nullable=false)
    private UserEntity student; // Học sinh đăng ký

    @Column(name="enrolled_at", nullable=false)
    private LocalDateTime enrolledAt;

    @Column(name="total_grade")
    private Double totalGrade;
}