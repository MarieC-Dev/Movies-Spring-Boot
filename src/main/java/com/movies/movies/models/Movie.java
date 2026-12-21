package com.movies.movies.models;

import java.util.List;

public record Movie(
        Integer id,
        String title,
        String genre,
        Integer releaseYear,
        Integer durationMinutes,
        Director director,
        List<Actor> actors
) {
}
