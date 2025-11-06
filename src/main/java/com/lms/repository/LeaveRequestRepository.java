package com.lms.repository;

import com.lms.dto.LeaveRequestDetails;
import com.lms.entity.LeaveRequest;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface LeaveRequestRepository extends CrudRepository<LeaveRequest, Long> {
    @Query("SELECT new com.lms.dto.LeaveRequestDetails(a.id, a.employeeId, null, null, a.managerId, null, a.fromDate, a.toDate, a.status, a.leaveType, a.reason) FROM LeaveRequest a WHERE a.employeeId = ?1")
    List<LeaveRequestDetails> findAllByEmployeeId(Long employeeId);

    @Query("SELECT new com.lms.dto.LeaveRequestDetails(a.id, a.employeeId, null, null, a.managerId, null, a.fromDate, a.toDate, a.status, a.leaveType, a.reason) FROM LeaveRequest a WHERE a.managerId = ?1")
    List<LeaveRequestDetails> findAllByManagerId(Long managerId);

    @Query("SELECT lr FROM LeaveRequest lr WHERE lr.employeeId = :employeeId AND YEAR(lr.fromDate) = :year")
    List<LeaveRequest> findByEmployeeIdAndYear(Long employeeId, int year);
}
