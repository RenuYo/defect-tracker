package com.defect.defect_tracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.processing.Pattern;

@Data // Lombok annotation to generate getters, setters, toString, equals, and hashCode methods
@AllArgsConstructor // Lombok annotation to generate a constructor with all fields as parameters
@NoArgsConstructor // Lombok annotation to generate a no-argument constructor

public class SeverityDto {
    private Long id;

    @NotBlank(message = "Severity must not be blank") // Validation annotation to ensure the field is not blank
    @Size(min=2, max=50, message = "Severity name must be between 2 and 50 characters") // Validation annotation to enforce size constraints
    @Pattern(
            regexp = "^(?!.*  )(?![ ./\\-])(?:(?!\\(\\)|\\[]|\\{})(?!.*[-/.]{2,})[A-Za-z.\\-/()\\[\\]{} ])+(?<![ ./\\-])$",
            message = "Severity name must contain only letters, spaces, periods, hyphens, slashes, and parentheses, and cannot start or end with a space or special character."
    )
    private String name;

    @NotBlank(message = "Severity color must not be blank") // Validation annotation to ensure the field is not blank
    private String color;

    @Min(value = 1, message = "Weight must be at least 1") // Validation annotation to enforce minimum value
    @Max(value = 5, message = "Weight must be at most 5") // Validation annotation to enforce maximum value
    private int weight;

    private String severityDescription;

}
