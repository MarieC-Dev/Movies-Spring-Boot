package com.movies.movies.controllers;

import com.movies.movies.exceptions.DirectorAlreadyExistsException;
import com.movies.movies.exceptions.DirectorNotFoundException;
import com.movies.movies.models.Error;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class DirectorControllerErrorHandler {
    @ExceptionHandler(DirectorNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Error handleDirectorNotFound(DirectorNotFoundException ex) {
        return new Error(ex.getMessage());
    }

    @ExceptionHandler(DirectorAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Error handleDirectorAlreadyExists(DirectorAlreadyExistsException ex) {
        return new Error(ex.getMessage());
    }
}
