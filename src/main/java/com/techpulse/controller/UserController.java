package com.techpulse.controller;

import com.techpulse.dto.UserRequest;
import com.techpulse.dto.UserResponse;
import com.techpulse.entity.User;
import com.techpulse.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody UserRequest request) {
        return ResponseEntity.status(201).body(service.createUser(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {
        return ResponseEntity.status(200).body(service.getUserById(id));
    }


    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.status(200).body(service.getAllUsers());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable("id") Long id, @Valid @RequestBody UserRequest request) {
        return ResponseEntity.status(200).body(service.updateUser(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        service.deleteUser(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
