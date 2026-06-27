package com.payroll.employee.repository;
import com.payroll.employee.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
  boolean existsByEmail(String email);
  Optional<Employee> findByEmail(String email);
  long countByEmpCodeStartingWith(String prefix);
  List<Employee> findByDepartmentIgnoreCase(String department);
  List<Employee> findByStatus(String status);
  List<Employee> findByDepartmentIgnoreCaseAndStatus(String department, String status);
}
