package com.lms.entity;


import com.lms.dto.LeaveBalanceDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class LeaveBalance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    private int year; // ví dụ 2025

    private double totalDefaultDays;  // tổng số ngày nghỉ phép mặc định trong năm (vd: 12)
    private double usedDays;          // tổng số ngày đã nghỉ (từ các request completed)
    private double pendingDays;       // tổng số ngày đang chờ duyệt (status = schedule)
    private double remainingDays;     // tổng số ngày còn lại trong năm
    private double carriedOverDays;   // tổng số ngày nghỉ còn dư từ năm trước được cộng dồn

    public LeaveBalanceDTO toDTO() {
        return new LeaveBalanceDTO(
                this.id,
                this.employee != null ? this.employee.getId() : null,
                this.employee != null ? this.employee.getName() : null,
                this.year,
                this.totalDefaultDays,
                this.usedDays,
                this.pendingDays,
                this.remainingDays,
                this.carriedOverDays
        );
    }

    public void updateRemainingDays() {
        this.remainingDays = totalDefaultDays + carriedOverDays - usedDays;
    }
}
