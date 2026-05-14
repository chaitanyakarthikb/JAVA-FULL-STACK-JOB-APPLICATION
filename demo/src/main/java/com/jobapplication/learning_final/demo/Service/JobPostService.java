package com.jobapplication.learning_final.demo.Service;

import com.jobapplication.learning_final.demo.Model.JobPost;
import com.jobapplication.learning_final.demo.Repository.JobPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class JobPostService {
    @Autowired
    private JobPostRepository jobPostRepository;

    public JobPost addJob(JobPost jobPost){
        return jobPostRepository.save(jobPost);
    }

    public void deleteJobById(int jobId){
        jobPostRepository.deleteById(jobId);
    }

    public Optional<JobPost> getJobById(int jobId){
        return jobPostRepository.findById(jobId);
    }

    public JobPost updateJob(JobPost jobPost){
        return jobPostRepository.save(jobPost);
    }

    public List<JobPost> getAllJobs(){
        return jobPostRepository.findAll();
    }

    public void loadJobs() {
        List<JobPost> jobPostList = new ArrayList<>();
        jobPostList.add(new JobPost(1, "Software Engineer", "Develop and maintain software applications.", 3, new String[]{"Java", "Spring Boot", "SQL"}));
        jobPostList.add(new JobPost(2, "Data Scientist", "Analyze and interpret complex data to help make informed business decisions.", 2, new String[]{"Python", "Machine Learning", "Data Visualization"}));
        jobPostList.add(new JobPost(3, "Frontend Developer", "Design and implement user interfaces for web applications.", 4, new String[]{"JavaScript", "React", "CSS"}));
        jobPostList.add(new JobPost(4, "DevOps Engineer", "Manage and automate the deployment and operation of software applications.", 5, new String[]{"Docker", "Kubernetes", "AWS"}));
        jobPostList.add(new JobPost(5, "Product Manager", "Oversee the development and delivery of products to meet customer needs.", 6, new String[]{"Project Management", "Agile Methodologies", "Communication Skills"}));

        jobPostRepository.saveAll(jobPostList);
    }
}
