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
@Schema(name = "TransferRequest", description = "Request payload to transfer money from one account to another")
public class TransferRequest {

    @Schema(
            description = "Account number from which the amount will be debited",
            example = "1234567890",
            required = true
    )
    private String sourceAccountNumber;

    @Schema(
            description = "Account number to which the amount will be credited",
            example = "0987654321",
            required = true
    )
    private String destinationAccountNumber;

    @Schema(
            description = "Amount to be transferred",
            example = "500.00",
            required = true
    )
    private BigDecimal amount;
}
