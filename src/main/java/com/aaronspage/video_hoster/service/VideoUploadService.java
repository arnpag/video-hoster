package com.aaronspage.video_hoster.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public interface VideoUploadService {

    void uploadVideo(MultipartFile videoFile);
}