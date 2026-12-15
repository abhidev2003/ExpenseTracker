package com.ex.expensetracker.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserResponseDTO {
    private Long userId;
    private String name;
    private String email;
    private List<TransactionResponseDTO> transactions;
}
