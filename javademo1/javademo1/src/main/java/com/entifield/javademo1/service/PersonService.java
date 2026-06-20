package com.entifield.javademo1.service;

import com.entifield.javademo1.exception.ResourceNotFoundException;
import com.entifield.javademo1.model.Person;
import com.entifield.javademo1.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/*
 * PersonService
 * -------------
 * Service layer that encapsulates business logic for Person entities.
 * It uses the PersonRepository to perform CRUD operations and throws
 * ResourceNotFoundException when a requested entity does not exist.
 */
@Service
public class PersonService {

    @Autowired
    private final PersonRepository repository;

    public PersonService(PersonRepository repository) {
        this.repository = repository;
    }

    /**
     * Return all persons.
     */
    public List<Person> findAll() {

        return repository.findAll();
    }

    /**
     * Find a person by id or throw ResourceNotFoundException.
     */
    public Person findById(Long id) {
        Optional<Person> opt = repository.findById(id);
        return opt.orElseThrow(() -> new ResourceNotFoundException("Person not found with id: " + id));
    }

    /**
     * Create a new person.
     */
    public Person create(Person person) {
        person.setId(null); // ensure id is null so JPA will create
        return repository.save(person);
    }

    /**
     * Update an existing person. Throws ResourceNotFoundException if missing.
     */
    public Person update(Long id, Person person) {
        Person existing = findById(id);
        existing.setName(person.getName());
        existing.setEmail(person.getEmail());
        return repository.save(existing);
    }

    /**
     * Delete a person by id. Throws ResourceNotFoundException if missing.
     */
    public void delete(Long id) {
        Person existing = findById(id);
        repository.delete(existing);
    }

}

