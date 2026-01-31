package com.musicstream.backend.service;

import com.musicstream.backend.config.FileStorageConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileStorageService {

  private final Path audioStorageLocation;
  private final Path coverStorageLocation;

  @Autowired
  public FileStorageService(FileStorageConfig fileStorageConfig) {
    this.audioStorageLocation = Paths.get(fileStorageConfig.getUploadDir() + "/audio")
      .toAbsolutePath().normalize();
    this.coverStorageLocation = Paths.get(fileStorageConfig.getUploadDir() + "/covers")
      .toAbsolutePath().normalize();
  }

  public String storeAudioFile(MultipartFile file) {
    return storeFile(file, audioStorageLocation);
  }

  public String storeCoverImage(MultipartFile file) {
    return storeFile(file, coverStorageLocation);
  }

  private String storeFile(MultipartFile file, Path location) {
    // Normalize file name
    String originalFilename = StringUtils.cleanPath(file.getOriginalFilename());

    try {
      // Check if the file's name contains invalid characters
      if (originalFilename.contains("..")) {
        throw new RuntimeException("Invalid file path: " + originalFilename);
      }

      // Generate unique filename
      String fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
      String newFilename = UUID.randomUUID().toString() + fileExtension;

      // Copy file to the target location
      Path targetLocation = location.resolve(newFilename);
      Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

      return newFilename;
    } catch (IOException ex) {
      throw new RuntimeException("Could not store file " + originalFilename + ". Please try again!", ex);
    }
  }

  public Resource loadAudioFileAsResource(String fileName) {
    return loadFileAsResource(fileName, audioStorageLocation);
  }

  public Resource loadCoverImageAsResource(String fileName) {
    return loadFileAsResource(fileName, coverStorageLocation);
  }

  private Resource loadFileAsResource(String fileName, Path location) {
    try {
      Path filePath = location.resolve(fileName).normalize();
      Resource resource = new UrlResource(filePath.toUri());

      if (resource.exists()) {
        return resource;
      } else {
        throw new RuntimeException("File not found: " + fileName);
      }
    } catch (MalformedURLException ex) {
      throw new RuntimeException("File not found: " + fileName, ex);
    }
  }

  public void deleteFile(String fileName, boolean isAudio) {
    try {
      Path location = isAudio ? audioStorageLocation : coverStorageLocation;
      Path filePath = location.resolve(fileName).normalize();
      Files.deleteIfExists(filePath);
    } catch (IOException ex) {
      throw new RuntimeException("Could not delete file: " + fileName, ex);
    }
  }
}
