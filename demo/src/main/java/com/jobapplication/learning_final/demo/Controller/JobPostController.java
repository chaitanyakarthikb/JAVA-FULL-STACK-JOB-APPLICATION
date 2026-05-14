package com.jobapplication.learning_final.demo.Controller;

import com.jobapplication.learning_final.demo.Model.JobPost;
import com.jobapplication.learning_final.demo.Service.JobPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class JobPostController {
    @Autowired
    private JobPostService jobPostService;

    @PostMapping("/add-job")
    public JobPost addJobPost(@RequestBody JobPost jobPost){
        return jobPostService.addJob(jobPost);
    }


    @DeleteMapping("/delete-job/{id}")
    public String deleteJobPost(@PathVariable("id") int jobId){
        jobPostService.deleteJobById(jobId);
        return "JOB DELETED SUCCESFULLY";
    }

    @GetMapping("/get-job/{id}")
    public Optional<JobPost> getJobPost(@PathVariable("id") int jobId){
        return jobPostService.getJobById(jobId);
    }

    @PutMapping("/update-job/{id}")
    public JobPost updateJobPost(@RequestBody JobPost jobPost){
        return jobPostService.updateJob(jobPost);
    }

    @GetMapping("/load")
    public String loadJobPosts(){
        jobPostService.loadJobs();
        return "JOBS LOADED SUCCESFULLY";
    }

    @GetMapping("/get-jobs")
    public List<JobPost> getAllJobPosts(){
        return jobPostService.getAllJobs();
    }


}
