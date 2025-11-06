package com.lms.dto;

import com.lms.entity.LeaveRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaveRequestDTO {
    private Long id;
    private Long employeeId;
    private Long managerId;
    private LocalDateTime fromDate;
    private LocalDateTime toDate;
    private Status status;
    private String leaveType;
    private String reason;

    public LeaveRequest toEntity(){
        return new LeaveRequest(id, employeeId, managerId, fromDate, toDate, status, leaveType, reason);
    }

}