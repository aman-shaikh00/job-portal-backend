package com.jobportal.service;

import com.jobportal.dto.JobRequest;
import com.jobportal.entity.Job;
import com.jobportal.entity.Recruiter;
import com.jobportal.repository.JobRepository;
import com.jobportal.repository.RecruiterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;
    private final RecruiterRepository recruiterRepository;

    public Job createJob(
            JobRequest request) {

        Recruiter recruiter =
                recruiterRepository.findById(
                                request.getRecruiterId())
                        .orElseThrow();

        Job job =
                Job.builder()
                        .title(request.getTitle())
                        .description(request.getDescription())
                        .location(request.getLocation())
                        .salary(request.getSalary())
                        .recruiter(recruiter)
                        .build();

        return jobRepository.save(job);
    }

    public Page<Job> getJobs(
            int page,
            int size) {

        return jobRepository.findAll(
                PageRequest.of(page, size)
        );
    }
}