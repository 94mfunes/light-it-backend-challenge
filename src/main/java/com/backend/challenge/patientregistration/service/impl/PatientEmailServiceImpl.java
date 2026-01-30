package com.backend.challenge.patientregistration.service.impl;




import com.backend.challenge.patientregistration.extensions.EmailConfirmationStatus;
import com.backend.challenge.patientregistration.feign.BrevoClient;
import com.backend.challenge.patientregistration.feign.dto.BrevoSendEmailRequest;
import com.backend.challenge.patientregistration.model.PatientEntity;
import com.backend.challenge.patientregistration.repository.PatientRepository;
import com.backend.challenge.patientregistration.service.PatientEmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.retry.support.RetrySynchronizationManager;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;
@Slf4j
@Service
@RequiredArgsConstructor
public class PatientEmailServiceImpl implements PatientEmailService {

    private final BrevoClient brevoClient;
    private final PatientRepository patientRepository;

    @Value("${brevo.sender-email}")
    private String senderEmail;

    @Override
    @Async
    @Retryable(
            retryFor = Exception.class,
            maxAttempts = 5,
            backoff = @Backoff(delay = 2000, multiplier = 2)
    )
    public void sendConfirmationEmail(PatientEntity patient) {

        log.info(
                "Sending confirmation email (patientId={}, attempt={})",
                patient.getId(),
                RetrySynchronizationManager.getContext() != null
                        ? RetrySynchronizationManager.getContext().getRetryCount() + 1
                        : 1
        );

        BrevoSendEmailRequest request =
                BrevoSendEmailRequest.builder()
                        .sender(
                                BrevoSendEmailRequest.Sender.builder()
                                        .email(senderEmail)
                                        .name("Patient Registration")
                                        .build()
                        )
                        .to(List.of(
                                BrevoSendEmailRequest.To.builder()
                                        .email(patient.getEmail())
                                        .name(patient.getName())
                                        .build()
                        ))
                        .templateId(1L)
                        .params(Map.of(
                                "name", patient.getName()
                        ))
                        .build();

        brevoClient.sendTransactionalEmail(request);

        patient.setEmailConfirmationStatus(EmailConfirmationStatus.MAIL_SENT);
        patient.setConfirmationEmailSentAt(OffsetDateTime.now().toInstant());
        patientRepository.save(patient);

        log.info(
                "Confirmation email SENT (patientId={})",
                patient.getId()
        );
    }

    @Recover
    public void recover(Exception ex, PatientEntity patient) {

        log.error(
                "Email sending FAILED after retries (patientId={})",
                patient.getId(),
                ex
        );

        patient.setEmailConfirmationStatus(EmailConfirmationStatus.MAIL_FAILED);
        patientRepository.save(patient);
    }
}