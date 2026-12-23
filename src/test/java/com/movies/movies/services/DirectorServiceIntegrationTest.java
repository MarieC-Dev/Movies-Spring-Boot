package com.movies.movies.services;

import com.movies.movies.exceptions.DirectorNotFoundException;
import com.movies.movies.models.Director;
import com.movies.movies.models.DirectorToSave;
import org.assertj.core.api.Assertions;
import org.assertj.core.groups.Tuple;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import java.util.List;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class DirectorServiceIntegrationTest {

    @Autowired
    private DirectorService directorService;

    @Test
    public void shouldCreateDirector() {
        // Given
        DirectorToSave directorToSave = new DirectorToSave(
                "Luc",
                "Abalo"
        );

        // When
        Director createdDirector = directorService.createDirector(directorToSave);
        Director retrieveDirector = directorService.getDirector(createdDirector.id());

        // Then
        Assertions.assertThat(retrieveDirector.firstName()).isEqualTo("Luc");
        Assertions.assertThat(retrieveDirector.lastName()).isEqualTo("Abalo");
    }

    @Test
    public void shouldUpdateDirector() {
        // Given
        DirectorToSave directorToSave = new DirectorToSave(
                "Luc",
                "Abalo"
        );

        // When
        Director updatedDirector = directorService.updateDirector(1, directorToSave);
        Director retrieveDirector = directorService.getDirector(updatedDirector.id());

        // Then
        Assertions.assertThat(retrieveDirector.firstName()).isEqualTo("Luc");
        Assertions.assertThat(retrieveDirector.lastName()).isEqualTo("Abalo");
    }

    @Test
    public void shouldDeleteDirector() {
        // Given
        int directorToDelete = 1;

        // When
        directorService.deleteDirector(directorToDelete);
        List<Director> directorsList = directorService.getDirectorsList();

        // Then
        Assertions.assertThat(directorsList)
                .extracting("firstName", "lastName")
                .containsExactly(Tuple.tuple("Bruno", "Factice"), Tuple.tuple("Chloé", "Exemple"));
    }

    @Test
    public void shouldFail_WhenDirectorDoesNotExist() {
        // Given
        int unknownDirector = 999999999;

        // When / Then
        Exception exception = org.junit.jupiter.api.Assertions.assertThrows(DirectorNotFoundException.class, () -> {
            directorService.getDirector(unknownDirector);
        });
        Assertions.assertThat(exception.getMessage()).isEqualTo("Director with ID " + unknownDirector + " does not be found");
    }
}
