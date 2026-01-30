package com.backend.challenge.patientregistration.service;

import com.backend.challenge.patientregistration.service.dto.Patient;
import org.springframework.data.domain.Page;

import java.util.UUID;

public interface PatientRegistrationService {

    Patient register(Patient patient);
    Patient getById(UUID id);
    Page<Patient> getAll(int page, int size);
    void deleteById(UUID id);


}