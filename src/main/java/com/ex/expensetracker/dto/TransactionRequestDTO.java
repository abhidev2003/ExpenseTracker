package com.ex.expensetracker.dto;

import com.ex.expensetracker.entity.TransactionType;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor

@AllArgsConstructor
@RequiredArgsConstructor
public class TransactionRequestDTO {
    private BigDecimal amount;
    private String description;
    private TransactionType type;
    private LocalDate transactionDate;
}