package com.defect.defect_tracker.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data //sending data set & get
@Entity //to make it as entity

public class Designation {
    @Id //primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;;

    @Column (unique = true) //not null
    private String designation;

    @OneToMany (mappedBy = "designation", fetch = FetchType.EAGER) //one designation can have many users
    @JsonIgnore //to ignore the user list in designation response
    private List<User> users;
}
