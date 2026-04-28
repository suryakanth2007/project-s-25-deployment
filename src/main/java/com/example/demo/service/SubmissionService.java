package com.example.demo.service;
import com.example.demo.model.Submission;
import com.example.demo.repository.SubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SubmissionService {
    @Autowired private SubmissionRepository repo;
    public Submission save(Submission submission) { return repo.save(submission); }
    public List<Submission> getAll() { return repo.findAll(); }
}
