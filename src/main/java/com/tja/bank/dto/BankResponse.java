package com.tja.bank.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "BankResponse", description = "Standard response returned for all banking operations")
public class BankResponse {

    @Schema(
            description = "Response code indicating the result of the operation",
            example = "200",
            required = true
    )
    private String responseCode;

    @Schema(
            description = "Detailed message describing the result of the operation",
            example = "Account created successfully",
            required = true
    )
    private String responseMessage;

    @Schema(
            description = "Information about the account affected by the operation",
            required = false
    )
    private AccountInfo accountInfo;
}
