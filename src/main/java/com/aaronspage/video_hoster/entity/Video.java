package com.aaronspage.video_hoster.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.Temporal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Video {
    @Id
    @GeneratedValue(strategy=GenerationType.UUID)
    private UUID user_id;

    @ManyToOne
    private User uploadUser;

    @Column(name="title", length=255)
    private String title;

    @Column(name="description", length=1023)
    private String description;

    @Column(name="duration")
    private int duration;

    @Temporal
    @Column(name="uploaded_at")
    private LocalDateTime uploadedAt;

    @Temporal
    @Column(name="edited_at")
    private LocalDateTime editedAt;

    @Column(name="thumbnail_file_location", length=1023)
    private String thumbnailFilePath;

    @Column(name="video_file_location", length=1023)
    private String videoFilePath;

    @Column(name="viewCount")
    private int viewCount;

}
