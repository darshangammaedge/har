package com.jobportal.website.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jobportal.website.model.Job;

public interface JobRepository extends JpaRepository<Job,Long> {
    List<Job> findByTitleContainingIgnoreCase(String keyword);

}