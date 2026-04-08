package com.example.JobApp.Job.Impl;

import com.example.JobApp.Job.Job;
import com.example.JobApp.Job.JobRepository;
import com.example.JobApp.Job.JobService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class JobServiceImpl implements JobService {

   // private List<Job> jobs = new ArrayList<>();
    JobRepository jobRepository;

    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }


    @Override
    public List<Job> findAll() {
        return jobRepository.findAll();
    }

    @Override
    public void createJob(Job job) {

        jobRepository.save(job);
    }

    @Override
    public Job getJobByid(Long id) {

        return jobRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteJobById(Long id) {
        jobRepository.deleteById(id);
    }

    @Override
    public Boolean updateJob(Long id, Job updatedJob) {
        Optional<Job> jobOptional=jobRepository.findById(id);
        if(jobOptional.isPresent()){
            Job j=jobOptional.get();
            j.setTitle(updatedJob.getTitle());
            j.setDescription(updatedJob.getDescription());
            j.setLocation(updatedJob.getLocation());
            j.setMinSalary(updatedJob.getMinSalary());
            j.setMaxSalary(updatedJob.getMaxSalary());
            jobRepository.save(j);
            return true;
        }
        return false;
    }
}
