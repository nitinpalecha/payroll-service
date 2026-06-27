package com.payroll.employee.service;
import com.payroll.employee.dto.request.LoginRequest;
import com.payroll.employee.dto.request.RegisterRequest;
import com.payroll.employee.dto.response.AuthResponse;
import com.payroll.employee.entity.User;
import com.payroll.employee.exception.DuplicateResourceException;
import com.payroll.employee.exception.ResourceNotFoundException;
import com.payroll.employee.exception.ValidationException;
import com.payroll.employee.repository.EmployeeRepository;
import com.payroll.employee.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Slf4j @Service @RequiredArgsConstructor
public class AuthService {
  private final UserRepository users; private final EmployeeRepository employees; private final PasswordEncoder encoder; private final JwtService jwt;
  public String register(RegisterRequest request) {
    if (users.existsByUsername(request.username())) throw new DuplicateResourceException("Username already exists: " + request.username());
    employees.findById(request.empId()).orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + request.empId()));
    users.save(User.builder().empId(request.empId()).username(request.username()).password(encoder.encode(request.password())).role(request.role().toUpperCase()).build());
    log.info("Registered user {}", request.username());
    return "User registered successfully";
  }
  public AuthResponse login(LoginRequest request) {
    User user = users.findByUsername(request.username()).orElseThrow(() -> new ValidationException("Invalid username or password"));
    if (!encoder.matches(request.password(), user.getPassword())) throw new ValidationException("Invalid username or password");
    return new AuthResponse(jwt.generate(user), user.getRole(), user.getEmpId(), jwt.expiration());
  }
}
