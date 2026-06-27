package com.payroll.employee.dto.response;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
public record EmployeeResponse(Long id, String empCode, String firstName, String lastName, String email, String phone, String department, String designation, LocalDate dateOfJoining, BigDecimal baseSalary, String bankAccountNo, String bankName, String ifscCode, String panNumber, String status, LocalDateTime createdAt) {}
