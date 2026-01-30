package com.backend.challenge.patientregistration.controller;

import com.backend.challenge.patientregistration.controller.dto.PageResponse;
import com.backend.challenge.patientregistration.controller.dto.PatientRegistrationRequest;
import com.backend.challenge.patientregistration.controller.dto.PatientRegistrationResponse;
import com.backend.challenge.patientregistration.exception.ErrorResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestBody;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(
        name = "Patient Registration",
        description = "API for patient registration"
)
@RequestMapping("/patients")
public interface PatientRegistrationApi {

    @Operation(
            summary = "Register a patient",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = PatientRegistrationRequest.class),
                            examples = @ExampleObject(
                                    name = "ValidRequest",
                                    summary = "Valid patient registration request",
                                    value = """
                            {
                              "name": "Juan Pérez",
                              "email": "juan.perez@gmail.com",
                              "countryCode": "+598",
                              "phoneNumber": "91234567",
                              "documentPhotoBase64": "iVBORw0KGgoAAAANSUhEUgAA..."
                            }
                            """
                            )
                    )
            )
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Patient registered successfully",
                    content = @Content(
                            schema = @Schema(implementation = PatientRegistrationResponse.class),
                            examples = @ExampleObject("""
                            {
                              "id": "3fa85f64-5717-4562-b3fc-2c963f66afa6",
                              "name": "Juan Pérez",
                              "email": "juan.perez@gmail.com",
                              "phone": "+59891234567",
                              "emailConfirmationStatus": "MAIL_PENDING"
                            }
                            """)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validation error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponse.class),
                            examples = @ExampleObject("""
                            {
                              "timestamp": "2026-01-29T12:00:00",
                              "status": 400,
                              "message": "Validation failed",
                              "errors": {
                                "email": "Email must be valid"
                              }
                            }
                            """)
                    )
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Patient already registered",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponse.class),
                            examples = @ExampleObject("""
                            {
                              "timestamp": "2026-01-29T12:00:00",
                              "status": 409,
                              "message": "Patient with email 'juan.perez@gmail.com' already exists"
                            }
                            """)
                    )
            )
    })
    @PostMapping
    ResponseEntity<PatientRegistrationResponse> register(
            @Valid @RequestBody PatientRegistrationRequest request
    );


    @Operation(summary = "Get patient by id")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Patient found",
                    content = @Content(
                            schema = @Schema(implementation = PatientRegistrationResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Patient not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("/{id}")
    ResponseEntity<PatientRegistrationResponse> getById(@PathVariable UUID id);



    @Operation(summary = "Get patients paginated")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Patients retrieved successfully",
                    content = @Content(
                            schema = @Schema(implementation = PageResponse.class)
                    )
            )
    })
    @GetMapping
    ResponseEntity<PageResponse<PatientRegistrationResponse>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    );

    @Operation(summary = "Delete patient by id (testing purpose)")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Patient deleted successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Patient not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteById(@PathVariable UUID id);
}