package com.ex.expensetracker.service;

import com.ex.expensetracker.dao.TransactionRepository;
import com.ex.expensetracker.entity.Transaction;
import com.ex.expensetracker.exception.TransactionNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public Transaction addTransaction(Transaction transaction){
        return transactionRepository.save(transaction);
    }

    public Transaction findTransactionById(long id){
        return transactionRepository.findById(id).orElseThrow(()-> new TransactionNotFoundException("Transaction Not Found"));
    }

    @Transactional
    public Transaction updateTransaction(long id, Transaction updatedTransaction){
        Transaction transaction =transactionRepository.findById(id).orElseThrow(()->new TransactionNotFoundException("Transaction Not Found"));
        if(updatedTransaction.getAmount()!=null){
            transaction.setAmount(updatedTransaction.getAmount());
        }

        if(updatedTransaction.getDescription()!=null) {
            transaction.setDescription(updatedTransaction.getDescription());
        }
        if(updatedTransaction.getType()!=null) {
            transaction.setType(updatedTransaction.getType());
        }
        if(updatedTransaction.getTransactionDate()!=null) {
            transaction.setTransactionDate(updatedTransaction.getTransactionDate());
        }
        return transaction;
    }
    @Transactional
    public void deleteTransaction(long id) {
        Transaction transaction =transactionRepository.findById(id).orElseThrow(()->new TransactionNotFoundException("Transaction Not Found"));
        transactionRepository.delete(transaction);
    }


    public List<Transaction> getAllTransaction(){
         List<Transaction> list= transactionRepository.findAll();
         return list;
    }

}
