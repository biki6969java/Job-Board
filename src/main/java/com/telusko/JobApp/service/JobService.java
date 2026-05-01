package com.telusko.JobApp.service;

import com.telusko.JobApp.model.JobPost;
import com.telusko.JobApp.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service
public class JobService {
    @Autowired
    private JobRepo repo;

    public JobPost addJob(JobPost jobPost){
       return repo.save(jobPost);
    }
    public List<JobPost> getAllJobs(){
        return repo.findAll();
    }
    public void deleteJob(int postId){
        repo.deleteById(postId);
    }
    
    public List<JobPost> load(){
        List<JobPost> jobs = new ArrayList<>(Arrays.asList(

        new JobPost(1, "Java Developer", "Build and maintain Java-based applications",
                3, Arrays.asList("Java", "Spring Boot", "Hibernate", "MySQL")),

        new JobPost(2, "Frontend Developer", "Develop responsive UI using modern frameworks",
                2, Arrays.asList("HTML5", "CSS3", "JavaScript", "React")),

        new JobPost(3, "DevOps Engineer", "Manage CI/CD pipelines and cloud infrastructure",
                4, Arrays.asList("Docker", "Kubernetes", "Jenkins", "AWS")),

        new JobPost(4, "Data Scientist", "Analyze data and build machine learning models",
                3, Arrays.asList("Python", "TensorFlow", "PyTorch", "Machine Learning")),

        new JobPost(5, "Backend Developer", "Design and build RESTful APIs",
                2, Arrays.asList("Node.js", "Express.js", "MongoDB", "GraphQL")),

        new JobPost(6, "Android Developer", "Build native Android applications",
                2, Arrays.asList("Kotlin", "Java", "Android SDK", "Firebase")),

        new JobPost(7, "Cloud Architect", "Design and manage cloud infrastructure",
                5, Arrays.asList("AWS", "Azure", "Google Cloud", "Terraform")),

        new JobPost(8, "Cybersecurity Analyst", "Monitor and protect systems from threats",
                3, Arrays.asList("Cybersecurity", "CEH", "CompTIA Security+", "CISSP")),

        new JobPost(9, "Full Stack Developer", "Work on both frontend and backend systems",
                4, Arrays.asList("React", "Node.js", "Spring Boot", "Docker")),

        new JobPost(10, "ML Engineer", "Deploy and optimize machine learning models",
                3, Arrays.asList("Python", "TensorFlow", "Kubernetes", "Apache Kafka"))

));
       return repo.saveAll(jobs);
    }
}
