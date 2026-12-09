package com.aaronspage.video_hoster.controller;

import org.springframework.web.bind.annotation.GetMapping;

import com.aaronspage.video_hoster.entity.User;

public interface UserController {

    @GetMapping("/users")
    Iterable<User> getUsers();

}
