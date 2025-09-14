package com.rahul.jobpost.controller;

import com.rahul.jobpost.model.JobPostModel;
import com.rahul.jobpost.service.JobPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class JobPostController {

    @Autowired
    private JobPostService jobPostService;

    @GetMapping("/jobpost")
    public List<JobPostModel>  getJobPosts() {
        return jobPostService.getJobPosts();
    }

    @PostMapping("/jobpost/loaddata")
    public Map<String, String> loaddata() {
        return jobPostService.loaddata();
    }
    @GetMapping("jobpost/{id}")
    public JobPostModel getJobPostById(@PathVariable int id) {
        return jobPostService.getJobPostById(id);
    }

    @PostMapping("jobpost")
    public JobPostModel jobPost(@RequestBody JobPostModel jobPostModel) {
        return jobPostService.jobpost(jobPostModel);
    }

    @PutMapping("jobpost")
    public JobPostModel updateJobPost(@RequestBody JobPostModel jobPostModel) {
        return jobPostService.updateJobPost(jobPostModel);
    }

    @DeleteMapping("jobpost/{id}")
    public Map<String, String> deleteJobPostById(@PathVariable int id) {
        return jobPostService.deleteJobPost(id);
    }

    @GetMapping("jobpost/keyword/{keyword}")
    public List<JobPostModel> getJobPostsByKeyword(@PathVariable String keyword) {
        return jobPostService.getJobPostsByKeyword(keyword);
    }
}
