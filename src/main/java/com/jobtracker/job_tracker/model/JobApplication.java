package com.jobtracker.job_tracker.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "job_applications")
public class JobApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyName;

    private String jobTitle;

    private String status; // APPLIED, INTERVIEW, OFFERED, REJECTED

    private LocalDate appliedDate;

    private String notes;
}
