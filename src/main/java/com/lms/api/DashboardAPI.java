package com.lms.api;

import com.lms.dto.DashboardDTO;
import com.lms.exception.LmsException;
import com.lms.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin
public class DashboardAPI {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping("/{managerId}")
    public ResponseEntity<DashboardDTO> getDashboard(@PathVariable Long managerId) throws LmsException {
        return ResponseEntity.ok(dashboardService.getManagerDashboard(managerId));
    }
}
