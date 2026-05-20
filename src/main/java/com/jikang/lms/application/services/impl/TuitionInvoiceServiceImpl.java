package com.jikang.lms.application.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jikang.lms.application.services.TuitionInvoiceService;
import com.jikang.lms.domain.dto.TuitionInvoiceDto;
import com.jikang.lms.domain.entities.TuitionInvoiceEntity;
import com.jikang.lms.exceptions.ResourceNotFoundException;
import com.jikang.lms.mappers.Mapper;
import com.jikang.lms.repositories.TuitionInvoiceRepository;

@Service
@Transactional
public class TuitionInvoiceServiceImpl implements TuitionInvoiceService {

    private final TuitionInvoiceRepository tuitionInvoiceRepository;
    private final Mapper<TuitionInvoiceEntity, TuitionInvoiceDto> invoiceMapper;

    public TuitionInvoiceServiceImpl(
            TuitionInvoiceRepository tuitionInvoiceRepository,
            Mapper<TuitionInvoiceEntity, TuitionInvoiceDto> invoiceMapper) {
        this.tuitionInvoiceRepository = tuitionInvoiceRepository;
        this.invoiceMapper = invoiceMapper;
    }

    @Override
    public TuitionInvoiceDto save(UUID id, TuitionInvoiceDto invoiceDto) {
        invoiceDto.setId(id);
        TuitionInvoiceEntity entity = invoiceMapper.mapFrom(invoiceDto);
        TuitionInvoiceEntity saved = tuitionInvoiceRepository.save(entity);
        return invoiceMapper.mapTo(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TuitionInvoiceDto> findAll() {
        return tuitionInvoiceRepository.findAll().stream()
                .map(invoiceMapper::mapTo)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TuitionInvoiceDto> findAll(Pageable pageable) {
        return tuitionInvoiceRepository.findAll(pageable).map(invoiceMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TuitionInvoiceDto> findOne(UUID id) {
        return tuitionInvoiceRepository.findById(id).map(invoiceMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean exists(UUID id) {
        return tuitionInvoiceRepository.existsById(id);
    }

    @Override
    public TuitionInvoiceDto partialUpdate(UUID id, TuitionInvoiceDto invoiceDto) {
        return tuitionInvoiceRepository.findById(id).map(existing -> {
            Optional.ofNullable(invoiceDto.getFromDate()).ifPresent(existing::setFromDate);
            Optional.ofNullable(invoiceDto.getToDate()).ifPresent(existing::setToDate);
            Optional.ofNullable(invoiceDto.getTotalSessions()).ifPresent(existing::setTotalSessions);
            Optional.ofNullable(invoiceDto.getAmount()).ifPresent(existing::setAmount);
            Optional.ofNullable(invoiceDto.getStatus()).ifPresent(existing::setStatus);
            
            TuitionInvoiceEntity updated = tuitionInvoiceRepository.save(existing);
            return invoiceMapper.mapTo(updated);
        }).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hóa đơn học phí với ID: " + id));
    }

    @Override
    public void delete(UUID id) {
        if (!tuitionInvoiceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không thể xóa. Không tìm thấy hóa đơn ID: " + id);
        }
        tuitionInvoiceRepository.deleteById(id);
    }

    @Override
    public TuitionInvoiceDto generateInvoice(TuitionInvoiceDto invoiceDto) {
        // Có thể áp dụng các Logic tính toán học phí (nhân fee_per_session với total_sessions)
        // và lưu vào CSDL
        invoiceDto.setStatus("PENDING"); // Hoá đơn mới sinh mặc định là chưa thanh toán
        TuitionInvoiceEntity entity = invoiceMapper.mapFrom(invoiceDto);
        TuitionInvoiceEntity saved = tuitionInvoiceRepository.save(entity);
        return invoiceMapper.mapTo(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TuitionInvoiceDto> getStudentInvoices(UUID studentId, Pageable pageable) {
        return tuitionInvoiceRepository.findAll(pageable).map(invoiceMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TuitionInvoiceDto> getClassroomInvoicesByStatus(UUID classId, String status) {
        return tuitionInvoiceRepository.findByClassroom_IdAndStatus(classId, status).stream()
                .map(invoiceMapper::mapTo)
                .collect(Collectors.toList());
    }

    @Override
    public TuitionInvoiceDto updateInvoiceStatus(UUID invoiceId, String status) {
        TuitionInvoiceEntity invoice = tuitionInvoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hóa đơn ID: " + invoiceId));
        
        invoice.setStatus(status); // Ví dụ: Cập nhật thành 'PAID'
        TuitionInvoiceEntity saved = tuitionInvoiceRepository.save(invoice);
        
        // TODO (System Architecture):  bạn có thể trigger 1 Message Queue (Kafka/RabbitMQ) 
        // hoặc Spring ApplicationEvent (Ví dụ: `publisher.publishEvent(new InvoicePaidEvent(saved))`) 
        // để gửi email tự động tới học sinh mà không làm chậm Thread API (Bất đồng bộ).
        
        return invoiceMapper.mapTo(saved);
    }
}