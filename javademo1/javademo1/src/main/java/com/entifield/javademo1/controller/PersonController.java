package com.entifield.javademo1.controller;

import com.entifield.javademo1.model.Person;
import com.entifield.javademo1.service.PersonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

/*
 * PersonController
 * ----------------
 * REST controller that exposes CRUD endpoints for Person entities.
 * Endpoints:
 *  - GET  /api/persons         -> list persons
 *  - GET  /api/persons/{id}    -> get person by id
 *  - POST /api/persons         -> create person
 *  - PUT  /api/persons/{id}    -> update person
 *  - DELETE /api/persons/{id}  -> delete person
 */
@RestController
@RequestMapping("/api/persons")
public class PersonController {

    private final PersonService service;

    public PersonController(PersonService service) {
        this.service = service;
    }

    // List all persons
    @GetMapping
    public List<Person> list() {
        return service.findAll();
    }

    // Get a single person by id
    @GetMapping("/{id}")
    public Person get(@PathVariable Long id) {
        return service.findById(id);
    }

    // Create a new person. Returns 201 Created with Location header.
    @PostMapping
    public ResponseEntity<Person> create(@RequestBody Person person) {
        Person created = service.create(person);
        URI location = URI.create(String.format("/api/persons/%d", created.getId()));
        return ResponseEntity.created(location).body(created);
    }

    // Update an existing person
    @PutMapping("/{id}")
    public Person update(@PathVariable Long id, @RequestBody Person person) {
        return service.update(id, person);
    }

    // Delete a person
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}

