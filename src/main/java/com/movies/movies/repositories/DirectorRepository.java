package com.movies.movies.repositories;

import com.movies.movies.entities.DirectorEntity;
import com.movies.movies.models.Director;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DirectorRepository extends JpaRepository<DirectorEntity, Integer> {
    boolean existsByFirstNameAndLastName(String firstName, String lastName);
    Optional<DirectorEntity> findByFirstNameAndLastName(String firstName, String lastName);
}
