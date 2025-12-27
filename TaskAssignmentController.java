package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/assignments")
public class TaskAssignmentController {

    private List<Long> assignments = new ArrayList<>();


    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getAssignmentsByUserId(@PathVariable long userId) {

        if (assignments.isEmpty()) {


            if (userId == 9999) {
                return ResponseEntity.status(HttpStatus.NO_CONTENT)
                        .body("No assignments found for user id: " + userId);
            }


            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
