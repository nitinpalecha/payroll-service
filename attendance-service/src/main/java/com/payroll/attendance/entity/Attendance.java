package com.payroll.attendance.entity;
import jakarta.persistence.*; import lombok.*; import java.time.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder @EqualsAndHashCode @ToString @Entity @Table(name="attendance", uniqueConstraints=@UniqueConstraint(columnNames={"emp_id","date"}))
public class Attendance { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @Column(name="emp_id", nullable=false) private Long empId; @Column(nullable=false) private LocalDate date; @Column(nullable=false) private String status; private String remarks; @Column(name="created_at") private LocalDateTime createdAt; @PrePersist void pre(){ createdAt=LocalDateTime.now(); } }
