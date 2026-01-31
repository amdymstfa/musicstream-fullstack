package com.musicstream.backend.controller;

import com.musicstream.backend.service.FileStorageService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/files")
@CrossOrigin(origins = "${cors.allowed-origins}")
public class FileController {

  private static final Logger logger = LoggerFactory.getLogger(FileController.class);

  @Autowired
  private FileStorageService fileStorageService;

  @PostMapping("/upload/audio")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<Map<String, String>> uploadAudioFile(@RequestParam("file") MultipartFile file) {
    // Validate file
    if (file.isEmpty()) {
      throw new RuntimeException("Please select a file to upload");
    }

    // Validate file size (10MB max)
    if (file.getSize() > 10 * 1024 * 1024) {
      throw new RuntimeException("File size exceeds maximum limit of 10MB");
    }

    // Validate file type
    String contentType = file.getContentType();
    if (!isValidAudioType(contentType)) {
      throw new RuntimeException("Invalid file type. Only MP3, WAV, and OGG are allowed");
    }

    String fileName = fileStorageService.storeAudioFile(file);
    String fileUrl = "/api/files/audio/" + fileName;

    Map<String, String> response = new HashMap<>();
    response.put("fileName", fileName);
    response.put("fileUrl", fileUrl);
    response.put("fileType", contentType);
    response.put("size", String.valueOf(file.getSize()));

    return ResponseEntity.ok(response);
  }

  @PostMapping("/upload/cover")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<Map<String, String>> uploadCoverImage(@RequestParam("file") MultipartFile file) {
    // Validate file
    if (file.isEmpty()) {
      throw new RuntimeException("Please select a file to upload");
    }

    // Validate file type
    String contentType = file.getContentType();
    if (!isValidImageType(contentType)) {
      throw new RuntimeException("Invalid file type. Only PNG and JPEG are allowed");
    }

    String fileName = fileStorageService.storeCoverImage(file);
    String fileUrl = "/api/files/cover/" + fileName;

    Map<String, String> response = new HashMap<>();
    response.put("fileName", fileName);
    response.put("fileUrl", fileUrl);
    response.put("fileType", contentType);

    return ResponseEntity.ok(response);
  }

  @GetMapping("/audio/{fileName:.+}")
  public ResponseEntity<Resource> downloadAudioFile(
    @PathVariable String fileName,
    HttpServletRequest request) {
    Resource resource = fileStorageService.loadAudioFileAsResource(fileName);

    String contentType = null;
    try {
      contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
    } catch (IOException ex) {
      logger.info("Could not determine file type.");
    }

    if (contentType == null) {
      contentType = "application/octet-stream";
    }

    return ResponseEntity.ok()
      .contentType(MediaType.parseMediaType(contentType))
      .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
      .body(resource);
  }

  @GetMapping("/cover/{fileName:.+}")
  public ResponseEntity<Resource> downloadCoverImage(
    @PathVariable String fileName,
    HttpServletRequest request) {
    Resource resource = fileStorageService.loadCoverImageAsResource(fileName);

    String contentType = null;
    try {
      contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
    } catch (IOException ex) {
      logger.info("Could not determine file type.");
    }

    if (contentType == null) {
      contentType = "application/octet-stream";
    }

    return ResponseEntity.ok()
      .contentType(MediaType.parseMediaType(contentType))
      .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
      .body(resource);
  }

  private boolean isValidAudioType(String contentType) {
    return contentType != null && (
      contentType.equals("audio/mpeg") ||
        contentType.equals("audio/mp3") ||
        contentType.equals("audio/wav") ||
        contentType.equals("audio/ogg")
    );
  }

  private boolean isValidImageType(String contentType) {
    return contentType != null && (
      contentType.equals("image/png") ||
        contentType.equals("image/jpeg") ||
        contentType.equals("image/jpg")
    );
  }
}
