package com.ex.expensetracker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor

public class Transaction {
    @Id
    long transactionId;
    String description;
    BigDecimal amount;
    LocalDate date;
    @Enumerated(value = EnumType.STRING )
    TransactionType type;

}
