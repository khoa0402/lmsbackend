package com.lms.service;

import com.lms.dto.ManagerDTO;
import com.lms.dto.ManagerDropdown;
import com.lms.exception.LmsException;
import com.lms.repository.ManagerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ManagerServiceImpl implements ManagerService{
    @Autowired
    private ManagerRepository managerRepository;

    @Override
    public Long addManager(ManagerDTO managerDTO) throws LmsException {
        if(managerDTO.getEmail()!=null && managerRepository.findByEmail(managerDTO.getEmail()).isPresent()) throw new LmsException("MANAGER_ALREADY_EXISTS");
        if(managerDTO.getIdNumber()!=null && managerRepository.findByIdNumber(managerDTO.getIdNumber()).isPresent()) throw new LmsException("EMPLOYEE_ALREADY_EXISTS");
        return managerRepository.save(managerDTO.toEntity()).getId();
    }

    @Override
    public ManagerDTO getManagerById(Long id) throws LmsException {
        return managerRepository.findById(id).orElseThrow(()->new LmsException("MANAGER_NOT_FOUND")).toDTO();
    }

    @Override
    public ManagerDTO updateManager(ManagerDTO managerDTO) throws LmsException {
        managerRepository.findById(managerDTO.getId()).orElseThrow(()->new LmsException("EMPLOYEE_NOT_FOUND"));
        return managerRepository.save(managerDTO.toEntity()).toDTO();
    }

    @Override
    public Boolean managerExists(Long id) throws LmsException {
        return managerRepository.existsById(id);
    }

    @Override
    public List<ManagerDropdown> getManangerDropdown() throws LmsException {
        return managerRepository.findAllManagerDropdowns();
    }

}
