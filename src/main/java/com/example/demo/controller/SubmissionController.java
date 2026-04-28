package com.example.demo.controller;

import com.example.demo.model.Submission;
import com.example.demo.repository.SubmissionRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/submissions")
@CrossOrigin(origins = "*")
public class SubmissionController {

    private final SubmissionRepository repo;

    public SubmissionController(SubmissionRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/add")
    public Submission add(@RequestBody Submission s) {
        return repo.save(s);
    }

    @GetMapping("/all")
    public List<Submission> getAll() {
        return repo.findAll();
    }
}