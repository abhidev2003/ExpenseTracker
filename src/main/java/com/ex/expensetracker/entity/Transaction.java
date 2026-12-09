package com.ex.expensetracker.entity;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor

public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long transactionId;
    String description;
    BigDecimal amount;
    LocalDate transactiondate;
    LocalDate creation;
    @Enumerated(value = EnumType.STRING )
    TransactionType type;

}
