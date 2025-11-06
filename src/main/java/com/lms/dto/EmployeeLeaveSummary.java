package com.lms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeLeaveSummary {
    private Long employeeId;
    private String employeeName;
    private double usedDays;
    private double remainingDays;
    private double carriedOverDays;
}
