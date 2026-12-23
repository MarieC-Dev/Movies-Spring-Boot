package com.movies.movies.services;

import com.movies.movies.entities.ActorEntityList;
import com.movies.movies.exceptions.ActorNotFoundException;
import com.movies.movies.models.Actor;
import com.movies.movies.repositories.ActorRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

public class ActorServiceTest {
    @Mock
    private ActorRepository actorRepository;

    private ActorService actorService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        actorService = new ActorService(actorRepository);
    }

    @Test
    public void shouldReturnAllActors() {
        // Given
        Mockito.when(actorRepository.findAll()).thenReturn(ActorEntityList.ALL);

        // When
        List<Actor> actorsList = actorService.getActorsList();

        // Then
        Assertions.assertThat(actorsList)
                .extracting("lastName")
                .containsExactly("Test", "Dupont", "Martin", "Durand", "Petit", "Moreau");
    }

    @Test
    public void shouldRetrieveActor() {
        // Given
        int actorId = 1;
        Mockito.when(actorRepository.findById(actorId)).thenReturn(Optional.of(ActorEntityList.DAVID_TEST));

        // When
        Actor retrieveActor = actorService.getActor(actorId);

        // Then
        Assertions.assertThat(retrieveActor.firstName()).isEqualTo("David");
        Assertions.assertThat(retrieveActor.lastName()).isEqualTo("Test");
    }

    @Test
    public void shouldFailToRetrieve_WhenActorDoesNotExist() {
        // Given
        int unknownActor = 999999999;
        Mockito.when(actorRepository.findById(unknownActor)).thenReturn(Optional.empty());

        // When / Then
        Exception exception = org.junit.jupiter.api.Assertions.assertThrows(ActorNotFoundException.class, () -> {
            actorService.getActor(unknownActor);
        });
        Assertions.assertThat(exception.getMessage()).isEqualTo("Actor with ID " + unknownActor + " does not be found");
    }
}
