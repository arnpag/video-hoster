package com.aaronspage.video_hoster.controller.impl;

import java.util.UUID;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.aaronspage.video_hoster.controller.VideoController;
import com.aaronspage.video_hoster.service.StorageService;
import com.aaronspage.video_hoster.service.VideoService;

@RestController
public class VideoControllerImpl implements VideoController {

    private VideoService videoService;

    private StorageService storageService;

    public VideoControllerImpl(VideoService videoService, StorageService storageService) {
        this.videoService = videoService;
        this.storageService = storageService;
    }

    @Override
    public String uploadVideo(@PathVariable UUID videoId, @RequestParam("videoFile") MultipartFile videoFile) {

        storageService.store(videoFile);

        return "File successfully uploaded";
    }

    
}
