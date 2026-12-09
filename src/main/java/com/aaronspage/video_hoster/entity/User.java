package com.aaronspage.video_hoster.entity;

import java.util.UUID;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name="app_user")
public class User {
    @Id
    @GeneratedValue(strategy=GenerationType.UUID)
    private UUID user_id;

    @Column(name="email", length=255)
    private String email;

    @Column(name="username", length=32, nullable=false, unique=true)
    private String username;

    @Column(name="created_at", nullable=false)
    private LocalDateTime joined_at;

    @Column(name="lastLogin")
    private LocalDateTime lastLogin;
}
