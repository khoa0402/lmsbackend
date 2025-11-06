package com.lms.service;

import com.lms.dto.EmployeeDTO;
import com.lms.entity.Employee;
import com.lms.exception.LmsException;
import com.lms.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService{
    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public Long addEmployee(EmployeeDTO employeeDTO) throws LmsException {
        if(employeeDTO.getEmail()!=null && employeeRepository.findByEmail(employeeDTO.getEmail()).isPresent()) throw new LmsException("EMPLOYEE_ALREADY_EXISTS");
        if(employeeDTO.getIdNumber()!=null && employeeRepository.findByIdNumber(employeeDTO.getIdNumber()).isPresent()) throw new LmsException("EMPLOYEE_ALREADY_EXISTS");
        return employeeRepository.save(employeeDTO.toEntity()).getId();
    }

    @Override
    public EmployeeDTO getEmployeeById(Long id) throws LmsException {
        return employeeRepository.findById(id).orElseThrow(()->new LmsException("EMPLOYEE_NOT_FOUND")).toDTO();
    }

    @Override
    public EmployeeDTO updateEmployee(EmployeeDTO employeeDTO) throws LmsException {
        employeeRepository.findById(employeeDTO.getId()).orElseThrow(()->new LmsException("EMPLOYEE_NOT_FOUND"));
        return employeeRepository.save(employeeDTO.toEntity()).toDTO();
    }

    @Override
    public Boolean employeeExists(Long id) throws LmsException {
        return employeeRepository.existsById(id);
    }

    @Override
    public List<EmployeeDTO> getAllEmployees() throws LmsException {
        return ((List<Employee>) employeeRepository.findAll()).stream().map(employee -> employee.toDTO()).toList();
    }

    @Override
    public List<EmployeeDTO> getEmployeesByManagerId(Long managerId) throws LmsException {
        return employeeRepository.findByManagerId(managerId)
                .stream()
                .map(Employee::toDTO)
                .toList();
    }
}
