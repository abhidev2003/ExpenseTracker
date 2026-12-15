package com.ex.expensetracker.service;

import com.ex.expensetracker.dao.TransactionRepository;
import com.ex.expensetracker.dao.UserRepository;
import com.ex.expensetracker.dto.TransactionRequestDTO;
import com.ex.expensetracker.dto.TransactionResponseDTO;
import com.ex.expensetracker.dto.TransactionUpdateDTO;
import com.ex.expensetracker.entity.Transaction;
import com.ex.expensetracker.entity.TransactionStatus;
import com.ex.expensetracker.entity.User;
import com.ex.expensetracker.exception.TransactionException;
import com.ex.expensetracker.exception.UserException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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
//    public Transaction addTransaction(long userId, Transaction newTransaction) {
//        User user = userRepository.findById(userId).orElseThrow(() -> new UserException("User Not Found"));
//        newTransaction.setUser(user);
//
//        return transactionRepository.save(newTransaction);
//    }
    public TransactionResponseDTO addTransaction(long userId, TransactionRequestDTO transactionRequestDTO) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserException("User Not Found"));
        Transaction transaction = new Transaction();
        transaction.setAmount(transactionRequestDTO.getAmount());
        transaction.setDescription(transactionRequestDTO.getDescription());
        transaction.setType(transactionRequestDTO.getType());
        transaction.setTransactionDate(transactionRequestDTO.getTransactionDate());
        transaction.setUser(user);
        transactionRepository.save(transaction);
        TransactionResponseDTO transactionResponseDTO = new TransactionResponseDTO();
        transactionResponseDTO.setTransactionId(transaction.getTransactionId());
        transactionResponseDTO.setAmount(transaction.getAmount());
        transactionResponseDTO.setDescription(transaction.getDescription());
        transactionResponseDTO.setType(transaction.getType());
        transactionResponseDTO.setTransactionDate(transaction.getTransactionDate());
        transactionResponseDTO.setStatus(transaction.getStatus());

        return transactionResponseDTO;
    }

