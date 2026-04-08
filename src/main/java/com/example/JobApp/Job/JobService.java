package com.example.JobApp.Job;

import java.util.List;

public interface JobService {
    List<Job> findAll();
    void createJob(Job job);

    Job getJobByid(Long id);

    void deleteJobById(Long id);

    Boolean updateJob(Long id, Job updatedJob);
}
