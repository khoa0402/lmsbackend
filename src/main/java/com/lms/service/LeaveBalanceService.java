package com.lms.service;

import com.lms.dto.LeaveBalanceDTO;

public interface LeaveBalanceService {
    LeaveBalanceDTO getLeaveBalance(Long employeeId, int year);
}
