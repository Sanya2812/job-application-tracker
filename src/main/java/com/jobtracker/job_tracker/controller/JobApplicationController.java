package com.jobtracker.job_tracker.controller;

import com.jobtracker.job_tracker.model.JobApplication;
import com.jobtracker.job_tracker.service.JobApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobApplicationController {

    @Autowired
    private JobApplicationService service;

    // GET all jobs
    @GetMapping
    public List<JobApplication> getAllJobs() {
        return service.getAllApplications();
    }

    // GET by ID
    @GetMapping("/{id}")
    public JobApplication getJobById(@PathVariable Long id) {
        return service.getById(id);
    }

    // GET by status
    @GetMapping("/status/{status}")
    public List<JobApplication> getByStatus(@PathVariable String status) {
        return service.getByStatus(status);
    }

    // POST - add new job
    @PostMapping
    public JobApplication addJob(@RequestBody JobApplication job) {
        return service.addApplication(job);
    }

    // PUT - update job
    @PutMapping("/{id}")
    public JobApplication updateJob(@PathVariable Long id,
                                    @RequestBody JobApplication job) {
        return service.updateApplication(id, job);
    }

    // DELETE - delete job
    @DeleteMapping("/{id}")
    public String deleteJob(@PathVariable Long id) {
        service.deleteApplication(id);
        return "Deleted successfully!";
    }
}