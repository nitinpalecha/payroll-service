package com.payroll.attendance.security;
import com.payroll.attendance.exception.ValidationException;
import org.springframework.stereotype.Component;
import java.util.Arrays;
@Component
public class RoleGuard {
  public void require(String role, String... allowed) {
    if (role == null || Arrays.stream(allowed).noneMatch(role::equalsIgnoreCase)) throw new ValidationException("Access denied for role: " + role);
  }
  public void requireSelfOr(String role, Long requesterEmpId, Long targetEmpId, String... elevated) {
    if (requesterEmpId != null && requesterEmpId.equals(targetEmpId)) return;
    require(role, elevated);
  }
}
