package com.example.Backend.login.controller;

import com.example.Backend.login.entity.User;
import com.example.Backend.login.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/test")
public class TestController {

    private final UserRepository repo;

    public TestController(UserRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/save")
    public String saveUser() {
        User user = User.builder().name("Sahil").build();
        repo.save(user);
        return "User saved!";
    }

    @GetMapping("/users")
    public java.util.List<User> getUsers() {
        return repo.findAll();
    }
}
