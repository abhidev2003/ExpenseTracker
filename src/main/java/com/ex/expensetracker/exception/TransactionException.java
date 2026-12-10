package com.ex.expensetracker.exception;

public class TransactionException extends RuntimeException{
    public TransactionException(String message){
        super(message);
    }
}
