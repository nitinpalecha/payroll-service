package com.payroll.employee.entity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder @EqualsAndHashCode @ToString
@Entity @Table(name = "employees")
public class Employee {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
  @Column(name = "emp_code", unique = true, nullable = false, length = 20) private String empCode;
  @Column(name = "first_name", nullable = false, length = 100) private String firstName;
  @Column(name = "last_name", nullable = false, length = 100) private String lastName;
  @Column(nullable = false, unique = true, length = 150) private String email;
  private String phone;
  private String department;
  private String designation;
  @Column(name = "date_of_joining") private LocalDate dateOfJoining;
  @Column(name = "base_salary", precision = 12, scale = 2) private BigDecimal baseSalary;
  @Column(name = "bank_account_no") private String bankAccountNo;
  @Column(name = "bank_name") private String bankName;
  @Column(name = "ifsc_code") private String ifscCode;
  @Column(name = "pan_number") private String panNumber;
  @Builder.Default private String status = "ACTIVE";
  @Column(name = "created_at") private LocalDateTime createdAt;
  @Column(name = "updated_at") private LocalDateTime updatedAt;
  @PrePersist void prePersist() { createdAt = LocalDateTime.now(); updatedAt = createdAt; }
  @PreUpdate void preUpdate() { updatedAt = LocalDateTime.now(); }
}
