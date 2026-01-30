package com.backend.challenge.patientregistration.repository;

import com.backend.challenge.patientregistration.model.PatientEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface PatientRepository extends JpaRepository<PatientEntity, UUID> {
    boolean existsByEmail(String email);
    boolean existsByCountryCodeAndPhoneNumber(String countryCode, String phoneNumber);
}