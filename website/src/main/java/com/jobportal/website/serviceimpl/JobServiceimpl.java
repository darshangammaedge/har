package com.jobportal.website.serviceimpl;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.jobportal.website.dto.JobDto;
import com.jobportal.website.exception.ResourceNotFoundException;
import com.jobportal.website.model.Job;
import com.jobportal.website.repository.JobRepository;
import com.jobportal.website.service.JobService;

@Service
public class JobServiceimpl implements JobService {

    @Autowired
    private JobRepository jobRepository;

    // Add Job
    @Override
    public JobDto addJob(JobDto dto) {

        Job job = Job.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .location(dto.getLocation())
                .salary(dto.getSalary())
                .company(dto.getCompany())
                .build();

        Job savedJob = jobRepository.save(job);

        return JobDto.builder()
                .id(savedJob.getId())
                .title(savedJob.getTitle())
                .description(savedJob.getDescription())
                .location(savedJob.getLocation())
                .salary(savedJob.getSalary())
                .company(savedJob.getCompany())
                .build();
    }

    // Get All Jobs
    @Override
    public List<JobDto> getAllJobs() {
        return jobRepository.findAll()
                .stream()
                .map(job -> JobDto.builder()
                        .id(job.getId())
                        .title(job.getTitle())
                        .description(job.getDescription())
                        .location(job.getLocation())
                        .salary(job.getSalary())
                        .company(job.getCompany())
                        .build())
                .toList();
    }

    // Get Job By ID
    @Override
    public JobDto getJobById(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));

        return JobDto.builder()
                .id(job.getId())
                .title(job.getTitle())
                .description(job.getDescription())
                .location(job.getLocation())
                .salary(job.getSalary())
                .company(job.getCompany())
                .build();
    }

    // Update Job
    @Override
    public JobDto updateJob(Long id, JobDto dto) {

        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));

        job.setTitle(dto.getTitle());
        job.setDescription(dto.getDescription());
        job.setLocation(dto.getLocation());
        job.setSalary(dto.getSalary());
        job.setCompany(dto.getCompany());

        Job updatedJob = jobRepository.save(job);

        return JobDto.builder()
                .id(updatedJob.getId())
                .title(updatedJob.getTitle())
                .description(updatedJob.getDescription())
                .location(updatedJob.getLocation())
                .salary(updatedJob.getSalary())
                .company(updatedJob.getCompany())
                .build();
    }

    // Delete Job
    @Override
    public void deleteJob(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));
        jobRepository.delete(job);
    }

    // Search Jobs
    @Override
    public List<JobDto> searchJobs(String keyword) {
        return jobRepository.findByTitleContainingIgnoreCase(keyword)
                .stream()
                .map(job -> JobDto.builder()
                        .id(job.getId())
                        .title(job.getTitle())
                        .description(job.getDescription())
                        .location(job.getLocation())
                        .salary(job.getSalary())
                        .company(job.getCompany())
                        .build())
                .toList();
    }
}