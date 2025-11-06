package com.lms.service;

import java.util.List;

import com.lms.dto.EmployeeDTO;
import com.lms.exception.LmsException;

public interface EmployeeService {
    public Long addEmployee(EmployeeDTO employeeDTO) throws LmsException;
    public EmployeeDTO getEmployeeById(Long id) throws LmsException;
    public EmployeeDTO updateEmployee(EmployeeDTO employeeDTO) throws LmsException;
    public Boolean employeeExists(Long id) throws LmsException;
    public List<EmployeeDTO> getAllEmployees() throws LmsException;
    List<EmployeeDTO> getEmployeesByManagerId(Long managerId) throws LmsException;

}
