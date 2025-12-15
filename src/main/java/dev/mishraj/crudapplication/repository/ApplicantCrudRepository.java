package dev.mishraj.crudapplication.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import dev.mishraj.crudapplication.entity.Applicant;

@Repository
public interface ApplicantCrudRepository extends CrudRepository<Applicant, String> {

}
