package com.lms.service;

import com.lms.dto.DashboardDTO;
import com.lms.exception.LmsException;

public interface DashboardService {
    DashboardDTO getManagerDashboard(Long managerId) throws LmsException;
}
