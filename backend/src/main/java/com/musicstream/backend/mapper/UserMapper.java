package com.musicstream.backend.mapper;

import com.musicstream.backend.dto.AuthResponse;
import com.musicstream.backend.dto.UserDTO;
import com.musicstream.backend.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

  /**
   * Convert User entity to AuthResponse DTO
   */
  public AuthResponse toAuthResponse(User user, String token) {
    if (user == null) {
      return null;
    }

    return new AuthResponse(
      token,
      user.getId(),
      user.getUsername(),
      user.getEmail(),
      user.getRole()
    );
  }

  /**
   * Convert User entity to basic DTO (for admin panel)
   */
  public UserDTO toUserDTO(User user) {
    if (user == null) {
      return null;
    }

    UserDTO dto = new UserDTO();
    dto.setId(user.getId());
    dto.setUsername(user.getUsername());
    dto.setEmail(user.getEmail());
    dto.setRole(user.getRole());
    dto.setCreatedAt(user.getCreatedAt());
    dto.setTrackCount(user.getUploadedTracks() != null ? user.getUploadedTracks().size() : 0);

    return dto;
  }
}
