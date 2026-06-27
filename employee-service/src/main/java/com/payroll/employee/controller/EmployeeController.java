package com.payroll.employee.controller;
import com.payroll.employee.dto.request.EmployeeRequest;
import com.payroll.employee.dto.request.EmployeeUpdateRequest;
import com.payroll.employee.dto.response.EmployeeResponse;
import com.payroll.employee.security.RoleGuard;
import com.payroll.employee.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController @RequestMapping("/api/employees") @RequiredArgsConstructor
public class EmployeeController {
  private final EmployeeService service; private final RoleGuard guard;
  @PostMapping public EmployeeResponse create(@RequestHeader("X-Role") String role, @Valid @RequestBody EmployeeRequest request) { guard.require(role, "ADMIN", "HR"); return service.create(request); }
  @GetMapping public List<EmployeeResponse> list(@RequestHeader(value="X-Role", required=false) String role, @RequestParam(required=false) String department, @RequestParam(defaultValue="ACTIVE") String status) { if (role != null) guard.require(role, "ADMIN", "HR"); return service.list(department, status); }
  @GetMapping("/{id}") public EmployeeResponse get(@RequestHeader(value="X-Role", required=false) String role, @RequestHeader(value="X-Emp-Id", required=false) Long empId, @PathVariable Long id) { if (role != null) guard.requireSelfOr(role, empId, id, "ADMIN", "HR"); return service.get(id); }
  @PutMapping("/{id}") public EmployeeResponse update(@RequestHeader("X-Role") String role, @PathVariable Long id, @Valid @RequestBody EmployeeUpdateRequest request) { guard.require(role, "ADMIN", "HR"); return service.update(id, request); }
  @DeleteMapping("/{id}") public Map<String, String> deactivate(@RequestHeader("X-Role") String role, @PathVariable Long id) { guard.require(role, "ADMIN"); return Map.of("message", service.deactivate(id)); }
  @GetMapping("/department/{dept}") public List<EmployeeResponse> byDepartment(@RequestHeader("X-Role") String role, @PathVariable String dept) { guard.require(role, "ADMIN", "HR"); return service.byDepartment(dept); }
}
