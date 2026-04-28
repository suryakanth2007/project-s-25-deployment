package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserRepository repo;

    public UserController(UserRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/add")
    public User addUser(@RequestBody User user) {
        return repo.save(user);
    }

    @GetMapping("/all")
    public List<User> getAll() {
        return repo.findAll();
    }
}