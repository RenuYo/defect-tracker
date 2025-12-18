package com.defect.defect_tracker.dto;

import com.defect.defect_tracker.Enum.UserGender;
import com.defect.defect_tracker.Enum.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data // Lombok annotation to generate getters, setters, toString, equals, and hashCode methods
@NoArgsConstructor // Lombok annotation to generate a no-argument constructor
@AllArgsConstructor // Lombok annotation to generate a constructor with all fields as parameters

public class UserDto {
    private Long id;
    private String userId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNo;
    private Date joinDate;
    private UserGender userGender;
    private UserStatus userStatus;
    private Long designationId;
    private String designationName;
}
