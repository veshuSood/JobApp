package com.example.JobApp.Job;

import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class JobController {
    private JobService jobService;

    @GetMapping("/jobs")
    public List<Job> findAll() {
        return jobService.findAll();
    }

    @PostMapping("/jobs")
    public String createJob(@RequestBody Job job) {
        jobService.createJob(job);
        return "Job added successfully";
    }
//    @GetMapping("/jobs/{id}")
//    public ResponseEntity<Job> findAll(@PathVariable Long id){
//        Job j=jobs.getId
//        return new ResponseEntity<>()
//    }
}
