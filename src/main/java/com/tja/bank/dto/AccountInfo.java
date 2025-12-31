package com.tja.bank.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "AccountInfo", description = "Information about a user's bank account")
public class AccountInfo {

    @Schema(
            description = "The unique account number assigned to the user",
            example = "1234567890",
            required = true
    )
    private String accountNumber;

    @Schema(
            description = "Current balance of the user's account",
            example = "1500.75",
            required = true
    )
    private BigDecimal accountBalance;

    @Schema(
            description = "Full name of the account holder",
            example = "John Doe",
            required = true
    )
    private String accountName;
}
