package com.movies.movies.exceptions;

public class DirectorAlreadyExistsException extends RuntimeException {
    public DirectorAlreadyExistsException(String message) {
        super(String.format("The director %s already exists", message));
    }

    public DirectorAlreadyExistsException(String firstName, String lastName) {
        super(String.format("The director whose name is %s %s already exists", firstName, lastName));
    }
}
