package com.lms.service;

import com.lms.dto.*;
import com.lms.entity.LeaveRequest;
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

    @Autowired
    private NotificationService notificationService;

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
        leaveRequestDTO.setStatus(Status.PENDING);

        try {
            EmployeeDTO employeeDTO = employeeService.getEmployeeById(leaveRequestDTO.getEmployeeId());
            NotificationDTO n = new NotificationDTO();
            n.setRecipientId(leaveRequestDTO.getManagerId());
            n.setSenderId(employeeDTO.getId());
            n.setSenderName(employeeDTO.getName());
            n.setTitle("New Leave Request");
            n.setMessage(employeeDTO.getName() + " send new leave request");
            n.setUrl("/manager/leave-requests");
            n.setRead(false);
            n.setType("LEAVE_REQUEST_NEW");
            notificationService.createNotification(n);
        } catch (Exception ex) {
            System.err.println("Failed to create notification: " + ex.getMessage());
        }

        return leaveRequestRepository.save(leaveRequestDTO.toEntity()).getId();
    }

    @Override
    public void cancelLeaveRequest(Long leaveRequestId) throws LmsException {
        LeaveRequest leaveRequest = leaveRequestRepository.findById(leaveRequestId).orElseThrow(()->new LmsException("LEAVE_REQUEST_NOT_FOUND"));
        if(leaveRequest.getStatus().equals(Status.REJECTED)){
            throw new LmsException("LEAVE_REQUEST_ALREADY_REJECTED");
        }
        leaveRequest.setStatus(Status.REJECTED);
        leaveRequestRepository.save(leaveRequest);

        try {
            ManagerDTO managerDTO = managerService.getManagerById(leaveRequest.getManagerId());
            NotificationDTO n = new NotificationDTO();
            n.setRecipientId(leaveRequest.getEmployeeId());
            n.setSenderId(managerDTO.getId());
            n.setSenderName(managerDTO.getName());
            n.setTitle("Leave Request Rejected");
            n.setMessage("Your leave request was rejected by " + managerDTO.getName());
            n.setUrl("/employee/leave-requests");
            n.setRead(false);
            n.setType("LEAVE_REQUEST_REJECTED");
            notificationService.createNotification(n);
        } catch (Exception ex) {
            System.err.println("Failed to create notification: " + ex.getMessage());
        }
    }

    @Override
    public void completeLeaveRequest(Long leaveRequestId) throws LmsException {
        LeaveRequest leaveRequest = leaveRequestRepository.findById(leaveRequestId).orElseThrow(()->new LmsException("LEAVE_REQUEST_NOT_FOUND"));
        if(leaveRequest.getStatus().equals(Status.APPROVED)){
            throw new LmsException("LEAVE_REQUEST_ALREADY_APPROVED");
        }
        leaveRequest.setStatus(Status.APPROVED);
        leaveRequestRepository.save(leaveRequest);

        try {
            ManagerDTO managerDTO = managerService.getManagerById(leaveRequest.getManagerId());
            NotificationDTO n = new NotificationDTO();
            n.setRecipientId(leaveRequest.getEmployeeId());
            n.setSenderId(managerDTO.getId());
            n.setSenderName(managerDTO.getName());
            n.setTitle("Leave Request Approved");
            n.setMessage("Your leave request was approved by " + managerDTO.getName());
            n.setUrl("/employee/leave-requests");
            n.setRead(false);
            n.setType("LEAVE_REQUEST_APPROVED");
            notificationService.createNotification(n);
        } catch (Exception ex) {
            System.err.println("Failed to create notification: " + ex.getMessage());
        }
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
        return new LeaveRequestDetails(leaveRequestDTO.getId(), leaveRequestDTO.getEmployeeId(), employeeDTO.getName(), employeeDTO.getEmail(), leaveRequestDTO.getManagerId(), managerDTO.getName(), leaveRequestDTO.getFromDate(), leaveRequestDTO.getToDate(), leaveRequestDTO.getStatus(), leaveRequestDTO.getLeaveType(), leaveRequestDTO.getReason());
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
