package dev.mishraj.crudapplication.service;

import java.util.List;

import org.springframework.stereotype.Service;

import dev.mishraj.crudapplication.entity.Applicant;
import dev.mishraj.crudapplication.repository.ApplicantCrudRepository;

@Service
public class ApplicantService {

    private final ApplicantCrudRepository applicantCrudRepository;

    public ApplicantService(ApplicantCrudRepository applicantCrudRepository) {
        this.applicantCrudRepository = applicantCrudRepository;
    }

    public List<Applicant> getAllApplicants() {
        Iterable<Applicant> applicantIterable = applicantCrudRepository.findAll();
        List<Applicant> applicants = new java.util.ArrayList<>();
        applicantIterable.forEach(applicants::add);

        return applicants;
    }

    public Applicant createApplicant(Applicant applicant) {
        return applicantCrudRepository.save(applicant);
    }

    public void deleteApplicant(String id) {
        applicantCrudRepository.deleteById(id);
    }
    
    public Applicant updateApplicant(String id, Applicant applicant) {
        Applicant existingApplicant = applicantCrudRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Applicant not found with id: " + id));

        existingApplicant.setName(applicant.getName());
        existingApplicant.setEmail(applicant.getEmail());
        return applicantCrudRepository.save(existingApplicant);
    }

    public Applicant getApplicant(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getApplicant'");
    }



}
