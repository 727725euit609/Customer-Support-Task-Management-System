package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Comment;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    private List<Comment> comments = new ArrayList<>();

    @PostMapping
    public ResponseEntity<Comment> addComment(@RequestBody Comment comment) {
        comments.add(comment);
        return ResponseEntity.ok(comment);
    }

    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<Comment>> getCommentsByTask(
            @PathVariable long taskId) {

        List<Comment> result = new ArrayList<>();
        for (Comment comment : comments) {
            if (comment.getTask() != null &&
                comment.getTask().getId() == taskId) {
                result.add(comment);
            }
        }
        return ResponseEntity.ok(result);
    }
}
