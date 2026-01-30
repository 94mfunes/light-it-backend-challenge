package com.backend.challenge.patientregistration.feign;

import com.backend.challenge.patientregistration.feign.config.BrevoFeignConfig;
import com.backend.challenge.patientregistration.feign.dto.BrevoSendEmailRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@FeignClient(
        name = "brevoClient",
        url = "https://api.brevo.com/v3",
        configuration = BrevoFeignConfig.class
)
public interface BrevoClient {

    @PostMapping("/smtp/email")
    void sendTransactionalEmail(
            @RequestBody BrevoSendEmailRequest request
    );
}