package com.ex.expensetracker.service;

import com.ex.expensetracker.dao.TransactionRepository;
import com.ex.expensetracker.entity.Transaction;
import com.ex.expensetracker.exception.TransactionNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
    


}
