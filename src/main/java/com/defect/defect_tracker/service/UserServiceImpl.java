//package com.defect.defect_tracker.service;
//
//import com.defect.defect_tracker.dto.UserDto;
//import com.defect.defect_tracker.entity.User;
//import com.defect.defect_tracker.repository.UserRepository;
//import jakarta.transaction.Transactional;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//@Service // Indicates that this class is a service component in Spring
//@Transactional // Enables transaction management for the methods in this class
//
//public class UserServiceImpl {
//    Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);
//
//    @Autowired // Inject UserRepository to interact with the database
//    private UserRepository userRepository;
//
//    @Override // Implement the createUser method from UserService interface
//    public UserDto createUser (UserDto dto) {
//        if (isNullorEmpty(dto.getFirstName()) || !isAlphaWithSpaces(dto.getFirstName())) {
//            throw new RuntimeException("First name not valid");
//        }
//        if (isNullorEmpty(dto.getLastName()) || !isAlphaWithSpaces(dto.getLastName())) {
//            throw new RuntimeException("Last name not valid");
//        }
//        if (isNullorEmpty(dto.getEmail()) || !isValidEmail(dto.getEmail())) {
//            throw new RuntimeException("Email must be a valid email address (example@domain.com)");
//        }
//        if (isNullorEmpty(dto.getPhoneNo()) || !isValidPhone(dto.getPhoneNo())) {
//            throw new RuntimeException("Phone number not valid");
//        }
//        if (isNullorEmpty(dto.getDesignationId())) {
//            throw new RuntimeException("Designation name cannot be empty");
//        }
//
//        User user = new User();
//        user.setUserId(generateUserId());
//        user.setFirstName(dto.getFirstName());
//        user.setLastName(dto.getLastName());
//        user.setEmail(dto.getEmail());
//        user.setPassword(passwordEncoder.encode(newPassword));
//        user.setPhoneNo(dto.getPhoneNo());
//        user.setJoinDate(dto.getJoinDate());
//        user.setUserGender(dto.getUserGender());
//        user.setUserStatus(dto.getUserStatus());
//        user.setDesignation(designation.get());
//
//        User savedUser = userRepository.save(user);
//
//
//    }
//
//
//}
