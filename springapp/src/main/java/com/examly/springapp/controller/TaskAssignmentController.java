package com.examly.springapp.controller;

import com.examly.springapp.model.TaskAssignment;
import com.examly.springapp.service.TaskAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/assignments")
public class TaskAssignmentController {
    
    @Autowired
    private TaskAssignmentService taskAssignmentService;
    
    @PostMapping
    public ResponseEntity<TaskAssignment> createAssignment(@RequestBody TaskAssignment assignment) {
        TaskAssignment savedAssignment = taskAssignmentService.saveAssignment(assignment);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAssignment);
    }
    
    @GetMapping
    public ResponseEntity<List<TaskAssignment>> getAllAssignments() {
        List<TaskAssignment> assignments = taskAssignmentService.getAllAssignments();
        return ResponseEntity.ok(assignments);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<TaskAssignment> getAssignmentById(@PathVariable Long id) {
        Optional<TaskAssignment> assignment = taskAssignmentService.getAssignmentById(id);
        return assignment.map(ResponseEntity::ok)
                        .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<String> getAssignmentsByUser(@PathVariable Long userId) {
        List<TaskAssignment> assignments = taskAssignmentService.getAssignmentsByUser(userId);
        if (assignments.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body("No assignments found for user id: " + userId);
        }
        return ResponseEntity.ok().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAssignment(@PathVariable Long id) {
        taskAssignmentService.deleteAssignment(id);
        return ResponseEntity.ok().build();
    }
}
