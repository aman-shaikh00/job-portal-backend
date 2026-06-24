package com.jobportal.service;

import com.jobportal.dto.RecruiterRequest;
import com.jobportal.entity.Recruiter;
import com.jobportal.entity.Role;
import com.jobportal.repository.RecruiterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecruiterService {

    private final RecruiterRepository recruiterRepository;

    public Recruiter createRecruiter(
            RecruiterRequest request) {

        Recruiter recruiter =
                Recruiter.builder()
                        .name(request.getName())
                        .email(request.getEmail())
                        .password(request.getPassword())
                        .role(Role.RECRUITER)
                        .build();

        return recruiterRepository.save(recruiter);
    }

    public List<Recruiter> getAllRecruiters() {
        return recruiterRepository.findAll();
    }
}