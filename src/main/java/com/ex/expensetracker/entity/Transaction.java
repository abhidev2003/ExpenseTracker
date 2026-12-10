package com.ex.expensetracker.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;
    @Column(nullable = false)
    private String description;
    @Column(precision = 19, scale = 4)
    private BigDecimal amount;
    @PastOrPresent
    private LocalDate transactionDate;
    @Column(nullable = false, updatable = false)
    @PrePersist
    public void onCreate() {
        this.creation = LocalDate.now();
    }
    @PastOrPresent
    @CreatedDate
    private LocalDate creation;
    @Enumerated(value = EnumType.STRING )
    private TransactionType type;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
