package com.example.JobApp.Job.Impl;

import com.example.JobApp.Job.Job;
import com.example.JobApp.Job.JobService;

import java.util.ArrayList;
import java.util.List;

public class JobServiceImpl implements JobService {

    private List<Job> jobs = new ArrayList<>();
    @Override
    public List<Job> findAll() {
        return jobs;
    }

    @Override
    public void createJob(Job job) {
        jobs.add(job);
    }
}
