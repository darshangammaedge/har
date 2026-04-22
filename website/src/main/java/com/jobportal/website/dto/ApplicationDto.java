package com.jobportal.website.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor; 

@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class ApplicationDto {

private Long id;
private Long userId;
private Long jobId;
private String status;

}