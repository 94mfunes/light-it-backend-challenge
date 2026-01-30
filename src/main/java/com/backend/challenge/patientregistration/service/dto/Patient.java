package com.backend.challenge.patientregistration.service.dto;

import com.backend.challenge.patientregistration.extensions.EmailConfirmationStatus;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Patient {

    private UUID id;

    private String name;
    private String email;

    private String countryCode;
    private String phoneNumber;

    private String documentPhotoBase64;

    private EmailConfirmationStatus emailConfirmationStatus;
    private Instant confirmationEmailSentAt;

    private Instant createdAt;
    private Instant updatedAt;


}