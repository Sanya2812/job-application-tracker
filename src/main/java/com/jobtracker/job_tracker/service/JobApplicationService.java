package com.jobtracker.job_tracker.service;

import com.jobtracker.job_tracker.model.JobApplication;
import com.jobtracker.job_tracker.repository.JobApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobApplicationService {

    @Autowired
    private JobApplicationRepository repository;

    // Get all applications
    public List<JobApplication> getAllApplications() {
        return repository.findAll();
    }

    // Get by ID
    public JobApplication getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Get by status
    public List<JobApplication> getByStatus(String status) {
        return repository.findByStatus(status);
    }

    // Add new application
    public JobApplication addApplication(JobApplication job) {
        return repository.save(job);
    }

    // Update application
    public JobApplication updateApplication(Long id, JobApplication updatedJob) {
        JobApplication existing = repository.findById(id).orElse(null);
        if (existing != null) {
            existing.setCompanyName(updatedJob.getCompanyName());
            existing.setJobTitle(updatedJob.getJobTitle());
            existing.setStatus(updatedJob.getStatus());
            existing.setAppliedDate(updatedJob.getAppliedDate());
            existing.setNotes(updatedJob.getNotes());
            return repository.save(existing);
        }
        return null;
    }

    // Delete application
    public void deleteApplication(Long id) {
        repository.deleteById(id);
    }
}