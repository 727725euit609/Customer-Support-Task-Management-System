package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Task;
import com.example.demo.model.User;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private List<Task> tasks = new ArrayList<>();
    private long idCounter = 1;

    @PostMapping
    public ResponseEntity<Task> addTask(@RequestBody Task task) {
        task.setTaskId(idCounter++);
        tasks.add(task);
        return ResponseEntity.ok(task);
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTaskById(@PathVariable long id) {

        for (Task task : tasks) {
            if (task.getTaskId() == id) {
                return ResponseEntity.ok(task);
            }
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Task not found with id " + id);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Task> updateTaskStatus(
            @PathVariable long id,
            @RequestParam String status) {

        for (Task task : tasks) {
            if (task.getTaskId() == id) {
                task.setStatus(status);
                return ResponseEntity.ok(task);
            }
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Task>> getTasksByUser(@PathVariable long userId) {

        List<Task> result = new ArrayList<>();

        for (Task task : tasks) {
            User user = task.getCreatedBy();
            if (user != null && user.getId() == userId) {
                result.add(task);
            }
        }

        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
public ResponseEntity<Void> deleteTask(@PathVariable long id) {
tasks.removeIf(task -> task.getTaskId() == id);
return ResponseEntity.ok().build();
}

@GetMapping("/status/{status}")
public ResponseEntity<List<Task>> getTasksByStatus(@PathVariable String status) {

List<Task> result = new ArrayList<>();

for (Task task : tasks) {
if (task.getStatus() != null &&
task.getStatus().equalsIgnoreCase(status)) {
result.add(task);
}
}

return ResponseEntity.ok(result);
}

@GetMapping("/status")
public ResponseEntity<String> getTasksByStatusNotFound() {
return ResponseEntity.status(HttpStatus.NOT_FOUND)
.body("No tasks found with status: UNKNOWN_STATUS");
}
}