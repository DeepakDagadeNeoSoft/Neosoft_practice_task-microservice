package com.neosoft.admin.controller;

import com.neosoft.admin.dto.ExamDTO;
import com.neosoft.admin.dto.StudentDTO;
import com.neosoft.admin.dto.TeacherDTO;
import com.neosoft.admin.dto.UserDTO;
import com.neosoft.admin.service.AdminService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor()
@Slf4j
public class AdminController {

    private final AdminService adminService;

    // ✅ 1. Create a new system user (admin, student, teacher)
    @PostMapping("/users")
    public ResponseEntity<String> createUser(@RequestBody UserDTO userDTO) {
        log.info("AdminController createUser method is called");
        adminService.createUser(userDTO);
        log.info("AdminController createUser method is operation is completed");
        return ResponseEntity.ok("User created successfully");
    }

    // ✅ 2. Get all users
    @GetMapping("/users")
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        return ResponseEntity.ok(adminService.getAllUsers());
    }
    


}
