package com.backend.challenge.patientregistration.controller;

import com.backend.challenge.patientregistration.controller.dto.PageResponse;
import com.backend.challenge.patientregistration.controller.dto.PatientRegistrationRequest;
import com.backend.challenge.patientregistration.controller.dto.PatientRegistrationResponse;
import com.backend.challenge.patientregistration.controller.mapper.PatientRequestMapper;
import com.backend.challenge.patientregistration.controller.mapper.PatientResponseMapper;
import com.backend.challenge.patientregistration.service.PatientRegistrationService;
import com.backend.challenge.patientregistration.service.dto.Patient;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class PatientRegistrationController implements PatientRegistrationApi {

    private final PatientRegistrationService service;
    private final PatientRequestMapper requestMapper;
    private final PatientResponseMapper responseMapper;

    @Override
    public ResponseEntity<PatientRegistrationResponse> register(
            PatientRegistrationRequest request
    ) {

        Patient patient = requestMapper.toPatient(request);


        Patient created = service.register(patient);

        return ResponseEntity
                .created(URI.create("/patients/" + created.getId()))
                .body(responseMapper.toResponse(created));
    }

    @Override
    public ResponseEntity<PatientRegistrationResponse> getById(UUID id) {
        Patient patient = service.getById(id);
        return ResponseEntity.ok(responseMapper.toResponse(patient));
    }

    @Override
    public ResponseEntity<PageResponse<PatientRegistrationResponse>> getAll(
            int page,
            int size
    ) {
        Page<Patient> patientPage = service.getAll(page, size);

        PageResponse<PatientRegistrationResponse> response =
                PageResponse.<PatientRegistrationResponse>builder()
                        .items(
                                patientPage
                                        .map(responseMapper::toResponse)
                                        .toList()
                        )
                        .page(patientPage.getNumber())
                        .size(patientPage.getSize())
                        .totalItems(patientPage.getTotalElements())
                        .totalPages(patientPage.getTotalPages())
                        .build();

        return ResponseEntity.ok(response);
    }
    @Override
    public ResponseEntity<Void> deleteById(UUID id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}