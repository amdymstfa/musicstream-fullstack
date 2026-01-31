package com.musicstream.backend.service;

import com.musicstream.backend.dto.TrackDTO;
import com.musicstream.backend.entity.Category;
import com.musicstream.backend.entity.Track;
import com.musicstream.backend.entity.User;
import com.musicstream.backend.exception.ResourceNotFoundException;
import com.musicstream.backend.mapper.TrackMapper;
import com.musicstream.backend.repository.TrackRepository;
import com.musicstream.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TrackService {

  @Autowired
  private TrackRepository trackRepository;

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private TrackMapper trackMapper;  // ✅ Injection du mapper

  public Page<TrackDTO> getAllTracks(Pageable pageable) {
    return trackRepository.findAllByOrderByUploadedAtDesc(pageable)
      .map(trackMapper::toDTO);  // ✅ Utilisation du mapper
  }

  public TrackDTO getTrackById(Long id) {
    Track track = trackRepository.findById(id)
      .orElseThrow(() -> new ResourceNotFoundException("Track", "id", id));
    return trackMapper.toDTO(track);  // ✅ Utilisation du mapper
  }

  public Page<TrackDTO> getTracksByCategory(Category category, Pageable pageable) {
    return trackRepository.findByCategory(category, pageable)
      .map(trackMapper::toDTO);  // ✅ Utilisation du mapper
  }

  public Page<TrackDTO> searchTracks(String query, Pageable pageable) {
    return trackRepository.searchTracks(query, pageable)
      .map(trackMapper::toDTO);  // ✅ Utilisation du mapper
  }

  @Transactional
  public TrackDTO createTrack(TrackDTO trackDTO, String userEmail) {
    User user = userRepository.findByEmail(userEmail)
      .orElseThrow(() -> new ResourceNotFoundException("User", "email", userEmail));

    // ✅ Utilisation du mapper pour convertir DTO → Entity
    Track track = trackMapper.toEntity(trackDTO, user);
    Track savedTrack = trackRepository.save(track);

    // ✅ Utilisation du mapper pour convertir Entity → DTO
    return trackMapper.toDTO(savedTrack);
  }

  @Transactional
  public TrackDTO updateTrack(Long id, TrackDTO trackDTO) {
    Track track = trackRepository.findById(id)
      .orElseThrow(() -> new ResourceNotFoundException("Track", "id", id));

    // ✅ Utilisation du mapper pour mettre à jour l'entité
    trackMapper.updateEntityFromDTO(trackDTO, track);
    Track updatedTrack = trackRepository.save(track);

    // ✅ Utilisation du mapper pour convertir Entity → DTO
    return trackMapper.toDTO(updatedTrack);
  }

  @Transactional
  public void deleteTrack(Long id) {
    Track track = trackRepository.findById(id)
      .orElseThrow(() -> new ResourceNotFoundException("Track", "id", id));
    trackRepository.delete(track);
  }
}
