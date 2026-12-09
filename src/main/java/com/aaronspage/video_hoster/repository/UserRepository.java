package com.aaronspage.video_hoster.repository;

import java.util.UUID;

import org.springframework.data.repository.CrudRepository;

import com.aaronspage.video_hoster.entity.User;

public interface UserRepository extends CrudRepository<User, UUID>{
    
}
