package com.lms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaveRequestDetails {
    private Long id;
    private Long employeeId;
    private String employeeName;
    private String employeeEmail;
    private Long managerId;
    private String managerName;
    private LocalDateTime fromDate;
    private LocalDateTime toDate;
    private Status status;
    private String leaveType;
    private String reason;
}
