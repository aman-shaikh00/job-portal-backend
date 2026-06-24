package com.jobportal.service;

import com.jobportal.dto.ApplicationRequest;
import com.jobportal.entity.Application;
import com.jobportal.entity.Candidate;
import com.jobportal.entity.Job;
import com.jobportal.repository.ApplicationRepository;
import com.jobportal.repository.CandidateRepository;
import com.jobportal.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final CandidateRepository candidateRepository;
    private final JobRepository jobRepository;

    public Application apply(
            ApplicationRequest request) {

        Candidate candidate =
                candidateRepository.findById(
                                request.getCandidateId())
                        .orElseThrow();

        Job job =
                jobRepository.findById(
                                request.getJobId())
                        .orElseThrow();

        Application application =
                Application.builder()
                        .candidate(candidate)
                        .job(job)
                        .appliedAt(LocalDateTime.now())
                        .build();

        return applicationRepository.save(application);
    }
}