package com.lms.service;

import com.lms.dto.EmployeeDTO;
import com.lms.dto.LeaveRequestDetails;
import com.lms.dto.ManagerDTO;
import com.lms.dto.Status;
import com.lms.entity.LeaveRequest;
import com.lms.dto.LeaveRequestDTO;
import com.lms.exception.LmsException;
import com.lms.repository.EmployeeRepository;
import com.lms.repository.LeaveRequestRepository;
import com.lms.repository.ManagerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveRequestServiceImpl implements LeaveRequestService {
    @Autowired
    private LeaveRequestRepository leaveRequestRepository;

    @Autowired
    private ManagerRepository managerRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ManagerService managerService;

    @Autowired
    private EmployeeService employeeService;

    @Override
    public Long scheduleLeaveRequest(LeaveRequestDTO leaveRequestDTO) throws LmsException {
        Boolean managerExists = managerRepository.existsById(leaveRequestDTO.getManagerId());
        if (!managerExists) {
            throw new LmsException("MANAGER_NOT_FOUND");
        }
        Boolean employeeExists = employeeRepository.existsById(leaveRequestDTO.getEmployeeId());
        if (!employeeExists) {
            throw new LmsException("EMPLOYEE_NOT_FOUND");
        }
        leaveRequestDTO.setStatus(Status.SCHEDULED);
        return leaveRequestRepository.save(leaveRequestDTO.toEntity()).getId();
    }

    @Override
    public void cancelLeaveRequest(Long leaveRequestId) throws LmsException {
        LeaveRequest leaveRequest = leaveRequestRepository.findById(leaveRequestId).orElseThrow(()->new LmsException("LEAVE_REQUEST_NOT_FOUND"));
        if(leaveRequest.getStatus().equals(Status.CANCELLED)){
            throw new LmsException("LEAVE_REQUEST_ALREADY_CANCELLED");
        }
        leaveRequest.setStatus(Status.CANCELLED);
        leaveRequestRepository.save(leaveRequest);
    }

    @Override
    public void completeLeaveRequest(Long leaveRequestId) throws LmsException {
        LeaveRequest leaveRequest = leaveRequestRepository.findById(leaveRequestId).orElseThrow(()->new LmsException("LEAVE_REQUEST_NOT_FOUND"));
        if(leaveRequest.getStatus().equals(Status.COMPLETED)){
            throw new LmsException("LEAVE_REQUEST_ALREADY_COMPLETED");
        }
        leaveRequest.setStatus(Status.COMPLETED);
        leaveRequestRepository.save(leaveRequest);
    }

    @Override
    public LeaveRequestDTO getLeaveRequestDetails(Long leaveRequestId) throws LmsException {
        return leaveRequestRepository.findById(leaveRequestId).orElseThrow(()->new LmsException("LEAVE_REQUEST_NOT_FOUND")).toDTO();
    }

    @Override
    public LeaveRequestDetails getLeaveRequestDetailsWithName(Long leaveRequestId) throws LmsException {
        LeaveRequestDTO leaveRequestDTO = leaveRequestRepository.findById(leaveRequestId).orElseThrow(()->new LmsException("LEAVE_REQUEST_NOT_FOUND")).toDTO();
        ManagerDTO managerDTO = managerService.getManagerById(leaveRequestDTO.getManagerId());
        EmployeeDTO employeeDTO = employeeService.getEmployeeById(leaveRequestDTO.getEmployeeId());
        return new LeaveRequestDetails(leaveRequestDTO.getId(), leaveRequestDTO.getEmployeeId(), employeeDTO.getName(), employeeDTO.getEmail(), leaveRequestDTO.getManagerId(), managerDTO.getName(), leaveRequestDTO.getFromDate(), leaveRequestDTO.getToDate(), leaveRequestDTO.getStatus(), leaveRequestDTO.getLeaveType());
    }

    @Override
    public List<LeaveRequestDetails> getAllLeaveRequestByEmployeeId(Long employeeId) throws LmsException {
        return leaveRequestRepository.findAllByEmployeeId(employeeId).stream().map(leaveRequest -> {
            ManagerDTO managerDTO = null;
            try {
                managerDTO = managerService.getManagerById(leaveRequest.getManagerId());
                leaveRequest.setManagerName(managerDTO.getName());
            } catch (LmsException e) {
                System.err.println("Manager not found for LeaveRequest ID: " + leaveRequest.getId() + ". Error: " + e.getMessage());
            }
        return leaveRequest;
        }).toList();
    }

    @Override
    public List<LeaveRequestDetails> getAllLeaveRequestByManagerId(Long managerId) throws LmsException {
        return leaveRequestRepository.findAllByManagerId(managerId).stream().map(leaveRequest -> {
            EmployeeDTO employeeDTO = null;
            try {
                employeeDTO = employeeService.getEmployeeById(leaveRequest.getEmployeeId());
                leaveRequest.setEmployeeName(employeeDTO.getName());
                leaveRequest.setEmployeeEmail(employeeDTO.getEmail());
            } catch (LmsException e) {
                System.err.println("Manager not found for LeaveRequest ID: " + leaveRequest.getId() + ". Error: " + e.getMessage());
            }
            return leaveRequest;
        }).toList();
    }
}
