package com.lms.service;

import com.lms.dto.LeaveRecordDTO;
import com.lms.exception.LmsException;

public interface LeaveRecordService {
    public Long createLeaveRecord(LeaveRecordDTO request) throws LmsException;
    public void updateLeaveRecord(LeaveRecordDTO request) throws LmsException;
    public LeaveRecordDTO getLeaveRecordByLeaveRequestId(Long leaveRequestId) throws LmsException;
    public LeaveRecordDTO getLeaveRecordById(Long recordId) throws LmsException;

}
