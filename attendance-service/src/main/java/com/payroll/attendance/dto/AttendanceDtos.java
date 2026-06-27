package com.payroll.attendance.dto;
import jakarta.validation.constraints.*; import java.time.LocalDate; import java.util.List;
public class AttendanceDtos {
 public record MarkAttendanceRequest(@NotNull Long empId,@NotNull LocalDate date,@NotBlank String status,String remarks){}
 public record AttendanceResponse(Long id,Long empId,LocalDate date,String status,String remarks){}
 public record AttendanceItem(LocalDate date,String status,String remarks){}
 public record MonthlyAttendanceResponse(Long empId,int month,int year,int totalWorkingDays,long presentDays,long absentDays,long halfDays,long wfhDays,List<AttendanceItem> attendanceList){}
 public record AttendanceSummaryResponse(Long empId,int month,int year,int totalWorkingDays,long presentDays,double lossOfPayDays){}
 public record LeaveApplyRequest(@NotNull Long empId,@NotBlank String leaveType,@NotNull LocalDate fromDate,@NotNull LocalDate toDate,String reason){}
 public record LeaveApprovalRequest(@NotBlank String status,@NotNull Long approvedBy){}
 public record LeaveResponse(Long id,Long empId,String leaveType,LocalDate fromDate,LocalDate toDate,int totalDays,String reason,String status,Long approvedBy){}
 public record BalancePart(int total,int used,int remaining){}
 public record LeaveBalanceResponse(Long empId,BalancePart casualLeave,BalancePart sickLeave,BalancePart earnedLeave){}
}
