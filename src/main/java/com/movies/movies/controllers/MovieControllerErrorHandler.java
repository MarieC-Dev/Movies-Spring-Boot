package com.movies.movies.controllers;

import com.movies.movies.exceptions.MovieAlreadyExists;
import com.movies.movies.exceptions.MovieNotFoundException;
import com.movies.movies.models.Error;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class MovieControllerErrorHandler {
    @ExceptionHandler(MovieNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Error handleMovieNotFound(MovieNotFoundException ex) {
        return new Error(ex.getMessage());
    }

    @ExceptionHandler(MovieAlreadyExists.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Error handleMovieAlreadyExists(MovieAlreadyExists ex) {
        return new Error(ex.getMessage());
    }
}
