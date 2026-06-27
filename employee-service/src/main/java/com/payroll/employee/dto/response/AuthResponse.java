package com.payroll.employee.dto.response; public record AuthResponse(String token, String role, Long empId, long expiresIn) {}
