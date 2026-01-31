package com.musicstream.backend.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class FileStorageConfig {
    
    @Value("${file.upload-dir}")
    private String uploadDir;
    
    @PostConstruct
    public void init() {
        try {
            Path uploadPath = Paths.get(uploadDir).toAbsolutePath().normalize();
            Files.createDirectories(uploadPath);
            
            // Create subdirectories
            Files.createDirectories(uploadPath.resolve("audio"));
            Files.createDirectories(uploadPath.resolve("covers"));
            
        } catch (IOException ex) {
            throw new RuntimeException("Could not create upload directories!", ex);
        }
    }
    
    public String getUploadDir() {
        return uploadDir;
    }
}
