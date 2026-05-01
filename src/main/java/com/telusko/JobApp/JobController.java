package com.telusko.JobApp;

import com.telusko.JobApp.model.JobPost;
import com.telusko.JobApp.repo.JobRepo;
import com.telusko.JobApp.service.JobService;
import org.eclipse.tags.shaded.org.apache.xpath.operations.Mod;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.util.List;

@RestController
    public class JobController {
    @Autowired
    private JobService service;
    @GetMapping("/")
    public RedirectView root() {
        return new RedirectView("/home.html");
    }

    @GetMapping("/home")
    public RedirectView home() {
        return new RedirectView("/home.html");
    }

    @GetMapping("/jobs")
    public RedirectView jobs() {
        return new RedirectView("/viewalljobs.html");
    }

    @GetMapping("/add")
    public RedirectView add() {
        return new RedirectView("/addjob.html");
    }
    @PostMapping("handleForm")
    public JobPost handleForm(@RequestBody JobPost jobPost){
        return service.addJob(jobPost);

    }
    @GetMapping("viewalljobs")
    public List<JobPost> load(){
        return service.getAllJobs();
    }
    @DeleteMapping("deleteJob/{postId}")
    public String deleteJob(@PathVariable int postId){
        service.deleteJob(postId);
        return "Job delete successfully";
    }

}
