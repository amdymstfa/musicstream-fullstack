package com.musicstream.backend.dto;

import com.musicstream.backend.entity.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrackDTO {
    
    private Long id;
    
    @NotBlank(message = "Title is required")
    @Size(max = 50, message = "Title must not exceed 50 characters")
    private String title;
    
    @NotBlank(message = "Artist is required")
    @Size(max = 100, message = "Artist name must not exceed 100 characters")
    private String artist;
    
    @Size(max = 200, message = "Description must not exceed 200 characters")
    private String description;
    
    @NotNull(message = "Category is required")
    private Category category;
    
    private String fileUrl;
    
    private String coverImageUrl;
    
    private Integer duration;
    
    private LocalDateTime uploadedAt;
    
    private String uploadedByUsername;
}
