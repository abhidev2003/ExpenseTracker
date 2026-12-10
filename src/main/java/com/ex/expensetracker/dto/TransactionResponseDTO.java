package com.ex.expensetracker.dto;


import com.ex.expensetracker.entity.Transaction;
import com.ex.expensetracker.entity.TransactionType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.TreeMap;

@Getter
@Setter
@NoArgsConstructor
public class TransactionResponseDTO {
    private Long transactionId;
    private BigDecimal amount;
    private String description;
    private TransactionType type;
    private LocalDate transactionDate;
}
