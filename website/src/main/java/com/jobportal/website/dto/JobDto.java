package com.jobportal.website.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobDto {

private Long id;
private String title;
private String description;
private String location;
private double salary;
private String company;

}