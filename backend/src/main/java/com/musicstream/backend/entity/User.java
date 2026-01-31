package com.musicstream.backend.entity;

import jakarta.persistence.Entity;

@Entity
@Table(name = "users")
public class User {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(unique = true, nullable = false)
  private String username;

  @Column(unique = true, nullable = false)
  private String email;

  @Column(nullable = false)
  private String password;

  @Enumerated(EnumType.STRING)
  private Role role; 

  @OneToMany(mappedBy = "uploadedBy")
  private List<Track> uploadedTracks;
}
