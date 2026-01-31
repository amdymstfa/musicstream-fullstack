package com.musicstream.backend.mapper;

import com.musicstream.backend.dto.TrackDTO;
import com.musicstream.backend.entity.Category;
import com.musicstream.backend.entity.Role;
import com.musicstream.backend.entity.Track;
import com.musicstream.backend.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class TrackMapperTest {
    
    private TrackMapper trackMapper;
    private User testUser;
    
    @BeforeEach
    void setUp() {
        trackMapper = new TrackMapper();
        
        testUser = new User();
        testUser.setId(1L);
        testUser.setUsername("testuser");
        testUser.setEmail("test@example.com");
        testUser.setRole(Role.USER);
    }
    
    @Test
    void toDTO_ShouldConvertTrackToDTO() {
        // Given
        Track track = new Track();
        track.setId(1L);
        track.setTitle("Test Song");
        track.setArtist("Test Artist");
        track.setDescription("Test Description");
        track.setCategory(Category.POP);
        track.setFileUrl("/audio/test.mp3");
        track.setCoverImageUrl("/covers/test.jpg");
        track.setDuration(180);
        track.setUploadedAt(LocalDateTime.now());
        track.setUploadedBy(testUser);
        
        // When
        TrackDTO dto = trackMapper.toDTO(track);
        
        // Then
        assertNotNull(dto);
        assertEquals(track.getId(), dto.getId());
        assertEquals(track.getTitle(), dto.getTitle());
        assertEquals(track.getArtist(), dto.getArtist());
        assertEquals(track.getDescription(), dto.getDescription());
        assertEquals(track.getCategory(), dto.getCategory());
        assertEquals(track.getFileUrl(), dto.getFileUrl());
        assertEquals(track.getCoverImageUrl(), dto.getCoverImageUrl());
        assertEquals(track.getDuration(), dto.getDuration());
        assertEquals(testUser.getUsername(), dto.getUploadedByUsername());
    }
    
    @Test
    void toDTO_ShouldReturnNull_WhenTrackIsNull() {
        // When
        TrackDTO dto = trackMapper.toDTO(null);
        
        // Then
        assertNull(dto);
    }
    
    @Test
    void toEntity_ShouldConvertDTOToTrack() {
        // Given
        TrackDTO dto = new TrackDTO();
        dto.setTitle("Test Song");
        dto.setArtist("Test Artist");
        dto.setDescription("Test Description");
        dto.setCategory(Category.ROCK);
        dto.setFileUrl("/audio/test.mp3");
        dto.setCoverImageUrl("/covers/test.jpg");
        dto.setDuration(200);
        
        // When
        Track track = trackMapper.toEntity(dto, testUser);
        
        // Then
        assertNotNull(track);
        assertEquals(dto.getTitle(), track.getTitle());
        assertEquals(dto.getArtist(), track.getArtist());
        assertEquals(dto.getDescription(), track.getDescription());
        assertEquals(dto.getCategory(), track.getCategory());
        assertEquals(dto.getFileUrl(), track.getFileUrl());
        assertEquals(dto.getCoverImageUrl(), track.getCoverImageUrl());
        assertEquals(dto.getDuration(), track.getDuration());
        assertEquals(testUser, track.getUploadedBy());
    }
    
    @Test
    void updateEntityFromDTO_ShouldUpdateTrackFields() {
        // Given
        Track track = new Track();
        track.setId(1L);
        track.setTitle("Old Title");
        track.setArtist("Old Artist");
        track.setFileUrl("/audio/old.mp3");
        
        TrackDTO dto = new TrackDTO();
        dto.setTitle("New Title");
        dto.setArtist("New Artist");
        dto.setDescription("New Description");
        dto.setCategory(Category.JAZZ);
        
        // When
        trackMapper.updateEntityFromDTO(dto, track);
        
        // Then
        assertEquals("New Title", track.getTitle());
        assertEquals("New Artist", track.getArtist());
        assertEquals("New Description", track.getDescription());
        assertEquals(Category.JAZZ, track.getCategory());
        assertEquals("/audio/old.mp3", track.getFileUrl()); // Not updated if null in DTO
    }
}
