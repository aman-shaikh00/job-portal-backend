package com.jobportal.service;

import com.jobportal.dto.CandidateRequest;
import com.jobportal.entity.Candidate;
import com.jobportal.entity.Role;
import com.jobportal.repository.CandidateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CandidateService {

    private final CandidateRepository candidateRepository;

    public Candidate createCandidate(
            CandidateRequest request) {

        Candidate candidate =
                Candidate.builder()
                        .name(request.getName())
                        .email(request.getEmail())
                        .password(request.getPassword())
                        .role(Role.CANDIDATE)
                        .build();

        return candidateRepository.save(candidate);
    }

    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }
}