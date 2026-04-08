package com.example.JobApp.Job.Impl;

import com.example.JobApp.Job.Job;
import com.example.JobApp.Job.JobService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JobServiceImpl implements JobService {

    private List<Job> jobs = new ArrayList<>();
    private Long nextId=1L;
    @Override
    public List<Job> findAll() {
        return jobs;
    }

    @Override
    public void createJob(Job job) {
        job.setId(nextId++);
        jobs.add(job);
    }

    @Override
    public Job getJobByid(Long id) {
        for(Job j:jobs){
            if(j.getId().equals(id)) return j;
        }
        return null;
    }

    @Override
    public void deleteJobById(Long id) {
        jobs.remove(getJobByid(id));
    }

    @Override
    public Boolean updateJob(Long id, Job updatedJob) {
        Job j=getJobByid(id);
        if(j!=null){
            j.setTitle(updatedJob.getTitle());
            j.setDescription(updatedJob.getDescription());
            j.setLocation(updatedJob.getLocation());
            j.setMinSalary(updatedJob.getMinSalary());
            j.setMaxSalary(updatedJob.getMaxSalary());
            return true;
        }
        return false;
    }
}
