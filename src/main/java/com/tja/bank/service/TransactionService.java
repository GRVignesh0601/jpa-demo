package com.tja.bank.service;

import com.tja.bank.dto.TransactionDto;
import com.tja.bank.entiy.Transaction;

public interface TransactionService {
    void saveTransaction(TransactionDto transactionDTO);
}
