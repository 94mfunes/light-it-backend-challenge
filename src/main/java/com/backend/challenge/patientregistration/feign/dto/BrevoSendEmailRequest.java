package com.backend.challenge.patientregistration.feign.dto;


import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;
@Data
@Builder
public class BrevoSendEmailRequest {

    private Sender sender;
    private List<To> to;
    private Long templateId;
    private Map<String, Object> params;

    @Data
    @Builder
    public static class Sender {
        private String email;
        private String name;
    }

    @Data
    @Builder
    public static class To {
        private String email;
        private String name;
    }
}