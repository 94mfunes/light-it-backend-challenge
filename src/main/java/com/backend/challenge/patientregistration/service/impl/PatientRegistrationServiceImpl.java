package com.backend.challenge.patientregistration.service.impl;

import com.backend.challenge.patientregistration.exception.ConflictException;
import com.backend.challenge.patientregistration.exception.NotFoundException;
import com.backend.challenge.patientregistration.model.PatientEntity;
import com.backend.challenge.patientregistration.repository.PatientRepository;
import com.backend.challenge.patientregistration.service.PatientEmailService;
import com.backend.challenge.patientregistration.service.PatientRegistrationService;
import com.backend.challenge.patientregistration.service.dto.Patient;
import com.backend.challenge.patientregistration.service.mapper.PatientMapper;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
@RequiredArgsConstructor
public class PatientRegistrationServiceImpl implements PatientRegistrationService {

    private final PatientRepository repository;
    private final PatientMapper mapper;
    private final PatientEmailService patientEmailService;

    @Override
    public Patient register(Patient patient) {

        boolean existsPatientWithEmail =
                repository.existsByEmail(patient.getEmail());

        boolean existsPatientWithPhone =
                repository.existsByCountryCodeAndPhoneNumber(
                        patient.getCountryCode(),
                        patient.getPhoneNumber()
                );

        if (existsPatientWithEmail) {
            throw new ConflictException(
                    "Patient with email '" + patient.getEmail() + "' already exists"
            );
        }

        if (existsPatientWithPhone) {
            throw new ConflictException(
                    "Patient with phone '" +
                            patient.getCountryCode() + patient.getPhoneNumber() +
                            "' already exists"
            );
        }

        PatientEntity saved = repository.save(
                mapper.toEntity(patient)
        );

        patientEmailService.sendConfirmationEmail(saved);

        return mapper.toPatient(saved);
    }

    @Override
    public Patient getById(UUID id) {
        return repository.findById(id)
                .map(mapper::toPatient)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Patient with id '" + id + "' not found"
                        )
                );
    }

    @Override
    public Page<Patient> getAll(int page, int size) {
        return repository
                .findAll(PageRequest.of(page, size))
                .map(mapper::toPatient);
    }

    @Override
    public void deleteById(UUID id) {

        PatientEntity patient =
                repository.findById(id)
                        .orElseThrow(() ->
                                new NotFoundException(
                                        "Patient with id '" + id + "' not found"
                                )
                        );

        repository.delete(patient);
    }
}