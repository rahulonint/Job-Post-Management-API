package com.rahul.jobpost.repository;

import com.rahul.jobpost.model.JobPostModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobPostRepository extends JpaRepository<JobPostModel, Integer> {

    @Query("SELECT jp FROM JobPostModel jp " +
            "WHERE LOWER(jp.jobPostProfile) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(jp.jobPostDescription) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(jp.jobPostTechStack) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<JobPostModel> getJobPostsByKeyword(@Param("keyword") String keyword);


//    DOMAIN SPECIFIC LANGUAGE(DSL)
//    List<JobPostModel> findByJobPostProfileContainingIgnoreCaseOrJobPostDescriptionContainingIgnoreCaseOrJobPostTechStack(String jobPostProfile, String jobPostDescription, String jobPostTechStack);

}
