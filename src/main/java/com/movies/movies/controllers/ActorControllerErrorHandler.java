package com.movies.movies.controllers;

import com.movies.movies.exceptions.ActorAlreadyExistsException;
import com.movies.movies.exceptions.ActorNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.movies.movies.models.Error;

@RestControllerAdvice
public class ActorControllerErrorHandler {
    @ExceptionHandler(ActorNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Error handleActorNotFound(ActorNotFoundException ex) {
        return new Error(ex.getMessage());
    }

    @ExceptionHandler(ActorAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Error handleActorAlreadyExists(ActorAlreadyExistsException ex) {
        return new Error(ex.getMessage());
    }
}
