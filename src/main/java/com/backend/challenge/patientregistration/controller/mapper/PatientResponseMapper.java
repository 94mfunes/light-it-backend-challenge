package com.backend.challenge.patientregistration.controller.mapper;

import com.backend.challenge.patientregistration.controller.dto.PatientRegistrationResponse;
import com.backend.challenge.patientregistration.service.dto.Patient;
import org.springframework.stereotype.Component;

@Component
public class PatientResponseMapper {

    public PatientRegistrationResponse toResponse(Patient patient) {
        return PatientRegistrationResponse.builder()
                .id(patient.getId())
                .name(patient.getName())
                .email(patient.getEmail())
                .phone(patient.getCountryCode() + patient.getPhoneNumber())
                .emailConfirmationStatus(patient.getEmailConfirmationStatus())
                .build();
    }
}