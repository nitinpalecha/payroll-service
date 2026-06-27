package com.payroll.employee.dto.request; import jakarta.validation.constraints.NotBlank; public record LoginRequest(@NotBlank String username, @NotBlank String password) {}
