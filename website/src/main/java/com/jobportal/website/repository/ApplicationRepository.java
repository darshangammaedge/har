package com.jobportal.website.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jobportal.website.model.Application;

public interface ApplicationRepository extends JpaRepository<Application,Long> {
     List<Application> findByUserId(Long userId);
      List<Application> findByJobId(Long jobId);

}