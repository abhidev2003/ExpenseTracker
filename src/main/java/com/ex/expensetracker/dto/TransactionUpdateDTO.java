package com.ex.expensetracker.dto;

import com.ex.expensetracker.entity.TransactionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TransactionUpdateDTO {
    @Positive
    private BigDecimal amount;
    private String description;
    private TransactionType type;
    private LocalDate transactionDate;
}
