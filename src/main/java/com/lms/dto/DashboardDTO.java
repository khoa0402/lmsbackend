package com.lms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardDTO {
    private Long managerId;

    // Tổng số liệu
    private int totalEmployees;
    private int totalLeaveRequests;
    private int leaveRequestsThisMonth;

    // Dữ liệu biểu đồ
    private Map<Integer, Map<String, Long>> leaveTypeByMonth; // Bar chart
    private Map<String, Long> leaveStatusSummary; // Pie chart: Pending/Approved/Rejected

    // Dữ liệu bảng nhân viên
    private List<EmployeeLeaveSummary> employeeLeaveSummary;

}
