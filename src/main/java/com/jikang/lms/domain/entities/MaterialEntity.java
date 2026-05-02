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
@Table(name="materials")
public class MaterialEntity {

    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="module_id", nullable=false)
    private ModuleEntity module;

    @Column(name="drive_file_id", nullable=false, length=100)
    private String driveFileId; // ID từ Google Drive API

    @Column(nullable=false, length=200)
    private String name;

    @Column(nullable=false, length=50)
    private String type; // DOCUMENT, QUIZ, VIDEO
}