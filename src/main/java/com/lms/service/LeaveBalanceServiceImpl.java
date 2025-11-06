package com.lms.service;

import com.lms.dto.LeaveBalanceDTO;
import com.lms.entity.Employee;
import com.lms.entity.LeaveBalance;
import com.lms.entity.LeaveRequest;
import com.lms.repository.EmployeeRepository;
import com.lms.repository.LeaveBalanceRepository;
import com.lms.repository.LeaveRequestRepository;
import com.lms.utility.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LeaveBalanceServiceImpl implements LeaveBalanceService {

    @Autowired
    private LeaveBalanceRepository leaveBalanceRepository;

    @Autowired
    private LeaveRequestRepository leaveRequestRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public LeaveBalanceDTO getLeaveBalance(Long employeeId, int year) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        // Lấy hoặc tạo LeaveBalance cho năm hiện tại
        LeaveBalance balance = leaveBalanceRepository
                .findByEmployeeIdAndYear(employeeId, year)
                .orElseGet(() -> createDefaultBalance(employee));

        // Tính toán lại các giá trị
        double usedDays = 0;
        double pendingDays = 0;

        List<LeaveRequest> requests = leaveRequestRepository
                .findByEmployeeIdAndYear(employeeId, year);

        for (LeaveRequest req : requests) {
            long days = DateUtils.calculateLeaveDays(req.getFromDate(), req.getToDate());
            switch (req.getStatus().toString()) {
                case "APPROVED" -> usedDays += days;
                case "PENDING" -> pendingDays += days;
            }
        }

        balance.setUsedDays(usedDays);
        balance.setPendingDays(pendingDays);
        balance.updateRemainingDays();

        leaveBalanceRepository.save(balance);

        return balance.toDTO();
    }

    private LeaveBalance createDefaultBalance(Employee employee) {
        LeaveBalance lb = new LeaveBalance();
        lb.setEmployee(employee);
        lb.setYear(LocalDate.now().getYear());
        lb.setTotalDefaultDays(12); // mặc định 12 ngày/năm
        lb.setCarriedOverDays(0);
        lb.setUsedDays(0);
        lb.setPendingDays(0);
        lb.updateRemainingDays();
        return leaveBalanceRepository.save(lb);
    }
}
