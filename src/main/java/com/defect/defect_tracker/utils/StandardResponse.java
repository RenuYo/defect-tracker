package com.defect.defect_tracker.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // Lombok annotation to generate getters, setters, toString, equals, and hashCode methods
@AllArgsConstructor // Lombok annotation to generate a constructor with all fields as parameters
@NoArgsConstructor // Lombok annotation to generate a no-argument constructor

public class StandardResponse {
    private String status; // Status of the response (e.g., "success", "error")
    private String message; // Message providing additional information about the response
    private String data; // Data payload of the response (can be any type, here it's a String for simplicity)
    private int statusCode; // HTTP status code of the response
}
