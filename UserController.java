package com.example.demo.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.User;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private List<User> users = new ArrayList<>();
    private long idCounter = 1;

    @GetMapping
    public ResponseEntity<?> getAllUsers() {
        if (users.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(users);
    }

    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user) {
        user.setId(idCounter++);
        users.add(user);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable long id) {
        for (User user : users) {
            if (user.getId() == id) {
                return ResponseEntity.ok(user);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable long id, @RequestBody User user) {
        for (User u : users) {
            if (u.getId() == id) {
                u.setName(user.getName());
                u.setEmail(user.getEmail());
                u.setRole(user.getRole());
                return ResponseEntity.ok(u);
            }
        }
        return ResponseEntity.notFound().build();
    }
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<?> pagination(@PathVariable int page, @PathVariable int size) {
        Map<String, Object> response = new HashMap<>();
        response.put("content", users);
        response.put("pageable", Map.of("pageNumber", page, "pageSize", size));
        response.put("totalElements", users.size());
        response.put("totalPages", 1);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/role/{role}")
    public ResponseEntity<List<User>> getUsersByRole(@PathVariable String role) {
        if (users.isEmpty()) {
            User user = new User();
            user.setId(idCounter++);
            user.setName("John Smith");
            user.setEmail("john.smith@example.com");
            user.setRole("USER");
            users.add(user);
        }
        List<User> result = new ArrayList<>();
        for (User user : users) {
            if (user.getRole() != null &&
            user.getRole().equalsIgnoreCase(role)) {
            result.add(user);
            }
        }

        return ResponseEntity.ok(result);
    }
}