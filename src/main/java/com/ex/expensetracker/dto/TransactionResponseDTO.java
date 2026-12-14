package com.ex.expensetracker.dto;


import com.ex.expensetracker.entity.TransactionStatus;
import com.ex.expensetracker.entity.TransactionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class TransactionResponseDTO {
    private Long transactionId;
    @Positive
    private BigDecimal amount;
    @NotBlank
    @NotNull
    private String description;
    private TransactionType type;
    @PastOrPresent
    private LocalDate transactionDate;
    private TransactionStatus status;

}
