package com.example.jobms.Job;

import com.example.jobms.Job.dto.JobWithCompanyDTO;

import java.util.List;

public interface JobService {
    List<JobWithCompanyDTO> findAll();
    void createJob(Job job);

    Job getJobByid(Long id);

    void deleteJobById(Long id);

    Boolean updateJob(Long id, Job updatedJob);
}
