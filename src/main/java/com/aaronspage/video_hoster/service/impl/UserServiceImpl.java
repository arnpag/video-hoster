package com.aaronspage.video_hoster.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aaronspage.video_hoster.entity.User;
import com.aaronspage.video_hoster.repository.UserRepository;
import com.aaronspage.video_hoster.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;

    @Autowired
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Iterable<User> getUsers() {

        return userRepository.findAll();

    }

        
    
}
