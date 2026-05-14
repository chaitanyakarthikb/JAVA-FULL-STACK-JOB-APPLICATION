package com.jobapplication.learning_final.demo.Repository;

import com.jobapplication.learning_final.demo.Model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobPostRepository extends JpaRepository<JobPost,Integer> {

}
