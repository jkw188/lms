package com.jikang.lms.domain.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TuitionInvoiceDto {
    private UUID id;
    private UUID studentId;
    private UUID classId;
    private LocalDate fromDate;
    private LocalDate toDate;
    private Integer totalSessions;
    private BigDecimal amount;
    private String status; // e.g., PAID, UNPAID, OVERDUE
}