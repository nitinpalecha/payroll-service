package com.payroll.employee.entity;
import jakarta.persistence.*;
import lombok.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder @EqualsAndHashCode @ToString
@Entity @Table(name = "users")
public class User {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
  @Column(name = "emp_id", nullable = false) private Long empId;
  @Column(nullable = false, unique = true) private String username;
  @Column(nullable = false) private String password;
  @Column(nullable = false) private String role;
}
