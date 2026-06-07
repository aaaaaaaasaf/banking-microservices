package com.bank.transfer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class TransferResponse {
    private Long transferId;
    private String sourceAccount;
    private String destinationAccount;
    private BigDecimal amount;
    private String note;
    private String message;
    private LocalDateTime transferredAt;
}
