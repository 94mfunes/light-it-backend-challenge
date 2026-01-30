package com.backend.challenge.patientregistration.service.mapper;

import com.backend.challenge.patientregistration.model.PatientEntity;
import com.backend.challenge.patientregistration.service.dto.Patient;
import org.springframework.stereotype.Component;

@Component
public class PatientMapper {


    public PatientEntity toEntity(Patient patient) {
        return PatientEntity.builder()
                .id(patient.getId())
                .name(patient.getName())
                .email(patient.getEmail())
                .countryCode(patient.getCountryCode())
                .phoneNumber(patient.getPhoneNumber())
                .documentPhotoBase64(patient.getDocumentPhotoBase64())
                .emailConfirmationStatus(patient.getEmailConfirmationStatus())
                .confirmationEmailSentAt(patient.getConfirmationEmailSentAt())
                .createdAt(patient.getCreatedAt())
                .updatedAt(patient.getUpdatedAt())
                .build();
    }


    public Patient toPatient(PatientEntity entity) {
        return Patient.builder()
                .id(entity.getId())
                .name(entity.getName())
                .email(entity.getEmail())
                .countryCode(entity.getCountryCode())
                .phoneNumber(entity.getPhoneNumber())
                .documentPhotoBase64(entity.getDocumentPhotoBase64())
                .emailConfirmationStatus(entity.getEmailConfirmationStatus())
                .confirmationEmailSentAt(entity.getConfirmationEmailSentAt())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}