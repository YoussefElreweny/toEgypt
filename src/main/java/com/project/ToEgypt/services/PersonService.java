package com.project.ToEgypt.services;

import com.project.ToEgypt.models.Constants.Constants;
import com.project.ToEgypt.models.Entities.Person;
import com.project.ToEgypt.models.Entities.Roles;
import com.project.ToEgypt.models.dto.Person.PersonRequestDTO;
import com.project.ToEgypt.models.dto.Person.PersonResponseDTO;
import com.project.ToEgypt.repositories.PersonRepository;
import com.project.ToEgypt.repositories.RolesRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class PersonService {

    private final PersonRepository personRepository;
    private final RolesRepository rolesRepository;

    @Autowired
    public PersonService(PersonRepository personRepository, RolesRepository rolesRepository) {
        this.personRepository = personRepository;
        this.rolesRepository = rolesRepository;
    }

    // Create / Save a Person
    public Person createPerson(PersonRequestDTO dto) {

        if (!dto.getEmail().equals(dto.getConfirmEmail())) {
            throw new RuntimeException("Emails do not match");
        }
        if (!dto.getPwd().equals(dto.getConfirmPwd())) {
            throw new RuntimeException("Passwords do not match");
        }

        if (personRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        if (personRepository.existsByMobileNumber(dto.getMobileNumber())) {
            throw new RuntimeException("Mobile number already exists");
        }
        // Optional: Ensure role exists
        Roles adminRole = rolesRepository.getByRoleName(Constants.ADMIN_ROLE)
                .orElseThrow(() -> new RuntimeException("No ADMIN Role"));

        Person person = new Person();
        person.setName(dto.getName());
        person.setEmail(dto.getEmail());
        person.setMobileNumber(dto.getMobileNumber());
        person.setPwd(dto.getPwd()); // later encode password
        person.setRoles(adminRole);

        return personRepository.save(person);
    }

    // Get all Persons
    public List<Person> getAllPersons() {
        return personRepository.findAll();
    }
    // public List<PersonResponseDTO> getAllPersons() {
    // return personRepository.findAll()
    // .stream()
    // .map(this::mapToResponseDTO)
    // .collect(Collectors.toList());
    // }

    // Get Person by ID
    public PersonResponseDTO getPersonById(Long id) {
        Person person = personRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Person not found with id " + id));
        return mapToResponseDTO(person);
    }

    public PersonResponseDTO getPersonByEmail(String email) {
        Person person = personRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("No Person by this email"));
        return mapToResponseDTO(person);
    }

    // Update Person
    public PersonResponseDTO updatePerson(Long id, PersonRequestDTO dto) {
        return personRepository.findById(id)
                .map(person -> {
                    person.setName(dto.getName());
                    person.setMobileNumber(dto.getMobileNumber());
                    person.setEmail(dto.getEmail());
                    person.setPwd(dto.getPwd());

                    return mapToResponseDTO(personRepository.save(person));
                })
                .orElseThrow(() -> new RuntimeException("Person not found with id " + id));
    }

    // Delete Person
    public void deletePerson(Long id) {
        if (!personRepository.existsById(id)) {
            throw new RuntimeException("Person not found with id " + id);
        }
        personRepository.deleteById(id);
    }

    private PersonResponseDTO mapToResponseDTO(Person person) {
        PersonResponseDTO dto = new PersonResponseDTO();
        dto.setId(person.getId());
        dto.setName(person.getName());
        dto.setEmail(person.getEmail());
        dto.setMobileNumber(person.getMobileNumber());
        dto.setRole(person.getRoles().getRoleName());
        return dto;
    }
}

// in the caller
// 1️⃣ Throw a custom exception
// Person person = optionalPerson.orElseThrow(() -> new RuntimeException("Person
// not found"));
//
// 2️⃣ Provide a default value
// Person person = optionalPerson.orElse(new Person());
//
// 3️⃣ Execute a lambda if present
// optionalPerson.ifPresent(p -> System.out.println(p.getName()));
