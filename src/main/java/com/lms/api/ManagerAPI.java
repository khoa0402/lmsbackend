package com.lms.api;

import com.lms.dto.ManagerDTO;
import com.lms.dto.ManagerDropdown;
import com.lms.exception.LmsException;
import com.lms.service.ManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/profile/manager")
@CrossOrigin
@Validated
public class ManagerAPI {
    @Autowired
    private ManagerService managerService;

    @PostMapping("/add")
    public ResponseEntity<Long> addManager(@RequestBody ManagerDTO managerDTO) throws LmsException {
        return new ResponseEntity<>(managerService.addManager(managerDTO), HttpStatus.CREATED);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ManagerDTO> getManagerById(@PathVariable Long id) throws LmsException {
        return new ResponseEntity<>(managerService.getManagerById(id), HttpStatus.OK);
    }

    @PutMapping("/update")
    public ResponseEntity<ManagerDTO> updateManager(@RequestBody ManagerDTO managerDTO) throws LmsException {
        return new ResponseEntity<>(managerService.updateManager(managerDTO), HttpStatus.OK);
    }

    @GetMapping("/exists/{id}")
    public ResponseEntity<Boolean> managerExists(@PathVariable Long id) throws LmsException {
        return new ResponseEntity<>(managerService.managerExists(id), HttpStatus.OK);
    }

    @GetMapping("/dropdowns")
    public ResponseEntity<List<ManagerDropdown>> getManagerDropdowns() throws LmsException {
        return new ResponseEntity<>(managerService.getManangerDropdown(), HttpStatus.OK);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<ManagerDTO>> getAllManagers() throws LmsException {
        return new ResponseEntity<>(managerService.getAllManagers(), HttpStatus.OK);
    }

    @GetMapping("/getByEmployee/{employeeId}")
    public ResponseEntity<ManagerDTO> getManagerByEmployee(@PathVariable Long employeeId) throws LmsException {
        return new ResponseEntity<>(managerService.getManagerByEmployeeId(employeeId), HttpStatus.OK);
    }
}
