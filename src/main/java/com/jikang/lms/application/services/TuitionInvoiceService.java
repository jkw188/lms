package com.jikang.lms.application.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.jikang.lms.domain.dto.TuitionInvoiceDto;

public interface TuitionInvoiceService {
    TuitionInvoiceDto save(UUID id, TuitionInvoiceDto invoiceDto);
    List<TuitionInvoiceDto> findAll();
    Page<TuitionInvoiceDto> findAll(Pageable pageable);
    Optional<TuitionInvoiceDto> findOne(UUID id);
    boolean exists(UUID id);
    TuitionInvoiceDto partialUpdate(UUID id, TuitionInvoiceDto invoiceDto);
    void delete(UUID id);

    TuitionInvoiceDto generateInvoice(TuitionInvoiceDto invoiceDto);
    Page<TuitionInvoiceDto> getStudentInvoices(UUID studentId, Pageable pageable);
    List<TuitionInvoiceDto> getClassroomInvoicesByStatus(UUID classId, String status);
    
    // System Architecture: Consider triggering an asynchronous Event (Message Queue) to send Emails upon payment
    TuitionInvoiceDto updateInvoiceStatus(UUID invoiceId, String status);
}

