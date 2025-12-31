package com.tja.bank.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(name = "EmailDetails", description = "Details required to send an email")
public class EmailDetails {

    @Schema(description = "Recipient email address", example = "user@example.com", required = true)
    private String recipient;

    @Schema(description = "Body of the email", example = "Your account has been credited with $100.", required = true)
    private String messageBody;

    @Schema(description = "Subject of the email", example = "Account Credit Alert", required = true)
    private String subject;

    @Schema(description = "Attachment file path or URL, if any", example = "/files/report.pdf")
    private String attachment;

    @Schema(description = "Email addresses to send CC", example = "cc@example.com")
    private String sendCcTo;
}
