package com.rahul.jobpost.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class JobPostModel {
    @Id
    private int  jobPostId;
    private String jobPostProfile;
    private String jobPostDescription;
    private String jobPostTechStack;
    private int requiredExperience;
}
