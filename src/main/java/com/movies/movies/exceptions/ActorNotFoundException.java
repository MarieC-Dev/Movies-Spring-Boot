package com.movies.movies.exceptions;

public class ActorNotFoundException extends RuntimeException {
    public ActorNotFoundException(int actorId) {
        super("Actor with ID " + actorId + " does not be found");
    }

    public ActorNotFoundException(String firstName, String lastName) {
        super(String.format("Actor %s %s does not be found", firstName, lastName));
    }
}
