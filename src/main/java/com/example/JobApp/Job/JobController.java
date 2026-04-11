package com.example.JobApp.Job;

import com.example.JobApp.Company.Company;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {
    private JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping("")
    public List<Job> findAll() {
        return jobService.findAll();
    }

    @PostMapping("")
    public String createJob(@RequestBody Job job) {
        jobService.createJob(job);

        return "Job added successfully";
    }
    @GetMapping("/{id}")
    public ResponseEntity<Job> getJobById(@PathVariable Long id){
        Job j=jobService.getJobByid(id);
        if(j==null) return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(j, HttpStatus.OK);

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteJobById(@PathVariable Long id){
        Job j=jobService.getJobByid(id);
        if(j!=null){
            jobService.deleteJobById(id);
            return new ResponseEntity<>("Job deleted",HttpStatus.OK);
        }
        return new ResponseEntity<>("Job does not exist",HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateJobByid(@PathVariable Long id,@RequestBody Job updatedJob){
        Boolean updated=jobService.updateJob(id,updatedJob);
        if(updated){
            return new ResponseEntity<>("Job updated successfully", HttpStatus.OK);
        }
        return new ResponseEntity<>("job not updated error",HttpStatus.NOT_FOUND);
    }

}
