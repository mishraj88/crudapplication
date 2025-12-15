package dev.mishraj.crudapplication.controller;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import dev.mishraj.crudapplication.entity.Applicant;
import dev.mishraj.crudapplication.service.ApplicantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/applicants")
@RequiredArgsConstructor
public class ApplicantController {

    @Autowired
    private ApplicantService applicantService;

    @GetMapping
    public ResponseEntity<List<Applicant>> getAllApplicants() {

        List<Applicant> applicants = applicantService.getAllApplicants();
        return ResponseEntity.status(HttpStatus.OK).body(applicants);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Applicant> getApplicantById(@PathVariable String id){
        Applicant applicant = applicantService.getApplicant( id);
        return ResponseEntity.status(HttpStatus.OK).body(applicant);
    }

    @PostMapping
    public ResponseEntity<Object> postApplicant(@Valid @RequestBody  Applicant applicant) {
        Applicant entity = applicantService.createApplicant(applicant);
        
        URI location= ServletUriComponentsBuilder.fromCurrentRequest()
        .path("/{id}")
        .buildAndExpand(entity.getId()).toUri();

        System.out.println(location.toString());
        return ResponseEntity.created(location).build();
    }
    

}
