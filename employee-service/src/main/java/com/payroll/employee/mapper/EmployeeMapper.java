package com.payroll.employee.mapper;
import com.payroll.employee.dto.request.EmployeeRequest;
import com.payroll.employee.dto.response.EmployeeResponse;
import com.payroll.employee.entity.Employee;
import org.mapstruct.Mapper;
@Mapper(componentModel = "spring")
public interface EmployeeMapper {
  Employee toEntity(EmployeeRequest request);
  EmployeeResponse toResponse(Employee employee);
}
