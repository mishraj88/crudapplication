package dev.mishraj.crudapplication.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "applicants",
         //schema = "public", -- this should be configured for postgresql or mysql, not for in-memory db such as h2
         //catalog = "crud_db", -- this should be configured for postgresql or mysql, not for in-memory db such as h2
         uniqueConstraints = {@UniqueConstraint(columnNames = {"email"})}
)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Applicant {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "user_id", nullable = false)
    String id;
    String name;
    String email;

}
