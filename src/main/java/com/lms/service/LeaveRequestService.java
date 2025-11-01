package com.lms.service;

import com.lms.dto.LeaveRequestDetails;
import com.lms.dto.LeaveRequestDTO;
import com.lms.exception.LmsException;

import java.util.List;

public interface LeaveRequestService {
    Long scheduleLeaveRequest(LeaveRequestDTO leaveRequestDTO) throws LmsException;
    void cancelLeaveRequest(Long leaveRequestId) throws LmsException;
    void completeLeaveRequest(Long leaveRequestId) throws LmsException;
    LeaveRequestDTO getLeaveRequestDetails(Long leaveRequestId) throws LmsException;
    LeaveRequestDetails getLeaveRequestDetailsWithName(Long leaveRequestId) throws LmsException;
    List<LeaveRequestDetails> getAllLeaveRequestByEmployeeId(Long employeeId) throws LmsException;
    List<LeaveRequestDetails> getAllLeaveRequestByManagerId(Long managerId) throws LmsException;
}
