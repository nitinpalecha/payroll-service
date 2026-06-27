package com.payroll.employee.dto.request;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
public record EmployeeRequest(
  @NotBlank @Size(max = 100) String firstName,
  @NotBlank @Size(max = 100) String lastName,
  @Email @NotBlank String email,
  @Size(max = 15) String phone,
  String department,
  String designation,
  LocalDate dateOfJoining,
  @NotNull @DecimalMin("0.0") BigDecimal baseSalary,
  String bankAccountNo,
  String bankName,
  String ifscCode,
  @Pattern(regexp = "[A-Z]{5}[0-9]{4}[A-Z]{1}", message = "Invalid PAN format") String panNumber
) {}
