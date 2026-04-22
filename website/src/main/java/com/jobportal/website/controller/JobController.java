package com.jobportal.website.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jobportal.website.dto.JobDto;
import com.jobportal.website.service.JobService;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    // Add a new job
  @PostMapping("/add")
public JobDto addJob(@RequestBody JobDto jobDto) {

    return jobService.addJob(jobDto);

}

    // Get all jobs
   @GetMapping("/jobs")
public List<JobDto> getAllJobs() {

    return jobService.getAllJobs();

}

    // Get job by ID
    @GetMapping("/{id}")
public JobDto getJobById(@PathVariable Long id) {

    return jobService.getJobById(id);

}

    // Update job
   @PutMapping("/{id}")
public JobDto updateJob(@PathVariable Long id, @RequestBody JobDto jobDto) {

    return jobService.updateJob(id, jobDto);

}

    // Delete job
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteJob(@PathVariable Long id) {
        jobService.deleteJob(id);
        return ResponseEntity.ok("Job deleted successfully");
    }

    // Search jobs by title
   @GetMapping("/search")
public List<JobDto> searchJobs(@RequestParam String keyword) {

    return jobService.searchJobs(keyword);

}
}

