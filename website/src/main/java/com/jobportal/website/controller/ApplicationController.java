package com.jobportal.website.controller;


import java.util.List;

import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import com.jobportal.website.dto.ApplicationDto;
import com.jobportal.website.service.ApplicationService;
@RestController
@RequestMapping("/applications")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;

    // Apply for a Job
    @PostMapping("/apply")
    public ApplicationDto applyJob(@RequestBody ApplicationDto dto) {

        return applicationService.applyJob(dto);

    }

    // Get All Applications
    @GetMapping
    public List<ApplicationDto> getAllApplications() {

        return applicationService.getAllApplications();

    }

    // Get Applications by User
    @GetMapping("/user/{userId}")
    public List<ApplicationDto> getApplicationsByUser(@PathVariable Long userId) {

        return applicationService.getApplicationsByUser(userId);

    }

}