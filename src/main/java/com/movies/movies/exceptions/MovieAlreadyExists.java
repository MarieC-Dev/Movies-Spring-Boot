package com.movies.movies.exceptions;

public class MovieAlreadyExists extends RuntimeException {
    public MovieAlreadyExists(int id) {
        super("Movie with ID " + id + " already exists");
    }

    public MovieAlreadyExists(String firstName, String lastName) {
        super(String.format("Movie %s %s already exists", firstName, lastName));
    }
}
