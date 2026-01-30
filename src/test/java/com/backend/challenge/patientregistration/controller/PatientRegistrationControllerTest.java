package com.backend.challenge.patientregistration.controller;

import com.backend.challenge.patientregistration.controller.dto.PatientRegistrationRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class PatientRegistrationControllerTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper mapper;



    @Test
    void create_ok_returns_201() throws Exception {

        PatientRegistrationRequest req =
                PatientRegistrationRequest.builder()
                        .name("Juan Perez")
                        .email("juan+" + UUID.randomUUID() + "@test.com")
                        .countryCode("+598")
                        .phoneNumber("9" + (int)(Math.random() * 1_000_000))
                        .documentPhotoBase64("BASE64")
                        .build();

        mvc.perform(post("/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isCreated());
    }

    @Test
    void create_invalid_returns_400_and_errors() throws Exception {

        PatientRegistrationRequest req = new PatientRegistrationRequest();

        mvc.perform(post("/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.name").exists())
                .andExpect(jsonPath("$.errors.email").exists())
                .andExpect(jsonPath("$.errors.phoneNumber").exists());
    }



    @Test
    void get_not_found_returns_404() throws Exception {
        mvc.perform(get("/patients/" + UUID.randomUUID()))
                .andExpect(status().isNotFound());
    }

    @Test
    void get_ok_returns_200() throws Exception {

        String email = "maria+" + UUID.randomUUID() + "@test.com";
        String phone = "9" + (int) (Math.random() * 1_000_000);

        String response =
                mvc.perform(post("/patients")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                            {
                              "name": "Maria",
                              "email": "%s",
                              "countryCode": "+598",
                              "phoneNumber": "%s",
                              "documentPhotoBase64": "BASE64"
                            }
                            """.formatted(email, phone)))
                        .andExpect(status().isCreated())
                        .andReturn()
                        .getResponse()
                        .getContentAsString();

        String id = response.replaceAll(".*\"id\":\"([^\"]+)\".*", "$1");

        mvc.perform(get("/patients/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.email").value(email));
    }



    @Test
    void paged_ok_returns_200() throws Exception {
        mvc.perform(get("/patients?page=0&size=10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items").exists())
                .andExpect(jsonPath("$.page").value(0))
                .andExpect(jsonPath("$.size").value(10));
    }

    @Test
    void paged_invalid_returns_400() throws Exception {
        mvc.perform(get("/patients?page=-1&size=10"))
                .andExpect(status().isBadRequest());
    }



    @Test
    void delete_existing_patient_returns_204() throws Exception {

        String email = "delete+" + UUID.randomUUID() + "@test.com";
        String phone = "9" + (int) (Math.random() * 1_000_000);

        String raw =
                mvc.perform(post("/patients")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                            {
                              "name": "Delete Me",
                              "email": "%s",
                              "countryCode": "+598",
                              "phoneNumber": "%s",
                              "documentPhotoBase64": "BASE64"
                            }
                            """.formatted(email, phone)))
                        .andExpect(status().isCreated())
                        .andReturn()
                        .getResponse()
                        .getContentAsString();

        String id = raw.replaceAll(".*\"id\":\"([^\"]+)\".*", "$1");

        mvc.perform(delete("/patients/" + id))
                .andExpect(status().isNoContent());

        mvc.perform(get("/patients/" + id))
                .andExpect(status().isNotFound());
    }

    @Test
    void delete_not_found_returns_404() throws Exception {
        mvc.perform(delete("/patients/" + UUID.randomUUID()))
                .andExpect(status().isNotFound());
    }
}