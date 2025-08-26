package com.vestiga.service;

import com.vestiga.model.Application;
import com.vestiga.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    public Application saveApplication(Application application) {
        application.setPaymentStatus("PENDING"); // Initial status
        return applicationRepository.save(application);
    }

    public Optional<Application> getApplicationById(String id) {
        return applicationRepository.findById(id);
    }

    public Application updateApplication(Application application) {
        return applicationRepository.save(application);
    }

    public java.util.List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    public void deleteApplication(String id) {
        applicationRepository.deleteById(id);
    }
}
