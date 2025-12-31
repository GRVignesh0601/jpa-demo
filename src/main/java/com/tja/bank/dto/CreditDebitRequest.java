package com.tja.bank.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(name = "CreditDebitRequest", description = "Request payload to credit or debit a specific account")
public class CreditDebitRequest {

    @Schema(
            description = "The account number to credit or debit",
            example = "1234567890",
            required = true
    )
    private String accountNumber;

    @Schema(
            description = "Amount to be credited or debited",
            example = "500.00",
            required = true
    )
    private BigDecimal amount;
}
