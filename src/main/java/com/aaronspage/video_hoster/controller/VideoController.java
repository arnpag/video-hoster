package com.aaronspage.video_hoster.controller;

import java.util.UUID;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.multipart.MultipartFile;

public interface VideoController {
    
    @PostMapping("/video/{videoId}")
    String uploadVideo(UUID videoId, MultipartFile videoFile);
}
