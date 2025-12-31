package com.tja.bank.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "UserRequest", description = "Request payload to create a new user account")
public class UserRequest {

    @Schema(description = "Unique identifier of the user", example = "1", required = false)
    private Long id;

    @Schema(description = "First name of the user", example = "John", required = true)
    private String firstName;

    @Schema(description = "Last name of the user", example = "Doe", required = true)
    private String lastName;

    @Schema(description = "Other name or middle name of the user", example = "Michael")
    private String otherName;

    @Schema(description = "Gender of the user", example = "Male")
    private String gender;

    @Schema(description = "Residential address of the user", example = "123 Main Street, City, Country")
    private String address;

    @Schema(description = "State of origin of the user", example = "California")
    private String stateOfOrigin;

    @Schema(description = "Email address of the user", example = "john.doe@example.com", required = true)
    private String email;

    @Schema(description = "Primary phone number of the user", example = "+1234567890", required = true)
    private String phoneNumber;

    @Schema(description = "Alternative phone number of the user", example = "+0987654321")
    private String alternativePhoneNumber;

    @Schema(description = "Account creation timestamp", example = "2025-12-30T10:15:30")
    private LocalDateTime createdAt;

    @Schema(description = "Account last updated timestamp", example = "2025-12-30T10:15:30")
    private LocalDateTime updatedAt;
}
