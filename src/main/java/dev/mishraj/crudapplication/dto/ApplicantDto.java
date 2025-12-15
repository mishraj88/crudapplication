package dev.mishraj.crudapplication.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;

public record ApplicantDto(@JsonProperty(access = Access.READ_ONLY) String id, String name, String email) {

}
