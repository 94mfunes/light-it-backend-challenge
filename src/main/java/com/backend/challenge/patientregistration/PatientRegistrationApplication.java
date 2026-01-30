package com.backend.challenge.patientregistration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.retry.annotation.EnableRetry;

@EnableFeignClients
@EnableRetry
@SpringBootApplication
public class PatientRegistrationApplication {

    public static void main(String[] args) {
        SpringApplication.run(PatientRegistrationApplication.class, args);
    }

}
