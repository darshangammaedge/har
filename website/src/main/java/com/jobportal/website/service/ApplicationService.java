package com.jobportal.website.service;

import java.util.List;

import com.jobportal.website.dto.ApplicationDto;

public interface ApplicationService {

    ApplicationDto applyJob(ApplicationDto dto);

     List<ApplicationDto> getAllApplications();

    List<ApplicationDto> getApplicationsByUser(Long userId);
}