package com.tnsif.certificateservice.service;


import com.tnsif.certificateservice.entity.Certificate;
import com.tnsif.certificateservice.repository.CertificateRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CertificateService {

    private final CertificateRepository repository;

    public CertificateService(CertificateRepository repository) {
        this.repository = repository;
    }

    public Certificate createCertificate(Certificate certificate) {
        return repository.save(certificate);
    }

    public List<Certificate> getAllCertificates() {
        return repository.findAll();
    }

    public Optional<Certificate> getCertificateById(Long id) {
        return repository.findById(id);
    }

    public Certificate updateCertificate(Long id, Certificate updated) {
        return repository.findById(id).map(existing -> {
            existing.setStudentName(updated.getStudentName());
            existing.setCourseName(updated.getCourseName());
            existing.setInstitute(updated.getInstitute());
            existing.setIssueDate(updated.getIssueDate());
            existing.setExpiryDate(updated.getExpiryDate());
            existing.setGrade(updated.getGrade());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Certificate not found with id " + id));
    }

    public void deleteCertificate(Long id) {
        repository.deleteById(id);
    }
}