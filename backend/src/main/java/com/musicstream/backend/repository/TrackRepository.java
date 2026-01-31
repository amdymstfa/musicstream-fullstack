package com.musicstream.backend.repository;

import com.musicstream.backend.entity.Category;
import com.musicstream.backend.entity.Track;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrackRepository extends JpaRepository<Track, Long> {
    
    Page<Track> findByCategory(Category category, Pageable pageable);
    
    @Query("SELECT t FROM Track t WHERE LOWER(t.title) LIKE LOWER(CONCAT('%', :query, '%')) " +
           "OR LOWER(t.artist) LIKE LOWER(CONCAT('%', :query, '%'))")
    Page<Track> searchTracks(@Param("query") String query, Pageable pageable);
    
    List<Track> findByUploadedById(Long userId);
    
    Page<Track> findAllByOrderByUploadedAtDesc(Pageable pageable);
}
