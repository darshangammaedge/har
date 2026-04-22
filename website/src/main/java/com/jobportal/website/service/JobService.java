package com.jobportal.website.service;

import java.util.List;
import com.jobportal.website.dto.JobDto;


public interface JobService {
 
    List<JobDto> getAllJobs();

    JobDto addJob(JobDto jobDto);

    JobDto getJobById(Long id);

    JobDto updateJob(Long id, JobDto jobDto);

    void deleteJob(Long id);

    List<JobDto> searchJobs(String keyword);
}