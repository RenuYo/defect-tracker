package com.defect.defect_tracker.service;

import com.defect.defect_tracker.dto.SeverityDto;
import com.defect.defect_tracker.entity.Severity;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j // Lombok annotation to enable logging
@Service // Marks this class as a Spring service component
@Transactional // Enables transaction management for this class

public class SeverityServiceImpl {
    Logger logger = LoggerFactory.getLogger(SeverityServiceImpl.class);

    @Autowired // Injects the SeverityRepository dependency
    private SeverityService severityService;

    private SeverityDto mapToDto(Severity severity) {     //convert entity to dto
        SeverityDto dto = new SeverityDto();
        dto.setId(severity.getId());
        dto.setName(severity.getSeverityName());
        dto.setColor(severity.getSeverityColor());
        dto.setWeight(severity.getWeight());
        return dto;
    }

    private Severity mapToEntity(SeverityDto dto) {       //convert dto to entity
        Severity severity = new Severity();
        Severity.setId(dto.getId());
        Severity.setSeverityName(dto.getName());
        Severity.setSeverityColor(dto.getColor());
        Severity.setWeight(dto.getWeight());
        return severity;
    }

    @Override // Implements the createSeverity method from the SeverityService interface
    public SeverityDto createSeverity(SeverityDto severityDto) {
        log.info("Creating severity with details: {}", severityDto);


    }
}
