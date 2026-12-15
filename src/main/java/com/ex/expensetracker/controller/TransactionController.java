package com.ex.expensetracker.controller;

import com.ex.expensetracker.dto.TransactionRequestDTO;
import com.ex.expensetracker.dto.TransactionResponseDTO;
import com.ex.expensetracker.dto.TransactionUpdateDTO;
import com.ex.expensetracker.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expenseTracker/transaction")
@RequiredArgsConstructor

public class TransactionController {
    private final TransactionService transactionService;

    @PostMapping("/addTransaction")
    public ResponseEntity<TransactionResponseDTO> addTransaction
            (@RequestParam long userId,
             @Valid @RequestBody TransactionRequestDTO transactionRequestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(transactionService.addTransaction(userId,transactionRequestDTO));
    }
    @GetMapping("/{transactionId}")
    public ResponseEntity<TransactionResponseDTO>findTransactionById
            (@PathVariable long transactionId,
             @RequestParam long userId
             )
    {
        return ResponseEntity.status(HttpStatus.OK).body(transactionService.findTransactionById(transactionId,userId));
    }
    @PatchMapping("/{transactionId}")
    public ResponseEntity<TransactionResponseDTO> updateTransaction(
            @PathVariable long transactionId,
            @RequestParam long userId,
            @Valid @RequestBody TransactionUpdateDTO transactionUpdateDTO) {

        return ResponseEntity.status(HttpStatus.OK)
                .body(transactionService.updateTransaction(
                        transactionId, userId, transactionUpdateDTO));
    }
    @GetMapping()
    public ResponseEntity<List<TransactionResponseDTO>> getAllTransaction(
            @RequestParam long userId
    ){
        return ResponseEntity.status(HttpStatus.OK)
                .body(transactionService.getAllTransaction(userId));
    }

    @DeleteMapping("/{transactionId}")
    public ResponseEntity<Void> deleteTransaction(
            @PathVariable long transactionId,
            @RequestParam long userId
    ) {
        transactionService.deleteTransaction(transactionId, userId);

        return ResponseEntity.noContent().build();
    }
    @PatchMapping("/{transactionId}/complete")
    public ResponseEntity<TransactionResponseDTO> completeTransaction(
            @PathVariable long transactionId,
            @RequestParam long userId) {

        return ResponseEntity.ok(
                transactionService.completeTransaction(transactionId, userId));
    }
    @PatchMapping("/{transactionId}/reopen")
    public ResponseEntity<TransactionResponseDTO> reopenTransaction(
            @PathVariable long transactionId,
            @RequestParam long userId) {

        return ResponseEntity.ok(
                transactionService.reopenTransaction(transactionId, userId));
    }
}
