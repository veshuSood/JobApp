package com.example.jobms.Job.Impl;


import com.example.jobms.Job.Job;
import com.example.jobms.Job.JobRepository;
import com.example.jobms.Job.JobService;
import com.example.jobms.Job.dto.JobWithCompanyDTO;
import com.example.jobms.Job.external.Company;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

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
    public List<JobWithCompanyDTO> findAll() {

        List<Job> jobs = jobRepository.findAll();
        List<JobWithCompanyDTO> jobWithCompanyDTOS=new ArrayList<>();

        RestTemplate restTemplate = new RestTemplate();

        for (Job job : jobs) {
            JobWithCompanyDTO jobWithCompanyDTO=new JobWithCompanyDTO();
            jobWithCompanyDTO.setJob(job);
            Company company= restTemplate.getForObject("http://localhost:8081/companies/"+job.getCompanyId()
                    , Company.class);
            jobWithCompanyDTO.setCompany(company);

            jobWithCompanyDTOS.add(jobWithCompanyDTO);
        }

        return jobWithCompanyDTOS;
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
