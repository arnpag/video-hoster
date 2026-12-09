package com.aaronspage.video_hoster.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;

import com.aaronspage.video_hoster.controller.UserController;
import com.aaronspage.video_hoster.entity.User;
import com.aaronspage.video_hoster.service.UserService;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/users")
public class UserControllerImpl implements UserController {

    private UserService userService;

    @Autowired
    public UserControllerImpl(UserService userService) {
        this.userService = userService;
    }

    @Override
    public Iterable<User> getUsers() {
        return userService.getUsers();
    }
    
    
}
