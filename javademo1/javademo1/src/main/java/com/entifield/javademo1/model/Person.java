package com.entifield.javademo1.model;

import jakarta.persistence.*;

/*
 * Person entity
 * -----------------
 * This class represents a simple JPA entity mapped to a database table.
 * Fields:
 *  - id: primary key (auto-generated)
 *  - name: person name
 *  - email: person email
 *
 * The application will perform CRUD operations on this entity via Spring Data JPA.
 */
@Entity
@Table(name = "persons")
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    // Default constructor required by JPA
    public Person() {
    }

    public Person(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

