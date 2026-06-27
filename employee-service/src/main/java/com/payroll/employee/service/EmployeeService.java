package com.payroll.employee.service;
import com.payroll.employee.dto.request.EmployeeRequest;
import com.payroll.employee.dto.request.EmployeeUpdateRequest;
import com.payroll.employee.dto.response.EmployeeResponse;
import com.payroll.employee.entity.Employee;
import com.payroll.employee.exception.DuplicateResourceException;
import com.payroll.employee.exception.ResourceNotFoundException;
import com.payroll.employee.mapper.EmployeeMapper;
import com.payroll.employee.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Year;
import java.util.List;
@Slf4j @Service @RequiredArgsConstructor
public class EmployeeService {
  private final EmployeeRepository repo; private final EmployeeMapper mapper;
  @Transactional public EmployeeResponse create(EmployeeRequest request) {
    if (repo.existsByEmail(request.email())) throw new DuplicateResourceException("Employee already exists with email: " + request.email());
    Employee employee = mapper.toEntity(request);
    String prefix = "EMP" + Year.now().getValue();
    employee.setEmpCode(prefix + String.format("%03d", repo.countByEmpCodeStartingWith(prefix) + 1));
    employee.setStatus("ACTIVE");
    Employee saved = repo.save(employee);
    log.info("Created employee {}", saved.getEmpCode());
    return mapper.toResponse(saved);
  }
  public List<EmployeeResponse> list(String department, String status) {
    List<Employee> employees = department != null && status != null ? repo.findByDepartmentIgnoreCaseAndStatus(department, status) : department != null ? repo.findByDepartmentIgnoreCase(department) : status != null ? repo.findByStatus(status) : repo.findAll();
    return employees.stream().map(mapper::toResponse).toList();
  }
  public EmployeeResponse get(Long id) { return mapper.toResponse(entity(id)); }
  @Transactional public EmployeeResponse update(Long id, EmployeeUpdateRequest r) {
    Employee e = entity(id);
    if (r.firstName() != null) e.setFirstName(r.firstName()); if (r.lastName() != null) e.setLastName(r.lastName());
    if (r.email() != null && !r.email().equals(e.getEmail())) { if (repo.existsByEmail(r.email())) throw new DuplicateResourceException("Employee already exists with email: " + r.email()); e.setEmail(r.email()); }
    if (r.phone() != null) e.setPhone(r.phone()); if (r.department() != null) e.setDepartment(r.department()); if (r.designation() != null) e.setDesignation(r.designation());
    if (r.dateOfJoining() != null) e.setDateOfJoining(r.dateOfJoining()); if (r.baseSalary() != null) e.setBaseSalary(r.baseSalary());
    if (r.bankAccountNo() != null) e.setBankAccountNo(r.bankAccountNo()); if (r.bankName() != null) e.setBankName(r.bankName()); if (r.ifscCode() != null) e.setIfscCode(r.ifscCode());
    if (r.panNumber() != null) e.setPanNumber(r.panNumber()); if (r.status() != null) e.setStatus(r.status());
    return mapper.toResponse(repo.save(e));
  }
  @Transactional public String deactivate(Long id) { Employee e = entity(id); e.setStatus("RESIGNED"); repo.save(e); return "Employee deactivated"; }
  public List<EmployeeResponse> byDepartment(String department) { return repo.findByDepartmentIgnoreCase(department).stream().map(mapper::toResponse).toList(); }
  private Employee entity(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id)); }
}
