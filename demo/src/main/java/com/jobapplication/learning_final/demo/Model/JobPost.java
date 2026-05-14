package com.jobapplication.learning_final.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class JobPost {
    @Id
    private int jobId;
    private String jobPost;
    private String jobPostDescription;
    private int reqYOE;
    private String[] techStack;
}