//    public Transaction findTransactionById(long transactionId, long userId) {
//        Transaction transaction = transactionRepository.findById(transactionId).orElseThrow(() -> new TransactionException("Transaction Not Found"));
//        validateOwnership(transaction, userId);
//        return transaction;
//    }
    public TransactionResponseDTO findTransactionById(long transactionId, long userId) {
        Transaction transaction = transactionRepository.findById(transactionId).orElseThrow(() -> new TransactionException("Transaction Not Found"));
        validateOwnership(transaction, userId);
        TransactionResponseDTO transactionResponseDTO = new TransactionResponseDTO();
        transactionResponseDTO.setTransactionId(transaction.getTransactionId());
        transactionResponseDTO.setAmount(transaction.getAmount());
        transactionResponseDTO.setDescription(transaction.getDescription());
        transactionResponseDTO.setType(transaction.getType());
        transactionResponseDTO.setTransactionDate(transaction.getTransactionDate());
        transactionResponseDTO.setStatus(transaction.getStatus());
        return transactionResponseDTO;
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
public TransactionResponseDTO updateTransaction(
        long transactionId,
        long userId,
        TransactionUpdateDTO transactionUpdateDTO) {

    Transaction transaction = transactionRepository.findById(transactionId)
            .orElseThrow(() -> new TransactionException("Transaction Not Found"));

    validateOwnership(transaction, userId);

    if (transactionUpdateDTO.getAmount() != null) {
        transaction.setAmount(transactionUpdateDTO.getAmount());
    }

    if (transactionUpdateDTO.getDescription() != null) {
        transaction.setDescription(transactionUpdateDTO.getDescription());
    }

    if (transactionUpdateDTO.getType() != null) {
        transaction.setType(transactionUpdateDTO.getType());
    }

    if (transactionUpdateDTO.getTransactionDate() != null) {
        transaction.setTransactionDate(transactionUpdateDTO.getTransactionDate());
    }

    TransactionResponseDTO transactionResponseDTO = new TransactionResponseDTO();

    transactionResponseDTO.setTransactionId(transaction.getTransactionId());
    transactionResponseDTO.setAmount(transaction.getAmount());
    transactionResponseDTO.setDescription(transaction.getDescription());
    transactionResponseDTO.setType(transaction.getType());
    transactionResponseDTO.setTransactionDate(transaction.getTransactionDate());
    transactionResponseDTO.setStatus(transaction.getStatus());

    return transactionResponseDTO;
}

    @Transactional
    public void deleteTransaction(long transactionId,long userId)
    {
        Transaction transaction = transactionRepository.findById(transactionId).orElseThrow(() -> new TransactionException("Transaction Not Found"));
        validateOwnership(transaction, userId);
        transactionRepository.delete(transaction);
    }


//    public List<Transaction> getAllTransaction(long userId) {
//       User user= userRepository.findById(userId).orElseThrow(()->new UserException("User Not Found"));
//
//     List<Transaction> findByUser_UserId(long userId);
//       return user.getTransactions();
//    }
    public List<TransactionResponseDTO> getAllTransaction(long userId) {
        User user= userRepository.findById(userId).orElseThrow(()->new UserException("User Not Found"));

        List<Transaction> transactions = user.getTransactions();
        List<TransactionResponseDTO> transactionResponseDTOS = new ArrayList<>();
        for(Transaction t: transactions){
            TransactionResponseDTO transactionResponseDTO = new TransactionResponseDTO();
            transactionResponseDTO.setTransactionId(t.getTransactionId());
            transactionResponseDTO.setAmount(t.getAmount());
            transactionResponseDTO.setDescription(t.getDescription());
            transactionResponseDTO.setType(t.getType());
            transactionResponseDTO.setTransactionDate(t.getTransactionDate());
            transactionResponseDTO.setStatus(t.getStatus());

            transactionResponseDTOS.add(transactionResponseDTO);

        }
        return transactionResponseDTOS;
    }
    @Transactional
    public TransactionResponseDTO reopenTransaction(long transactionId,long userId){

        Transaction transaction= transactionRepository.findById(transactionId).orElseThrow(()->new TransactionException("Transaction Not Found"));
        validateOwnership(transaction,userId);
        if(transaction.getStatus()== TransactionStatus.COMPLETED){
            transaction.setStatus(TransactionStatus.UPCOMING);
        }
        TransactionResponseDTO transactionResponseDTO = new TransactionResponseDTO();
        transactionResponseDTO.setTransactionId(transaction.getTransactionId());
        transactionResponseDTO.setAmount(transaction.getAmount());
        transactionResponseDTO.setDescription(transaction.getDescription());
        transactionResponseDTO.setType(transaction.getType());
        transactionResponseDTO.setTransactionDate(transaction.getTransactionDate());
        transactionResponseDTO.setStatus(transaction.getStatus());

        return transactionResponseDTO;
    }
    @Transactional
    public TransactionResponseDTO completeTransaction(long transactionId,long userId){

        Transaction transaction= transactionRepository.findById(transactionId).orElseThrow(()->new TransactionException("Transaction Not Found"));
        validateOwnership(transaction,userId);
        if(transaction.getStatus()== TransactionStatus.UPCOMING){
            transaction.setStatus(TransactionStatus.COMPLETED);
        }
        TransactionResponseDTO transactionResponseDTO = new TransactionResponseDTO();
        transactionResponseDTO.setTransactionId(transaction.getTransactionId());
        transactionResponseDTO.setAmount(transaction.getAmount());
        transactionResponseDTO.setDescription(transaction.getDescription());
        transactionResponseDTO.setType(transaction.getType());
        transactionResponseDTO.setTransactionDate(transaction.getTransactionDate());
        transactionResponseDTO.setStatus(transaction.getStatus());
        return transactionResponseDTO;

    }
}