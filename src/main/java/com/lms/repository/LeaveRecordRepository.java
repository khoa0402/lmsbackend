package com.lms.repository;

import com.lms.entity.LeaveRecord;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface LeaveRecordRepository extends CrudRepository<LeaveRecord, Long> {
    Optional<LeaveRecord> findByLeaveRequest_Id (Long leaveRequestId);
}
