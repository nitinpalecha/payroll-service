package com.payroll.employee.dto.request;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
public record EmployeeUpdateRequest(String firstName, String lastName, @Email String email, String phone, String department, String designation, LocalDate dateOfJoining, @DecimalMin("0.0") BigDecimal baseSalary, String bankAccountNo, String bankName, String ifscCode, @Pattern(regexp = "[A-Z]{5}[0-9]{4}[A-Z]{1}", message = "Invalid PAN format") String panNumber, String status) {}
