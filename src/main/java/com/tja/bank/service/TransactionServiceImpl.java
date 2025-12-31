package com.tja.bank.service;

import com.tja.bank.Status;
import com.tja.bank.dto.TransactionDto;
import com.tja.bank.entiy.Transaction;
import com.tja.bank.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@RequiredArgsConstructor
@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;

    @Override
    public void saveTransaction(TransactionDto transactionDTO) {
        Transaction transaction = Transaction.builder()
                .transactionType(transactionDTO.getTransactionType())
                .amount(transactionDTO.getAmount())
                .status(String.valueOf(Status.SUCCESS))
                .accountNumber(transactionDTO.getAccountNumber())
                .createdAt(transactionDTO.getCreatedAt())
                .modifiedAt(transactionDTO.getModifiedAt())
                .build();
        transactionRepository.save(transaction);
        log.info("Transaction Saved Successfully...");
    }
}
