package com.ex.expensetracker.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long userId;
    private long name;
    private long email;
    private long password;
    @OneToMany(mappedBy = "user")
    private List<Transaction> transactions;

}
