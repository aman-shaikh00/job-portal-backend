package com.jobportal.controller;

import com.jobportal.dto.RecruiterRequest;
import com.jobportal.entity.Recruiter;
import com.jobportal.service.RecruiterService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recruiters")
@RequiredArgsConstructor
public class RecruiterController {

    private final RecruiterService recruiterService;

    @PostMapping
    public Recruiter createRecruiter(
            @RequestBody RecruiterRequest request) {

        return recruiterService.createRecruiter(request);
    }

    @GetMapping
    public List<Recruiter> getRecruiters() {
        return recruiterService.getAllRecruiters();
    }
}