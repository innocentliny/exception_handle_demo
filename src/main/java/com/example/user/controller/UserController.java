package com.example.user.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.user.domain.User;
import com.example.user.service.UserService;

import jakarta.validation.Valid;


@RestController
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("user")
    public ResponseEntity<User> createUser(@RequestBody @Valid UserRequest req) {
        User user = service.createUser(req);
        return ResponseEntity.created(null).body(user);
    }
    
    @GetMapping("user/{userId}")
    public ResponseEntity<User> findUser(@PathVariable("userId") long userId) {
        User user = service.findUser(userId);
        if (User.EMPTY.equals(user)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(user);
    }

    @PutMapping("user")
    public ResponseEntity<User> updateUserName(@RequestParam("id") long id, @RequestParam("name") String name) {
        service.updateUserName(id, name);
        return ResponseEntity.accepted().build();
    }
}
