package com.project.ToEgypt.repositories;

import com.project.ToEgypt.models.Entities.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {

    Optional<Person> findByEmail(String Email);

    boolean existsByEmail(String email);

    boolean existsByMobileNumber(String mobileNumber);
}
