package com.ex.expensetracker.dto;

import com.ex.expensetracker.entity.TransactionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter

public class TransactionRequestDTO {
    @Positive
    private BigDecimal amount;
    @NotBlank
    @NotNull
    private String description;
    
    private TransactionType type;
    private LocalDate transactionDate;
}