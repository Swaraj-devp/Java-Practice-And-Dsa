package com.nt.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.dto.UserRequest;
import com.nt.model.User;

@RestController
@RequestMapping("/builder")
public class UserController {

    @PostMapping("/create-user")
    public String createUser(@RequestBody UserRequest request) {
        User user = new User.Builder(request.getName(), request.getEmail())
                .phone(request.getPhone())
                .address(request.getAddress())
                .age(request.getAge())
                .build();

        return "User created: " + user.getName() + " (" + user.getEmail() + ")";
    }
}