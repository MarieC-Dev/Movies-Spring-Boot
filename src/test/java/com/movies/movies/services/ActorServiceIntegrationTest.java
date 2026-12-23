package com.movies.movies.services;

import com.movies.movies.models.Actor;
import com.movies.movies.models.ActorToSave;
import org.assertj.core.api.Assertions;
import org.assertj.core.groups.Tuple;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import java.util.List;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class ActorServiceIntegrationTest {

    @Autowired
    private ActorService actorService;

    @Test
    public void shouldCreateActor() {
        // Given
        ActorToSave actorToSave = new ActorToSave("Luc", "Abalo");

        // When
        Actor createdActor = actorService.createActor(actorToSave);
        Actor retrieveActor = actorService.getActor(createdActor.id());

        // Then
        Assertions.assertThat(retrieveActor.firstName()).isEqualTo("Luc");
        Assertions.assertThat(retrieveActor.lastName()).isEqualTo("Abalo");
    }

    @Test
    public void shouldUpdateActor() {
        // Given
        ActorToSave actorToSave = new ActorToSave("Luc", "Abalo");

        // When
        Actor updatedActor = actorService.updateActor(1, actorToSave);
        Actor retrieveActor = actorService.getActor(updatedActor.id());

        // Then
        Assertions.assertThat(retrieveActor.firstName()).isEqualTo("Luc");
        Assertions.assertThat(retrieveActor.lastName()).isEqualTo("Abalo");
    }

    @Test
    public void shouldDeleteActor() {
        // Given
        int actorToDelete = 1;

        // When
        actorService.deleteActor(actorToDelete);
        List<Actor> actorList = actorService.getActorsList();

        // Then
        Assertions.assertThat(actorList)
                .extracting("firstName", "lastName")
                .containsExactly(
                        Tuple.tuple("Emma", "Dupont"),
                        Tuple.tuple("Farid", "Martin"),
                        Tuple.tuple("Gina", "Durand"),
                        Tuple.tuple("Hugo", "Petit"),
                        Tuple.tuple("Inès", "Moreau")
                );
    }
}
