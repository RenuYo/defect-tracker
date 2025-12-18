//package com.defect.defect_tracker.controller;
//
//import com.defect.defect_tracker.dto.UserDto;
//import com.defect.defect_tracker.service.UserService;
//import com.defect.defect_tracker.utils.StandardResponse;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@CrossOrigin("*") // Allow requests from any origin
//@RestController // Indicates that this class is a RESTful controller
//@RequestMapping("/api/v1/users") // Base URL for all endpoints in this controller
//
//public class UserController {
//    Logger logger = LoggerFactory.getLogger(UserController.class);
//
//    @Autowired // Inject UserService to handle business logic
//    private UserService userService;
//
//    @PostMapping // Handle POST requests to /api/v1/users
//    public ResponseEntity<StandardResponse> createUser(@RequestBody UserDto userDto) {
//        try {
//            return new ResponseEntity<>(
//                    new StandardResponse("Success", "User created successfully", userService.createUser(userDto), HttpStatus.CREATED.value()),
//                    HttpStatus.CREATED
//            );
//        }catch (Exception e) {
//                return new ResponseEntity<>(
//                        new StandardResponse("Failure", "User creation failed: "+ e.getMessage(), null, HttpStatus.INTERNAL_SERVICE_ERROR,value()),
//                                HttpStatus.INTERNAL_SERVER_ERROR
//                );
//            }
//        }
//    }
//
//
