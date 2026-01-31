package com.musicstream.backend.controller;

import com.musicstream.backend.dto.TrackDTO;
import com.musicstream.backend.entity.Category;
import com.musicstream.backend.service.TrackService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tracks")
@CrossOrigin(origins = "${cors.allowed-origins}")
public class TrackController {

  private final TrackService trackService;

  public TrackController(TrackService trackService) {
    this.trackService = trackService;
  }

  @GetMapping
  public ResponseEntity<Page<TrackDTO>> getAllTracks(
    @RequestParam(defaultValue = "0") int page,
    @RequestParam(defaultValue = "10") int size) {
    Pageable pageable = PageRequest.of(page, size);
    Page<TrackDTO> tracks = trackService.getAllTracks(pageable);
    return ResponseEntity.ok(tracks);
  }

  @GetMapping("/{id}")
  public ResponseEntity<TrackDTO> getTrackById(@PathVariable Long id) {
    TrackDTO track = trackService.getTrackById(id);
    return ResponseEntity.ok(track);
  }

  @GetMapping("/category/{category}")
  public ResponseEntity<Page<TrackDTO>> getTracksByCategory(
    @PathVariable Category category,
    @RequestParam(defaultValue = "0") int page,
    @RequestParam(defaultValue = "10") int size) {
    Pageable pageable = PageRequest.of(page, size);
    Page<TrackDTO> tracks = trackService.getTracksByCategory(category, pageable);
    return ResponseEntity.ok(tracks);
  }

  @GetMapping("/search")
  public ResponseEntity<Page<TrackDTO>> searchTracks(
    @RequestParam String q,
    @RequestParam(defaultValue = "0") int page,
    @RequestParam(defaultValue = "10") int size) {
    Pageable pageable = PageRequest.of(page, size);
    Page<TrackDTO> tracks = trackService.searchTracks(q, pageable);
    return ResponseEntity.ok(tracks);
  }

  @PostMapping
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<TrackDTO> createTrack(
    @Valid @RequestBody TrackDTO trackDTO,
    Authentication authentication) {
    String userEmail = authentication.getName();
    TrackDTO createdTrack = trackService.createTrack(trackDTO, userEmail);
    return ResponseEntity.status(HttpStatus.CREATED).body(createdTrack);
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<TrackDTO> updateTrack(
    @PathVariable Long id,
    @Valid @RequestBody TrackDTO trackDTO) {
    TrackDTO updatedTrack = trackService.updateTrack(id, trackDTO);
    return ResponseEntity.ok(updatedTrack);
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<Void> deleteTrack(@PathVariable Long id) {
    trackService.deleteTrack(id);
    return ResponseEntity.noContent().build();
  }
}
