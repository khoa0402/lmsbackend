package com.lms.entity;

import com.lms.dto.Status;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import com.lms.dto.LeaveRequestDTO;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class LeaveRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long employeeId;
    private Long managerId;
    private LocalDateTime fromDate;
    private LocalDateTime toDate;
    private Status status;
    private String leaveType;
    private String reason;

    public LeaveRequestDTO toDTO(){
        return new LeaveRequestDTO(id, employeeId, managerId, fromDate, toDate, status, leaveType, reason);
    }

    public LeaveRequest(Long id){
        this.id = id;
    }
}
