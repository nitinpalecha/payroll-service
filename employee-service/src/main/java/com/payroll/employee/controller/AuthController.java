package com.payroll.employee.controller;
import com.payroll.employee.dto.request.LoginRequest;
import com.payroll.employee.dto.request.RegisterRequest;
import com.payroll.employee.dto.response.AuthResponse;
import com.payroll.employee.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/auth") @RequiredArgsConstructor
public class AuthController {
  private final AuthService service;
  @PostMapping("/register") public Map<String, String> register(@Valid @RequestBody RegisterRequest request) { return Map.of("message", service.register(request)); }
  @PostMapping("/login") public AuthResponse login(@Valid @RequestBody LoginRequest request) { return service.login(request); }
}
