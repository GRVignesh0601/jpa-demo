package com.tja.bank.service;

import com.tja.bank.Status;
import com.tja.bank.TransactionType;
import com.tja.bank.dto.*;
import com.tja.bank.entiy.User;
import com.tja.bank.repository.UserRepository;
import com.tja.bank.util.AccountUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final EmailDetailsService emailDetailsService;
    private final TransactionService transactionService;

    @Value("${balance.enquiry}")
    private String BALANCE_ENQUIRY;
    @Value("${insufficient.balance}")
    private String INSUFFICIENT_BALANCE;
    @Value("${insufficient.balance.code}")
    private String INSUFFICIENT_BALANCE_CODE;


    @Override
    public BankResponse createdAccount(UserRequest userRequest) {
        if (userRepository.existsByEmail(userRequest.getEmail())) {
            return BankResponse.builder()
                    .responseCode(AccountUtils.ACCOUNT_EXISTS_CODE)
                    .responseMessage(AccountUtils.ACCOUNT_EXISTS_MESSAGE)
                    .accountInfo(null).build();
        }
        User newUser = User.builder()
                .id(userRequest.getId())
                .firstName(userRequest.getFirstName())
                .lastName(userRequest.getLastName())
                .otherName(userRequest.getOtherName())
                .gender(userRequest.getGender())
                .address(userRequest.getAddress())
                .stateOfOrigin(userRequest.getStateOfOrigin())
                .accountNumber(AccountUtils.generateRandomNumber())
                .accountBalance(BigDecimal.ZERO)
                .email(userRequest.getEmail())
                .phoneNumber(userRequest.getPhoneNumber())
                .alternativePhoneNumber(userRequest.getAlternativePhoneNumber())
                .createdAt(userRequest.getCreatedAt())
                .updatedAt(userRequest.getUpdatedAt())
                .status("ACTIVE")
                .build();
        User savedUser = userRepository.save(newUser);
        //email service
        EmailDetails emailDetails = EmailDetails.builder()
                .recipient(savedUser.getEmail())
                .subject("Your Bank Account Has Been Successfully Created")
                .messageBody("Dear " + savedUser.getFirstName() + " " + savedUser.getLastName() + ",\n" +
                        "\n" +
                        "We are pleased to inform you that your bank account has been successfully created with us.\n" +
                        "\n" +
                        "Your account is now active and ready to be used for transactions, payments, and other banking services. Account number: " +
                        savedUser.getAccountNumber())
                .sendCcTo("reddynarendra7779@gmail.com")
                .build();

        emailDetailsService.sendEmailDetails(emailDetails);
        return BankResponse.builder()
                .responseCode(AccountUtils.ACCOUNT_SUCESSFULL_CODE)
                .responseMessage(AccountUtils.ACCOUNT_SUCESSFULL_MESSAGE)
                .accountInfo(AccountInfo.builder()
                        .accountNumber(savedUser.getAccountNumber())
                        .accountName(savedUser.getFirstName() + " " + savedUser.getLastName() + " " + savedUser.getOtherName())
                        .accountBalance(savedUser.getAccountBalance())
                        .build()).build();
    }

    @Override
    public BankResponse balanceEnquiry(EnquiryRequest enquiryRequest) {
        Boolean findAccountNumber = userRepository.existsByAccountNumber(enquiryRequest.getAccountNumber());
        if (!findAccountNumber) {
            return BankResponse.builder()
                    .responseCode(AccountUtils.ACCOUNT_EXISTS_CODE)
                    .responseMessage(BALANCE_ENQUIRY)
                    .accountInfo(null)
                    .build();
        }
        User user = userRepository.findByAccountNumber(enquiryRequest.getAccountNumber());
        return BankResponse.builder()
                .responseCode(AccountUtils.ACCOUNT_SUCESSFULL_CODE)
                .responseMessage(AccountUtils.ACCOUNT_SUCESSFULL_MESSAGE)
                .accountInfo(AccountInfo.builder()
                        .accountBalance(user.getAccountBalance())
                        .accountName((user.getFirstName() + " " + user.getLastName()))
                        .accountNumber(user.getAccountNumber())
                        .build())
                .build();
    }

    @Override
    public String nameEnquiry(EnquiryRequest enquiryRequest) {

        Boolean accountNumber = userRepository.existsByAccountNumber(enquiryRequest.getAccountNumber());
        if (!accountNumber) {
            return BALANCE_ENQUIRY;
        }
        User user = userRepository.findByAccountNumber(enquiryRequest.getAccountNumber());
        return user.getFirstName() + " " + user.getLastName() + " " + user.getOtherName();
    }

    @Transactional
    @Override
    public BankResponse creditAccount(CreditDebitRequest creditDebitRequest) {
        Boolean isAccountExists = userRepository.existsByAccountNumber(creditDebitRequest.getAccountNumber());
        if (!isAccountExists) {
            return BankResponse.builder()
                    .responseCode(AccountUtils.ACCOUNT_EXISTS_CODE)
                    .responseMessage(AccountUtils.ACCOUNT_EXISTS_MESSAGE)
                    .accountInfo(null)
                    .build();
        }
        User foundUser = userRepository.findByAccountNumber(creditDebitRequest.getAccountNumber());
        foundUser.setAccountBalance(foundUser.getAccountBalance().add(creditDebitRequest.getAmount()));
        userRepository.save(foundUser);

        //transaction Credit
        TransactionDto transactionDto = TransactionDto.builder()
                .accountNumber(foundUser.getAccountNumber())
                .transactionType(String.valueOf(TransactionType.CREDIT))
                .status(String.valueOf(Status.SUCCESS))
                .amount(creditDebitRequest.getAmount())
                .createdAt(foundUser.getCreatedAt())
                .modifiedAt(foundUser.getUpdatedAt())
                .build();
        transactionService.saveTransaction(transactionDto);

        return BankResponse.builder()
                .responseCode(AccountUtils.ACCOUNT_SUCESSFULL_CODE)
                .responseMessage(AccountUtils.ACCOUNT_SUCESSFULL_MESSAGE)
                .accountInfo(AccountInfo.builder()
                        .accountName(foundUser.getFirstName() + " " + foundUser.getLastName() + " " + foundUser.getOtherName())
                        .accountBalance(foundUser.getAccountBalance())
                        .accountNumber(creditDebitRequest.getAccountNumber())
                        .build()).build();
    }

    @Override
    public BankResponse debitAccount(CreditDebitRequest creditDebitRequest) {
        Boolean accountNumberExists = userRepository.existsByAccountNumber(creditDebitRequest.getAccountNumber());
        if (!accountNumberExists) {
            return BankResponse.builder()
                    .responseCode(AccountUtils.ACCOUNT_EXISTS_CODE)
                    .responseMessage(AccountUtils.ACCOUNT_EXISTS_MESSAGE)
                    .accountInfo(null).build();
        }
        User debitUser = userRepository.findByAccountNumber(creditDebitRequest.getAccountNumber());
        BigDecimal availableAmount = debitUser.getAccountBalance();
        BigDecimal debitAmount = creditDebitRequest.getAmount();
        if ((availableAmount.compareTo(debitAmount) < 0)) {
            return BankResponse.builder()
                    .responseCode(AccountUtils.ACCOUNT_EXISTS_CODE)
                    .responseMessage(AccountUtils.ACCOUNT_EXISTS_MESSAGE)
                    .accountInfo(null).build();
        }
        debitUser.setAccountBalance(debitUser.getAccountBalance().subtract(creditDebitRequest.getAmount()));
        userRepository.save(debitUser);
        //transaction Debit
        TransactionDto transactionDto = TransactionDto.builder()
                .accountNumber(debitUser.getAccountNumber())
                .transactionType(String.valueOf(TransactionType.DEBIT))
                .status(String.valueOf(Status.SUCCESS))
                .amount(creditDebitRequest.getAmount())
                .createdAt(debitUser.getCreatedAt())
                .modifiedAt(debitUser.getUpdatedAt())
                .build();
        transactionService.saveTransaction(transactionDto);
        return BankResponse.builder()
                .responseCode(AccountUtils.ACCOUNT_SUCESSFULL_CODE)
                .responseMessage(AccountUtils.ACCOUNT_SUCESSFULL_MESSAGE)
                .accountInfo(AccountInfo.builder()
                        .accountName(debitUser.getFirstName() + " " + debitUser.getLastName() + " " + debitUser.getOtherName())
                        .accountBalance(debitUser.getAccountBalance())
                        .accountNumber(creditDebitRequest.getAccountNumber())
                        .build()).build();
    }

    @Transactional
    @Override
    public BankResponse transferAmount(TransferRequest request) {
        Boolean destinationAmount = userRepository.existsByAccountNumber(request.getDestinationAccountNumber());
        if (!destinationAmount) {
            return BankResponse.builder()
                    .responseCode(AccountUtils.ACCOUNT_EXISTS_CODE)
                    .responseMessage(AccountUtils.ACCOUNT_EXISTS_MESSAGE)
                    .accountInfo(null).build();
        }
        User sourceAccountUser = userRepository.findByAccountNumber(request.getSourceAccountNumber());
        if (request.getAmount().compareTo(sourceAccountUser.getAccountBalance()) > 0) {
            return BankResponse.builder()
                    .responseCode(INSUFFICIENT_BALANCE_CODE)
                    .responseMessage(INSUFFICIENT_BALANCE)
                    .accountInfo(null).build();
        }

        // Debit the source account
        sourceAccountUser.setAccountBalance(sourceAccountUser.getAccountBalance().subtract(request.getAmount()));
        userRepository.save(sourceAccountUser);

        // Save debit transaction
        TransactionDto debitTransaction = TransactionDto.builder()
                .accountNumber(sourceAccountUser.getAccountNumber())
                .transactionType(String.valueOf(TransactionType.DEBIT))
                .status(String.valueOf(Status.SUCCESS))
                .amount(request.getAmount())
                .modifiedAt(sourceAccountUser.getUpdatedAt())
                .createdAt(sourceAccountUser.getCreatedAt())
                .build();
        transactionService.saveTransaction(debitTransaction);

        // Credit the destination account
        User destinationAccountUser = userRepository.findByAccountNumber(request.getDestinationAccountNumber());
        destinationAccountUser.setAccountBalance(destinationAccountUser.getAccountBalance().add(request.getAmount()));
        userRepository.save(destinationAccountUser);

        // Save credit transaction
        TransactionDto creditTransaction = TransactionDto.builder()
                .accountNumber(destinationAccountUser.getAccountNumber())
                .transactionType(String.valueOf(TransactionType.CREDIT))
                .status(String.valueOf(Status.SUCCESS))
                .amount(request.getAmount())
                .modifiedAt(destinationAccountUser.getUpdatedAt())
                .createdAt(destinationAccountUser.getCreatedAt())
                .build();
        transactionService.saveTransaction(creditTransaction);

        // Optional: send emails for debit and credit notifications
        EmailDetails debitEmailDetails = EmailDetails.builder()
                .subject("Debit Alert!..💳")
                .recipient(sourceAccountUser.getEmail())
                .messageBody("Dear Customer,\n" +
                        "₹" + request.getAmount() + " has been debited from your account " + request.getSourceAccountNumber() + " on " + LocalDateTime.now() + ".\n" +
                        "Available Balance: ₹" + sourceAccountUser.getAccountBalance() + ".\n" +
                        "Thank you for banking with us.")
                .sendCcTo("varanasivpr@gmail.com").build();
        emailDetailsService.sendEmailDetails(debitEmailDetails);

        EmailDetails creditEmailDetails = EmailDetails.builder()
                .subject("Credit Alert!..💳")
                .recipient(destinationAccountUser.getEmail())
                .messageBody("Dear Customer,\n" +
                        "₹" + request.getAmount() + " has been successfully credited to your account " + request.getDestinationAccountNumber() + " on " + LocalDateTime.now() + ".\n" +
                        "Available Balance: ₹" + destinationAccountUser.getAccountBalance() + ".\n" +
                        "Thank you for banking with us.")
                .sendCcTo("varanasivpr@gmail.com").build();
        emailDetailsService.sendEmailDetails(creditEmailDetails);

        return BankResponse.builder()
                .responseCode(AccountUtils.ACCOUNT_SUCESSFULL_CODE)
                .responseMessage(AccountUtils.ACCOUNT_SUCESSFULL_MESSAGE)
                .accountInfo(AccountInfo.builder()
                        .accountName(destinationAccountUser.getFirstName() + " " + destinationAccountUser.getLastName() + " " + destinationAccountUser.getOtherName())
                        .accountBalance(destinationAccountUser.getAccountBalance())
                        .accountNumber(destinationAccountUser.getAccountNumber())
                        .build()).build();
    }
}
