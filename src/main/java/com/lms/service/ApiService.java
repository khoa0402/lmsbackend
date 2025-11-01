package com.lms.service;

import com.lms.dto.EmployeeDTO;
import com.lms.dto.ManagerDTO;
import com.lms.dto.Roles;
import com.lms.dto.UserDTO;
import com.lms.exception.LmsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ApiService {
    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private ManagerService managerService;

    public Long addProfile(UserDTO userDTO) throws LmsException {
        if(userDTO.getRole().equals(Roles.MANAGER)) {
            ManagerDTO managerDTO = new ManagerDTO();
            managerDTO.setEmail(userDTO.getEmail());
            managerDTO.setName(userDTO.getName());
            managerDTO.setPassword(userDTO.getPassword());
            return managerService.addManager(managerDTO);
        } else if(userDTO.getRole().equals(Roles.EMPLOYEE)) {
            EmployeeDTO employeeDTO = new EmployeeDTO();
            employeeDTO.setEmail(userDTO.getEmail());
            employeeDTO.setName(userDTO.getName());
            employeeDTO.setPassword(userDTO.getPassword());
            return employeeService.addEmployee(employeeDTO);
        } else if (userDTO.getRole().equals(Roles.ADMIN)) {
            System.out.println("Creating ADMIN user: " + userDTO.getEmail());
            return 0L;
        }
        throw new LmsException("INVALID_ROLE");
    }
}
