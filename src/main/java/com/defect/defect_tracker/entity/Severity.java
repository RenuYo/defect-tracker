package com.defect.defect_tracker.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data // Lombok annotation to generate getters, setters, toString, equals, and hashCode methods
@Entity // JPA annotation to mark this class as a database entity

public class Severity {
    @Id // Marks this field as the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-generates the ID value
    private Long id;

    @Column(unique = true) // Ensures the severity name is unique in the database
    private String severityName;

    @Column(unique = true)
    private String SeverityColor;

    @Column(nullable = false)
    private int weight;
}
