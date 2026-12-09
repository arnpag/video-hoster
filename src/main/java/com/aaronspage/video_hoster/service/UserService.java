package com.aaronspage.video_hoster.service;

import com.aaronspage.video_hoster.entity.User;

public interface UserService {
    Iterable<User> getUsers();
}
