package com.tja.bank.controller;

import com.itextpdf.text.DocumentException;
import com.tja.bank.entiy.Transaction;
import com.tja.bank.service.BankStatement;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileNotFoundException;
import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/bankStatement")
@RestController
public class TransactionController {

    private final BankStatement bankStatement;

    @GetMapping
    public List<Transaction> generateBankStatement(String accountNumber, String beginDate, String endDate) throws DocumentException, FileNotFoundException {
        return bankStatement.getStatement
                (accountNumber, beginDate, endDate);
    }
}
