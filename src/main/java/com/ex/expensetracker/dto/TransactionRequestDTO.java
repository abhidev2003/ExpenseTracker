package com.ex.expensetracker.dto;

import com.ex.expensetracker.entity.TransactionType;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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

    @Enumerated(value = EnumType.STRING )
    private TransactionType type;

    @Column(nullable = false, updatable = false)
    private LocalDate transactionDate;
}