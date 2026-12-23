package com.movies.movies.repositories;

import com.movies.movies.entities.ActorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ActorRepository extends JpaRepository<ActorEntity, Integer> {
    boolean existsByFirstNameAndLastName(String firstName, String lastName);
    Optional<ActorEntity> findByFirstNameAndLastName(String firstName, String lastName);
}
