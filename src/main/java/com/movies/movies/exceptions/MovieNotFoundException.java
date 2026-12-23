package com.movies.movies.exceptions;

public class MovieNotFoundException extends RuntimeException {
    public MovieNotFoundException(int id) {
        super("Movie with ID " + id + " does not be found");
    }

    public MovieNotFoundException(String firstName, String lastName) {
        super(String.format("Movie %s %s does not be found", firstName, lastName));
    }
}
