package com.aaronspage.video_hoster.repository;

import java.util.UUID;

import org.springframework.data.repository.CrudRepository;

import com.aaronspage.video_hoster.entity.Video;

public interface VideoRepository extends CrudRepository<Video, UUID>{
    
}
