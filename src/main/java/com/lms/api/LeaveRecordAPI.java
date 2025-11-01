package com.lms.api;

import com.lms.dto.LeaveRecordDTO;
import com.lms.exception.LmsException;
import com.lms.service.LeaveRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/leave-report")
@Validated
@RequiredArgsConstructor
public class LeaveRecordAPI {
    private final LeaveRecordService leaveRecordService;

    @PostMapping("/create")
    public ResponseEntity<Long> createLeaveReport(@RequestBody LeaveRecordDTO request) throws LmsException {
        return new ResponseEntity<>(leaveRecordService.createLeaveRecord(request), HttpStatus.CREATED);
    }

    @PutMapping("/update")
    public ResponseEntity<String> updateLeaveReport(@RequestBody LeaveRecordDTO request) throws LmsException {
        leaveRecordService.updateLeaveRecord(request);
        return new ResponseEntity<>("Leave Request Updated", HttpStatus.OK);
    }

    @GetMapping("/getByLeaveRequestId/{leaveRequestId}")
    public ResponseEntity<LeaveRecordDTO> getLeaveReportByLeaveRequestId(@PathVariable Long leaveRequestId) throws LmsException {
        return new ResponseEntity<>(leaveRecordService.getLeaveRecordByLeaveRequestId(leaveRequestId), HttpStatus.OK);
    }

    @GetMapping("/getById/{recordId}")
    public ResponseEntity<LeaveRecordDTO> getLeaveReportById(@PathVariable Long recordId) throws LmsException {
        return new ResponseEntity<>(leaveRecordService.getLeaveRecordById(recordId), HttpStatus.OK);
    }
}
