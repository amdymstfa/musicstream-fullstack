package com.musicstream.backend.controller ;


import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/files")
public class FileController {
  @PostMapping("/upload")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<FileUploadResponse> uploadAudioFile(@RequestParam("file") MultipartFile file);

  @GetMapping("/audio/{filename}")
  public ResponseEntity<Resource> streamAudio(@PathVariable String filename);
}
