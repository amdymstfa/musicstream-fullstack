package com.musicstream.backend.service;

import com.musicstream.backend.dto.UserDTO;
import com.musicstream.backend.entity.User;
import com.musicstream.backend.exception.ResourceNotFoundException;
import com.musicstream.backend.mapper.UserMapper;
import com.musicstream.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private UserMapper userMapper;  // ✅ Injection du mapper

  public List<UserDTO> getAllUsers() {
    return userRepository.findAll().stream()
      .map(userMapper::toUserDTO)  // ✅ Utilisation du mapper
      .collect(Collectors.toList());
  }

  public UserDTO getUserById(Long id) {
    User user = userRepository.findById(id)
      .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
    return userMapper.toUserDTO(user);  // ✅ Utilisation du mapper
  }

  public UserDTO getUserByEmail(String email) {
    User user = userRepository.findByEmail(email)
      .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
    return userMapper.toUserDTO(user);  // ✅ Utilisation du mapper
  }

  @Transactional
  public void deleteUser(Long id) {
    User user = userRepository.findById(id)
      .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
    userRepository.delete(user);
  }
}
