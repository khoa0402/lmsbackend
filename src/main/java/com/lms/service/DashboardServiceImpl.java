package com.lms.service;

import com.lms.dto.EmployeeLeaveSummary;
import com.lms.dto.DashboardDTO;
import com.lms.entity.Employee;
import com.lms.entity.LeaveBalance;
import com.lms.entity.LeaveRequest;
import com.lms.exception.LmsException;
import com.lms.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final EmployeeRepository employeeRepository;
    private final LeaveBalanceRepository leaveBalanceRepository;
    private final DashboardRepository dashboardRepository;

    @Override
    public DashboardDTO getManagerDashboard(Long managerId) throws LmsException {
        int currentYear = LocalDate.now().getYear();
        YearMonth currentMonth = YearMonth.now();

        // 1️⃣ Danh sách nhân viên mà Manager quản lý
        List<Employee> employees = employeeRepository.findByManagerId(managerId);
        int totalEmployees = employees.size();

        // 2️⃣ Lấy tất cả request mà Manager này duyệt trong năm
        List<LeaveRequest> allRequests = dashboardRepository.findAllByManagerAndYear(managerId, currentYear);
        int totalLeaveRequests = allRequests.size();

        // 3️⃣ Tính số request trong tháng hiện tại
        long leaveRequestsThisMonth = allRequests.stream()
                .filter(req -> YearMonth.from(req.getFromDate()).equals(currentMonth))
                .count();

        // 4️⃣ Thống kê bar chart: leaveType theo tháng
        Map<Integer, Map<String, Long>> leaveTypeByMonth = allRequests.stream()
                .collect(Collectors.groupingBy(
                        req -> req.getFromDate().getMonthValue(),
                        Collectors.groupingBy(LeaveRequest::getLeaveType, Collectors.counting())
                ));

        // 5️⃣ Pie chart: tổng số request theo trạng thái (status)
        Map<String, Long> leaveStatusSummary = allRequests.stream()
                .collect(Collectors.groupingBy(
                        req -> req.getStatus().name(), // nếu status là Enum
                        Collectors.counting()
                ));

        // 6️⃣ Bảng thống kê từng nhân viên
        List<EmployeeLeaveSummary> employeeLeaveSummary = employees.stream()
                .map(emp -> {
                    LeaveBalance lb = leaveBalanceRepository
                            .findByEmployeeIdAndYear(emp.getId(), currentYear)
                            .orElse(null);
                    if (lb == null) {
                        return new EmployeeLeaveSummary(emp.getId(), emp.getName(), 0, 12, 0);
                    }
                    return new EmployeeLeaveSummary(
                            emp.getId(),
                            emp.getName(),
                            lb.getUsedDays(),
                            lb.getRemainingDays(),
                            lb.getCarriedOverDays()
                    );
                })
                .toList();

        // 7️⃣ Gộp kết quả
        DashboardDTO dashboard = new DashboardDTO();
        dashboard.setManagerId(managerId);
        dashboard.setTotalEmployees(totalEmployees);
        dashboard.setTotalLeaveRequests(totalLeaveRequests);
        dashboard.setLeaveRequestsThisMonth((int) leaveRequestsThisMonth);
        dashboard.setLeaveTypeByMonth(leaveTypeByMonth);
        dashboard.setLeaveStatusSummary(leaveStatusSummary);
        dashboard.setEmployeeLeaveSummary(employeeLeaveSummary);

        return dashboard;
    }
}
