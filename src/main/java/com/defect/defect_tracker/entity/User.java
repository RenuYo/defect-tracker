package com.defect.defect_tracker.entity;

import com.defect.defect_tracker.Enum.UserGender;
import com.defect.defect_tracker.Enum.UserStatus;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.util.Date;

@Data //sending data set & get
@Entity //to make it as entity
@Table(name = "\"user\"") //table name in db
@ToString //to print the object

public class User {
    @Id //primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) //auto increment
    private Long id;

    @Column (nullable = false) //not null
    private String userId;

    @Column (nullable = false)
    private String firstName;

    @Column (nullable = false)
    private String lastName;

    @Column (nullable = false, unique = true)
    private String email;

    @Column (nullable = false)
    private String password;

    @Column(nullable = false,unique = true)
    private String phoneNo;

    @Column (nullable = false)
    private Date joinDate;

    @Enumerated (EnumType.STRING) //to store enum as string
    @Column (nullable = false)
    private UserGender userGender;

    @Enumerated (EnumType.STRING)
    @Column (nullable = false)
    private UserStatus userStatus;

    @ManyToOne (fetch = FetchType.EAGER) //many users can have one role
    @JoinColumn (name = "designation_id", nullable = false) //foreign key
    private Designation designation;
}
