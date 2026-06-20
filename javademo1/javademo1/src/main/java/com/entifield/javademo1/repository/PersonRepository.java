package com.entifield.javademo1.repository;

import com.entifield.javademo1.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/*
 * PersonRepository
 * -----------------
 * Spring Data JPA repository that provides CRUD operations for the Person entity.
 * No implementation is needed; Spring Data will generate the implementation at runtime.
 */
@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {

}

