package com.lms.repository;

import com.lms.entity.LeaveRequest;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface DashboardRepository extends CrudRepository<LeaveRequest, Long> {

    @Query("SELECT lr FROM LeaveRequest lr WHERE lr.managerId = :managerId AND YEAR(lr.fromDate) = :year")
    List<LeaveRequest> findAllByManagerAndYear(Long managerId, int year);

    @Query("SELECT lr FROM LeaveRequest lr WHERE lr.managerId = :managerId AND MONTH(lr.fromDate) = :month AND YEAR(lr.fromDate) = :year")
    List<LeaveRequest> findAllByManagerAndMonth(Long managerId, int month, int year);
}
