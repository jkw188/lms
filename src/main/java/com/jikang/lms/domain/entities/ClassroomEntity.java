package com.jikang.lms.domain.entities;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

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
@Table(name="classrooms")
@SQLDelete(sql = "UPDATE classrooms SET deleted_at = CURRENT_TIMESTAMP WHERE id=?")
@SQLRestriction("deleted_at IS NULL")
public class ClassroomEntity {

    @Id
    private UUID id;

    @Column(nullable=false, length=100)
    private String name;

    @Column(nullable=false, length=100)
    private String subject;

    // Many Classrooms belong to One Teacher
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="teacher_id", nullable=false)
    private UserEntity teacher; // Giáo viên giảng dạy

    @Column(nullable=false, length=20)
    private String status;

    @Column(name="deleted_at")
    private LocalDateTime deletedAt;
}