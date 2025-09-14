package com.rahul.jobpost.service;

import com.rahul.jobpost.model.JobPostModel;
import com.rahul.jobpost.repository.JobPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class JobPostService {
    @Autowired
    private JobPostRepository jobPostRepository;

    public List<JobPostModel> getJobPosts() {
        return jobPostRepository.findAll();
    }

    public Map<String,String> loaddata() {
        List<JobPostModel> jobPosts = new ArrayList<>(Arrays.asList(
                new JobPostModel(
                        1,
                        "Backend Developer",
                        "Responsible for building REST APIs and microservices.",
                        "Java, Spring Boot, PostgreSQL, Docker",
                        3),

                new JobPostModel(
                        2,
                        "Frontend Developer",
                        "Build user-friendly UI components and integrate with APIs.",
                        "React.js, Redux, JavaScript, HTML, CSS",
                        2
                ),

                new JobPostModel(
                        3,
                        "Full Stack Developer",
                        "Work on both frontend and backend features for scalable web apps.",
                        "React.js, Node.js, Express.js, MongoDB",
                        4
                ),

                new JobPostModel(
                        4,
                        "DevOps Engineer",
                        "Manage CI/CD pipelines, deployments, and cloud infrastructure.",
                        "AWS, Docker, Kubernetes, Jenkins",
                        5
                ),

                new JobPostModel(
                        5,
                        "Data Engineer",
                        "Design and maintain data pipelines and warehouses.",
                        "Python, Spark, Hadoop, SQL",
                        3
                ),

                new JobPostModel(
                        6,
                        "Mobile App Developer",
                        "Develop and maintain Android/iOS mobile applications.",
                        "Flutter, React Native, Java/Kotlin, Swift",
                        2
                ),

                new JobPostModel(
                        7,
                        "AI/ML Engineer",
                        "Build and optimize machine learning models for production.",
                        "Python, TensorFlow, PyTorch, Scikit-learn",
                        4
                )
        ));
        jobPostRepository.saveAll(jobPosts);
        Map<String, String> result = new HashMap<>();
        result.put("status", "success");
        return result;
    }

    public JobPostModel getJobPostById(int id) {
        return jobPostRepository.findById(id).orElse(new JobPostModel());
    }

    public JobPostModel jobpost(JobPostModel jobPostModel) {
        return jobPostRepository.save(jobPostModel);
    }

    public JobPostModel updateJobPost(JobPostModel jobPostModel) {
        return jobPostRepository.save(jobPostModel);
    }

    public Map<String, String> deleteJobPost(int id) {
        jobPostRepository.deleteById(id);
        Map<String, String> result = new HashMap<>();
        result.put("message","post deleted successfully");
        return result;
    }

    public List<JobPostModel> getJobPostsByKeyword(String keyword) {
//        return jobPostRepository.getJobPostsByKeyword(keyword);
        return jobPostRepository.getJobPostsByKeyword(keyword);
    }
}
