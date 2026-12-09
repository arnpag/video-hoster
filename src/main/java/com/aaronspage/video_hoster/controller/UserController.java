package com.aaronspage.video_hoster.controller;

import org.springframework.beans.factory.annotation.Autowired;

import com.aaronspage.video_hoster.entity.User;
import com.aaronspage.video_hoster.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/users")
public class UserController {

    private UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public Iterable<User> getMethodName() {
        return userService.getUsers();
    }
    
    
}
