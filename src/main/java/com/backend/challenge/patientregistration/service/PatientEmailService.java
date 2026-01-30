package com.backend.challenge.patientregistration.service;


import com.backend.challenge.patientregistration.model.PatientEntity;

public interface PatientEmailService {

    void sendConfirmationEmail(PatientEntity patient);
}