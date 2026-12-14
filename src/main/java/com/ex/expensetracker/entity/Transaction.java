package com.ex.expensetracker.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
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
    @NotBlank
    @Column(nullable = false)
    private String description;
    @Column(precision = 19, scale = 4)
    @Positive
    private BigDecimal amount;
    @PastOrPresent
    private LocalDate transactionDate;
    @PrePersist
    public void onCreate() {
        this.creation = LocalDate.now();
        if(this.transactionDate!=null&&this.transactionDate.isAfter(LocalDate.now())){
            this.status=TransactionStatus.UPCOMING;
        }
        else{
            this.status=TransactionStatus.COMPLETED;
        }
    }
    @Column(nullable = false, updatable = false)
    private LocalDate creation;
    @Enumerated(value = EnumType.STRING )
    private TransactionType type;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    @Enumerated(EnumType.STRING)
    private TransactionStatus status;
}
