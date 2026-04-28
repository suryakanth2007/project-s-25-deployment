package com.example.demo.controller;

import com.example.demo.model.Assignment;
import com.example.demo.repository.AssignmentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@CrossOrigin(origins = "*")
public class AssignmentController {

    private final AssignmentRepository repo;

    public AssignmentController(AssignmentRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/add")
    public Assignment add(@RequestBody Assignment a) {
        return repo.save(a);
    }

    @GetMapping("/all")
    public List<Assignment> getAll() {
        return repo.findAll();
    }
}