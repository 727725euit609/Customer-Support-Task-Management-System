package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.TaskStatusLog;

@RestController
@RequestMapping("/api/status-logs")
public class TaskStatusLogController {

    private List<TaskStatusLog> logs = new ArrayList<>();
    private long idCounter = 1;

    @PostMapping
    public ResponseEntity<TaskStatusLog> addLog(@RequestBody TaskStatusLog log) {
        log.setStatusLogId(idCounter++);
        logs.add(log);
        return new ResponseEntity<>(log, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TaskStatusLog>> getAllLogs() {
        return ResponseEntity.ok(logs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getLogById(@PathVariable long id) {
        for (TaskStatusLog log : logs) {
            if (log.getStatusLogId() == id) {
                return ResponseEntity.ok(log);
            }
        }
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Status log not found with id " + id);
    }

    @GetMapping("/task/{id}")
    public ResponseEntity<List<TaskStatusLog>> getLogsByTask(@PathVariable long id) {
        List<TaskStatusLog> result = new ArrayList<>();

        for (TaskStatusLog log : logs) {
            if (log.getTask() != null &&
                log.getTask().getTaskId() == id) {
                result.add(log);
            }
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/old/{oldStatus}")
    public ResponseEntity<?> getLogsByOldStatus(@PathVariable String oldStatus) {

        List<TaskStatusLog> result = new ArrayList<>();

        for (TaskStatusLog log : logs) {
            if (log.getOldStatus() != null &&
                log.getOldStatus().equalsIgnoreCase(oldStatus)) {
                result.add(log);
            }
        }

        if (result.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("No logs found with oldStatus: " + oldStatus);
        }

        return ResponseEntity.ok(result);
    }
}
