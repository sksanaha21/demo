package com.entifield.javademo1.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/*
 * ResourceNotFoundException
 * -------------------------
 * A runtime exception thrown when an entity cannot be found.
 * Annotated with @ResponseStatus so Spring MVC returns a 404 response.
 */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException() {
        super();
    }

    public ResourceNotFoundException(String message) {
        super(message);
    }

}

