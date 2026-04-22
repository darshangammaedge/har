package com.jobportal.website.serviceimpl;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import com.jobportal.website.dto.ApplicationDto;
import com.jobportal.website.model.Application;
import com.jobportal.website.repository.ApplicationRepository;
import com.jobportal.website.service.ApplicationService;
@Service
@RequiredArgsConstructor
public class ApplicationServiceimpl implements ApplicationService {

    private final ApplicationRepository repository;

    @Override
    public ApplicationDto applyJob(ApplicationDto dto) {

        Application app = Application.builder()
                .userId(dto.getUserId())
                .jobId(dto.getJobId())
                .status("APPLIED")
                .build();

        repository.save(app);

        return dto;
    }

    @Override
    public List<ApplicationDto> getAllApplications() {

        return repository.findAll()
        .stream()
        .map(app -> {

            ApplicationDto dto = new ApplicationDto();

            dto.setId(app.getId());
            dto.setUserId(app.getUserId());
            dto.setJobId(app.getJobId());
            dto.setStatus(app.getStatus());

            return dto;   // important
        })
        .collect(Collectors.toList());
    }

    @Override
    public List<ApplicationDto> getApplicationsByUser(Long userId) {

       return repository.findAll()
        .stream()
        .map(app -> {

            ApplicationDto dto = new ApplicationDto();

            dto.setId(app.getId());
            dto.setUserId(app.getUserId());
            dto.setJobId(app.getJobId());
            dto.setStatus(app.getStatus());

            return dto;
        })
        .toList();}
}