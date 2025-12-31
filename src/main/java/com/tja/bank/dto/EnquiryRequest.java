package com.tja.bank.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(name = "EnquiryRequest", description = "Request payload to retrieve information about a specific account")
public class EnquiryRequest {

    @Schema(
            description = "The account number for which the enquiry is made",
            example = "1234567890",
            required = true
    )
    private String accountNumber;
}
