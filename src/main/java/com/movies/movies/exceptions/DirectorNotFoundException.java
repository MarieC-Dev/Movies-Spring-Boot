package com.movies.movies.exceptions;

public class DirectorNotFoundException extends RuntimeException{
    public DirectorNotFoundException(int id) {
        super("Director with ID " + id + " does not be found");
    }

    public DirectorNotFoundException(String message) {
        super("Director " + message + " does not be found");
    }

    public DirectorNotFoundException(String firstName, String lastName) {
        super(String.format("The director whose name is %s %s does not be found", firstName, lastName));
    }
}
