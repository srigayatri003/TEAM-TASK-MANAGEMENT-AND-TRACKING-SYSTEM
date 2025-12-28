package com.examly.springapp.service;

import com.examly.springapp.model.TaskAssignment;
import com.examly.springapp.repository.TaskAssignmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TaskAssignmentServiceImpl implements TaskAssignmentService {
    
    @Autowired
    private TaskAssignmentRepository taskAssignmentRepository;
    
    @Override
    public TaskAssignment saveAssignment(TaskAssignment assignment) {
        return taskAssignmentRepository.save(assignment);
    }
    
    @Override
    public List<TaskAssignment> getAllAssignments() {
        return taskAssignmentRepository.findAll();
    }
    
    @Override
    public Optional<TaskAssignment> getAssignmentById(Long id) {
        return taskAssignmentRepository.findById(id);
    }
    
    @Override
    public List<TaskAssignment> getAssignmentsByUser(Long userId) {
        return taskAssignmentRepository.findByUserId(userId);
    }
    
    @Override
    public void deleteAssignment(Long id) {
        taskAssignmentRepository.deleteById(id);
    }
}