package com.jobportal.entity;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import java.math.BigDecimal;

@Entity
@Table(name = "jobs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 2000)
    private String description;

    private String location;

    private BigDecimal salary;

    @ManyToOne
    @JoinColumn(name = "recruiter_id")
    private Recruiter recruiter;
    @JsonIgnore
    @OneToMany(mappedBy = "job")
    private List<Application> applications;
}