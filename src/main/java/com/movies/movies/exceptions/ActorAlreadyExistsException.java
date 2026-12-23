package com.movies.movies.exceptions;

public class ActorAlreadyExistsException extends RuntimeException {
    public ActorAlreadyExistsException(String message) {
        super("Actor " + message + " already exists");
    }

    public ActorAlreadyExistsException(String firstName, String lastName) {
        super(String.format("Actor %s %s already exists", firstName, lastName));
    }
}
