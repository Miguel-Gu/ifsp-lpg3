
package com.example.grademanager.config;

import com.example.grademanager.domain.User;
import com.example.grademanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

  private final UserRepository userRepository;

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    User u = userRepository.findByEmail(username)
      .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));
    List<GrantedAuthority> auth = u.getRoles().stream()
      .map(r -> new SimpleGrantedAuthority("ROLE_" + r.getName()))
      .collect(Collectors.toList());
    return new org.springframework.security.core.userdetails.User(
      u.getEmail(), u.getPasswordHash(), auth
    );
  }
}
