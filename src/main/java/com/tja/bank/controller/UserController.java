package com.tja.bank.controller;

import com.tja.bank.dto.*;
import com.tja.bank.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "User Account Management APIs",
        description = "APIs for creating accounts, balance enquiry, credit/debit, and transfers")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    // Create a new user account
    @Operation(
            summary = "Create New User Account",
            description = "Creates a new user and assigns a bank account"
    )
    @ApiResponse(
            responseCode = "201",
            description = "User account created successfully"
    )
    @PostMapping
    public BankResponse createAccount(@RequestBody UserRequest userRequest) {
        return userService.createdAccount(userRequest);
    }

    // Balance Enquiry
    @Operation(
            summary = "Balance Enquiry",
            description = "Retrieves the account balance for the given account number"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Account balance retrieved successfully"
    )
    @PostMapping("/balanceEnquiry")
    public BankResponse balanceEnquiry(@RequestBody EnquiryRequest enquiryRequest) {
        return userService.balanceEnquiry(enquiryRequest);
    }

    // Name Enquiry
    @Operation(
            summary = "Name Enquiry",
            description = "Retrieves the account holder's name using the account number"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Account holder name retrieved successfully"
    )
    @PostMapping("/nameEnquiry")
    public String nameEnquiry(@RequestBody EnquiryRequest enquiryRequest) {
        return userService.nameEnquiry(enquiryRequest);
    }

    // Credit Amount
    @Operation(
            summary = "Credit Amount",
            description = "Deposits the specified amount into the given account number"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Amount credited successfully"
    )
    @PostMapping("/credit")
    public BankResponse creditAmount(@RequestBody CreditDebitRequest request) {
        return userService.creditAccount(request);
    }

    // Debit Amount
    @Operation(
            summary = "Debit Amount",
            description = "Withdraws the specified amount from the given account number"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Amount debited successfully"
    )
    @PostMapping("/debit")
    public BankResponse debitAmount(@RequestBody CreditDebitRequest request) {
        return userService.debitAccount(request);
    }

    // Transfer Amount
    @Operation(
            summary = "Transfer Amount",
            description = "Transfers money from a source account number to a destination account number"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Amount transferred successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid account number or request data"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Account not found"
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Insufficient account balance"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error"
            )
    })
    @PostMapping("/transfer")
    public BankResponse transferAmount(@RequestBody TransferRequest request) {
        return userService.transferAmount(request);
    }
}
