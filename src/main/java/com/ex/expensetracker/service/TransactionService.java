package com.ex.expensetracker.service;

import com.ex.expensetracker.dao.TransactionRepository;
import com.ex.expensetracker.dao.UserRepository;
import com.ex.expensetracker.dto.TransactionRequestDTO;
import com.ex.expensetracker.dto.TransactionResponseDTO;
import com.ex.expensetracker.entity.Transaction;
import com.ex.expensetracker.entity.User;
import com.ex.expensetracker.exception.TransactionException;
import com.ex.expensetracker.exception.UserException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    //    public Transaction addTransaction(long userId,Transaction newTransaction){
//       User user= userRepository.findById(userId).orElseThrow(()->new UserException("User Not Found"));
//       List <Transaction> userTransactions= user.getTransactions();
//       userTransactions.add(newTransaction);
//       return newTransaction;
//    }
    public Transaction addTransaction(long userId, Transaction newTransaction) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserException("User Not Found"));
        newTransaction.setUser(user);

        return transactionRepository.save(newTransaction);
    }

    public Transaction findTransactionById(long transactionId, long userId) {
//        User user = userRepository.findById(userId).orElseThrow(() -> new UserException("User Not Found"));
        Transaction transaction = transactionRepository.findById(transactionId).orElseThrow(() -> new TransactionException("Transaction Not Found"));
        validateOwnership(transaction, userId);
        return transaction;
    }

    private void validateOwnership(Transaction transaction, long userId) {
        if (transaction.getUser().getUserId() != userId) {
            throw new UserException("User Id and Transaction does not match");
        }
    }

//    @Transactional
//    public Transaction updateTransaction(long transactionId, long userId, Transaction updatedTransaction) {
//        Transaction transaction = transactionRepository.findById(transactionId).orElseThrow(() -> new TransactionException("Transaction Not Found"));
//        validateOwnership(transaction, userId);
//        if (updatedTransaction.getAmount() != null) {
//            transaction.setAmount(updatedTransaction.getAmount());
//        }
//
//        if (updatedTransaction.getDescription() != null) {
//            transaction.setDescription(updatedTransaction.getDescription());
//        }
//        if (updatedTransaction.getType() != null) {
//            transaction.setType(updatedTransaction.getType());
//        }
//        if (updatedTransaction.getTransactionDate() != null) {
//            transaction.setTransactionDate(updatedTransaction.getTransactionDate());
//        }
//        return transaction;
//    }
@Transactional
public TransactionResponseDTO updateTransaction(long transactionId, long userId, TransactionRequestDTO transactionRequestDTO) {
    TransactionResponseDTO transactionResponseDTO = new TransactionResponseDTO();

    Transaction transaction = transactionRepository.findById(transactionId).orElseThrow(() -> new TransactionException("Transaction Not Found"));
    validateOwnership(transaction, userId);
    if (transactionRequestDTO.getAmount() != null) {
        transaction.setAmount(transactionRequestDTO.getAmount());
    }

    if (transactionRequestDTO.getDescription() != null) {
        transaction.setDescription(transactionRequestDTO.getDescription());
    }
    if (transactionRequestDTO.getType() != null) {
        transaction.setType(transactionRequestDTO.getType());
    }
    if (transactionRequestDTO.getTransactionDate() != null) {
        transaction.setTransactionDate(transactionRequestDTO.getTransactionDate());
    }
    transactionResponseDTO.setAmount(transaction.getAmount());
    transactionResponseDTO.setTransactionId(transaction.getTransactionId());
    transactionResponseDTO.setAmount(transaction.getAmount());
    transactionResponseDTO.setDescription(transaction.getDescription());
    transactionResponseDTO.setType(transaction.getType());
    transactionResponseDTO.setTransactionDate(transaction.getTransactionDate());
    return transactionResponseDTO;
}

    @Transactional
    public void deleteTransaction(long transactionId,long userId)
    {
        Transaction transaction = transactionRepository.findById(transactionId).orElseThrow(() -> new TransactionException("Transaction Not Found"));
        validateOwnership(transaction, userId);
        transactionRepository.delete(transaction);
    }


    public List<Transaction> getAllTransaction(long userId) {
       User user= userRepository.findById(userId).orElseThrow(()->new UserException("User Not Found"));
//     List<Transaction> findByUser_UserId(long userId);
       return user.getTransactions();
    }
}