package com.backend.challenge.patientregistration.controller.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientRegistrationRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "Country code is required")
    @Pattern(
            regexp = "^\\+[0-9]{1,3}$",
            message = "Country code must start with '+' and contain 1 to 3 digits (e.g. +598)"
    )
    private String countryCode;

    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^[0-9]{6,10}$",
            message = "Phone number must contain 6 to 10 digits"
    )
    private String phoneNumber;

    @NotBlank(message = "Document photo is required")
    private String documentPhotoBase64;

}