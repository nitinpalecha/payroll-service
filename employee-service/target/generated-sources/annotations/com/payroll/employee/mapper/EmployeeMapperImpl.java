package com.payroll.employee.mapper;

import com.payroll.employee.dto.request.EmployeeRequest;
import com.payroll.employee.dto.response.EmployeeResponse;
import com.payroll.employee.entity.Employee;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-27T09:55:23+0530",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.11 (Oracle Corporation)"
)
@Component
public class EmployeeMapperImpl implements EmployeeMapper {

    @Override
    public Employee toEntity(EmployeeRequest request) {
        if ( request == null ) {
            return null;
        }

        Employee.EmployeeBuilder employee = Employee.builder();

        employee.firstName( request.firstName() );
        employee.lastName( request.lastName() );
        employee.email( request.email() );
        employee.phone( request.phone() );
        employee.department( request.department() );
        employee.designation( request.designation() );
        employee.dateOfJoining( request.dateOfJoining() );
        employee.baseSalary( request.baseSalary() );
        employee.bankAccountNo( request.bankAccountNo() );
        employee.bankName( request.bankName() );
        employee.ifscCode( request.ifscCode() );
        employee.panNumber( request.panNumber() );

        return employee.build();
    }

    @Override
    public EmployeeResponse toResponse(Employee employee) {
        if ( employee == null ) {
            return null;
        }

        Long id = null;
        String empCode = null;
        String firstName = null;
        String lastName = null;
        String email = null;
        String phone = null;
        String department = null;
        String designation = null;
        LocalDate dateOfJoining = null;
        BigDecimal baseSalary = null;
        String bankAccountNo = null;
        String bankName = null;
        String ifscCode = null;
        String panNumber = null;
        String status = null;
        LocalDateTime createdAt = null;

        id = employee.getId();
        empCode = employee.getEmpCode();
        firstName = employee.getFirstName();
        lastName = employee.getLastName();
        email = employee.getEmail();
        phone = employee.getPhone();
        department = employee.getDepartment();
        designation = employee.getDesignation();
        dateOfJoining = employee.getDateOfJoining();
        baseSalary = employee.getBaseSalary();
        bankAccountNo = employee.getBankAccountNo();
        bankName = employee.getBankName();
        ifscCode = employee.getIfscCode();
        panNumber = employee.getPanNumber();
        status = employee.getStatus();
        createdAt = employee.getCreatedAt();

        EmployeeResponse employeeResponse = new EmployeeResponse( id, empCode, firstName, lastName, email, phone, department, designation, dateOfJoining, baseSalary, bankAccountNo, bankName, ifscCode, panNumber, status, createdAt );

        return employeeResponse;
    }
}
