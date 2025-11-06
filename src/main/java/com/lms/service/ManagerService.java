package com.lms.service;

import java.util.List;
import com.lms.dto.ManagerDTO;
import com.lms.dto.ManagerDropdown;
import com.lms.exception.LmsException;

public interface ManagerService {
    public Long addManager(ManagerDTO managerDTO) throws LmsException;
    public ManagerDTO getManagerById(Long id) throws LmsException;
    public ManagerDTO updateManager(ManagerDTO managerDTO) throws LmsException;
    public Boolean managerExists(Long id) throws LmsException;
    public List<ManagerDropdown> getManangerDropdown() throws LmsException;
    List<ManagerDTO> getAllManagers() throws LmsException;
    ManagerDTO getManagerByEmployeeId(Long employeeId) throws LmsException;
}
