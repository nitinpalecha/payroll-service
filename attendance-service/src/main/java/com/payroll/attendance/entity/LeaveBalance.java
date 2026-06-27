package com.payroll.attendance.entity;
import jakarta.persistence.*; import lombok.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder @EqualsAndHashCode @ToString @Entity @Table(name="leave_balance")
public class LeaveBalance { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @Column(name="emp_id", unique=true, nullable=false) private Long empId; @Builder.Default @Column(name="casual_leave") private int casualLeave=12; @Builder.Default @Column(name="sick_leave") private int sickLeave=12; @Builder.Default @Column(name="earned_leave") private int earnedLeave=15; private int year; }
