package com.movies.movies.services;

import com.movies.movies.entities.DirectorEntity;
import com.movies.movies.exceptions.DirectorAlreadyExistsException;
import com.movies.movies.exceptions.DirectorNotFoundException;
import com.movies.movies.models.Director;
import com.movies.movies.models.DirectorToSave;
import com.movies.movies.repositories.DirectorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DirectorService {
    @Autowired
    private DirectorRepository directorRepository;

    public DirectorService(DirectorRepository directorRepository) {
        this.directorRepository = directorRepository;
    }

    // GET all
    public List<Director> getDirectorsList() {
        return this.directorRepository.findAll()
                .stream()
                .map(directorEntity -> new Director(
                        directorEntity.getId(),
                        directorEntity.getFirstName(),
                        directorEntity.getLastName()))
                .toList();
    }

    // GET by id
    public Director getDirector(int directorId) {
        Optional<DirectorEntity> directorEntityOptional = this.directorRepository.findById(directorId);

        if(directorEntityOptional.isEmpty()) {
            throw new DirectorNotFoundException(directorId);
        }

        DirectorEntity directorEntity = directorEntityOptional.get();

        return new Director(
                directorEntity.getId(),
                directorEntity.getFirstName(),
                directorEntity.getLastName());
    }

    // POST create a director
    public Director createDirector(DirectorToSave directorToSave) {
        boolean directorAlreadyExists = this.directorRepository.existsByFirstNameAndLastName(directorToSave.firstName(), directorToSave.lastName());

        if(directorAlreadyExists) {
            throw new DirectorAlreadyExistsException(directorToSave.firstName(), directorToSave.lastName());
        }

        DirectorEntity directorEntity = new DirectorEntity(
                directorToSave.firstName(),
                directorToSave.lastName()
        );

        directorRepository.save(directorEntity);

        return new Director(
                directorEntity.getId(),
                directorEntity.getFirstName(),
                directorEntity.getLastName()
        );
    }

    // PUT update director
    public Director updateDirector(int directorId, DirectorToSave directorToSave) {
        Optional<DirectorEntity> directorEntityOptional = this.directorRepository.findById(directorId);
        Optional<DirectorEntity> sameEntityOptional = this.directorRepository.findByFirstNameAndLastName(directorToSave.firstName(), directorToSave.lastName());

        if(directorEntityOptional.isEmpty()) {
            throw new DirectorNotFoundException(directorId);
        }

        DirectorEntity directorEntity = directorEntityOptional.get();

        if(sameEntityOptional.isPresent()) {
            throw new DirectorAlreadyExistsException(directorToSave.firstName(), directorToSave.lastName());
        }

        directorEntity.setFirstName(directorToSave.firstName());
        directorEntity.setLastName(directorToSave.lastName());

        this.directorRepository.save(directorEntity);

        return new Director(
                directorEntity.getId(),
                directorEntity.getFirstName(),
                directorEntity.getLastName()
        );
    }

    // DELETE director
    public void deleteDirector(int directorId) {
        Optional<DirectorEntity> directorEntityOptional = this.directorRepository.findById(directorId);

        if(directorEntityOptional.isEmpty()) {
            throw new DirectorNotFoundException(directorId);
        }

        this.directorRepository.delete(directorEntityOptional.get());
    }
}
