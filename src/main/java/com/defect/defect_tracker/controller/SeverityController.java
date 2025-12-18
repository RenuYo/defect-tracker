package com.defect.defect_tracker.controller;

import com.defect.defect_tracker.dto.SeverityDto;
import com.defect.defect_tracker.service.SeverityService;
import com.defect.defect_tracker.utils.StandardResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j // Lombok annotation to enable logging
@CrossOrigin("*") // Allow cross-origin requests from any domain
@RestController // Marks this class as a REST controller
@RequestMapping("/api/v1/severity") // Base URL for all endpoints in this controller

public class SeverityController {

    Logger logger = LoggerFactory.getLogger(SeverityController.class);

    @Autowired // Injects the SeverityService dependency
    private SeverityService severityService;

    @PostMapping
    public ResponseEntity<StandardResponse> createSeverity(@valid @RequestBody SeverityDto dto,
                                                           org.springframework.validation.BindingResult bindingResult) {

        log.info("Creating severity with details: {}", dto);

        if (bindingResult.hasErrors()) {
            String errorMessage = bindingResult.getFieldErrors()
                    .stream()
                    .map(error -> error.getDefaultMessage())
                    .findFirst()
                    .orElse("Invalid input");
            StandardResponse response = new StandardResponse(
                    "Error", errorMessage, null, 400
            );
            return ResponseEntity.badRequest().body(response);
        }

        try {
            SeverityDto created = severityService.createSeverity(dto);
            log.info("Severity created successfully: {}", created);

            StandardResponse response = new StandardResponse(
                    "Success", "Severity created successfully", created, 200
            );
            return ResponseEntity.status(200).body(response);

        }catch (RuntimeException ex) {
            log.info("Error creating severity: {}", ex.getMessage(), ex);

            String msg = ex.getMessage() != null ? ex.getMessage() : "";

            if (msg.contains("unique")) {
                StandardResponse errorResponse = new StandardResponse(
                        "Error", msg, null, 400
                );
                return ResponseEntity.badRequest().body(errorResponse);
            }
            throw ex;
        }
    }
}