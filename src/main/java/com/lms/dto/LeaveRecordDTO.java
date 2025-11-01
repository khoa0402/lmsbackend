package com.lms.dto;

import com.lms.entity.LeaveRecord;
import com.lms.entity.LeaveRequest;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaveRecordDTO {
    private Long id;
    private Long employeeId;
    private Long managerId;
    private Long leaveRequestId;
    private LocalDate followUpdate;
    private LocalDateTime createAt;

    public LeaveRecord toEntity(){
        return new LeaveRecord(id, employeeId, managerId, new LeaveRequest(leaveRequestId), followUpdate, createAt);
    }
}
