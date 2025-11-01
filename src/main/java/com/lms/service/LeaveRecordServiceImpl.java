package com.lms.service;

import com.lms.dto.LeaveRecordDTO;
import com.lms.entity.LeaveRecord;
import com.lms.exception.LmsException;
import com.lms.repository.LeaveRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LeaveRecordServiceImpl implements LeaveRecordService{
    private final LeaveRecordRepository leaveRecordRepository;

    @Override
    public Long createLeaveRecord(LeaveRecordDTO request) throws LmsException {
        Optional<LeaveRecord> existingRecord =
                leaveRecordRepository.findByLeaveRequest_Id(request.getLeaveRequestId());
        if (existingRecord.isPresent()) {
            throw new LmsException("LEAVE_RECORD_ALREADY_EXISTS");
        }
        return leaveRecordRepository.save(request.toEntity()).getId();
    }

    @Override
    public void updateLeaveRecord(LeaveRecordDTO request) throws LmsException {
        LeaveRecord existing = leaveRecordRepository.findById(request.getId()).orElseThrow(()->new LmsException("LEAVE_RECORD_NOT_FOUND"));
        existing.setFollowUpdate(request.getFollowUpdate());
        leaveRecordRepository.save(existing);
    }

    @Override
    public LeaveRecordDTO getLeaveRecordByLeaveRequestId(Long leaveRequestId) throws LmsException {
        return leaveRecordRepository.findByLeaveRequest_Id(leaveRequestId).orElseThrow(()->new LmsException("LEAVE_RECORD_NOT_FOUND")).toDTO();
    }

    @Override
    public LeaveRecordDTO getLeaveRecordById(Long recordId) throws LmsException {
        return leaveRecordRepository.findById(recordId).orElseThrow(()->new LmsException("LEAVE_RECORD_NOT_FOUND")).toDTO();
    }
}
