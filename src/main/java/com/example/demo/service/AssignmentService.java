package com.example.demo.service;
import com.example.demo.model.Assignment;
import com.example.demo.repository.AssignmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AssignmentService {
    @Autowired private AssignmentRepository repo;
    public Assignment save(Assignment assignment) { return repo.save(assignment); }
    public List<Assignment> getAll() { return repo.findAll(); }
}
