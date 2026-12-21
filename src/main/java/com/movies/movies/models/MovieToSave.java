package com.movies.movies.models;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.Set;

public record MovieToSave(
        @NotBlank(message = "Title is mandatory") String title,
        @NotBlank(message = "Genre is mandatory") String genre,

        @NotNull(message = "Release year is mandatory")
        @Min(value = 1888, message = "Release year must be 1888 or later")
        Integer releaseYear,

        @NotNull(message = "Duration minutes is mandatory")
        @Positive(message = "Duration minutes must be positive")
        Integer durationMinutes,

        @NotNull(message = "Director ID is mandatory")
        Integer directorId,

        @NotNull(message = "At least one actor is required")
        Set<Integer> actorId
) {
}
