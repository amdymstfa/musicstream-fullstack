package com.musicstream.backend.controller ;

@RestController
@RequestMapping("/api/tracks")
public class TrackController {
  @GetMapping
  public ResponseEntity<Page<TrackDTO>> getAllTracks(Pageable pageable);

  @GetMapping("/{id}")
  public ResponseEntity<TrackDTO> getTrackById(@PathVariable Long id);

  @PostMapping
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<TrackDTO> createTrack(@RequestBody TrackDTO track);

  @PutMapping("/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<TrackDTO> updateTrack(@PathVariable Long id, @RequestBody TrackDTO track);

  @DeleteMapping("/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<Void> deleteTrack(@PathVariable Long id);
}
