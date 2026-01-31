package com.musicstream.backend.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tracks")
public class Track {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 50)
  private String title;

  @Column(nullable = false)
  private String artist;

  @Column(length = 200)
  private String description;

  @Column(nullable = false)
  private String category;

  @Column(nullable = false)
  private String fileUrl;

  private String coverImageUrl;

  private Integer duration;

  @Column(nullable = false)
  private LocalDateTime uploadedAt;

  @ManyToOne
  @JoinColumn(name = "uploaded_by")
  private User uploadedBy;
}
