package com.lms.api;

import com.lms.dto.EmployeeDTO;
import com.lms.dto.LeaveRequestDetails;
import com.lms.dto.LeaveRequestDTO;
import com.lms.exception.LmsException;
import com.lms.service.LeaveRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leave-request")
@CrossOrigin
@Validated
public class LeaveRequestAPI {
    @Autowired
    private LeaveRequestService leaveRequestService;

    @PostMapping("/schedule")
    public ResponseEntity<Long> scheduleLeaveRequest(@RequestBody LeaveRequestDTO leaveRequestDTO) throws LmsException{
        return new ResponseEntity<>(leaveRequestService.scheduleLeaveRequest(leaveRequestDTO), HttpStatus.CREATED);
    }

    @PutMapping("/cancel/{leaveRequestId}")
    public ResponseEntity<String> cancelLeaveRequest(@PathVariable Long leaveRequestId) throws LmsException{
        leaveRequestService.cancelLeaveRequest(leaveRequestId);
        return new ResponseEntity<>("Leave Request Cancelled", HttpStatus.OK);
    }

    @PutMapping("/complete/{leaveRequestId}")
    public ResponseEntity<String> completeLeaveRequest(@PathVariable Long leaveRequestId) throws LmsException{
        leaveRequestService.completeLeaveRequest(leaveRequestId);
        return new ResponseEntity<>("Leave Request Completed", HttpStatus.OK);
    }

    @GetMapping("/get/{leaveRequestId}")
    public ResponseEntity<LeaveRequestDTO> getLeaveRequestDetails(@PathVariable Long leaveRequestId) throws LmsException{
        return new ResponseEntity<>(leaveRequestService.getLeaveRequestDetails(leaveRequestId), HttpStatus.OK);
    }

    @GetMapping("/get/details/{leaveRequestId}")
    public ResponseEntity<LeaveRequestDetails> getLeaveRequestDetailsWithName(@PathVariable Long leaveRequestId) throws LmsException{
        return new ResponseEntity<>(leaveRequestService.getLeaveRequestDetailsWithName(leaveRequestId), HttpStatus.OK);
    }

    @GetMapping("/getAllByEmployee/{employeeId}")
    public ResponseEntity<List<LeaveRequestDetails>> getAllLeaveRequestByEmployeeId(@PathVariable Long employeeId) throws LmsException{
        return new ResponseEntity<>(leaveRequestService.getAllLeaveRequestByEmployeeId(employeeId), HttpStatus.OK);
    }

    @GetMapping("/getAllByManager/{managerId}")
    public ResponseEntity<List<LeaveRequestDetails>> getAllLeaveRequestByManagerId(@PathVariable Long managerId) throws LmsException{
        return new ResponseEntity<>(leaveRequestService.getAllLeaveRequestByManagerId(managerId), HttpStatus.OK);
    }
}
