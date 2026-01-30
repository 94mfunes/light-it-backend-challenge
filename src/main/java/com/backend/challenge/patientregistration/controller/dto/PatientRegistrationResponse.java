package com.backend.challenge.patientregistration.controller.dto;

import com.backend.challenge.patientregistration.extensions.EmailConfirmationStatus;
import lombok.*;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientRegistrationResponse {

    private UUID id;
    private String name;
    private String email;
    private String phone;
    private EmailConfirmationStatus emailConfirmationStatus;

}