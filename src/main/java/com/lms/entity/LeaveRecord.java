package com.lms.entity;

import com.lms.dto.LeaveRecordDTO;
import com.lms.dto.LeaveRequestDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class LeaveRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long employeeId;
    private Long managerId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "leaveRequest_id")
    private LeaveRequest leaveRequest;

    private LocalDate followUpdate;
    private LocalDateTime createAt;

    public LeaveRecordDTO toDTO(){
        return new LeaveRecordDTO(id, employeeId, managerId, leaveRequest.getId(), followUpdate, createAt);
    }
}
