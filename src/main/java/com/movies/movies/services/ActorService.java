package com.movies.movies.services;

import com.movies.movies.entities.ActorEntity;
import com.movies.movies.exceptions.ActorAlreadyExistsException;
import com.movies.movies.exceptions.ActorNotFoundException;
import com.movies.movies.models.Actor;
import com.movies.movies.models.ActorToSave;
import com.movies.movies.repositories.ActorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ActorService {
    @Autowired
    private ActorRepository actorRepository;

    public ActorService(ActorRepository actorRepository) {
        this.actorRepository = actorRepository;
    }

    // GET all
    public List<Actor> getActorsList() {
        return this.actorRepository.findAll().stream()
                .map(actorEntity -> new Actor(
                        actorEntity.getId(),
                        actorEntity.getFirstName(),
                        actorEntity.getLastName()))
                .toList();
    }

    // GET by id
    public Actor getActor(int actorId) {
        Optional<ActorEntity> actorEntityOptional = this.actorRepository.findById(actorId);

        if(actorEntityOptional.isEmpty()) {
            throw new ActorNotFoundException(actorId);
        }

        return new Actor(actorEntityOptional.get().getId(),
                actorEntityOptional.get().getFirstName(),
                actorEntityOptional.get().getLastName());
    }

    // POST create actor
    public Actor createActor(ActorToSave actorToSave) {
        Optional<ActorEntity> createActorOptional = this.actorRepository
                .findByFirstNameAndLastName(actorToSave.firstName(), actorToSave.lastName());

        if(createActorOptional.isPresent()) {
            throw new ActorAlreadyExistsException(actorToSave.firstName(), actorToSave.lastName());
        }

        ActorEntity actorEntity = new ActorEntity(actorToSave.firstName(), actorToSave.lastName());

        this.actorRepository.save(actorEntity);

        return new Actor(actorEntity.getId(), actorEntity.getFirstName(), actorEntity.getLastName());
    }

    // PUT update actor
    public Actor updateActor(int actorId, ActorToSave actorToSave) {
        Optional<ActorEntity> actorEntityOptional = this.actorRepository.findById(actorId);
        Optional<ActorEntity> sameEntityOptional = this.actorRepository.findByFirstNameAndLastName(actorToSave.firstName(), actorToSave.lastName());

        if(actorEntityOptional.isEmpty()) {
            throw new ActorNotFoundException(actorToSave.firstName(), actorToSave.lastName());
        }

        ActorEntity actorEntity = actorEntityOptional.get();

        if(sameEntityOptional.isPresent()) {
            throw new ActorAlreadyExistsException(actorToSave.firstName(), actorToSave.lastName());
        }

        actorEntity.setFirstName(actorToSave.firstName());
        actorEntity.setLastName(actorToSave.lastName());

        this.actorRepository.save(actorEntity);

        return new Actor(actorEntity.getId(), actorEntity.getFirstName(), actorEntity.getLastName());
    }

    // DELETE actor
    public void deleteActor(int actorId) {
        Optional<ActorEntity> actorEntityOptional = this.actorRepository.findById(actorId);

        if(actorEntityOptional.isEmpty()) {
            throw new ActorNotFoundException(actorId);
        }

        this.actorRepository.delete(actorEntityOptional.get());
    }
}
