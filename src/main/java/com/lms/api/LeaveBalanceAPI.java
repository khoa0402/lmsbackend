package com.lms.api;

import com.lms.dto.LeaveBalanceDTO;
import com.lms.service.LeaveBalanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/leave-balance")
public class LeaveBalanceAPI {
    @Autowired
    private LeaveBalanceService leaveBalanceService;

    @GetMapping("/{employeeId}/{year}")
    public LeaveBalanceDTO getLeaveBalance(@PathVariable Long employeeId, @PathVariable int year) {
        return leaveBalanceService.getLeaveBalance(employeeId, year);
    }
}
