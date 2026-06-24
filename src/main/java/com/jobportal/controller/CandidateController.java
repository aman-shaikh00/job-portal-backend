package com.jobportal.controller;

import com.jobportal.dto.CandidateRequest;
import com.jobportal.entity.Candidate;
import com.jobportal.service.CandidateService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/candidates")
@RequiredArgsConstructor
public class CandidateController {

    private final CandidateService candidateService;

    @PostMapping
    public Candidate createCandidate(
            @RequestBody CandidateRequest request) {

        return candidateService.createCandidate(request);
    }

    @GetMapping
    public List<Candidate> getCandidates() {
        return candidateService.getAllCandidates();
    }
}