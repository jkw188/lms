package com.jikang.lms.repositories;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import org.springframework.boot.data.autoconfigure.web.DataWebProperties.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.jikang.lms.domain.entities.TuitionInvoiceEntity;

@Repository
public interface TuitionInvoiceRepository extends JpaRepository<TuitionInvoiceEntity, UUID> {
    
    List<TuitionInvoiceEntity> findByStudentIdAndStatus(UUID studentId, String status);

    // Business Logic: Calculate total revenue for a class
    @Query("SELECT SUM(t.amount) FROM TuitionInvoice t WHERE t.classId = :classId AND t.status = 'PAID'")
    BigDecimal calculateTotalRevenueByClass(@Param("classId") UUID classId);

    Page<TuitionInvoiceEntity> findByStudent_Id(UUID studentId, Pageable pageable);
    List<TuitionInvoiceEntity> findByClassroom_IdAndStatus(UUID classId, String status);
}