package com.movies.movies.models;

import jakarta.validation.constraints.NotBlank;

public record ActorToSave(
        @NotBlank(message = "First name is mandatory") String firstName,
        @NotBlank(message = "Last name is mandatory") String lastName
) {
}
