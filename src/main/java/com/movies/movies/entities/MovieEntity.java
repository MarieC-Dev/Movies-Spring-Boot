package com.movies.movies.entities;

import com.movies.movies.models.Actor;
import com.movies.movies.models.Director;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "movie")
public class MovieEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "title", length = 255, nullable = false)
    private String title;

    @Column(name = "genre", length = 255, nullable = false)
    private String genre;

    @Column(name = "release_year", nullable = false)
    private int releaseYear;

    @Column(name = "duration_minutes", nullable = false)
    private int durationMinutes;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "director_id")
    private DirectorEntity director;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "movie_actor",
            joinColumns = @JoinColumn(name = "movie_id"),
            inverseJoinColumns = @JoinColumn(name = "actor_id"))
    private Set<ActorEntity> actors = new HashSet<>();

    // CONSTRUCTORS
    public MovieEntity() {}

    public MovieEntity(String title, String genre, int releaseYear, int durationMinutes, DirectorEntity director, Set<ActorEntity> actors) {
        this.title = title;
        this.genre = genre;
        this.releaseYear = releaseYear;
        this.durationMinutes = durationMinutes;
        this.director = director;
        this.actors = actors;
    }

    public MovieEntity(int id, String title, String genre, int releaseYear, int durationMinutes, DirectorEntity director, Set<ActorEntity> actors) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.releaseYear = releaseYear;
        this.durationMinutes = durationMinutes;
        this.director = director;
        this.actors = actors;
    }
    // ======================================================================

    // GETTERS / SETTERS
    // id
    public int getId() {
        return this.id;
    }

    // title
    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    // genre
    public String getGenre() {
        return this.genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    // release year
    public int getReleaseYear() {
        return this.releaseYear;
    }

    public void setReleaseYear(int year) {
        this.releaseYear = year;
    }

    // duration minutes
    public int getDurationMinutes() {
        return this.durationMinutes;
    }

    public void setDurationMinutes(int minutes) {
        this.durationMinutes = minutes;
    }

    // director
    public DirectorEntity getDirector() {
        return this.director;
    }

    public void setDirector(DirectorEntity director) {
        this.director = director;
    }

    // actors
    public Set<ActorEntity> getActor() {
        return this.actors;
    }

    public void setActor(Set<ActorEntity> actorsEntity) {
        this.actors = actorsEntity;
    }

    // ======================================================================
}
