
package com.example.grademanager.service;

import com.example.grademanager.domain.User;
import com.example.grademanager.repository.UserRepository;
import com.example.grademanager.web.dto.LoginRequest;
import com.example.grademanager.web.dto.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthService {

  private final AuthenticationManager authenticationManager;
  private final JwtService jwtService;
  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  public LoginResponse authenticate(LoginRequest req) {
    Authentication auth = authenticationManager.authenticate(
      new UsernamePasswordAuthenticationToken(req.email(), req.password())
    );
    User user = userRepository.findByEmail(req.email()).orElseThrow();
    List<String> roles = auth.getAuthorities().stream()
      .map(GrantedAuthority::getAuthority)
      .map(r -> r.replace("ROLE_", ""))
      .collect(Collectors.toList());
    String token = jwtService.generateToken(
      new org.springframework.security.core.userdetails.User(user.getEmail(), user.getPasswordHash(), auth.getAuthorities()), roles);
    return new LoginResponse(token, user.getFullName(), roles);
  }
}
