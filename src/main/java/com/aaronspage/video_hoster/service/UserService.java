package com.aaronspage.video_hoster.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aaronspage.video_hoster.entity.User;
import com.aaronspage.video_hoster.repository.UserRepository;

@Service
public class UserService {

    private UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Iterable<User> getUsers() {

        return userRepository.findAll();

    }

        
    
}
