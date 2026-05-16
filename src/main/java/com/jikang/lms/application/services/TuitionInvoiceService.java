package com.jikang.lms.application.services;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.jikang.lms.domain.dto.TuitionInvoiceDto;

public interface TuitionInvoiceService {
    
    // Tạo hóa đơn học phí mới (Có thể chạy bằng CRON Job định kỳ hàng tháng)
    TuitionInvoiceDto generateInvoice(TuitionInvoiceDto invoiceDto);

    // Lấy lịch sử hóa đơn của học sinh (Pagination - Phân trang)
    Page<TuitionInvoiceDto> getStudentInvoices(UUID studentId, Pageable pageable);

    // Lấy danh sách hóa đơn theo trạng thái của một lớp (Dành cho giáo viên: Xem ai chưa đóng học phí)
    List<TuitionInvoiceDto> getClassroomInvoicesByStatus(UUID classId, String status);

    // Cập nhật trạng thái thanh toán (VD: PENDING -> PAID)
    // Nên kết hợp với Event-driven (Ví dụ bắn Spring Event để gửi email thông báo khi đã thu tiền thành công)
    TuitionInvoiceDto updateInvoiceStatus(UUID invoiceId, String status);
}