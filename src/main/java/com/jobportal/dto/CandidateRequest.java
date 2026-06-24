package com.jobportal.dto;

import lombok.Data;

@Data
public class CandidateRequest {

    private String name;
    private String email;
    private String password;
}