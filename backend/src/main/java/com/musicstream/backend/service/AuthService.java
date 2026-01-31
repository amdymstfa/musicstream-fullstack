package com.musicstream.backend.service;

import com.musicstream.backend.dto.AuthResponse;
import com.musicstream.backend.dto.LoginRequest;
import com.musicstream.backend.dto.RegisterRequest;
import com.musicstream.backend.entity.Role;
import com.musicstream.backend.entity.User;
import com.musicstream.backend.mapper.UserMapper;
import com.musicstream.backend.repository.UserRepository;
import com.musicstream.backend.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private PasswordEncoder passwordEncoder;

  @Autowired
  private AuthenticationManager authenticationManager;

  @Autowired
  private JwtTokenProvider tokenProvider;

  @Autowired
  private UserMapper userMapper;  // ✅ Injection du mapper

  @Transactional
  public AuthResponse register(RegisterRequest request) {
    // Check if user already exists
    if (userRepository.existsByEmail(request.getEmail())) {
      throw new RuntimeException("Email already in use!");
    }

    if (userRepository.existsByUsername(request.getUsername())) {
      throw new RuntimeException("Username already in use!");
    }

    // Create new user
    User user = new User();
    user.setUsername(request.getUsername());
    user.setEmail(request.getEmail());
    user.setPassword(passwordEncoder.encode(request.getPassword()));
    user.setRole(Role.USER);

    User savedUser = userRepository.save(user);

    // Authenticate and generate token
    Authentication authentication = authenticationManager.authenticate(
      new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
    );

    SecurityContextHolder.getContext().setAuthentication(authentication);
    String token = tokenProvider.generateToken(authentication);

    // ✅ Utilisation du mapper
    return userMapper.toAuthResponse(savedUser, token);
  }

  public AuthResponse login(LoginRequest request) {
    Authentication authentication = authenticationManager.authenticate(
      new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
    );

    SecurityContextHolder.getContext().setAuthentication(authentication);
    String token = tokenProvider.generateToken(authentication);

    User user = userRepository.findByEmail(request.getEmail())
      .orElseThrow(() -> new RuntimeException("User not found"));

    // ✅ Utilisation du mapper
    return userMapper.toAuthResponse(user, token);
  }
}
