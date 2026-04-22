package com.jobportal.website.controller;



import java.util.List;

import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import com.jobportal.website.dto.JobDto;
import com.jobportal.website.dto.UserDto;
import com.jobportal.website.service.JobService;
import com.jobportal.website.service.UserService;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;
    private final JobService jobService;

    // Get All Users
    @GetMapping("/users")
    public List<UserDto> getAllUsers() {
        return userService.getAllUsers();
    }

    // Delete User
    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable Long id) {

        userService.deleteUser(id);
        return "User deleted successfully";

    }

    // Get All Jobs
    @GetMapping("/jobs")
    public List<JobDto> getAllJobs() {

        return jobService.getAllJobs();

    }

    // Delete Job
    @DeleteMapping("/jobs/{id}")
    public String deleteJob(@PathVariable Long id) {

        jobService.deleteJob(id);
        return "Job deleted successfully";

    }

}