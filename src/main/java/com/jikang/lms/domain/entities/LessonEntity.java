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
@Table(name="lessons")
public class LessonEntity {

    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="roadmap_id", nullable=false)
    private RoadmapEntity roadmap;

    @Column(nullable=false, length=50)
    private String type; // e.g., NEW_LESSON, REVIEW, EXAM (Học bài mới, ôn tập, luyện đề)

    @Column(nullable=false, length=200)
    private String title;

    @Column(name="order_index", nullable=false)
    private Integer orderIndex;

    @Column(name="scheduled_date")
    private LocalDateTime scheduledDate; // Ngày dự kiến học

    @Column(nullable=false, length=20)
    private String status; // e.g., COMPLETED, UPCOMING
}