
package com.example.grademanager.web;

import com.example.grademanager.service.AuthService;
import com.example.grademanager.web.dto.LoginRequest;
import com.example.grademanager.web.dto.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

  private final AuthService authService;

  @PostMapping("/login")
  public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest req) {
    return ResponseEntity.ok(authService.authenticate(req));
  }
}
