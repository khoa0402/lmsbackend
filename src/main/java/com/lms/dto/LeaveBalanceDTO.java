package com.lms.dto;

import com.lms.entity.Employee;
import com.lms.entity.LeaveBalance;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaveBalanceDTO {
    private Long id;
    private Long employeeId;
    private String employeeName;
    private int year;
    private double totalDefaultDays;
    private double usedDays;
    private double pendingDays;
    private double remainingDays;
    private double carriedOverDays;

    public LeaveBalance toEntity() {
        LeaveBalance entity = new LeaveBalance();
        entity.setId(this.id);

        if (this.employeeId != null) {
            Employee emp = new Employee();
            emp.setId(this.employeeId);
            entity.setEmployee(emp);
        } else {
            entity.setEmployee(null);
        }

        entity.setYear(this.year);
        entity.setTotalDefaultDays(this.totalDefaultDays);
        entity.setUsedDays(this.usedDays);
        entity.setPendingDays(this.pendingDays);
        entity.setRemainingDays(this.remainingDays);
        entity.setCarriedOverDays(this.carriedOverDays);
        return entity;
    }
}
