package com.musicstream.backend.mapper;

import com.musicstream.backend.dto.TrackDTO;
import com.musicstream.backend.entity.Track;
import com.musicstream.backend.entity.User;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class TrackMapper {

  /**
   * Convert Track entity to TrackDTO
   */
  public TrackDTO toDTO(Track track) {
    if (track == null) {
      return null;
    }

    TrackDTO dto = new TrackDTO();
    dto.setId(track.getId());
    dto.setTitle(track.getTitle());
    dto.setArtist(track.getArtist());
    dto.setDescription(track.getDescription());
    dto.setCategory(track.getCategory());
    dto.setFileUrl(track.getFileUrl());
    dto.setCoverImageUrl(track.getCoverImageUrl());
    dto.setDuration(track.getDuration());
    dto.setUploadedAt(track.getUploadedAt());

    // Safely handle uploaded by user
    if (track.getUploadedBy() != null) {
      dto.setUploadedByUsername(track.getUploadedBy().getUsername());
    }

    return dto;
  }

  /**
   * Convert TrackDTO to Track entity (for creation)
   */
  public Track toEntity(TrackDTO dto, User uploader) {
    if (dto == null) {
      return null;
    }

    Track track = new Track();
    track.setTitle(dto.getTitle());
    track.setArtist(dto.getArtist());
    track.setDescription(dto.getDescription());
    track.setCategory(dto.getCategory());
    track.setFileUrl(dto.getFileUrl());
    track.setCoverImageUrl(dto.getCoverImageUrl());
    track.setDuration(dto.getDuration());
    track.setUploadedBy(uploader);

    return track;
  }

  /**
   * Update existing Track entity from TrackDTO (for update operations)
   */
  public void updateEntityFromDTO(TrackDTO dto, Track track) {
    if (dto == null || track == null) {
      return;
    }

    track.setTitle(dto.getTitle());
    track.setArtist(dto.getArtist());
    track.setDescription(dto.getDescription());
    track.setCategory(dto.getCategory());

    // Only update file URLs if provided
    if (dto.getFileUrl() != null) {
      track.setFileUrl(dto.getFileUrl());
    }

    if (dto.getCoverImageUrl() != null) {
      track.setCoverImageUrl(dto.getCoverImageUrl());
    }

    if (dto.getDuration() != null) {
      track.setDuration(dto.getDuration());
    }
  }

  /**
   * Convert list of Track entities to list of TrackDTOs
   */
  public List<TrackDTO> toDTOList(List<Track> tracks) {
    if (tracks == null) {
      return null;
    }

    return tracks.stream()
      .map(this::toDTO)
      .collect(Collectors.toList());
  }
}
