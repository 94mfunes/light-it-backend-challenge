package com.backend.challenge.patientregistration.controller.mapper;

import com.backend.challenge.patientregistration.controller.dto.PatientRegistrationRequest;
import com.backend.challenge.patientregistration.extensions.EmailConfirmationStatus;
import com.backend.challenge.patientregistration.service.dto.Patient;
import org.springframework.stereotype.Component;

@Component
public class PatientRequestMapper {

    public Patient toPatient(PatientRegistrationRequest request) {
        return Patient.builder()
                .name(request.getName())
                .email(request.getEmail())
                .countryCode(request.getCountryCode())
                .phoneNumber(request.getPhoneNumber())
                .documentPhotoBase64(request.getDocumentPhotoBase64())
                .emailConfirmationStatus(EmailConfirmationStatus.MAIL_PENDING)
                .build();
    }
}